package jp.co.sss.practice.p11.q01.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

@Controller
public class Practice1101Controller {
	@RequestMapping(path = "/filter/def",method = RequestMethod.GET)
	public String goToView() {
		return "practice11/01/filter_view";
	}
	
	@RequestMapping(path = "/filter/xyz", method = RequestMethod.GET)
	public String viewFilterCheck() {
		return "practice11/01/filter_redirect";
	}
}
