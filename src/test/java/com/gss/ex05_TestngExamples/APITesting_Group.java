package com.gss.ex05_TestngExamples;

import org.testng.annotations.Test;

public class APITesting_Group {
    @Test(groups = "SMOKE")
    public void test_1(){
        System.out.println("test1_s1");
    }

    @Test(priority = 1)
    public void test_2(){
        System.out.println("hello2");
    }
    @Test(groups = "SMOKE")

    public void test_3(){
        System.out.println("Test_03_s1");
    }

    @Test(groups = {"SANITY"})
    public void test_4(){
        System.out.println("Test_04_s1,S4");
    }
}
