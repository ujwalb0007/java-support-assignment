import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Task1 {

    public List<LoanAccount> getOverdueLoans(List<LoanAccount> accounts) {

        List<LoanAccount> result = new ArrayList<>();

        for (LoanAccount account : accounts) {


            if (account.getDueDate() != null && account.getDueDate().before(new Date())) {

                if (account.getOutstandingBalance() > 0) {
                    result.add(account);
                }
            }
        }

        return result;
    }

    static class LoanAccount {
        private Date dueDate;
        private double outstandingBalance;
        private String accountId;

        public LoanAccount(Date dueDate, double outstandingBalance, String accountId) {
            this.dueDate             = dueDate;
            this.outstandingBalance  = outstandingBalance;
            this.accountId           = accountId;
        }

        public Date getDueDate()              { return dueDate; }
        public double getOutstandingBalance() { return outstandingBalance; }
        public String getAccountId()          { return accountId; }
    }
}
