package pages.selenide.alchemy;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$x;
import static com.codeborne.selenide.Selenide.page;

public class AlchemyMainPage extends BasePage{
    @Step("Нажимаем кнопку играть")
    public <T extends pages.selenide.alchemy.BasePage> T clickPLay(Class <T> typeNextpage){
        SelenideElement play = $x("//*[@id=\"mount\"]/div/div[2]/div[1]/main/div[6]/div/div[5]/button/span").shouldBe(visible);
        play.click();
        return typeNextpage.cast(page(typeNextpage));
    }
}
