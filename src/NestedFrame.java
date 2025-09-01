import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class NestedFrame {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.get("http://the-internet.herokuapp.com/nested_frames");

        // Switch to top frame
        driver.switchTo().frame("frame-top");

        // sitch to left frame
        driver.switchTo().frame("frame-left");
        System.out.println("Left Frame: " + driver.findElement(By.tagName("body")).getText());
        driver.switchTo().parentFrame();

        // switching to mid frame
        driver.switchTo().frame("frame-middle");
        System.out.println("Middle Frame: " + driver.findElement(By.id("content")).getText());
        driver.switchTo().parentFrame();

        // switching to right frame
        driver.switchTo().frame("frame-right");
        System.out.println("Right Frame: " + driver.findElement(By.tagName("body")).getText());
        driver.switchTo().defaultContent();

        // seitching to botton frame
        driver.switchTo().frame("frame-bottom");
        System.out.println("Bottom Frame: " + driver.findElement(By.tagName("body")).getText());
//closing the broiwser
        driver.quit();
        System.out.println("Executioon completed");
    }
}
