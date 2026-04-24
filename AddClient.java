package autotest.buoi10;

import org.openqa.selenium.By;
import org.openqa.selenium.Cookie;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import autocom.common.CommonPage;

public class AddClient extends CommonPage {

    WebDriver driver;
    By btnAddClient = By.xpath("//a[@title='Add client']");
    By txtCompanyName = By.id("company_name");
    By txtManager = By.xpath("//div[@id='ajaxModalContent']//div[@id='s2id_managers']//input");
    By optionJohnDoe = By.xpath("//div[normalize-space()='John Doe']");
    By txtAddress = By.id("address");
    By btnSaveAndContinue = By.id("save-and-continue-button");
    By txtFirstName = By.id("first_name");
    By txtLastName = By.id("last_name");
    By txtEmail = By.id("email");
    By btnSaveAndAddMore = By.id("save-and-add-button");
    By btnClose = By.xpath("//button[@data-bs-dismiss='modal']");
    By txtSearch = By.id("dt-search-0");
    By linkRosa = By.xpath("//a[@class='js-selection-id'][1]");
    By linkContact = By.xpath("//a[contains(@href,'clients/contact_profile')]");
    By btnSave = By.xpath("//button[@type='submit'][@class='btn btn-primary']");

    @BeforeTest
    public void startBrowser() {
        // Mở trình duyệt Chrome và vào trang chủ
        driver = this.startBrower("https://rise.fairsketch.com/", "chrome");
    }

    @Test(priority = 1)
    public void loginByCookies() {
        // Tạo cookie session để đăng nhập
        Cookie cookie = new Cookie.Builder("ci_session", "30d588ab51ac68206d2bfa287f63c33a")
                .isHttpOnly(true)
                .isSecure(false)
                .build();
        // Nhét cookie vào browser
        driver.manage().addCookie(cookie);
        // Điều hướng tới trang Clients
        driver.navigate().to("https://rise.fairsketch.com/index.php/clients");
        pause(3);
    }

    @Test(priority = 2)
    public void taoClient() {
        // Click nút Add client để mở form
        driver.findElement(btnAddClient).click();
        pause(2);

        // Nhập tên công ty
        driver.findElement(txtCompanyName).sendKeys("Rosa");
        pause(1);

        // Click vào ô Manager để mở dropdown
        driver.findElement(txtManager).click();
        pause(1);
        // Chọn John Doe từ danh sách
        driver.findElement(optionJohnDoe).click();
        pause(1);

        // Nhập địa chỉ
        driver.findElement(txtAddress).sendKeys("Ho Chi Minh");
        pause(1);

        // Click Save & continue để lưu và chuyển sang form contact
        driver.findElement(btnSaveAndContinue).click();
        pause(3);
    }

    @Test(priority = 3)
    public void themContact() {
        // Nhập first name
        driver.findElement(txtFirstName).sendKeys("Rosa");
        pause(1);

        // Nhập last name
        driver.findElement(txtLastName).sendKeys("Rosa");
        pause(1);

        // Nhập email
        driver.findElement(txtEmail).sendKeys("rosa.auto@yopmail.com");
        pause(1);

        // Click Save & add more để lưu contact
        driver.findElement(btnSaveAndAddMore).click();
        pause(3);

        // Popup hiện lại lần 2 → click Close để đóng
        driver.findElement(btnClose).click();
        pause(2);
    }

    @Test(priority = 4)
    public void editClient() {
            // Click tab Clients để vào danh sách
            driver.findElement(By.xpath("//a[contains(@href,'clients_list')]")).click();
            pause(2);

            // Nhập tên Rosa vào ô tìm kiếm
            driver.findElement(txtSearch).sendKeys("Rosa");
            pause(2);

            // Click vào tên Rosa trong bảng
            driver.findElement(linkRosa).click();
            pause(2);

            // Cuộn xuống để thấy phần contacts
            scrollToElement("//a[contains(@href,'clients/contact_profile')]");
            pause(1);

            // Click vào tên contact Rosa
            driver.findElement(linkContact).click();
            pause(2);

            // Xóa first name cũ và nhập tên mới
            driver.findElement(txtFirstName).clear();
            driver.findElement(txtFirstName).sendKeys("Rosa Edited");
            pause(1);

            // Click Save để lưu
            driver.findElement(btnSave).click();
            pause(5);
   
    }

    @AfterTest
    public void closeBrowser() {
        this.closeBrowser(driver);
    }
}
