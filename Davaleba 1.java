import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CommandsTest {
    public static void main(String[] args) throws InterruptedException {
        ChromeDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
        WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds (10));
        driver.get(" http://the-internet.herokuapp.com/dynamic_controls");

        WebElement element = driver.findElement(By.xpath("//*[@id=\"input-example\"]/button"));
        element.click();
        wait.until(ExpectedConditions.elementToBeClickable(element));
        WebElement field = driver.findElement(By.xpath("//*[@id=\"input-example\"]/input"));
        if(driver.findElement(By.id("message")).getText().equals("It's enabled!") && field.isEnabled())
            System.out.println("შეყვანის ველი გააქტიურდა და ტექსტი ჩანს");
        if(element.getText().equals("Disable"));
        System.out.println("ღილაკის ტექსტი წარმატებით შეიცვალა");
        field.sendKeys("Bootcamp");
        field.clear();
        driver.navigate().to("http://the-internet.herokuapp.com/drag_and_drop");
        WebElement A = driver.findElement(By.id("column-a"));
        WebElement B = driver.findElement(By.id("column-b"));
        if(A.getLocation().getY()==B.getLocation().getY())
            System.out.println("სვეტები A და B წარმატებით გასწორდა");

        driver.quit();
    }
}
