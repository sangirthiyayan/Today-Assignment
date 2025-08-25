package week3.day1;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Myntra {

	public static void main(String[] args) {
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.myntra.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		List<Integer> emptyList = new ArrayList<Integer>();
		driver.findElement(By.className("desktop-searchBar")).sendKeys("iphone", Keys.ENTER);
		List<WebElement> price = driver.findElements(By.className("product-discountedPrice"));
		for (int i = 0; i < price.size(); i++) {
			String text = price.get(i).getText().replaceAll("Rs.", "").trim();
			int convert = Integer.parseInt(text);
			emptyList.add(convert);
		}

		Collections.sort(emptyList);
		System.out.println(emptyList);

	}

}
