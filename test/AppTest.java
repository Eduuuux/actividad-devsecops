public class AppTest {
    public static void main(String[] args) {
        String expected = "Hello World from DevSecOps Pipeline!";
        String actual = App.getGreeting();

        if (!expected.equals(actual)) {
            throw new AssertionError("Test failed: expected '" + expected + "' but got '" + actual + "'");
        }

        System.out.println("[TEST PASS] AppTest: getGreeting() devolvio el resultado esperado.");
    }
}
