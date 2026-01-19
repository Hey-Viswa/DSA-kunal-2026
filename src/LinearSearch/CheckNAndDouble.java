package LinearSearch;

// Link : https://leetcode.com/problems/check-if-n-and-its-double-exist/description/
// best solution is to use hashset to solve this problem
/*✅ Algorithm (Human Logic)

Create an empty HashSet
Loop through each number x:
If 2*x exists → return true
If x is even and x/2 exists → return true
Add x to the set
End → return false*/


import java.util.HashSet;

public class CheckNAndDouble {

    static void main(String[] args) {
        int[] arr = {10, 2, 5, 3};
        boolean ans = checkIfExist(arr);
        System.out.println(ans);
    }

    public static boolean checkIfExist(int[] arr) {
        HashSet<Integer> set = new HashSet<>();
        for (int num : arr) {
            if ((set.contains(num * 2)) || (num % 2 == 0 && set.contains(num / 2))) {
                return true;
            }
            set.add(num);
        }
        return false;
    }

}
