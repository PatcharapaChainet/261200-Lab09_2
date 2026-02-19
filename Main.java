package oop.lsp;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // สร้างนกชนิดต่างๆ
        Moveable penguin = new Penguin();
        Moveable ostrich = new Ostrich();
        Flyable sparrow = new Sparrow();
        Flyable eagle = new Eagle();

        // ทดสอบ Polymorphic Collection (Moveable)
        // LSP คือ วัตถุของ Subclass (Flyable) ต้องแทนที่ Superclass (Moveable) ได้
        List<Moveable> allBirds = new ArrayList<>();
        allBirds.add(penguin);
        allBirds.add(ostrich);
        allBirds.add(sparrow);
        allBirds.add(eagle);

        System.out.println("--- All Birds Moving ---");
        for (Moveable bird : allBirds) {
            bird.move();
        }

        // ทดสอบกลุ่มที่บินได้ (Flyable)
        List<Flyable> flyers = new ArrayList<>();
        flyers.add(sparrow);
        flyers.add(eagle);

        System.out.println("\n--- Flying Birds Only ---");
        for (Flyable bird : flyers) {
            bird.fly();
        }

        // แสดงการทำงานของ LSP ผ่าน Method
        System.out.println("\n--- LSP Substitution Test ---");
        makeItMove(eagle);   // ส่ง Flyable เข้าไปในที่ที่ต้องการ Moveable ได้ (Success)
        makeItMove(penguin); // ส่ง Moveable เข้าไปได้ปกติ
    }

    // Method นี้ทำงานได้กับนกทุกตัวที่เคลื่อนที่ได้ โดยไม่ต้องกังวลว่าจะเผลอไปเรียก fly() ในนกที่บินไม่ได้
    public static void makeItMove(Moveable bird) {
        bird.move();
    }
}