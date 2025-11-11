package chapter13;

import javax.swing.*;

public class ThreadEx7 {
    public static void main(String[] args) {
        var t1 = new Thread7_1();
        t1.start();

        var input = JOptionPane.showInputDialog("아무 값이나 입력하세요.");
        System.out.println("입력하신 값은:" + input + "입니다.");
    }
}

class Thread7_1  extends Thread {
    @Override
    public void run() {
        for (var i = 10; i > 0; i--) {
            System.out.println(i);
            try {
                Thread.sleep(1000);
            } catch (Exception ignore) {}
        }
    }
}