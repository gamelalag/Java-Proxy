public class MathCalculatorProxy implements Calculator {
    private MathCalculator mathCalculator;
    public MathCalculatorProxy() {
        this.mathCalculator = new MathCalculator();
    }
    @Override
    public double add(double frist, double second) {
        if(frist/2 + second /2 >=Double.MAX_VALUE/2){
            throw new RuntimeException("Out of range");
        }
        return mathCalculator.add(frist, second);
    }
    @Override
    public double sub(double frist, double second) {
        if(frist/2 + second /2 <=Double.MIN_VALUE/2){
            throw new RuntimeException("Out of range");
        }
        return mathCalculator.sub(frist, second);
    }
    @Override
    public double mul(double frist, double second) {
        double rusult = mathCalculator.mul(frist, second);
        if(frist!=0&&rusult/frist!=second){
            throw new RuntimeException("Out of range");
        }
        return rusult;
    }
    @Override
    public double div(double frist, double second) {
        if(frist/2 + second /2 >= Double.MAX_VALUE/2){
            throw new RuntimeException("Out of range");
        }
        if (frist/2 + second /2 <=Double.MIN_VALUE/2) {
            throw new RuntimeException("Out of range");
        }
        return mathCalculator.div(frist, second);
    }
}
