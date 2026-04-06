public class ArrayTestDemo{

  public static void main (String[] args){

    System.out.printf("%5s%8s\n", "Index", "Value");

    final int ARRAY_LENGTH = 10;
    int[] arr = new int[ ARRAY_LENGTH ]; 

    arr[0] = 11;
    arr[1] = 6;
    arr[2] = 19;
    arr[3] = 25;
    arr[4] = 9;
    arr[5] = 87;
    arr[6] = 113;
    arr[7] = 145;
    arr[8] = 177;
    arr[9] = 209; 
  
  for(int i = 0; i < arr.length; i++){
    
    System.out.printf("%5d%8d\n", i, arr[i]);
    
  }
  
  
  
  
}


}