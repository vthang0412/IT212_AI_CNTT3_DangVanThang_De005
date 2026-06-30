public class TransferService {

    private final FeeStrategyFactory feeFactory;
    private final NotificationService notificationService;
    private final CoreBankingGateway coreBankingGateway;

    public TransferService(FeeStrategyFactory feeFactory,
                           NotificationService notificationService,
                           CoreBankingGateway coreBankingGateway) {

        this.feeFactory = feeFactory;
        this.notificationService = notificationService;
        this.coreBankingGateway = coreBankingGateway;
    }

    public Transaction processTransfer(Account fromAcc,
                                       Account toAcc,
                                       double amount,
                                       String transferType) {

        if (fromAcc.getBalance() < amount) {
            throw new RuntimeException("Insufficient balance");
        }

        FeeStrategy strategy = feeFactory.getStrategy(transferType);

        double fee = strategy.calculateFee(amount);

        fromAcc.deduct(amount + fee);

        toAcc.add(amount);

        notificationService.sendOTP(fromAcc);

        Transaction transaction =
                new Transaction(fromAcc, toAcc, amount, fee, "SUCCESS");

        coreBankingGateway.sync(transaction);

        return transaction;
    }
}