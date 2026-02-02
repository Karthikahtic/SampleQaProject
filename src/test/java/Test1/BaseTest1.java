package Test1;

import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;

public class BaseTest1 {

    @BeforeTest
    public void setBase(){
        System.out.println("Before Test");
    }
    @AfterTest
        public void closeBase(){
        System.out.println("After Test");
    }
}
