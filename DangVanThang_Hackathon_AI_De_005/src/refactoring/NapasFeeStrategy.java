public class NapasFeeStrategy implements FeeStrategy {

    @Override
    public double calculateFee(double amount) {

        if(amount < 2_000_000)
            return 2000;

        return 5000;
    }

}