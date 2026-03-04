package qwjntwez.project;

import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        // ============ BitString ============
        System.out.println("=== BitString ===");

        // Створення вручну
        BitString bs1 = new BitString(0b101010, 0b110011);
        BitString bs2 = new BitString(0b111000, 0b001111);

        bs1.display(); // BitString{high=42, low=51}
        bs2.display(); // BitString{high=56, low=15}

        // AND
        BitString and = (BitString) bs1.and(bs2);
        System.out.print("AND: "); and.display();

        // OR
        BitString or = (BitString) bs1.or(bs2);
        System.out.print("OR: "); or.display();

        // XOR
        BitString xor = (BitString) bs1.xor(bs2);
        System.out.print("XOR: "); xor.display();

        // NOT
        BitString not = (BitString) bs1.not();
        System.out.print("NOT: "); not.display();

        // Зсув ліворуч
        BitString shiftLeft = (BitString) bs1.shiftLeft(2);
        System.out.print("ShiftLeft(2): "); shiftLeft.display();

        // Зсув праворуч
        BitString shiftRight = (BitString) bs1.shiftRight(2);
        System.out.print("ShiftRight(2): "); shiftRight.display();

        // Введення з клавіатури
        System.out.println("\nВведіть BitString з клавіатури:");
        BitString bsFromInput = new BitString(0, 0);
        bsFromInput.read(scanner);
        System.out.print("Введений: "); bsFromInput.display();

        // ============ Set ============
        System.out.println("\n=== Set ===");

        // Множина A = {1, 5, 10, 32}
        Set setA = new Set();
        setA.setBit(1);
        setA.setBit(5);
        setA.setBit(10);
        setA.setBit(32);
        System.out.println("A: " + setA.getBitString());

        // Множина B = {5, 10, 20, 33}
        Set setB = new Set();
        setB.setBit(5);
        setB.setBit(10);
        setB.setBit(20);
        setB.setBit(33);
        System.out.println("B: " + setB.getBitString());

        // Об'єднання
        Set union = setA.association(setB);
        System.out.println("A ∪ B: " + union.getBitString());

        // Перетин
        Set intersection = setA.intersection(setB);
        System.out.println("A ∩ B: " + intersection.getBitString());

        // Різниця
        Set difference = setA.difference(setB);
        System.out.println("A \\ B: " + difference.getBitString());

        // Видалення елементу
        setA.removeBit(1);
        System.out.println("A після видалення 1: " + setA.getBitString());

        scanner.close();
    }
}