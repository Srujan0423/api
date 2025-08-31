package com.gss.ex05_TestngExamples;

import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class APITesting014 {
    @BeforeTest
    public void getToken(){
        System.out.println("Before Get token");
    }

    @BeforeSuite
    public void getBookingId(){
        System.out.println("Before Get booking");
    }
    @Test
    public void tets_put(){
        System.out.println("Put Request");
    }
   @AfterTest
    public void clossAllThings(){
        System.out.println("Close all");
    }

}
