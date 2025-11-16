package jp.co.sss.practice.p12.q01.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class Practice1201Controller {
	@GetMapping("/fortune")
	public String tryFortune(Model model) {
//		Integer fortuneNum = (int) Math.random();
//		System.out.println(fortuneNum);
//		model.addAttribute("fortuneNum", fortuneNum);
		return "practice12/01/fortune";
	}
}
