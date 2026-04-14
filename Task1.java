import java.util.*;

public class Task1 {

    public List<LoanAccount> getOverdueLoans(List<LoanAccount> accounts) {
        // Initialize result list to avoid NullPointerException
        List<LoanAccount> result = new ArrayList<>();

        // Null check
        if (accounts == null) {
            return result;
        }

        for (LoanAccount account : accounts) {
            // Check for null dueDate
            if (account.getDueDate() != null && account.getDueDate().before(new Date())) {

                // Only include accounts with outstanding balance > 0
                if (account.getOutstandingBalance() > 0) {
                    result.add(account);
                }
            }
        }
        return result;
    }
}
