class StockSpanner {
    ArrayList<Integer> list;
    Stack<Integer> st;
    int index;
    public StockSpanner() {
        list=new ArrayList<>();
        st=new Stack<>();
        index=0;
    }
    public int next(int price) {
        int count=0;
        list.add(price);
        while (!st.isEmpty() && price>=list.get(st.peek())){
            st.pop();
        }
        if (st.isEmpty()){
            count=index+1;
        }
        else{
            count=index-st.peek();
        }
        st.push(index);
        index++;
        return count;
    }
}

/**
 * Your StockSpanner object will be instantiated and called as such:
 * StockSpanner obj = new StockSpanner();
 * int param_1 = obj.next(price);
 */