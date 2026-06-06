import java.util.*;

import javax.sql.rowset.spi.SyncResolver;

public class FirstClass {

   
    public staic int[] findMissingAndRepeatedValues(int[][] grid) {
        int freq = 0;
        for(int i=0; i<grid.length; i++) {
            for(int j=0; j<grid.length; j++) {
                if(grid[i] == grid[j]){
                    freq++;
                }
            }

        }
        if(freq >= grid/2){
            return grid[j];
        }
    }
}
    
    public static void main(String[] args) {

        int[][] grid = [[1,3],[2,2]]
        int ans = findMissingAndRepeatedValues(int[][] grid);
        System.out
    //     public static int countPaths(int i, int j, int n, int m){
    
    //     if(i == n || j == m) {
    //         return 0;
    //     }
    //     if(i == n-1 && j == m-1){
    //         return 1;
    //     }

    //     int downPaths = countPaths(i+1, j, n, m);
    //     int rightPaths = countPaths(i, j+1, n, m);

    //     return downPaths + rightPaths; 
    // }
        int n = 3;
        int m = 3;
        int totalPaths = countPaths(0, 0, n, m);
        System.out.println(totalPaths);

        // StringBuilder sb = new StringBuilder("laanuk sevol uneF");

        // for(int i=0; i<sb.length()/2; i++){
        //     int front = i;
        //     int back = sb.length()-1-i;

        //     char frontChar = sb.charAt(front);
        //     char backChar = sb.charAt(back);

        //     sb.setCharAt(front, backChar);
        //     sb.setCharAt(back, frontChar);
        // }

        // System.out.println(~0101);

    //     public static int calcPower(int x, int n) {
    //     if (n == 0) {
    //         return x;
    //     }
    //     if (x == 0) {
    //         return 0;
    //     }

    //     int xPownm1 = calcPower(x, n - 1);
    //     int xPown = xPownm1 * x;

    //     return xPown;
    // }

    //     int x = 2;
    //     int n = 5;
    //     System.out.println(calcPower(x, n));

        // printSum(1, 5, 0);

        // int arr[] = { 5, 6, 8, 1, 2 };

        // for(int i = 0; i < arr.length; i++){
        // int current = arr[i];
        // int j = i-1;
        // while(j>=0 && current>arr[j]){
        // arr[j+1] = arr[j];
        // j--;
        // }
        // arr[j+1] = current;
        // }

        // System.out.println(Arrays.toString(arr));

        // for (int i = 0; i < arr.length - 1; i++) {
        // int smallest = i;
        // for (int j = i + 1; j < arr.length; j++) {
        // if (arr[smallest] > arr[j]) {
        // smallest = j;
        // }
        // }
        // int temp = arr[smallest];
        // arr[smallest] = arr[i];
        // arr[i] = temp;
        // }

        // System.out.println(Arrays.toString(arr));

        // Scanner sc = new Scanner(System.in);
        // int a = sc.nextInt();

        // int[] marks = new int[500];

        // marks[0] = 97;

        // sc.close();

        // System.out.println("Enter numbers first then operator:");
        // Scanner sc = new Scanner(System.in);
        // int a = sc.nextInt();
        // int c = sc.nextInt();
        // int op = sc.nextInt();
        // sc.close();

        // switch(op) {
        // case 1 :
        // System.out.println(a*c);
        // break;
        // case 2 :
        // System.out.println(a/c);
        // break;
        // case 3 :
        // System.out.println(a+c);
        // break;
        // case 4 :
        // System.out.println(a-c);
        // break;
        // }

        // char mul = '*';
        // char div = '/';
        // char plus = '+';
        // char minus = '-';

        // if(op == 1) {
        // System.out.println(a*c);
        // System.out.println("Multiplication!");
        // } else if(op == 2) {
        // System.out.println(a/c);
        // System.out.println("Division!");
        // }else if(op == 3) {
        // System.out.println(a+c);
        // System.out.println("Addition!");
        // }else if(op == 4) {
        // System.out.println(a-c);
        // System.out.println("Substraction!");
        // } else {
        // System.out.println("There is a Mistake! Do it again.");
        // }

        // switch(a){
        // case 1:
        // System.out.println("hello");
        // break;
        // case 2:
        // System.out.println("2");
        // break;
        // case 3:
        // System.out.println("Bonjour");
        // break;
        // default:
        // System.out.println("Invalid number entered!");
        // }
        // if (1) {
        // System.out.println("Hello");
        // } else if (a<b) {
        // System.out.println("Namaste");
        // }else {
        // System.out.println("Bonjour");

        // }
        // Scanner sc = new Scanner(System.in);
        // int a = sc.nextInt();
        // int b = sc.nextInt();
        // int sum = a + b;
        // System.out.println(sum);
        // sc.close();
    }
}
