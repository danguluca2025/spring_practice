package jp.co.sss.practice.p06.q04;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import jp.co.sss.practice.p06.entity.FruitsSeason;
import jp.co.sss.practice.p06.q02.controller.FruitsSeasonBean;
import jp.co.sss.practice.p06.repository.FruitsSeasonRepository;

@Controller
public class Practice0604Controller {
	@Autowired
	FruitsSeasonRepository repository;

	@RequestMapping(path = "/fruits/search/input", method = RequestMethod.GET)
	public String showChooseSeasonMonth(Model model) {
		model.addAttribute("fruits",repository.findAll());
		return "practice06/04/fruits_select_season";
	}
	/**
	 * @param season <form>から送られた情報を保存する（Formクラスの役割）
	 * 拡張for文（List型）を取り出し、それぞれの要素に代入する
	 * @param model リクエストスコップを使って、ビューに表示します。
	 * 複数レコード行あるので、(ビューhtml側)(th:each(拡張文))を記述必要ある
	 * @return ビュー表示
	 */
	@RequestMapping(path = "/fruits/search/result", method = RequestMethod.GET)
	public String showFindBySeasonMonth(Integer season, Model model) {
		
		//seasonという入れ物をList型のfruitsListに値を取り出す
		List<FruitsSeason> fruitsList = repository.findBySeasonMonth(season);
		List<FruitsSeasonBean> fruitsBeanList = new ArrayList<FruitsSeasonBean>();
		
		for(FruitsSeason fruit:fruitsList) {
			FruitsSeasonBean fruitBean = new FruitsSeasonBean();
			BeanUtils.copyProperties(fruit, fruitBean);
			fruitsBeanList.add(fruitBean);
		}
		model.addAttribute("fruits",fruitsBeanList);
		model.addAttribute("seasonMonth",season);
		
		//直接ビューに渡す
//		model.addAttribute("fruits",repository.findBySeasonMonth(season));
		
		return "practice06/04/fruits_list";
	}
}
