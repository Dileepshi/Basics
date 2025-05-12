package baseclass;

public class Prac {

	public static void main(String[] args) {
		
		String news = "hello%$8383--+";
		
		String newss=news.replaceAll("[^0-9a-zA-Z]", "");
		
		System.out.println(newss);
		
		StringBuilder builder = new StringBuilder(newss).reverse();
		System.out.println(builder);

	}

}
