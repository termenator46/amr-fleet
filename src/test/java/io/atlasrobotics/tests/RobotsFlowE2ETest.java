package io.atlasrobotics.tests;

import io.atlasrobotics.pages.LoginPage;
import io.atlasrobotics.pages.RobotsPage;
import org.testng.annotations.Test;
import static org.testng.Assert.assertTrue;

public class RobotsFlowE2ETest extends UiTestBase {
    @Test
    public void loginAndSeeRobots(){
        String base = System.getProperty("AMR_UI_URL","https://example.org");
        new LoginPage(driver).open(base).fill("demo","demo").submit();
        RobotsPage robots = new RobotsPage(driver);
        assertTrue(robots.isLoaded(), "Page did not load");
    }
}
