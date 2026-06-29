import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.printf("Nhấp số hàng của mảng:");
        int rowsArr = sc.nextInt();
        System.out.printf("Nhấp cột hàng của mảng:");
        int colsArr = sc.nextInt();
        int[][] arr = new int[rowsArr][colsArr];
        int sumEven = 0;
        int sumOdd = 0;
        System.out.println("Nhập các phần tử của mảng");
        for (int i = 0; i < rowsArr; i++) {
            for (int j = 0; j < colsArr; j++) {
                System.out.printf("Phần tử [%d][%d]: ", i, j);
                arr[i][j] = sc.nextInt();
                if (arr[i][j] % 2 == 0) {
                    sumEven += arr[i][j];
                }else {
                    sumOdd += arr[i][j];
                }
            }
        }

        System.out.println("Tổng các số chẵn: " + sumEven);
        System.out.println("Tổng các số lẻn: " + sumOdd);

        sc.close();
    }
}