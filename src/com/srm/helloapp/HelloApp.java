package com.srm.helloapp;

public class HelloApp {
    public static void main(String[] args) {
        for(String name : args){
            System.out.print("Hello " + name + " ");
        }
    }
}