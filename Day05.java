public class Day05 {
  public static void main(String[] args){
    int[]numbers = {10,35,8,49,29};
    int largest = numbers[0];
    for(int i = 1; i<numbers.length; i++){
        if(numbers[i]>largest){
            largest = numbers[i];
        }
    }
    System.out.println("Largest number:"+ largest);
  }
}
