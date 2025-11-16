package jp.co.sss.practice.p09.q01.controller;

import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import jakarta.validation.Valid;
import jp.co.sss.practice.p09.q01.form.BodyTempForm;

@Controller
public class Practice0901Controller {

	@RequestMapping(path = "/body_temp/input", method = RequestMethod.GET)
	public String input(@ModelAttribute BodyTempForm bodyTempForm) {
		return "practice09/01/bt_input";
	}

	@RequestMapping(path = "/body_temp/check", method = RequestMethod.POST)
	public String inputCheck(
			@Valid @ModelAttribute BodyTempForm bodyTempForm,
			BindingResult result) {
		if (result.hasErrors()) {
			return "practice09/01/bt_input";
		}else {
			if (bodyTempForm.getBodyTemp() > 35.0 && bodyTempForm.getBodyTemp() < 37.5) {
				return "practice09/01/bt_ok";
			} else {
				return "practice09/01/bt_ng";
			}
		}
	}
}
