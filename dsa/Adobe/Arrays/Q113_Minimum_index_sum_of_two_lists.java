import java.util.*;

/**
 * Sequence: 113
 * Company: ADOBE
 * Part: A
 * Topic: Arrays
 * Problem: Minimum index sum of two lists
 */
public class Q113_Minimum_index_sum_of_two_lists {

    /*
     * VISUALIZATION (Index Map + Min Sum)
     *
     * list1: [Shogun, Tapioca, Burger]
     * list2: [Piatti, Shogun, Burger]
     * map(list1): Shogun->0, Tapioca->1, Burger->2
     * scan list2, track min index sum and candidates
     */
    public static String[] findRestaurant(String[] list1, String[] list2) {
        Map<String, Integer> indexMap = new HashMap<>();
        for (int i = 0; i < list1.length; i++) {
            indexMap.put(list1[i], i);
        }

        List<String> result = new ArrayList<>();
        int minSum = Integer.MAX_VALUE;

        for (int j = 0; j < list2.length; j++) {
            Integer i = indexMap.get(list2[j]);
            if (i == null) {
                continue;
            }
            int sum = i + j;
            if (sum < minSum) {
                minSum = sum;
                result.clear();
                result.add(list2[j]);
            } else if (sum == minSum) {
                result.add(list2[j]);
            }
        }

        return result.toArray(new String[0]);
    }

    public static void solve() {
        String[] list1 = {"Shogun", "Tapioca", "Burger"};
        String[] list2 = {"Piatti", "Shogun", "Burger"};
        System.out.println(Arrays.toString(findRestaurant(list1, list2)));
    }
}
