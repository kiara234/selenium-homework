
import org.openqa.selenium.By;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class CommandsTest {
    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("http://the-internet.herokuapp.com/dynamic_controls");

        WebElement button = driver.findElement(By.xpath("//*[@id='input-example']/button"));
        String beforeClick = button.getText();

        button.click();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        WebElement message = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("message")));

        if (message.getText().equals("It's enabled!")) {
            System.out.println("შეყვანის ველი გააქტიურდა და ტექსტი ჩანს");
        } else {
            System.out.println("შეყვანის ველი არ არის გააქტიურებული და ტექსტი არ ჩანს");
        }

        String afterClick = button.getText();
        if (!beforeClick.equals(afterClick) && afterClick.equals("Disable")) {
            System.out.println("ღილაკის ტექსტი წარმატებით შეიცვალა");
        } else {
            System.out.println("ღილაკის ტექსტი არ შეიცვალა");
        }

        WebElement input = driver.findElement(By.xpath("//*[@id='input-example']/input"));
        input.sendKeys("Bootcamp");
        input.clear();
        driver.navigate().to("http://the-internet.herokuapp.com/drag_and_drop");

        WebElement columnA = driver.findElement(By.id("column-a"));
        WebElement columnB = driver.findElement(By.id("column-b"));

        Point aPosition = columnA.getLocation();
        Point bPosition = columnB.getLocation();

        if (aPosition.getY() == bPosition.getY()) {
            System.out.println("სვეტები A და B წარმატებით არიან გასწორებული");
        } else {
            System.out.println("სვეტები A და B არ არიან ერთ ხაზზე");
        }

        driver.quit();
    }
}
