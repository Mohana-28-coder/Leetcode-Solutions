class Solution {
    public int firstMatchingIndex(String s) {
        if (s.length() == 1) {
    return 0;
}
        char[] arr=s.toCharArray();
        int n=arr.length;
        int ans=0;
        boolean found=false;
        for(int i=0;i<arr.length-1;i++){
            if(arr[i]==arr[n-i-1]){
                found=true;
                ans=i;
                break;
            }
        }
        if(found){
            return ans;
        }
    
        return -1;
    }
}