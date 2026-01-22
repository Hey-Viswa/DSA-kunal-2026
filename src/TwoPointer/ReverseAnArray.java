package TwoPointer;

public class ReverseAnArray {
    static void main(String[] args) {

    }

    public void reverseArray(int[] arr) {
        int left = 0;
        int right = arr.length - 1;

        while (left < right){
            char temp = (char) arr[left];
            arr[left] = arr[right];
            arr[right] = temp;
            left++;
            right--;
        }
    }
}
