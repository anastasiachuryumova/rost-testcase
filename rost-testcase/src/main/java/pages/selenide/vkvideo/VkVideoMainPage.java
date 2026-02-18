package pages.selenide.vkvideo;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$x;
import static com.codeborne.selenide.Selenide.page;

public class VkVideoMainPage extends BasePage{
    @Step("Переходим к воспроизведению видео")
    public <T extends BasePage> T openOneOfTheVideos(Class <T> typeNextpage){
        SelenideElement video = $x("//*[@id=\"spa_root\"]/div/div/section/div[2]/div/div/div/div/div/div[1]/div/div[2]/div/div[1]/a").shouldBe(visible);
        video.click();
        return typeNextpage.cast(page(typeNextpage));
    }
}
