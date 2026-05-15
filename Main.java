public class Main {
    public static void main(String[] args) {
        String s1 = "amazon";
        String s2 = "Blinkit";
        String s3 = "capegimini";
        String s4 = "deloitte";
        String s5 = "Ekart";
        String s6 = "Flipkart";
        String s7 = "Google";
        String s8 = "HCL";
        String s9 = "Instamart";
        String s10 = "Facebook";
        String arr[] = {s1,s2,s3,s4,s5,s6,s7,s8,s9,s10};

        System.out.println("--- Loop 1: break at 5 ---");
        for(int i=0; i < 10; i++){
            if(i==5){
                break;
            }
            System.out.println(arr[i]);
        }

        System.out.println("--- Loop 2: continue at 5 ---");
        for(int i=0; i < 10; i++){
            if(i<5){
                continue;
            }
            System.out.println(arr[i]);
        }
    }
}    

    

