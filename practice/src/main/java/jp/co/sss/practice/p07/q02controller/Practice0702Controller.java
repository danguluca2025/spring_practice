package jp.co.sss.practice.p07.q02controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import jp.co.sss.practice.p07.entity.Area;
import jp.co.sss.practice.p07.entity.FruitsArea;
import jp.co.sss.practice.p07.repository.AreaRepository;
import jp.co.sss.practice.p07.repository.FruitsAreaRepository;

@Controller
public class Practice0702Controller {
	@Autowired
	FruitsAreaRepository fruitsAreaRepository;
	
	@Autowired
	AreaRepository areaRepository;
	
	/**
	 * @param model リクエストスコップから送信された情報を取得し、
	 * modelオブジェクトで地域リポジトリである地域の全件検索検索SQLクエリ
	 * ドロップダウンリストに全てのareaName情報をビューに表示
	 * 
	 * @return area_selectビューで地域を選んで、
	 * submitボタンで下記メソッドに選んだ地域情報(areaNameによる「areaId」)情報を送る
	 */
	@RequestMapping(path = "/fruits/select/area",method = RequestMethod.GET)
	public String selectFruitArea(Model model) {
		model.addAttribute("fruitArea",areaRepository.findAll());
		return "practice07/02/area_select";
	}
	
	/**
	 * @param 
	 * １．リクエストスコープからのareaId>SQLのareaテーブルの主キー検索しareaName+detail情報を保存
	 * >新たに生成されたAreaエンティティの「areaオブジェクト」に保存
	 * 
	 * ２．areaオブジェクトを使ってFruitAreaRepositoryの「外部参照」条件検索クエリを実行
	 * 「外部参照条件検索」の結果をfruitsAreaリストの要素に保存

	 * @param 
	 * ３．model リクエストスコープでfruitsAreaリストのすべての要素をビューに表示
	 * ４．model １．で生成したオブジェクトのゲッター実行し、別のリクエストスコープでareaName情報を取得をビューに表示
	 * @return 最終のビューを表示
	 */
	@RequestMapping(path = "/fruits/select/area/result", method = RequestMethod.GET)
	public String searchAreaResult(Integer areaId , Model model) {
		Area area = areaRepository.getReferenceById(areaId);
		List<FruitsArea> fruitsArea = fruitsAreaRepository.findByArea(area);
		model.addAttribute("fruits",fruitsArea);
		model.addAttribute("areaName",area.getAreaName());
		return "practice07/02/fruits_list";
	}
}
