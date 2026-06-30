public class CoreBankingApi implements CoreBankingGateway {

    @Override
    public void sync(Transaction transaction) {

        System.out.println("Syncing transaction to core banking...");

    }
}