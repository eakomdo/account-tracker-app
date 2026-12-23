import java.util.Scanner;

public class App {
    public static double getAverage(double dailyAmount[]){
            if (dailyAmount == null || dailyAmount.length == 0){
                return 0.0;
            }
            double sum = 0;
            for (double num: dailyAmount){
                sum += num;
            }
            return sum/dailyAmount.length;       
        }


    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("You are welcome to the savings tracking App. Over here, you can manage and check your expenses.");

        double[] dailyAmount = new double[7];
        for (int i = 0; i < dailyAmount.length; i++ ){
            System.out.println("Enter amount for day "+ (i + 1) + ": ");

            
            while (!scanner.hasNextDouble()){
                System.out.println("Invalid! Enter numbers only");
                System.out.println("Enter the amount for day "+ (i + 1)+ ": ");
                scanner.next();
            }
       
        dailyAmount[i] = scanner.nextDouble();

        
        }

        int count = 0;
        for (int i = 0; i < dailyAmount.length; i++){
            if (dailyAmount[i] >= 10){
                count++;
            }

        }
        System.out.println("The number of days you spent GH₵10 or more is " + count);

        double average = getAverage(dailyAmount);
        System.out.println("Total average is " + average);
        scanner.close();
    }
}