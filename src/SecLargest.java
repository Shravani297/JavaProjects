public class SecLargest {
    public static void main(String[] args) {

        int max = 0;
        int secondMax = 0;
        int[] arr = {10, 20, 30, 40, 50};

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > max) {
                secondMax = max;
                max = arr[i];
            }
            else if (arr[i] > secondMax) {
                secondMax = arr[i];
            }
        }

        System.out.println("Maximum: " + max);
        System.out.println("Second Maximum: " + secondMax);
    }
}

