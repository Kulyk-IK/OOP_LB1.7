package qwjntwez.project;

import qwjntwez.project.interfaces.BitOperations;

import java.util.Scanner;

public class BitString implements BitOperations {
    private int high;                               //Ліва частина числа
    private int low;                                //Права частина числа

    public BitString(int high, int low){
        init(high, low);
    }

    public void init(int high, int low){
        setHigh(high);
        setLow(low);
    }

    public void read(Scanner input){
        System.out.println("High = ");
        int newHigh = input.nextInt();
        System.out.println("Low = ");
        int newLow = input.nextInt();

        init(newHigh, newLow);
    }

    public void display(){
        System.out.println(toString());
    }

    @Override
    public BitOperations and(BitOperations other) {
        if (other instanceof BitString o)
            return new BitString(this.high & o.getHigh(), this.low & o.getLow());

        return null;
    }

    @Override
    public BitOperations or(BitOperations other) {
        if (other instanceof BitString o)
            return new BitString(this.high | o.getHigh(), this.low | o.getLow());

        return null;
    }

    @Override
    public BitOperations difference(BitOperations other) {
        if (other instanceof BitString o)
            return new BitString(this.high & (~o.getHigh()), this.low & (~o.getLow()));
        return null;
    }

    @Override
    public BitOperations xor(BitOperations other) {
        if (other instanceof  BitString o)
            return new BitString(this.high ^ o.getHigh(), this.low ^ o.getLow());
        return null;
    }

    @Override
    public BitOperations not() {
        return new BitString(~this.high, ~this.low);
    }

    @Override
    public BitOperations shiftLeft(int n) {
        int newHigh = (this.high << n) | this.low >>> 32-n;
        int newLow =  this.low << n;
        return new BitString(newHigh, newLow);
    }

    @Override
    public BitOperations shiftRight(int n) {
        int newHigh = high >>> n;
        int newLow = (this.low >>> n) | this.high << 32-n;
        return new BitString(newHigh, newLow);
    }

    public int getHigh() {
        return high;
    }

    public void setHigh(int high) {
        this.high = high;
    }

    public int getLow() {
        return low;
    }

    public void setLow(int low) {
        this.low = low;
    }

    @Override
    public String toString() {
        return "BitString{" +
                "high=" + Integer.toBinaryString(high) +
                ", low=" + Integer.toBinaryString(low) +
                '}';
    }
}