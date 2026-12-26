/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public int[] nextLargerNodes(ListNode head) {
        int size=0;
        ListNode temp=head;
        while (temp!=null){
            size++;
            temp=temp.next;
        }
        int nums[]=new int[size];
        int arr[]=new int[size];
        temp=head;
        int i=0;
        while (temp!=null){
            nums[i]=temp.val;
            temp=temp.next;
            i++;
        }
        Deque<Integer> st=new ArrayDeque<>();
        for (int j=0;j<size;j++){
            while(!st.isEmpty() && nums[j]>nums[st.peek()]){
                int idx=st.pop();
                arr[idx]=nums[j];
            }
            st.push(j);
        }
        return arr;
    }
}