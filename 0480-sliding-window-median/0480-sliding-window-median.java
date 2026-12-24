class Solution {
    public double[] medianSlidingWindow(int[] arr, int k) {
        PriorityQueue<Double> min=new PriorityQueue<>();
        PriorityQueue<Double> max=new PriorityQueue<>(Collections.reverseOrder());
        double ans[]=new double[arr.length-k+1];
        int j=0;
        for (int i=0;i<k;i++){
            int num=arr[i];
            if (max.size()==0){
                max.add((double)num);
                continue;
            }
            if  (max.size()==min.size()){
                if (num>max.peek()){
                    min.add((double)num);
                    max.add(min.poll());
                }
                else{
                    max.add((double)num);
                }
            }
            else{
                max.add((double)num);
                min.add(max.poll());
            }
        }
        ans[j++]=k%2==1 ? max.peek() : (min.peek()+max.peek())/2.0;
        //max add +1
        // max remove -1
        // min add -1
        //min remove +1
        HashMap<Double,Integer> mp=new HashMap<>();
        for (int i=k;i<arr.length;i++){
            double numA=(double)arr[i];
            double numR=(double)arr[i-k];
            mp.put(numR,mp.getOrDefault(numR,0)+1);
            int counter=0;
            if (numA<=max.peek()){
                max.add(numA);
                counter++;
            }
            else{
                min.add(numA);
                counter--;
            }
            if (numR<=max.peek()){
                counter--;
            }
            else{
                counter++;
            }
            if (counter<0){
                max.add(min.poll());
            }
            if (counter>0){
                min.add(max.poll());
            }
            while (!max.isEmpty() && mp.getOrDefault(max.peek(),0)>0){
                double ele=max.peek();
                max.poll();
                mp.put(ele,mp.get(ele)-1);
            }
            while (!min.isEmpty() && mp.getOrDefault(min.peek(),0)>0){
                double ele=min.peek();
                min.poll();
                mp.put(ele,mp.get(ele)-1);
            }

            ans[j++]=k%2==1 ? max.peek() : (min.peek()+max.peek())/2.0;

        }
        return ans;
    }
}