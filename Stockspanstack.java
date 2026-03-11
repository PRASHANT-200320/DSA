import java.util.*;

public class Stockspanstack {

     public static void stockspan(int stock[],int span[]){

        Stack<Integer> s = new Stack<>();
        s.push(0);
        span[0] = 1;

        for(int i=1;i<stock.length;i++){

        int currprice =stock[i];
        while(!s.isEmpty() && currprice > stock[s.peek()]){
            s.pop();
        }
        if(s.isEmpty()){

            span[i] = i+1;
        }
        else{
            int prevhigh = s.peek();
            span[i] = i-prevhigh;
        }
        s.push(i);
        }
     }

     public static void main(String args[]){

        int stock[] = {100,80,60,70,60,75,85};
        int span[] = new int[stock.length];
        stockspan(stock,span);
        for(int i=0;i<span.length;i++){
            System.out.println(span[i]);
        }
     }
     }
     
