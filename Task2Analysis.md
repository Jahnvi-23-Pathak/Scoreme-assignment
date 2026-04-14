1. Cause of ConcurrentModificationException

ConcurrentModificationException occurs when a collection is modified 
(add/remove) while it is being iterated using an iterator (e.g., for-each loop).

2. Likely Code Pattern

for (Transaction t : transactions) {
    if (condition) {
        transactions.remove(t);
    }
}

3. Minimal Fix

Iterator<Transaction> it = transactions.iterator();
while (it.hasNext()) {
    Transaction t = it.next();
    if (condition) {
        it.remove();
    }
}
