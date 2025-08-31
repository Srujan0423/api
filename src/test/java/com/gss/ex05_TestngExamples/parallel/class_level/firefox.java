package com.gss.ex05_TestngExamples.parallel.class_level;

import org.testng.annotations.Test;

public class firefox {
    @Test
    public void runchrome(){
        System.out.println("from firefox thread" + Thread.currentThread().getId());


    }
}
