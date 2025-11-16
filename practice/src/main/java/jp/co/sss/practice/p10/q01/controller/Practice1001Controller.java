package jp.co.sss.practice.p10.q01.controller;

import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import jakarta.validation.Valid;
import jp.co.sss.practice.p10.q01.form.PersonalInfoForm;

@Controller
public class Practice1001Controller {

	@RequestMapping(path = "/personal_info/input", method = RequestMethod.GET)
	public String input(@ModelAttribute PersonalInfoForm personalInfoForm) {
		return "practice10/01/info_input";
	}

	@RequestMapping(path = "/personal_info/check", method=RequestMethod.POST)
	public String inputCheck(@Valid @ModelAttribute PersonalInfoForm personalInfoForm,
			BindingResult result) {
		if (result.hasErrors()) {
			return "practice10/01/info_input";
		} else {
			return "practice10/01/input_ok";
		}

	}
}
