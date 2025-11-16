package jp.co.sss.practice.p05.q01.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import jp.co.sss.practice.p05.q01.form.BmiForm;

@Controller
public class Practice0501Controller {
	@RequestMapping(path = "/bmi/input", method = RequestMethod.GET)
	public String input() {
		return "practice05/01/bmi_input";
	}
	
	@RequestMapping(path = "/bmi/result", method = RequestMethod.POST)
	public String result(BmiForm bmiForm,Model model) {
		Double height = bmiForm.getHeight()/100;
		Double weight = bmiForm.getWeight();

		//入力されたパラメータをそれぞれの属性に代入する
//		model.addAttribute("name",bmiForm.getName());
//		model.addAttribute("height",bmiForm.getHeight());
//		model.addAttribute("weight",bmiForm.getWeight());
		
		Double bmi = (weight/(height*height));
		bmiForm.setBmi(bmi);
		
		//BMI計算後、"bmi"属性に代入
//		model.addAttribute("bmi",bmiForm.getWeight()/((bmiForm.getHeight()/100)*(bmiForm.getHeight()/100)));
		model.addAttribute("bmi",bmiForm);
		
		return "practice05/01/bmi_result";
	}
}
