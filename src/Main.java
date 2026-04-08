import java.io.File;
import java.util.ArrayList;
import java.util.Map;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        ArrayList<double[]> benefits = new ArrayList<>();
        ArrayList<String>   messages = new ArrayList<>();
        StringBuilder       allText  = new StringBuilder();

        try {
            File file = new File("transmissions.txt");
            Scanner sc = new Scanner(file);

            // Pass 1: read all lines, accumulate combined text for Huffman tree
            while (sc.hasNextLine()) {
                String line = sc.nextLine().trim();
                if (line.isEmpty()) continue;
                String[] parts   = line.split(",", 2);
                double   benefit = Double.parseDouble(parts[0].trim());
                String   message = parts[1].trim();
                benefits.add(new double[]{benefit});
                messages.add(message);
                allText.append(message); // combine ALL messages for global frequency
            }
            sc.close();

            // Build ONE Huffman tree from all messages combined
            HuffmanCoding hc = new HuffmanCoding();
            hc.huffman(allText.toString());

            // Pass 2: encode each message -> weight = number of bits
            ArrayList<Transmission> transmissions = new ArrayList<>();
            for (int i = 0; i < messages.size(); i++) {
                String message = messages.get(i);
                double benefit = benefits.get(i)[0];
                double weight  = hc.encode(message).length();
                transmissions.add(new Transmission(message, benefit, weight));
            }

            // ── Q1: Huffman code for 'z' ──────────────────────────────────
            System.out.println("Q1) Huffman code for 'z': " + hc.getCodes().get('z'));

            // ── Q2: Weight of "whirr beep blip blorp" ────────────────────
            for (Transmission t : transmissions) {
                if (t.getMessage().equals("whirr beep blip blorp")) {
                    System.out.println("Q2) Weight of \"whirr beep blip blorp\": " + (int)t.getWeight() + " bits");
                }
            }

            // Run Fractional Knapsack W = 350
            FractionalKnapsack fk = new FractionalKnapsack();
            fk.fractionalKnapsack(transmissions, 350);

            // ── Q3: Amount taken for "zazz beep" ─────────────────────────
            for (Transmission t : transmissions) {
                if (t.getMessage().equals("zazz beep")) {
                    System.out.println("Q3) Amount taken for \"zazz beep\": " + t.getAmountTaken());
                }
            }

            // ── Q4: Total benefit ─────────────────────────────────────────
            double totalBenefit = 0;
            for (Transmission t : transmissions) {
                double fraction = t.getAmountTaken() / t.getWeight();
                totalBenefit += t.getBenefit() * fraction;
            }
            System.out.printf("Q4) Total benefit: %.2f%n", totalBenefit);

            // ── Full reference table ──────────────────────────────────────
            System.out.println("\n--- All Huffman Codes ---");
            hc.getCodes().entrySet().stream()
                    .sorted(Map.Entry.comparingByKey())
                    .forEach(e -> System.out.printf("  '%c' -> %s%n", e.getKey(), e.getValue()));

            System.out.println("\n--- Transmission Details (sorted by value index desc) ---");
            System.out.printf("%-30s %7s %7s %10s %10s%n","Message","Benefit","Weight","Val.Idx","Taken");
            System.out.println("-".repeat(70));
            for (Transmission t : transmissions) {
                System.out.printf("%-30s %7.1f %7.1f %10.4f %10.2f%n",
                        t.getMessage(), t.getBenefit(), t.getWeight(),
                        t.getValueIndex(), t.getAmountTaken());
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}