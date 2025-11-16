package jp.co.sss.practice.p06.q03.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import jp.co.sss.practice.p06.entity.FruitsSeason;
import jp.co.sss.practice.p06.q02.controller.FruitsSeasonBean;
import jp.co.sss.practice.p06.repository.FruitsSeasonRepository;

@Controller
public class Practice0603Controller {
	@Autowired
	FruitsSeasonRepository repository;
	
	@RequestMapping(path="/fruits/list/sort/id", method = RequestMethod.GET)
	public String showFindAllByFruitId(Model model) {
		model.addAttribute("fruits",repository.findAllByOrderByFruitIdAsc());
		return "practice06/03/fruits_list";
	}
	@RequestMapping(path="/fruits/detail/{fruitId}", method = RequestMethod.GET)
	public String showItem(@PathVariable Integer fruitId, Model model) {
		FruitsSeason fruits = repository.getReferenceById(fruitId);
		FruitsSeasonBean fruitBean = new FruitsSeasonBean();
		fruitBean.setFruitId(fruits.getFruitId());
		fruitBean.setFruitName(fruits.getFruitName());
		fruitBean.setSeasonMonth(fruits.getSeasonMonth());
		model.addAttribute("fruit", fruitBean);
		return "practice06/03/fruit_detail";
	}
}
