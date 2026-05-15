// public class copyarr {
//     public static void main(String[] args) {
//         int arr1[] = {1,2,3,4,5};
//         int arr2[] = arr1.clone();
//         for(int i=0;i<arr2.length;i++){
//             System.out.println(arr2[i]);
//         }
//     }
// }

class copyarr{
    public static void main(String[] args) {
        int arr1[] ={1,2,3,4};
        int arr2[] = new int[arr1.length];
        for(int i =0;i< arr1.length; i++)
            arr2[i] = arr1[i];
        arr2[0]++;
        System.out.println(" ");

        for (int i = 0; i < arr1.length; i++)
            System.out.print(arr1[i] + " ");

        System.out.println("");

        for (int i = 0; i < arr2.length; i++)
            System.out.print(arr2[i] + " ");
    }

    
}
