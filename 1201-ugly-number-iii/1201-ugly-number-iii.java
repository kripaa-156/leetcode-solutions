class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {
        long ab=lcm(a,b);
        long ac=lcm(a,c);
        long cb=lcm(c,b);
        long abc=lcm(ab,c);
        long start=0;
        long end=2000000000L;
        while(start<end){
            long mid=start+(end-start)/2;
            long count=(mid/a)+(mid/b)+(mid/c)-(mid/lcm(a,b))-(mid/lcm(a,c))-(mid/lcm(c,b))+(mid/lcm(ab,c));
            if(count<n){
                start=mid+1;
            }
            else{
                end=mid;
            }
            
        }
        return (int)start;
    }
    public long gcd(long a, long b){
        if(b==0){
            return a;
        }
        return gcd(b,a%b);
    }
    public long lcm(long a, long b){
        return (a/gcd(a,b))*b;
    }
}