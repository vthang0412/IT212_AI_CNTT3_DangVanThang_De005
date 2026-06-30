public class SwiftFeeStrategy implements FeeStrategy {

    @Override
    public double calculateFee(double amount) {

        return amount * 0.05 + 50000;

    }

}