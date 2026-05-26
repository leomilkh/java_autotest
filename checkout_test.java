import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.Selenide.$;

public class SauseTests {


    @Test
    void addSpendingTest() {
        open("https://www.saucedemo.com/");
        $("#user-name").setValue("standard_user");
        $("#password").setValue("secret_sauce");
        $("#login-button").click();
        $(".shopping_cart_link").click();
        sleep(500);
        $("#checkout").click();
        $("#first-name").setValue("Pipa");
        $("#last-name").setValue("Pipova");
        $("#postal-code").setValue("111111");
        $("#continue").click();
        sleep(500);
        $("#finish").click();
        sleep(500);
        $("#checkout_complete_container").shouldHave(text("Thank you for your order!"));
        sleep(500);
    }
}