package com.gss.ex05_TestngExamples.parallel.class_level;

import org.testng.annotations.Test;

public class chrome {
    @Test
    public void runchrome(){
        System.out.println("from chrom thread" + Thread.currentThread().getId());


    }
}
