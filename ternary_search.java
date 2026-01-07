
// ternary search 
// it is a searching algorithm which divides the array into three parts
// works only  on sorted arrays

// int mid1=low+(high-low)/3;

// int mid2 = high - (high-low)/3;

// if mid1 is the key return it;

// if mid2 is the key return it;

public class ternary_search{
    public static void main(String[] args) {
        int[] arr={1,2,3,4,5,6,7,8,9};
        int l=0;
        int r=arr.length-1;
        int target=50;
        boolean found=false;
        while (l<=r){
            int mid1=l+(r-l)/3;
            int mid2=r-(r-l)/3;
            if(arr[mid1]==target){
                //System.out.println("target found ");
                found=true;
                break;
            }
            else if(arr[mid2]==target){
                found=true;
                break;
            }
            else if(target<arr[mid1]){
                r=mid1-1;
            }
            else if(target>arr[mid2]){
                l=mid2+1;
            }
            else{
                l=mid1+1;
                r=mid2-1;
            }
    }
    if(found){
        System.out.println("found");
    }
    else{
        System.out.println("not found");
    }
    }

}