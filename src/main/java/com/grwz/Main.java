package com.grwz;

import java.util.ArrayList;
import java.util.Scanner;/**/


public class Main {
    /*public static void main(String[] args) {

        System.out.println("Hello, World!");
        String name = "拿铁";
        double price = 18.5;
        int count = 3;
        boolean member = true;

        double total = price * count;
            double discount = member ? 0.88 : 1.0;
            double payment = total * discount;

        System.out.println(name + "X" + count);
            System.out.println("原价" + total);
            System.out.println("折后" + Math.round(payment * 100) / 100.0);

    }*/

    /*static String judge(int tries,int guess,int secret) {
        if (guess > secret) return "猜大了";
        if (guess < secret) return "猜小了";
        return ("对了，用了" + tries + "次");
    }

    public static void main(String[] args){

        Scanner in = new Scanner(System.in);
        int secret = new Random().nextInt(100) + 1;
        int tries = 0;
        int guess = 0;

        while (true){
            System.out.print("猜一个1到100的整数：");
            guess = in.nextInt();
            tries = tries + 1;

            if (guess > secret){
                System.out.println("大了");
            }else if (guess < secret){
                System.out.println("小了");
            }else {
                System.out.println("对了，用了" + tries + "次");
                break;
            }

            String msg = judge(tries,guess,secret);
            System.out.println(msg);
            if (msg.equals(("对了，用了" + tries + "次"))){
                break;
            }
        }
    }*/

    /*public static void main(String[] args){
        ArrayList<String> basket = new ArrayList<>();
        basket.add("苹果");
        basket.add("香蕉");
        basket.add("橙子");
        System.out.println(basket);
        System.out.println(basket.get(1));
        basket.remove("香蕉");
        basket.set(0,"红富士");
        for (String fruit : basket){
            System.out.println(fruit);
        }
        System.out.println(basket.size());
    }*/

    public static <lnteger> void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> scores = new ArrayList<>();

        System.out.println("输入成绩，输入-1结束：");
        while (true){
            int x = sc.nextInt();
            if (x == -1) break;
            scores.add(x);
        }

        System.out.println(scores);

        if (scores.isEmpty()){
            System.out.println("没有输入任何成绩");
            return;
        }
        int sum = 0;
        int max = scores.get(0);
        int pass = 0;
        for (int s : scores){
            sum += s;
            if (s > max) {
                max = s;
            }if (s >= 60){
                pass = pass + 1;
            }
        }
        double avg = (double) sum / scores.size();
        System.out.println("总分" + sum);
        System.out.println("平均" + String.format("%.1f",avg));
        System.out.println("最高分" + max);
        System.out.println("多少人及格" + pass);
    }
}