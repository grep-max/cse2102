package com.example.demo.controller;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(MyRestController.class)
class MyRestControllerTest {

  @Autowired MockMvc mvc;

  private void check(String path, String param, String value, String expected) throws Exception {
    mvc.perform(post(path).param(param, value).contentType(MediaType.APPLICATION_JSON))
        .andExpect(status().isCreated())
        .andExpect(content().string(expected));
  }

  @Test void emailValid()     throws Exception { check("/email-address-valid", "email", "alan@ias.edu", "Email check: alan@ias.edu is Valid email address.\n"); }
  @Test void emailNoDot()     throws Exception { check("/email-address-valid", "email", "alan@iasedu", "Email check: alan@iasedu is Invalid email address.\n"); }
  @Test void emailDotBeforeAt() throws Exception { check("/email-address-valid", "email", "alan.ias@edu", "Email check: alan.ias@edu is Invalid email address.\n"); }
  @Test void emailDotRightAfterAt() throws Exception { check("/email-address-valid", "email", "alan@.edu", "Email check: alan@.edu is Invalid email address.\n"); }
  @Test void emailNoAt()      throws Exception { check("/email-address-valid", "email", "alan.ias.edu", "Email check: alan.ias.edu is Invalid email address.\n"); }

  @Test void passwordWeak()   throws Exception { check("/password-quality", "password", "abc", "Password quality: Weak\n"); }
  @Test void passwordMedium() throws Exception { check("/password-quality", "password", "abcdefgh1", "Password quality: Medium\n"); }
  @Test void passwordStrong() throws Exception { check("/password-quality", "password", "Abcdefg1!x", "Password quality: Strong\n"); }
  @Test void passwordEmpty()  throws Exception { check("/password-quality", "password", "", "Password quality: Weak\n"); }

  @Test void sayHiBack()      throws Exception { check("/say-hi-back", "data", "Hi_there", "Echo: Hi_there"); }
}
