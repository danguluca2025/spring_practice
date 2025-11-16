package jp.co.sss.practice.p08.q03.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import jp.co.sss.practice.p08.entity.Type;
import jp.co.sss.practice.p08.repository.FruitsShopItemRepository;
import jp.co.sss.practice.p08.repository.TypeRepository;

@Controller
public class Practice0803Controller {
	@Autowired
	FruitsShopItemRepository fruitsShopItemRepository;
	
	@Autowired
	TypeRepository typeRepository;
	
	@RequestMapping(path = "/fruits_shop/query/input", method = RequestMethod.GET)
	public String searchTypeInput(Model model) {
		model.addAttribute("types", typeRepository.findAll());
		return "practice08/03/search_input";
	}

	/**
	 * Practice0802と同様、@NamedQuery>@Query
	 * クエリ文の生成、バインドも必要ない
	 * リポジトリクラスで
	 * @Query("SELECT文")
	 * メソッド記述
	 * 
	 * @param typeId
	 * リクエストスコープから受け取り、Typeのオブジェクトにセット（setTypeId）
	 * 
	 * @param minPrice
	 * @param maxPrice
	 * 保存中
	 * 
	 * @param model
	 * リクエストスコープでリポジトリクラスのクエリメソッドで保存中の情報を値代入し、
	 * 実行した後、"fruitsShopItems"属性に保存させ、ビューに表示
	 * @return
	 */
	@RequestMapping(path = "/fruits_shop/query/result", method = RequestMethod.GET)
	public String searchTypeSelect(Integer minPrice, Integer maxPrice, Integer typeId, Model model) {
		Type type = new Type();
		type.setTypeId(typeId);
		model.addAttribute("fruitsShopItems",fruitsShopItemRepository.findQueryByPriceRangeAndType(minPrice,maxPrice,type));
		return "practice08/03/items_list";
	}
}
