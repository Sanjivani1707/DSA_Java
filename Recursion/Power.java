import java.util.*;
public class Power{
    public static int pow(int x, int n){
        int ans = 0;
        if(n==0){
            return 1;
        }
        return ans = x * pow(x, n-1);
    }
    public static void main(String args[]){
        System.out.println(pow(2,5));

    }
}