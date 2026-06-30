import java.util.Scanner;

public class Gioi2 {
    public static void sortEvenOdd(int[] arr) {
        int[] temp = new int[arr.length];
        int evenCount = 0;


        for (int num : arr) {
            if (num % 2 == 0) {
                evenCount++;
            }
        }

        int left = 0;
        int right = evenCount;


        for (int i = 0; i < arr.length; i++) {
            if (arr[i] % 2 == 0) {
                temp[left] = arr[i];
                left++;
            } else {
                temp[right] = arr[i];
                right++;
            }
        }


        for (int i = 0; i < temp.length; i++) {
            System.out.print(temp[i]);
            if (i < temp.length - 1) {
                System.out.print(" ");
            }
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Đọc số lượng phần tử
        int size = Integer.parseInt(scanner.nextLine());

        // Kiểm tra mảng rỗng (Pass TC3)
        if (size == 0) {
            System.out.println("Mảng không có phần tử");
        } else {
            int[] arr = new int[size];
            for (int i = 0; i < size; i++) {
                arr[i] = Integer.parseInt(scanner.nextLine());
            }

            sortEvenOdd(arr);
        }

        scanner.close();
    }
}