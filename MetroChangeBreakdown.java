public class MetroChangeBreakdown {
    public static void main(String[] args) {
        int change = 2000 - 637; // 1363
        int[] notes = {500, 200, 100, 50, 20, 10, 5, 2, 1};

        System.out.println("Change Owed: Rs " + change);

        for (int n : notes) {
            int count = change / n;
            change = change % n;
            if (count > 0) {
                System.out.print(n + "x" + count + " ");
            }
        }
    }
}
