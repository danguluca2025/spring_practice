package jp.co.sss.practice.p08.q04.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import jp.co.sss.practice.p08.repository.FruitsShopItemRepository;

@Controller
public class Practice0804Controller {
	@Autowired
	FruitsShopItemRepository fruitsShopItemRepository;
	
	@RequestMapping(path = "/fruits_shop/type/sort/bycount", method = RequestMethod.GET)
	public String searchByCount(Model model) {
		model.addAttribute("fruitsCounts",fruitsShopItemRepository.findQuerySortByTypeCount());
		return "practice08/04/type_list";
	}
}
