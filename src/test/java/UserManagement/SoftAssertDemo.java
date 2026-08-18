package UserManagement;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class SoftAssertDemo {

    @Test
    public void Softassert(){

        SoftAssert softAssert = new SoftAssert();

        System.out.println("Step 1");
        softAssert.assertEquals(10,20);    // Fails but continues

        System.out.println("Step 2");
        softAssert.assertTrue(false);            // Fails but continues

        System.out.println("Step 3");
        softAssert.assertEquals("Vinay","Vinay");   // Passes

        softAssert.assertAll();                 // Reports all failures here
    }
}
