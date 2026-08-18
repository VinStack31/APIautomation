package UserManagement;

import org.testng.Assert;
import org.testng.annotations.Test;

public class HardAssert {

    @Test
    public void Hardassert(){

        System.out.println("Step 1");
        Assert.assertEquals(10,20);

        System.out.println("Step 2");
        Assert.assertTrue(false);

        System.out.println("Step 3");

    }
}
