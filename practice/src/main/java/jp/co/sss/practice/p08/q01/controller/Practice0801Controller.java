package jp.co.sss.practice.p08.q01.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import jp.co.sss.practice.p08.repository.FruitsShopItemRepository;

@Controller
public class Practice0801Controller {
	@Autowired
	FruitsShopItemRepository fruitsShopItemRepository;
	
	@RequestMapping(path = "/fruits_shop", method = RequestMethod.GET)
	public String findAllFruitsShop(Model model) {
		model.addAttribute("fruitsShopItemAll",fruitsShopItemRepository.findAll());
		return "practice08/01/items_list";
	}
}
