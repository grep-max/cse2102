package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.SessionAttributes;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.demo.model.Count;
import com.example.demo.model.GetQuestion;
import com.example.demo.model.Greeting;
import com.example.demo.model.Score;
import com.example.demo.model.questions.QuestionTrueFalse;

@SessionAttributes({"count", "score"})
@Controller
public class HomeController {

	private final GetQuestion getQuestion = new GetQuestion();

	@GetMapping("/")
	public String home(Model model) {
		model.addAttribute("total", getQuestion.totalQuestions());
		return "home";
	}

	@GetMapping("/greeting")
	public String greetingForm(Model model) {
		model.addAttribute("greeting", new Greeting());
		model.addAttribute("count", new Count());
		return "greeting";
	}

	@PostMapping("/greeting")
	public String greetingSubmit(@ModelAttribute Greeting greeting, @ModelAttribute Count count, Model model) {
		model.addAttribute("greeting", greeting);
		model.addAttribute("count", count);
		return "result";
	}

	@GetMapping({"/get_question", "/get-question"})
	public String questionForm(Model model) {
		Score score = score(model);
		int total = getQuestion.totalQuestions();
		model.addAttribute("total", total);
		if (score.getAnswered() >= total) {
			return "finished";
		}
		model.addAttribute("number", score.getAnswered() + 1);
		model.addAttribute("question", getQuestion.nextQuestion(score.getAnswered()));
		return "question";
	}

	// Post/redirect/get so a browser refresh never re-submits an answer.
	@PostMapping({"/get_question", "/get-question"})
	public String questionFormPOST(@RequestParam(required = false) String answer, Model model,
								   RedirectAttributes redirect) {
		Score score = score(model);
		if (score.getAnswered() >= getQuestion.totalQuestions()) {
			return "redirect:/get_question";
		}
		if (!"true".equals(answer) && !"false".equals(answer)) {
			redirect.addFlashAttribute("error", "Please choose True or False before submitting.");
			return "redirect:/get_question";
		}
		QuestionTrueFalse qtf = getQuestion.nextQuestion(score.getAnswered());
		redirect.addFlashAttribute("feedback", score.record(qtf, Boolean.parseBoolean(answer)));
		return "redirect:/get_question";
	}

	@GetMapping("/restart")
	public String restart(Model model) {
		model.addAttribute("score", new Score());
		return "redirect:/get_question";
	}

	private static Score score(Model model) {
		if (!model.containsAttribute("score")) {
			model.addAttribute("score", new Score());
		}
		return (Score) model.getAttribute("score");
	}
}
