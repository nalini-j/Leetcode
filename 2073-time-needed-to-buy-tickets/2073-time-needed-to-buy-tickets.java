class Solution {
    public int timeRequiredToBuy(int[] tickets, int k) {
        Queue<Integer> q=new LinkedList<>();
        int c=0;
        for(int i=0;i<tickets.length;i++){
            q.add(i);
        }
        while(q.size()>0){
            int p=q.remove();
            c++;
            tickets[p]--;
            if(p==k && tickets[p]==0){
                break;
            }
            if(tickets[p]>0){
                q.add(p);
            }
        }
        return c;

    }
}