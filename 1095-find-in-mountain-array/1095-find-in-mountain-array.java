/**
 * // This is MountainArray's API interface.
 * // You should not implement it, or speculate about its implementation
 * interface MountainArray {
 *     public int get(int index) {}
 *     public int length() {}
 * }
 */
 
class Solution {
    public int findInMountainArray(int target, MountainArray mountainArr) {
        
        int peak = Peak_element(mountainArr);
        int result = Binary_Search(mountainArr,target,0,peak);
        if(result == -1){
            result = Binary_Search(mountainArr,target,peak,mountainArr.length()-1,false);
        }

        return result;
    }


    //Find the peak element
    int Peak_element(MountainArray arr){
        int start = 0;
        int end = arr.length() -1;


        while(start<end) {
            int mid = start + (end - start) / 2;

            if (arr.get(mid) < arr.get(mid+1)) {
                start = mid + 1;
            } else {
                end = mid;
            }
        }
        return start;
    }





    //ascending order
    int Binary_Search(MountainArray arr,int target,int start,int end){

        while(start<=end){
            int mid = start + (end - start)/2;
            if(target<arr.get(mid)){
                end = mid-1;
            }else if(target > arr.get(mid)){
                start = mid+1;

            }else{
                return mid;
            }
        }
        return -1;
    }


    //descending order
    int Binary_Search(MountainArray arr,int target,int start,int end,boolean desc){

        while(start<=end){
            int mid = start + (end - start)/2;
            if(target<arr.get(mid)){
                start = mid+1;
            }else if(target > arr.get(mid)){
                end = mid-1;

            }else{
                return mid;
            }
        }
        return -1;
    }
}
