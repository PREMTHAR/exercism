public class Secrets {
    
    //Shift the digits to the right to specified amount and insert number of zeros in the left
    public static int shiftBack(int value, int amount) {
        return value >>> amount;
    }
    // 0 | 1 -> 1 ; 0 | 0 -> 0 ; 1 | 1 -> 1
    public static int setBits(int value, int mask) {
        return value | mask;
    }

    // 0 ^ 1 -> 1 ; 0 ^ 0 -> 0 ; 1 ^ 1 -> 0
    public static int flipBits(int value, int mask) {
        return value ^ mask;
    }

    // ~0 -> 1 ; ~1 -> 0
    public static int clearBits(int value, int mask) {
        return value & ~mask;
    }
}