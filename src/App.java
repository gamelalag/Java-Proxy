public class App {
    static void main(String[] args) {
        MathCalculator proxy = new MathCalculator();
        double result = proxy.add(1,2);
        System.out.println("1 + 2 =" + result);
        result = proxy.add(2,Double.MAX_VALUE);
        System.out.println("2 + Double.MAX_VALUE =" + result);
        result = proxy.div(1,0);
        System.out.println(result);
    }
}
