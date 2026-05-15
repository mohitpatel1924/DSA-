public class cpn {
    public static void main(String[] args) {
        int[] arr={-1,-2,-3,4,5,-6};
        int pos =0;
        int neg =0;
        for(int i =0;i<arr.length;i++){
            if(arr[i]>0){
                pos++;
            }
            else{
                neg++;
            }
        }
        System.out.println("positive numbers"+pos);
        System.out.println("negative numbers"+neg);

    }
}
