public class Main {

            static ThreadLocal<String> threadLocal = new ThreadLocal<>();

            public static void main(String[] args) {
                Thread thread1 = new Thread(() -> {
                    threadLocal.set("thread 1 start");
                    System.out.println(Thread.currentThread().getName() + " - status - " + threadLocal.get());
                    threadLocal.remove();
                    System.out.println(Thread.currentThread().getName() + " - value of thread after deleteng - " + threadLocal.get());
                }, "thread 1");
                Thread thread2 = new Thread(() -> {
                    threadLocal.set("thread 2 start");
                    System.out.println(Thread.currentThread().getName() + " - status - " + threadLocal.get());
                    threadLocal.remove();
                    System.out.println(Thread.currentThread().getName() + " - value of thread after deleteng - " + threadLocal.get());
                }, "thread 2");
                thread1.start();
                thread2.start();


            }
        }

