package jp.co.sss.practice.p04.q02.form;

/**
 * フォームクラス
 */
public class FavoriteForm {
	/**
	 *フィールド（パラメータ）
	 *
	 *fruit：果物
	 *snack:スナック
	 *sweet:スイーツ
	 *sidedish:おかず
	 */
	private String fruit;
	private String snack;
	private String sweet;
	private String sidedish;

	public String getFruit() {
		return fruit;
	}

	public void setFruit(String fruit) {
		this.fruit = fruit;
	}

	public String getSnack() {
		return snack;
	}

	public void setSnack(String snack) {
		this.snack = snack;
	}

	public String getSweet() {
		return sweet;
	}

	public void setSweet(String sweet) {
		this.sweet = sweet;
	}

	public String getSidedish() {
		return sidedish;
	}

	public void setSidedish(String sidedish) {
		this.sidedish = sidedish;
	}

	@Override
	public String toString() {
		//デフォルト
		//		return "FavoriteForm [fruit=" + fruit + ", snack=" + snack + ", sweet=" + sweet + ", sidedish=" + sidedish
		//				+ "]";

		//修正かけた記述
		return "==果物 :" + fruit + "\n==スナック : " + snack + "\n==スイーツ : " + sweet + "\n==おかず : " + sidedish;

	}

}
