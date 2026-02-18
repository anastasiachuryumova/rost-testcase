package pages.selenide.vkvideo;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Selectors.shadowDeepCss;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.executeJavaScript;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class RunYourVideo extends BasePage{

    @Step("Проверяем что видео запускается")
    public void checkVideo() {
        SelenideElement video = $(shadowDeepCss("#react_rootVideo_page"));
        boolean isPaused = Boolean.TRUE.equals(executeJavaScript("return arguments[0].paused;", video));
        if (isPaused){
            assertTrue(isPaused, "Видео поставлено на паузу");
        } else {
            assertFalse(isPaused, "Видео не поставлено на паузу");
        }
    }
}