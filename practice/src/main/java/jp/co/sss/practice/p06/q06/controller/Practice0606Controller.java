package jp.co.sss.practice.p06.q06.controller;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import jp.co.sss.practice.p06.bean.FruitsSeasonBean;
import jp.co.sss.practice.p06.entity.FruitsSeason;
import jp.co.sss.practice.p06.form.FruitsSeasonForm;
import jp.co.sss.practice.p06.repository.FruitsSeasonRepository;

@Controller
public class Practice0606Controller {
	@Autowired
	FruitsSeasonRepository repository;

	@RequestMapping(path = "/fruits/update", method = RequestMethod.GET)
	public String updateInputChoose(Model model) {
		model.addAttribute("fruitName",repository.findAll());
		return "practice06/06/fruit_select";
	}
	
	@RequestMapping(path = "/fruits/update/input", method = RequestMethod.POST)
	public String updateInput(Integer fruitId, Model model) {
		FruitsSeason fruitsSeason = repository.getReferenceById(fruitId);
		FruitsSeasonBean fruitsSeasonBean = new FruitsSeasonBean();
		BeanUtils.copyProperties(fruitsSeason, fruitsSeasonBean);
		model.addAttribute("fruit",fruitsSeasonBean);
		return "practice06/06/fruit_input";
	}

	@RequestMapping(path = "/fruits/update/complete/{fruitId}", method = RequestMethod.POST)
	public String updateComplete(@PathVariable Integer fruitId, FruitsSeasonForm fruitForm, Model model) {
		FruitsSeason fruitsSeason = repository.getReferenceById(fruitId);
		BeanUtils.copyProperties(fruitForm, fruitsSeason,"fruitId");
		fruitsSeason=repository.save(fruitsSeason);
		FruitsSeasonBean fruitsSeasonBean = new FruitsSeasonBean();
		BeanUtils.copyProperties(fruitsSeason, fruitsSeasonBean);
		model.addAttribute("fruit",fruitsSeasonBean);
		return "practice06/06/fruit_detail";
	}
}
