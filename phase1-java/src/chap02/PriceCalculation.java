package chap02;

public class PriceCalculation {

	public static void main(String[] args) {
		String name = "フルーツタルト";
		int price = 550;
		int pieces = 5;
		double weight = 1.5;
		int 合計金額 = price * pieces;
		
		System.out.println ("商品名:" + name);
		System.out.println ("合計金額:" + price * pieces + "円");
		System.out.println ("税込金額:" + 合計金額 * 110 / 100);
		System.out.println ("合計の重さ:" + weight * pieces + "kg");
		

	}

}
