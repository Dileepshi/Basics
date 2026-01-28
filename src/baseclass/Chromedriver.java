package baseclass;

public class Chromedriver implements Webdriver{
	
	
	public Chromedriver() {
		System.out.println("Browser Launching");
	}
	
	

	@Override
	public void get(String url) {
		System.out.println("Browser Launched");
		
	}

	@Override
	public void findelement(String element) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void close() {
		// TODO Auto-generated method stub
		
	}
	
	public void Chromesown() {
		
		
	}
	
	



}
