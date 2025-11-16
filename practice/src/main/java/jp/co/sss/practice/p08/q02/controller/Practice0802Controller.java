package jp.co.sss.practice.p08.q02.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import jp.co.sss.practice.p08.entity.Type;
import jp.co.sss.practice.p08.repository.TypeRepository;

@Controller
public class Practice0802Controller {
	@Autowired
	TypeRepository typeRepository;
	@Autowired
	EntityManager entityManager;

	@RequestMapping(path = "/fruits_shop/named/input", method = RequestMethod.GET)
	public String searchTypeInput(Model model) {
		model.addAttribute("types", typeRepository.findAll());
		return "practice08/02/search_input";
	}

	@RequestMapping(path = "/fruits_shop/named/result", method = RequestMethod.GET)
	public String searchTypeResult(Integer minPrice, Integer maxPrice, Integer typeId, Model model) {
		Type type = new Type();
		type.setTypeId(typeId);
		
		Query query = entityManager.createNamedQuery("findNamedQueryByPriceRangeAndType");
		
		query.setParameter("type", type);
		query.setParameter("min", minPrice);
		query.setParameter("max", maxPrice);
		
		model.addAttribute("fruitsShopItems", query.getResultList());
		return "practice08/02/items_list";
	}

}
