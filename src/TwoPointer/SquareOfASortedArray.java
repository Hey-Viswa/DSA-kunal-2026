package TwoPointer;

/*🪜 Step-by-step idea

Create a new result array ans

Put:

left = 0

right = nums.length - 1

Start filling ans from the end

At each step:

compare nums[left]² and nums[right]²

place the bigger one at the end of ans

move the pointer you used
Sorted Array Logic

https://leetcode.com/problems/squares-of-a-sorted-array/

👉 Compare ends, fill from back
*/

public class SquareOfASortedArray {
    static void main(String[] args) {

    }

    public int[] sortedSquares(int[] nums) {
        int n = nums.length;
        int[] res = new int[n];

        int left = 0;
        int right = n - 1;
        int pos = n - 1;

        while (left <= right){
            int leftSquare = nums[left] * nums[left];
            int rightSquare = nums[right] * nums[right];
            if (leftSquare> rightSquare){
                res[pos] = leftSquare;
                left++;
            } else {
                res[pos] = rightSquare;
                right--;
            }
            pos--;
        }
        return res;
    }
}
