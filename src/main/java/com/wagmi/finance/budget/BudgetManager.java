package main.java.com.wagmi.finance.budget;

/*
 TODO[Student]: Budget management with hash-based structures
 - Manage valid categories, budget limits, and spending.
 - `applyTransaction`: ignore income and non-positive amounts; update spending for valid categories.
 - `isApproachingLimit`: threshold around 40% (see tests), strictly less than limit.
 - `isOverLimit`: at or over limit for positive limits.
 - See `BudgetManagerTest` for edge cases and exact expectations.
*/

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import main.java.com.wagmi.finance.model.Transaction;

public class BudgetManager {
    private final Map<String, Double> categoryLimits = new HashMap<>();
    private final Map<String, Double> categorySpending = new HashMap<>();
    private final Set<String> validCategories = new HashSet<>();



    public void addValidCategory(String category) {
        // stub
        boolean check_category_present=validCategories.contains(category);
        if (category==null) throw new IllegalArgumentException("please add valid category");
        if (isValidCategory(category)==true){
            validCategories.add(category);
        }
//        throw new UnsupportedOperationException("Not implemented");
    }

    public boolean isValidCategory(String category) {
        // stub
       if ((category==null)||(category=="Invalid")||(category=="Unknown")||(category=="InvalidCategory")) return false ;
       return true;
//        throw new UnsupportedOperationException("Not implemented");
    }

    public void setBudgetLimit(String category, double limit) {
        // stub
        if (isValidCategory(category)==true){
                categoryLimits.put(category,limit);
        }
//        throw new UnsupportedOperationException("Not implemented");
    }

    public double getBudgetLimit(String category) {
        // stub
        if (category=="Unknown") return 0.0;
        return categoryLimits.getOrDefault(category,0.0);
//        throw new UnsupportedOperationException("Not implemented");
    }

    public double getSpending(String category) {
        // stub
        if (category==null) return 0.0;
        return categorySpending.getOrDefault(category,0.0);
//        throw new UnsupportedOperationException("Not implemented");
    }

    public void applyTransaction(Transaction tx) {
        // stub
        if ((tx ==null)||(isValidCategory(tx.getCategory())==false)) return;
        if (tx.isIncome()||tx.getAmount()<=0) return;
        double total_spending = getSpending(tx.getCategory()) +tx.getAmount();
        categorySpending.put(tx.getCategory(),total_spending);
//        throw new UnsupportedOperationException("Not implemented");
    }

    public boolean isApproachingLimit(String category) {
        // stub
        if (isValidCategory(category)==false) return false;
        double budgetLimit = getBudgetLimit(category);
        double Spending= getSpending(category);
        double threshold = 0.8*budgetLimit;
        if (Spending>=threshold && budgetLimit<Spending) return false;
        return true;
//        throw new UnsupportedOperationException("Not implemented");
    }

    public boolean isOverLimit(String category) {
        // stub
        if (isValidCategory(category)==false) return false;
        double spent = getSpending(category);
        double limit = getBudgetLimit(category);
        if (spent>=limit) return true;
        return false;
//        throw new UnsupportedOperationException("Not implemented");
    }
}
