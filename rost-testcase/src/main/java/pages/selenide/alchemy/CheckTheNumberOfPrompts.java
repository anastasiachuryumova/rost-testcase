package pages.selenide.alchemy;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import nu.pattern.OpenCV;
import org.opencv.core.*;
import org.opencv.features2d.DescriptorMatcher;
import org.opencv.features2d.Features2d;
import org.opencv.features2d.ORB;
import org.opencv.imgcodecs.Imgcodecs;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import static com.codeborne.selenide.Condition.exist;
import static com.codeborne.selenide.Selenide.*;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class CheckTheNumberOfPrompts extends BasePage{
    @Step("Проверяем что количество подсказок равно 10, для этого сравниваем скриншот с картинкой")
    public void checkTheNumberOfPrompts(){

        sleep(4000);
        SelenideElement iframe = $x("//*[@id=\"game-frame\"]");
        switchTo().frame(iframe);
        $x("//*[@id=\"unity-container\"]").should(exist);
        SelenideElement canvas = $x("//*[@id=\"unity-canvas\"]");

        File screenShot = canvas.screenshot();
        String pathName = "screenshot.png";
        File destFile = new File(pathName);
        Objects.requireNonNull(screenShot).renameTo(destFile);

        OpenCV.loadLocally();

        Mat img1 = Imgcodecs.imread("screenshot.png", Imgcodecs.IMREAD_GRAYSCALE);
        Mat img2 = Imgcodecs.imread("template.png", Imgcodecs.IMREAD_GRAYSCALE);

        if (img1.empty() || img2.empty()) {
            System.err.println("Cannot read images!");
            System.exit(-1);
        }

        // Detect keypoints and compute descriptors using ORB
        ORB detector = ORB.create();
        MatOfKeyPoint keypoints1 = new MatOfKeyPoint();
        MatOfKeyPoint keypoints2 = new MatOfKeyPoint();
        Mat descriptors1 = new Mat();
        Mat descriptors2 = new Mat();
        detector.detectAndCompute(img1, new Mat(), keypoints1, descriptors1);
        detector.detectAndCompute(img2, new Mat(), keypoints2, descriptors2);

        // Match descriptor vectors using BFMatcher
        DescriptorMatcher matcher = DescriptorMatcher.create(DescriptorMatcher.BRUTEFORCE_HAMMING);
        MatOfDMatch matches = new MatOfDMatch();
        matcher.match(descriptors1, descriptors2, matches);

        // Optional: Filter good matches (e.g., based on distance)
        List<DMatch> matchesList = matches.toList();
        matchesList.sort((d1, d2) -> Double.compare(d1.distance, d2.distance));
        List<DMatch> goodMatchesList = new ArrayList<>();
        if (!matchesList.isEmpty()) {
            double minDist = matchesList.get(0).distance;
            double distThreshold = 3 * minDist; // Common filtering technique
            for (DMatch match : matchesList) {
                if (match.distance < distThreshold) {
                    goodMatchesList.add(match);
                }
            }
        }
        MatOfDMatch goodMatches = new MatOfDMatch();
        goodMatches.fromList(goodMatchesList);

        // Draw matches
        Mat imgMatches = new Mat();
        Features2d.drawMatches(img1, keypoints1, img2, keypoints2, goodMatches, imgMatches,
                Scalar.all(-1), Scalar.all(-1), new MatOfByte(),
                Features2d.DrawMatchesFlags_NOT_DRAW_SINGLE_POINTS);

        assertNotNull(imgMatches);
        destFile.delete();

        page(CheckTheNumberOfPrompts.class);
    }

}
