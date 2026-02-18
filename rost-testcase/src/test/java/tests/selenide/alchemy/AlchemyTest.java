package tests.selenide.alchemy;

import allure.selenide.CustomAllureSelenide;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.Feature;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pages.selenide.alchemy.AlchemyMainPage;
import pages.selenide.alchemy.RemoveAd;

import static com.codeborne.selenide.Selenide.*;

public class AlchemyTest {

    @BeforeAll
    public static void setup(){
        SelenideLogger.addListener("AllureSelenide", new CustomAllureSelenide().screenshots(true).savePageSource(true));
    }

    @Feature("Проверка количества подсказок в игре алхимия")
    @DisplayName("Проверка количества подсказок в игре алхимия c помощью PO")
    @Test
    public void alchemyShouldHaveFourPrompts(){
        sleep(1000);
        open("https://yandex.ru/games/app/218639", AlchemyMainPage.class)
                .clickPLay(RemoveAd.class)
                .clickRemoveAd()
                .checkTheNumberOfPrompts();
        closeWebDriver();
    }
}
