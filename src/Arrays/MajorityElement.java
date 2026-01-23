package Arrays;

public class MajorityElement {
    static void main(String[] args) {

    }

    public int majorityElement(int[] nums) {
        int n = nums.length;
        int count = 1;
        int majority = nums[0]; // assume first element as candidate

        // phase1 : find a potential majority candidate
        for (int i = 1; i < n; i++) {
            if (nums[i] == majority) {
                count++;
            } else {
                count--;
                if (count == 0) {
                    majority = nums[i];
                    count = 1;
                }
            }
        }

        // phase2: verify the candidate
        count = 0;
        for (int i = 0; i < n; i++) {
            if (nums[i] == majority) count++;
        }
        // return the element if it occurs more than n/2 times
        if (count > n / 2) return majority;
        else return -1;
    }


}
