package qwjntwez.project.interfaces;

public interface BitOperations {
    public BitOperations and(BitOperations other);
    public BitOperations or(BitOperations other);
    public BitOperations difference(BitOperations other);
    public BitOperations xor(BitOperations other);
    public BitOperations not();
    public BitOperations shiftLeft(int n);
    public BitOperations shiftRight(int n);
}
