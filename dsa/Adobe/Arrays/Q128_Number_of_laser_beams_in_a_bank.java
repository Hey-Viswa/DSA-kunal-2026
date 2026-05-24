/**
 * Sequence: 128
 * Company: ADOBE
 * Part: B
 * Topic: Arrays
 * Problem: Number of laser beams in a bank
 */
public class Q128_Number_of_laser_beams_in_a_bank {

    /*
     * VISUALIZATION (Carry Forward)
     *
     * rows: 1 0 2 0 3 (counts of devices)
     * beams = 1*2 + 2*3 = 8
     */
    public static int numberOfBeams(String[] bank) {
        int prev = 0;
        int total = 0;

        for (String row : bank) {
            int count = 0;
            for (int i = 0; i < row.length(); i++) {
                if (row.charAt(i) == '1') {
                    count++;
                }
            }
            if (count > 0) {
                total += prev * count;
                prev = count;
            }
        }
        return total;
    }

    public static void solve() {
        String[] bank = {"011001", "000000", "010100", "001000"};
        System.out.println(numberOfBeams(bank));
    }
}
