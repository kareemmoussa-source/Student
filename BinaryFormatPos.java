/** Formats values in the original exercise's range as two four-bit groups. */
public final class BinaryFormatPos {
    private BinaryFormatPos() {}

    public static String format(int value) {
        if (value < 0 || value > 127) {
            throw new IllegalArgumentException("Expected an integer from 0 to 127.");
        }
        StringBuilder bits = new StringBuilder("0b");
        for (int bit = 7; bit >= 0; bit--) {
            if (bit == 3) bits.append('_');
            bits.append((value >> bit) & 1);
        }
        return bits.toString();
    }

    public static void main(String[] args) {
        if (args.length == 1) {
            try {
                int value = Integer.parseInt(args[0]);
                System.out.println(value + " = " + format(value));
                return;
            } catch (IllegalArgumentException ignored) {
                // Both malformed and out-of-range values use the same usage message.
            }
        }
        System.err.println("Usage: java BinaryFormatPos <integer from 0 to 127>");
        System.exit(1);
    }
}
