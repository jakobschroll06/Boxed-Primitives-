package io.github.jakobschroll06;

import java.util.ArrayList;
import java.util.List;


public class Main {

    public  static double add(double a, double b){
        return a + b;
    }

    public static int add(int a, int b){
        return a + b;
    }

    public static void main(String[] args) {
        Integer a = 5; //boxed
        Integer b = 6; //boxed
        Integer c = a + b;
        System.out.println(c);

        List<Integer> intArray = new ArrayList<>();

        intArray.add(5);
        intArray.add(40);

        for (Integer i : intArray){
            Integer aa = 2 * i;
            Integer bb = i + aa;
            System.out.println(bb);
        }

        Integer boxedInt = 5;
        Character boxedChar = 'a';
        Boolean boxedBool = true;
        Long boxedLong = 56L;
        Double boxedDouble = 5.67;
        Float boxedFloat = 43.2f;
        Short boxedShort = 4;
        Byte boxedByte = 2;


        List<String> stringArray = new ArrayList<>();
        stringArray.add("First");
        stringArray.add("Second");

        for (String str : stringArray){
            System.out.println(str);
        }

    }
}