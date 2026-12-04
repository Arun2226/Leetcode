class Solution {
    public double myPow(double x, int n) {
        if(n==0) return 1.0;
        if(x==0) return 0.0;
        if(x==1) return 1.0;
        if(x==-1 && n%2==0) return 1.0;
        if(x==-1 && n%2!=0) return -1.0;
        long binForm=n;
        if(n<0){
            
            binForm=-binForm;
        }
        double result=1;

        while(binForm>0){
            if(binForm%2==1){
                result*=x;
            }
            x=x*x;
            binForm/=2;
        }
       
        return n < 0 ? 1.0 / result : result;
    }
}