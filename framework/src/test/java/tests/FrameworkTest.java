package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

public class FrameworkTest extends BaseTest {

    @Test
    public void verifyApplicationTitle() {

        String actualTitle = driver.getTitle();

        Assert.assertEquals(actualTitle, "Swag Labs");

    }
}
