package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RequestParam;  
import org.springframework.web.bind.annotation.RequestBody;  


@RestController 
public class MyRestController {

  @GetMapping(path="/")
  @ResponseStatus(HttpStatus.OK)
  public String getRoot() {
      return "Good day!";
  }

  //  curl.exe -X POST -H "Content-Type: application/json" http://localhost:8081/say-hi-back?data=Hi_there
  @PostMapping(path="/say-hi-back", consumes="application/json")
  @ResponseStatus(HttpStatus.CREATED)
  public String say_hi_back(@RequestParam(value = "data", // @RequestBody  @RequestParam
    defaultValue = "Enjoy␣your␣day!\n") String data) {
    return "Echo: " + data;
  }
  //curl.exe -X POST -H "Content-Type: application/json" http://localhost:8081/email-address-valid?email="alan@ias.edu"
  //curl.exe -X POST -H "Content-Type: application/json" http://localhost:8081/email-address-valid?email="alan@iasedu"
  @PostMapping(path="/email-address-valid", consumes="application/json")
  @ResponseStatus(HttpStatus.CREATED)
  public String isEmailValid(@RequestParam(value = "email") String email) {
    String data = "";
    if (email.matches("[^@]+@[^@]+\\.[^@]+")) {
      data = "Valid email address.";
    } else {
      data = "Invalid email address.";
    }   
    return "Email check: " + email + " is " + data + "\n";
  }

  // curl -X POST -H "Content-Type: application/json" 'http://localhost:8081/password-quality?password=Abcdefg1!x'
  // Score 1 point each: length >= 8, lower, upper, digit, symbol. 0-2 Weak, 3-4 Medium, 5 Strong.
  @PostMapping(path="/password-quality", consumes="application/json")
  @ResponseStatus(HttpStatus.CREATED)
  public String passwordQuality(@RequestParam(value = "password") String password) {
    int score = (password.length() >= 8 ? 1 : 0)
        + (password.matches(".*[a-z].*") ? 1 : 0)
        + (password.matches(".*[A-Z].*") ? 1 : 0)
        + (password.matches(".*\\d.*") ? 1 : 0)
        + (password.matches(".*[^A-Za-z0-9].*") ? 1 : 0);
    return "Password quality: " + (score <= 2 ? "Weak" : score <= 4 ? "Medium" : "Strong") + "\n";
  }
}
