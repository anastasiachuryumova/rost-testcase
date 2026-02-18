package tests.selenide.vkvideo;

import allure.selenide.CustomAllureSelenide;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.Feature;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pages.selenide.vkvideo.RunYourVideo;
import pages.selenide.vkvideo.VkVideoMainPage;

import static com.codeborne.selenide.Selenide.*;

public class VkVideoTest {

    @BeforeAll
    public static void setup(){
        SelenideLogger.addListener("AllureSelenide", new CustomAllureSelenide().screenshots(true).savePageSource(true));
    }

    @Feature("Проверка воспроизведения видео")
    @DisplayName("Проверка воспроизведения видео c помощью PO")
    @Test
    public void vkVideoShouldOpen(){
        sleep(1000);
        open("https://vkvideo.ru/", VkVideoMainPage.class)
                .openOneOfTheVideos(RunYourVideo.class)
                .checkVideo();
        closeWebDriver();
    }
}
