package jp.co.sss.practice.p07.q01controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import jp.co.sss.practice.p07.repository.FruitsAreaRepository;

@Controller
public class Practice0701Controller {
	@Autowired
	FruitsAreaRepository fruitAreaRepository;

	@RequestMapping(path = "/fruits/area/list/all", method = RequestMethod.GET)
	public String searchFindAll(Model model) {
		model.addAttribute("fruitsArea",fruitAreaRepository.findAll());
		return "practice07/01/fruits_list";
	}
}
