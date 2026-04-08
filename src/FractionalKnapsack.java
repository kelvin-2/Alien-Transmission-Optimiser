import java.util.ArrayList;
import java.util.Comparator;

public class FractionalKnapsack {

    public ArrayList<Transmission> taken;
    public double totalBenefit;

    public FractionalKnapsack() {
        taken = new ArrayList<>();
    }

    // finds optimal solution to fractional knapsack problem
    public void fractionalKnapsack(ArrayList<Transmission> S, double W) {
        //sort out first
        S.sort(Comparator.comparingDouble(Transmission::getValueIndex).reversed());

        double currentWeight = 0;
        totalBenefit = 0;
        taken = new ArrayList<>();

        for(Transmission t : S) {
            if(currentWeight >= W) break;

            double amountTaken =Math.min(t.getWeight(),W- currentWeight);
            t.setAmountTaken(amountTaken);
            currentWeight += amountTaken;

            totalBenefit += (amountTaken / t.getWeight()) * t.getBenefit();
            taken.add(t);
        }
    }
}