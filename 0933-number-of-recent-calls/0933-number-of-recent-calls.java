class RecentCounter {
    int counter;
    Queue<Integer> q=new LinkedList<>();
    public RecentCounter() {
        this.counter=0;
    }
    
    public int ping(int t) {
        q.add(t);
        int st=t-3000;
        int end=t;
        int c=0;
        for(int x:q){
            if(x>=st && x<=t){
                c++;
            }
        }
        return c;
    }
}

/**
 * Your RecentCounter object will be instantiated and called as such:
 * RecentCounter obj = new RecentCounter();
 * int param_1 = obj.ping(t);
 */