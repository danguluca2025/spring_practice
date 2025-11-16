package jp.co.sss.practice.p02.q01.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class Practice0201Controller {
	
	@RequestMapping(path="/")
	public String index() {
		return "index";
	}
	@RequestMapping("/opening")
	public String opening() {
		return "opening";
	}
}
