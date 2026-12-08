class RecentCounter {
     int[]arr=new int[10000];
     int start=0;
     int end=0;
    public RecentCounter() {
    }
    public int ping(int t) {
     arr[end]=t;
     end++;
     while(arr[start]<t-3000){
        start++;
     }
     
     return end-start;
    }
}

/**
 * Your RecentCounter object will be instantiated and called as such:
 * RecentCounter obj = new RecentCounter();
 * int param_1 = obj.ping(t);
 */