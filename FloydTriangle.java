package PatternsPractice;

import java.util.Scanner;

public class FloydTriangle {

    public static void main(String[] args) {

        Scanner obj=new Scanner(System.in);

        System.out.println("Enter the Number ");

        int num=obj.nextInt();

        int n=1;

        for(int i=1;i<=num;i++){

            for(int j=1;j<=i;j++){

                System.out.print(n+" ");
                n++;
            }
            System.out.println();
        }

    }




}
