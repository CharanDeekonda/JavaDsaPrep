public class ALLMAX {
    public static void main(String[] args) {
        int[] arr = {5, 1, 9, 3, 7, 9, 8, 2};
        int first = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;
        int third = Integer.MIN_VALUE;

        for (int num : arr) {
            if (num > first) {
                third = second;
                second = first;
                first = num;
            } else if (num > second && num < first) {
                third = second;
                second = num;
            } else if (num > third && num < second) {
                third = num;
            }
        }
        System.out.println("First Maximum: " + first);
        System.out.println("Second Maximum: " + second);
        System.out.println("Third Maximum: " + third);
        
    }
}
