/*Класс содержит:
	поля для хранения ключевой информации;
	конструктора (конструкторы) для создания ключевой информации;
	методы шифровки и дешифровки информации.
Нужно создать несколько объектов этого класса и осуществить с помощью их шифрование данных.
Каждый объект шифрует (дешифрует) в своем потоке.
Криптосистема Хилла*/

//public class Main
//{
//    public static void main(String[] args) throws InterruptedException
//    {
//        MyThread myThread = new MyThread();
//        myThread.start();
//        MyThread myThread2 = new MyThread();
//        myThread2.start();
//
//         Thread thread = new Thread(new Runner());
//         thread.start();
//    }
//}
//
//class Runner implements Runnable
//{
//   @Override
//    public void run()
//        {
//            for(int i = 0; i < 10; i++){
//                try {
//                    Thread.sleep(1000);
//                } catch (InterruptedException e) {
//                    e.printStackTrace();
//                }
//                System.out.println("pepedroni" + i);
//            }
//
//        }
//}
//
//class MyThread extends Thread
//{
//    public void run(){
//        for(int i = 0; i < 10; i++){
//            try {
//                Thread.sleep(100);
//            } catch (InterruptedException e) {
//                e.printStackTrace();
//            }
//            System.out.println("pepedroni" + i);
//        }
//    }
//}


import javax.crypto.*;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;

public class Main
{
    public static void main(String[] args) throws NoSuchAlgorithmException, NoSuchPaddingException, InvalidKeyException, BadPaddingException, IllegalBlockSizeException {
        String s = "pepedroni";

        Cipher cipher = Cipher.getInstance("AES");

        KeyGenerator kgen = KeyGenerator.getInstance("AES");
        kgen.init(128);
        SecretKey key = kgen.generateKey();

        cipher.init(Cipher.ENCRYPT_MODE,key);

        byte[] bytes = cipher.doFinal(s.getBytes());
        for (byte b : bytes)
        {
            System.out.print(b);
        }
        System.out.println("\n");

        Cipher decrriptCipher = Cipher.getInstance("AES");
        decrriptCipher.init(Cipher.DECRYPT_MODE, key);
        byte[] decriptedBytes = decrriptCipher.doFinal(bytes);
        for (byte b : decriptedBytes)
        {
            System.out.print((char) b);
        }
    }
}





