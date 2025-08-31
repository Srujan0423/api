package com.gss.ex_04_RestAssured_HTTP_Methods;

import org.testng.annotations.Test;

public class SOFT_VS_HARD_ALWAYSRUN {


    @Test
    public void login(){
    /*might fail */
    }
    @Test(dependsOnMethods = "login")       //Hard Dependency
    public void placeOrder(){ /*runs only if login passed */

        System.out.println("runs only if login passed");

    }
    @Test(dependsOnMethods = "login", alwaysRun = true) //softdependency
    public void closeBrowser(){/* runs even after login strep got failed */

        System.out.println("runs eventhough login is failed");

    }
}
