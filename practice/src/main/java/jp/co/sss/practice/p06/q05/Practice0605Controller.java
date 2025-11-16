package jp.co.sss.practice.p06.q05;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import jp.co.sss.practice.p06.bean.FruitsSeasonBean;
import jp.co.sss.practice.p06.entity.FruitsSeason;
import jp.co.sss.practice.p06.form.FruitsSeasonForm;
import jp.co.sss.practice.p06.repository.FruitsSeasonRepository;

@Controller
public class Practice0605Controller {
	@Autowired
	FruitsSeasonRepository repository;

	@RequestMapping(path = "/fruits/add/input", method = RequestMethod.GET)
	public String createFruitInput() {
		return "practice06/05/fruit_input";
	}
	
	@RequestMapping(path = "/fruits/add/complete", method = RequestMethod.POST)
	public String createFruitInput(FruitsSeasonForm fruitForm , Model model) {
		FruitsSeason fruitsSeason = new FruitsSeason();
		BeanUtils.copyProperties(fruitForm, fruitsSeason, "fruitId");
		fruitsSeason =repository.save(fruitsSeason);
		FruitsSeasonBean fruitsSeasonBean = new FruitsSeasonBean();
		BeanUtils.copyProperties(fruitsSeason, fruitsSeasonBean);
		model.addAttribute("fruitsSeason",fruitsSeasonBean);
		return "practice06/05/fruit_detail";
	}
}
