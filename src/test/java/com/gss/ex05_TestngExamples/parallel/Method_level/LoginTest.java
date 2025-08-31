package com.gss.ex05_TestngExamples.parallel.Method_level;

import org.testng.annotations.Test;

public class LoginTest {
    @Test
    public void validlogin(){
        System.out.println("validlogin-Thread" +Thread.currentThread().getId());
    }
    @Test
    public void InvalidLogin(){
        System.out.println("invalidlogin-Thread" + Thread.currentThread().getId());

    }
}
