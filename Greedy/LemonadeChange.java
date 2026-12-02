class Solution {
    public boolean lemonadeChange(int[] bills) {
        //your code goes here
        int n=bills.length;
        int ten=0,five=0;
        for(int i=0;i<n;i++){
            if(bills[i]==5){
                five++;
            }else if(bills[i]==10){
                if(five!=0){
                    five-=1;
                    ten+=1;

                }else{
                    return false;
                }
            }else{
                if(five!=0 && ten!=0){
                    five-=1;
                    ten-=1;
                }
                else if(five>=3){
                    five-=3;
                }else{
                    return false;
                }
            }
        }
        return true;
    }
}
