import java.util.Arrays;

class insertion {
    public static void main(String[] args) {
        int arr[] ={5,4,3,2,1};
        int[] newArr = new int[arr.length +1];
        int insertPos = 2;
        int newValue = 6;
         for (int i = 0; i < newArr.length; i++) {
            if (i == insertPos) {
                newArr[i] = newValue;
            } else {
                newArr[i] = arr[i++];
            }
        }
        System.out.println(Arrays.toString(newArr)); 
    }
}
           
    
    

