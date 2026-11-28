public class CalculatorTest {

    public static void main(String[] args) {
        testCalculateExpression();
    }

    public static void testCalculateExpression() {
        String expression = "10+5*4+3";
        String expectedResult = "33.0";

        String actualResult = Calculator.Run(expression);

        if (expectedResult.equals(actualResult)) {
            System.out.println("TEST PASSED: Metoda za racunanje ispravno izracunava izraz " + expression + " = " + actualResult);
        } else {
            System.out.println("TEST FAILED: Ocekivano " + expectedResult + ", ali je dobijeno " + actualResult);
        }
    }
}
