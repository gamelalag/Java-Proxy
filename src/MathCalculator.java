public class MathCalculator implements Calculator{
    @Override
    public double add(double frist, double second) {
        return frist + second;
    }
    @Override
    public double sub(double frist, double second) {
        return frist - second;
    }
    @Override
    public double mul(double frist, double second) {
        return frist * second;
    }
    @Override
    public double div(double frist, double second) {
        return frist / second;
    }
}
