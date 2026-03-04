package qwjntwez.project;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {


    public static void main(String[] args){
        int first1 =  0b100101011;
        int second1 = 0b101101000;
        int first2 =  0b101001100;
        int second2 = 0b100000100;

        BitString bitString = new BitString(first1, second1);
        BitString bitString2 = new BitString(first2, second2);
        BitString and = (BitString) bitString.and(bitString2);
        BitString or = (BitString) bitString.or(bitString2);
        BitString xor = (BitString) bitString.xor(bitString2);
        BitString not = (BitString) bitString.not();

        System.out.printf(
                "First : %d,\nFirst2: %d,\nSecond: %d,\nSecond2: %d,\n" +
                        "AND:  %d %d\n" +
                        "OR:   %d %d\n" +
                        "XOR:  %d %d\n" +
                        "NOT:  %d %d\n",
                first1, first2, second1, second2,
                and.getHigh(), and.getLow(),
                or.getHigh(),  or.getLow(),
                xor.getHigh(), xor.getLow(),
                Integer.toUnsignedLong(not.getHigh()), Integer.toUnsignedLong(not.getLow())
        );
    }
}