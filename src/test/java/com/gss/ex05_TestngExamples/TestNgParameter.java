package com.gss.ex05_TestngExamples;

import com.beust.jcommander.Parameter;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class TestNgParameter {

    @Parameters("browser")
    @Test
    public void demo1(String value){
        System.out.println("i am from browser");


        if(value.equalsIgnoreCase("firefox")){
            System.out.println("start firefox");
        }
        if(value.equalsIgnoreCase("chrome"))
        {
            System.out.println("Start chrome");
        }
        }
    }

