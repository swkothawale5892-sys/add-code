package youTubeSDET;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class BrokenLink {

    public static void main(String[] args) throws IOException {

        WebDriver driver = new ChromeDriver();
        driver.get("https://www.amazon.in/");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(8));
        driver.manage().window().maximize();

        List<WebElement> links = driver.findElements(By.tagName("a"));
        System.out.println("Total links: " + links.size());

        for (WebElement linkElement : links) {

            String hrefValue = linkElement.getAttribute("href");

            // 1. Null or empty check
            if (hrefValue == null || hrefValue.isEmpty()) {
                System.out.println("Empty or null href found, skipping");
                continue;
            }

            // 2. Skip non-http links
            if (!hrefValue.startsWith("http")) {
                continue;
            }

            URL linkUrl = new URL(hrefValue);
            HttpURLConnection conn = (HttpURLConnection) linkUrl.openConnection();
            conn.setConnectTimeout(3000);
            conn.connect();

            if (conn.getResponseCode() >= 400) {
                System.out.println(hrefValue + " ==> link is broken");
            } else {
                System.out.println(hrefValue + " ==> link is valid");
            }
        }

        driver.quit();
    }
}
