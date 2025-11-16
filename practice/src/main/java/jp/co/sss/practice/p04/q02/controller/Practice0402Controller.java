package jp.co.sss.practice.p04.q02.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import jp.co.sss.practice.p04.q02.form.FavoriteForm;

@Controller
public class Practice0402Controller {
	@RequestMapping(path = "/favorite/input")
	public String input() {
		return "practice04/02/favorite_input";
	}
	
	@RequestMapping(path = "/favorite/result", method = RequestMethod.POST)
	public String input(FavoriteForm favoriteForm) {
		System.out.println("==パラメータを受け取りました");
		System.out.println(favoriteForm);
		return "practice04/02/favorite_result";
	}
}
