package jp.co.sss.practice.p05.q02.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import jakarta.servlet.http.HttpSession;

@Controller
public class Practice0502Controller {
	//当たりの数値生成、開始画面表示用
	@RequestMapping(path = "/numguess/start", method = RequestMethod.GET)
	public String numguessStart(HttpSession session) {
		Integer hitNumber = (int) (Math.floor(Math.random() * 9) + 1);
		session.setAttribute("number", hitNumber);
		System.out.println("ランダム数字は：" + hitNumber);
		return "practice05/02/numguess_start";
	}

	@RequestMapping(path = "/numguess/input", method = RequestMethod.GET)
	public String numguessInput() {
		return "practice05/02/numguess_input";
	}

	@RequestMapping(path = "/numguess/judge", method = RequestMethod.GET)
	public String numguessJudge(HttpSession session, Integer inputNum) {
		Integer numGuess = (Integer) session.getAttribute("number");
		if (numGuess == null) {
			return "practice05/02/numguess_input";
		}
		if (inputNum == numGuess) {
			return "redirect:/numguess/hit";
		}else {
			return "practice05/02/numguess_judge";
		}
	}

	@RequestMapping(path = "/numguess/hit", method = RequestMethod.GET)
	public String end(Model model, HttpSession session) {
		Integer numEnd = (Integer) session.getAttribute("number");
		String numEndString = "当たりです！ 正解は" + numEnd + "でした。";
		model.addAttribute("message", numEndString);
		session.removeAttribute("number");
		return "practice05/02/numguess_end";
	}
}
