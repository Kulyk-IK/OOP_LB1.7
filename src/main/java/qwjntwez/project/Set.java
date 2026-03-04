package qwjntwez.project;

import java.util.Scanner;

public class Set {
    private BitString bitString;

    public Set() {
        init();
    }

    public void init() {
        setBitString(new BitString(0, 0));
    }

    public void read(Scanner scanner) {
        System.out.println("Введіть кількість елементів: ");
        int count = scanner.nextInt();

        for (int i = 0; i < count; i++) {
            System.out.println("Введіть елемент (1-64): ");
            int n = scanner.nextInt();
            setBit(n);
        }
    }

    public void display(){
        System.out.println(toString());
    }

    /*
     * Якщо n > 32, біт знаходиться в high.
     * Зсуваємо 1 на (n - 33) позицій, щоб отримати маску для high.
     * Приклад: n = 33
     * 1 << (33 - 33) = 1 << 0 = 00000000 00000000 00000000 00000001
     * high | маска  = встановлює біт 0 в high, що відповідає біту 33 загального рядка.
     */
    public void setBit(int n){
        if (n > 32) {
            int newHigh = bitString.getHigh() | 1 << n - 33;
            bitString.setHigh(newHigh);
        } else {
            int newLow = bitString.getLow() | 1 << n - 1;
            bitString.setLow(newLow);
        }
    }

    /*
     * Якщо n > 32, біт знаходиться в high.
     * 1 << (n - 33) — маска з одиницею на потрібній позиції.
     * ~ інвертує маску — скрізь одиниці крім потрібної позиції.
     * AND залишає всі біти незмінними, крім потрібного — він скидається в 0.
     * Приклад: n = 33
     * 1 << (33 - 33) = 00000000 00000000 00000000 00000001
     * ~              = 11111111 11111111 11111111 11111110
     * high & ~маска  = скидає біт 0 в high, що відповідає біту 33 загального рядка.
     */
    public void removeBit(int n){
        if (n > 32) {
            int newHigh = bitString.getHigh() & ~(1 << n - 33);

            bitString.setHigh(newHigh);
        } else {
            int newLow = bitString.getLow() & ~(1 << n - 1);
            bitString.setLow(newLow);
        }
    }

    public Set association(Set other) {
        Set newSet = new Set();
        BitString tempBitString = (BitString) this.bitString.or(other.bitString);
        newSet.setBitString(tempBitString);

        return newSet;
    }

    public Set intersection(Set other){
        Set newSet = new Set();
        BitString tempBitString = (BitString) this.bitString.and(other.bitString);
        newSet.setBitString(tempBitString);

        return newSet;
    }

    public Set difference(Set other) {
        Set newSet = new Set();
        BitString tempBitString = (BitString) this.bitString.difference(other.bitString);
        newSet.setBitString(tempBitString);

        return newSet;
    }

    public BitString getBitString() {
        return bitString;
    }

    public void setBitString(BitString bitString) {
        this.bitString = bitString;
    }

    @Override
    public String toString() {
        return "Set{" +
                "bitString=" + bitString +
                '}';
    }
}