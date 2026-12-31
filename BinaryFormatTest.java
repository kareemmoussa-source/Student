public class BinaryFormatTest {
    private static void checkCli(int status, String expected, String... args) throws Exception {
        String javaPath = new java.io.File(System.getProperty("java.home"), "bin/java").getPath();
        java.util.List<String> command = new java.util.ArrayList<>(java.util.Arrays.asList(
            javaPath, "-cp", System.getProperty("java.class.path"), "BinaryFormatPos"));
        java.util.Collections.addAll(command, args);
        Process child = new ProcessBuilder(command).start();
        if (!child.waitFor(10, java.util.concurrent.TimeUnit.SECONDS)) {
            child.destroyForcibly();
            throw new AssertionError("CLI timed out");
        }
        String out = new String(child.getInputStream().readAllBytes()).trim();
        String err = new String(child.getErrorStream().readAllBytes()).trim();
        if (child.exitValue() != status || !out.equals(status == 0 ? expected : "")
                || !err.equals(status == 0 ? "" : expected)) {
            throw new AssertionError("Unexpected CLI result for " + java.util.Arrays.toString(args)
                + " stdout=" + out + " stderr=" + err);
        }
    }

    public static void main(String[] args) throws Exception {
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
        checkCli(0, "42 = 0b0010_1010", "42");
        String usage = "Usage: java BinaryFormatPos <integer from 0 to 127>";
        checkCli(1, usage);
        checkCli(1, usage, "1", "2");
        checkCli(1, usage, "abc");
        checkCli(1, usage, "-1");
        checkCli(1, usage, "128");
        checkCli(1, usage, "2147483648");
        System.out.println("Passed 128 valid values, 4 range checks and 7 CLI checks.");
    }
}
