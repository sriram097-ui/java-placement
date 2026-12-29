import java.util.*;
public class practice7 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in); 
        String input = sc.nextLine();
        String[] numbers = input.split(" ");

        List<Integer> validNumbers = new ArrayList<>();
        boolean hasInvalidInputs = false;

        for (String num : numbers){
            try{
                validNumbers.add(Integer.parseInt(num));
            }catch (NumberFormatException e){
                hasInvalidInputs = true;
            }
        }
        if (validNumbers.isEmpty()){
            System.out.println("No Valid Integers to Calculate Average.");
        }else{
            double sum = 0;
            for(int number : validNumbers){
                sum += number;
            }
            double average = sum / validNumbers.size();
            System.out.println("Average: " + average);
        }
        sc.close();
    }
}