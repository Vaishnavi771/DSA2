import java.util.Scanner;
public class Main{
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int n=sc.nextInt();
        int arr[]=new int[n];
        for(int i=0; i<n; i++){
            arr[i]=sc.nextInt();
        }
        boolean res=false;
        for(int i=0; i<n; i++){
          if(arr[i]>=n-1){
            res=true;
            break;
          }
        }
      
        System.out.println(res==true? "yes":"no");
        }
}
            