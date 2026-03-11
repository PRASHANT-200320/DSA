
public class LargestnumArr {

    public static int findlargest(int arr[]) {
        int largest = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > largest) {
                largest = arr[i];
            }

        }
        return largest;
    }

    public static void main(String[] args) {

        int arr[] = {4, 8, 1, 3, 9, 5};
        System.out.println("The largest number in the array is: " + findlargest(arr));

    }
}
