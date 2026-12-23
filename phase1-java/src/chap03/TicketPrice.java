package chap03;

public class TicketPrice {

	public static void main(String[] args) {
		int age = 12;
		boolean member = false;
		
		if (age <= 12 || age >= 65) {
			System.out.println("入場料:" + "500円");
		}else if (member) {
			System.out.println( "入場料:" + "800円");
		}else {
			System.out.println("入場料:" + "1000円");
		}

	}

}
