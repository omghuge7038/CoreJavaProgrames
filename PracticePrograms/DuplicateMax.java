package PracticePrograms;

public class DuplicateMax {
    public static void main(String[] args) {
        int arr[]= {1,2,3,4,5,5,6,7,7,8,9};
       ;
       boolean isDuplicate =false;
       int max= arr[0];
       for (int i=0;i<arr.length;i++){
           for (int j= i+1; j<arr.length;j++){
               if (arr[i] == arr[j]) {
                   if (arr[i] > max){
                       max= arr[i];

                   }
               }

               }
           }

       System.out.println("max element :"+max);
       }
    }

