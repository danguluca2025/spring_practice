package jp.co.sss.practice.p06.q02.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import jp.co.sss.practice.p06.repository.FruitsSeasonRepository;

@Controller
public class Practice0602Controller {
	@Autowired
	FruitsSeasonRepository repository;
	
	@RequestMapping(path="/fruits/list/sort/season", method=RequestMethod.GET)
	public String showFindAllByOrderBySeasonAsc(Model model) {
		model.addAttribute("fruits",repository.findAllByOrderBySeasonMonthAsc());
		return "practice06/02/fruits_list";
	}
}
