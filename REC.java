import java.util.*;

public class REC {


// public static int search(int arr[],int tar,int si,int ei) {
//     if(si>ei){
//         return -1;
//     }
//     int mid =si+(ei-si)/2;

//     if(arr[mid]==tar){
//         return mid; 
//     }

//     if(arr[si]<=arr[mid]){
//         //case 1 left
//         if(arr[si]<=tar && tar<=arr[mid]){
//             return search(arr,tar,si,mid-1);
//         }
//         else{
//             // case right
//             return search(arr,tar,mid+1,ei);
//         }
//     }
//         else{
//             //case right
//             if(arr[mid]<=tar && tar<=arr[ei]){
//                 return search(arr,tar,mid+1,ei);

//             }
//             else{
//                 return search(arr,tar,si,mid-1);
//             }
//         }
    
// }

// public static void main(String args[]){
//     int arr[] ={1,5,7,89,5,2,5};
//     System.out.print(search(arr,7,0,arr.length-1));
// }






// public static String[] mergsort(String[] arr,int lo,int hi){
//     if(lo==hi){
//         String[] A={arr[lo]};
//         return A;
//     }

//     int mid=lo+(hi-lo)/2;
//     String[] arr1 = mergsort(arr,lo, mid);
//     String[] arr2 = mergsort(arr, mid+1, hi);
//     String[] arr3 =merge(arr1, arr2);
//     return arr3;

// }

// public static String[] merge(String[] arr1,String[] arr2){
//     int m =arr1.length;
//     int n =arr2.length;
//     String[] arr3 = new String[m+n];

//     int idx=0;
//     int i=0;
//     int j=0;

//     while(i<m && j<n){

//         if(isAlphabeticallySmaller(arr1[i],arr2[j])){
//             arr3[idx]=arr1[i];
//             idx++;
//             i++;
//         }
//         else{
//             arr3[idx]=arr2[j];
//             idx++;
//             j++;
//         }
//     }
//     while(i<m){
//         arr3[idx]=arr1[i];
//         i++;
//         idx++;
//     }
//      while(j<n){
//         arr3[idx]=arr2[j];
//         j++;
//         idx++;
//     }
//     return arr3;
//  }
//   public static boolean  isAlphabeticallySmaller(String str1,String str2){
//     if(str1.compareTo(str2)<0){
//         return true;
//     }
//     return false;
//   }



// public static void main(String args[]){
//     String arr[] = {"abc","def","ghi","jkl","mno","pqr"};
//     String[] ans = mergsort(arr,0,arr.length-1);
//     for(int i=0;i<ans.length;i++){
//         System.out.print(ans[i]+" ");
//     }
// }










}


