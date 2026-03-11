
public class  BinarySearch{

public static int binarySearch(int arr[], int target) {
int st = 0;
int end = arr.length - 1;

    int mid= st+(end-st)/2;

    while(st<=end){
        if(arr[mid] == target){
            return mid;
        }

        //Right
        else if(arr[mid]< target){
            st=mid+1;
        }
        //Left
        else{
            end=mid-1;
        }
    }


return -1;
}





    public static void main(String[] args) {
       int arr[] = {4,8,15,16,23,42};
       int target = 15;
         System.out.println(binarySearch(arr, target));
    }
}
