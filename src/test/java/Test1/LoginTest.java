package Test1;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest1{

    @Test
    public void verifyLogin() {
        System.out.println("TestNG is working!");
        Assert.assertTrue(true);
    }
}




