package baseclass;

public class pra {
	

	public static void main(String[] args) {

		pra.pal();

	}

	public static void  pal() {
		
		String testCaseName = new Object(){}.getClass().getEnclosingMethod().getName();
        System.out.println(testCaseName);

		

	}

}
