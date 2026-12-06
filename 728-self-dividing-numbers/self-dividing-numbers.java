class Solution {
    public List<Integer> selfDividingNumbers(int left, int right) {
        List<Integer> list=new ArrayList<>();
        for(int i=left;i<=right;i++){
            int num=i;
            int ans=0;
            while(num!=0){
                int digit=num%10;
                if(digit==0){
                      ans=1;
                      break;
                      }
                      if(i%digit!=0){
                                ans=1;
                                break;
                                }
                ans=i%digit;
                num=num/10;
            }
            if(ans==0){
                list.add(i);
            }
        }
        return list;
    }
}