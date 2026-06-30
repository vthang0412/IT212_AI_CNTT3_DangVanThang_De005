public class FeeStrategyFactory {

    public FeeStrategy getStrategy(String transferType) {

        switch (transferType) {

            case "INTERNAL":
                return new InternalFeeStrategy();

            case "NAPAS_247":
                return new NapasFeeStrategy();

            case "SWIFT":
                return new SwiftFeeStrategy();

            default:
                throw new IllegalArgumentException("Unsupported transfer type");
        }
    }
}