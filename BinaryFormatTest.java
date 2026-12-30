public class BinaryFormatTest {
    public static void main(String[] args) {
        for (int value = 0; value <= 127; value++) {
            String actual = BinaryFormatPos.format(value);
            String expected = Integer.toBinaryString(256 + value).substring(1);
            if (!actual.matches("0b[01]{4}_[01]{4}") ||
                    !actual.substring(2).replace("_", "").equals(expected)) {
                throw new AssertionError(value + " produced " + actual);
            }
        }
        for (int value : new int[]{Integer.MIN_VALUE, -1, 128, Integer.MAX_VALUE}) {
            try {
                BinaryFormatPos.format(value);
                throw new AssertionError("Accepted " + value);
            } catch (IllegalArgumentException expected) {
                // Out of range.
            }
        }
        System.out.println("Passed 128 valid inputs and 4 invalid inputs.");
    }
}
