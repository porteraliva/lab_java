package lr19;

import java.util.Random;
import java.util.concurrent.Semaphore;

public class lr19 {
    int account = 50;
    class User extends Thread{
        Random rand = new Random();
        Semaphore sem;
        boolean isWaiting = false;
        int operation;
        int amount;
        String name;
        User(Semaphore s, String n){
            this.sem = s;
            this.name = n;
        }
        void take(int a) {
            lr19.this.account -= a;
        }
        void give(int a) {
            lr19.this.account +=a;
        }
        public void run(){
            while(true) {
                if(!isWaiting) {
                    operation = rand.nextInt(2);
                    amount = rand.nextInt(100);
                }else {
                    System.out.println(name + " is trying again to get " + amount + " books");
                    isWaiting = false;
                }
                try {
                    sem.acquire();
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                switch(operation) {
                    case 0: if(lr19.this.account - amount >= 0) {
                        System.out.println(name + " takes " + amount + " books");
                        take(amount);
                        System.out.println("Now there are " + lr19.this.account + " books in home library");
                    }else {
                        System.out.println(name + " is waiting for " + amount + " books");
                        isWaiting = true;
                    }
                        break;
                    case 1: System.out.println(name + " gives " + amount + " books");
                        give(amount);
                        System.out.println("Now there are " + lr19.this.account + " books in library");
                        break;
                }
                sem.release();
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }

            }
        }
    }

    public static void main(String[] args) {
        lr19 l = new lr19();
        Semaphore t = new Semaphore(1);
        User winston = l.new User(t,"WINSTON");
        User simon = l.new User(t,"SIMON");
        User din = l.new User(t,"DIN");
        winston.start();
        simon.start();
        din.start();
    }
}
