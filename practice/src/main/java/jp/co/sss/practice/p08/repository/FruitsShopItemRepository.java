package jp.co.sss.practice.p08.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import jp.co.sss.practice.p08.entity.FruitsShopItem;
import jp.co.sss.practice.p08.entity.Type;

public interface FruitsShopItemRepository extends JpaRepository<FruitsShopItem, Integer>{
	@Query ("SELECT f FROM FruitsShopItem f WHERE f.price BETWEEN :min AND :max AND f.type=:type ORDER BY f.price,f.itemId")
	List<FruitsShopItem> findQueryByPriceRangeAndType(Integer min, Integer max, Type type);
	
	@Query("SELECT t FROM FruitsShopItem f INNER JOIN Type t ON f.type.typeId=t.typeId GROUP BY t ORDER BY count(f.type) desc,t.typeId")
	List<Type> findQuerySortByTypeCount();
}
