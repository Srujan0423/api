package com.gss.ex05_TestngExamples;

import org.testng.annotations.Test;

public class TestNgPriority {
    @Test(priority = 2)
    public void test_1(){
        System.out.println("hello1");
    }

    @Test(priority = 1)
    public void test_2(){
        System.out.println("hello2");
    }
    @Test(priority=-1)

    public void test_3(){
        System.out.println("hello3");
    }
}
