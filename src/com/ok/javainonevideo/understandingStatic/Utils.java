package com.ok.javainonevideo.understandingStatic;

public class Utils {

    public static final double pi;
    static{
        pi = 3.14159;
    }
    public static int giveMin(int a, int b) {
        if(a == b){
            return 0;
        }else if(a > b){
            return b;
        } else {
            return a;
        }
    }
}
