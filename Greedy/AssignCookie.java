class Solution {
    public int findMaximumCookieStudents(int[] Student, int[] Cookie) {
        //your code goes here
        Arrays.sort(Student);
        Arrays.sort(Cookie);
        int m=Student.length;
        int n=Cookie.length;
        int cnt=0;
       
        int l=0,r=0;
        while(l<m && r<n){
            if(Cookie[r]>=Student[l]){
                cnt++;
                r=r+1;
                l++;
            }else{
                r++;
            }
            
        }
        return cnt;

    }
}