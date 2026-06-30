public class InternalFeeStrategy implements FeeStrategy {

    @Override
    public double calculateFee(double amount) {
        return 0;
    }

}