package pages.selenide.alchemy;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.*;

public class RemoveAd extends BasePage{
    @Step("Убираем рекламу")
    public CheckTheNumberOfPrompts clickRemoveAd(){
        sleep(2000);
        String xPath = "//*[@id=\"mount\"]/div/div[2]/div[1]/main/div[4]/div[1]/div/div/span";
        if ($x(xPath).exists()){
            SelenideElement removeAd = $x(xPath).shouldBe(visible);
            removeAd.click();
        }
        sleep(3000);
        return page(CheckTheNumberOfPrompts.class);
    }
}
