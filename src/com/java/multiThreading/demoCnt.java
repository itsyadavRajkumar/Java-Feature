package com.java.multiThreading;

public class demoCnt extends Thread{
    public int cnt = 0;
    public void increment() {
        synchronized (this) {
            for (int i = 0; i < 100000; ++i) {
                cnt++;
            }
        }
    }

    public static void main(String[] args) throws InterruptedException {
        demoCnt d1 = new demoCnt();
        Thread t1 = new Thread(d1::increment);
        Thread t2 = new Thread(d1::increment);

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println(d1.cnt);
    }
}
