import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.Set;

public class WindowHandle {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();

        // Step 1: Open browser and navigate to URL
        driver.get("https://the-internet.herokuapp.com/windows");

        // Step 2: Click on "Click Here" button
        driver.findElement(By.linkText("Click Here")).click();

        // Step 3: Handle multiple windows
        String parentWindow = driver.getWindowHandle();
        Set<String> allWindows = driver.getWindowHandles();

        for (String window : allWindows) {
            if (!window.equals(parentWindow)) {
                driver.switchTo().window(window);

                // Step 4: Verify text "New Window"
                WebElement textElement = driver.findElement(By.xpath("//h3"));
                if (textElement.getText().equals("New Window")) {
                    System.out.println("Verified: Text 'New Window' is present.");
                }

                // Step 5: Close new window
                driver.close();
            }
        }

        // Step 6: Switch back to original window
        driver.switchTo().window(parentWindow);
        System.out.println("Back to original window.");

        // Step 7: Close browser
        driver.quit();
    }
}
