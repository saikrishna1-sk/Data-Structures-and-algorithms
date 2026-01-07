//Elements are picked and placed in correct position
//Time complexity O(n)
//Average/Worst O(n square)


public class insertion_sort {
    public static void main(String[] args) {
        int[] arr = {2, 3, 1, 4, 9, 0, 5, 6, 8};
        for (int i = 1; i < arr.length; i++) {
            int key = arr[i];
            int j = i - 1;
            while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
            
        }
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}

