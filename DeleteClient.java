package autotest.buoi10;

import org.openqa.selenium.By;
import org.openqa.selenium.Cookie;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import autocom.common.CommonPage;

public class DeleteClient extends CommonPage {

    By iconDelete = By.xpath("//a[@class='delete' and @data-id='102']");
    By btnConfirmDelete = By.id("confirmDeleteButton");

    @BeforeTest
    public void startBrowser() {
        // Mở trình duyệt Chrome và vào trang chủ
        driver = this.startBrower("https://rise.fairsketch.com/", "chrome");
    }

    @Test(priority = 1)
    public void loginByCookies() {
        // Tạo cookie session để đăng nhập
        Cookie cookie = new Cookie.Builder("ci_session", "75837948b9e178e7cab550b5e5f2edb7")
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
    public void xoaClient() {
        // Click vào tab Clients để hiển thị bảng danh sách
        By tabClients = By.xpath("//a[@data-bs-toggle='tab' and contains(@href,'clients_list')]");
        driver.findElement(tabClients).click();
        pause(3);

        // Click icon xóa client Zoila Hauck
        driver.findElement(iconDelete).click();
        pause(2);

        // Click nút Delete trong popup xác nhận
        driver.findElement(btnConfirmDelete).click();
        pause(3);

        // In thông báo xóa thành công
        System.out.println("Đã xóa client Zoila Hauck thành công!");
    }

    @AfterTest
    public void closeBrowser() {
        closeBrowser(driver);
    }
}