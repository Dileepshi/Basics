package Question_Answers;

import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.URL;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class ReadPDF {

	WebDriver driver;
	String ur = "file:///C:/Users/dileep.ks/Downloads/IRCTC.pdf";

	@BeforeTest
	public void setup() {
		System.setProperty("webdriver.chrome.driver", "D:\\Automation\\Drivers\\chromedriver_win32\\chromedriver.exe");
		driver = new ChromeDriver();
		driver.get(ur);

	}

	@Test
	public void pdfReader() throws IOException {

		URL url = new URL(ur);
		InputStream openStream = url.openStream();
		BufferedInputStream bbf = new BufferedInputStream(openStream);
		PDDocument PoDocument = PDDocument.load(bbf);
		
		//page count
		int numbreOFPages = PoDocument.getNumberOfPages();
		//Assert.assertEquals(numbreOFPages, 1);
		
		//page content
		PDFTextStripper pdf= new PDFTextStripper();
		String text=pdf.getText(PoDocument);
		System.out.println(text);
	}

	@AfterTest
	public void after() {

		//driver.quit();
	}
}
