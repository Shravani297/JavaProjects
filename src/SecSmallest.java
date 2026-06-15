public class SecSmallest {
    public static void main(String[] args) {

        int min =1000;
        int secondMin =1000;
        int[] arr = {10, 20, 30, 40, 50};

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] < min) {
                secondMin = min;
                min = arr[i];
            } else if (arr[i] < secondMin) {
                secondMin = arr[i];
            }
        }

        System.out.println("Minimum: " + min);
        System.out.println("Second Minimum: " + secondMin);
    }
}