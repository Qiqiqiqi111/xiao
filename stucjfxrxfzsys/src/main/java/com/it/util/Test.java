package com.it.util;

import java.util.Arrays;

public class Test {

    public static void main(String[] args) {
        String b = "BCA";
        System.out.println(Test.myStrSort(b));
    }

    public static String myStrSort(String s){
// 先将字符传转为 char 型数组
        char[] chars = s.toCharArray();
// 使用 Arrays.sort(chars) 方法进行排序
        Arrays.sort(chars);
// 然后再将char型数组作为参数传递给String类构造器
        String sortStr = new String(chars);
// 返回排序好的字符串
        return sortStr;
    }


}
