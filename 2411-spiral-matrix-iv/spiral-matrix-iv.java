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
    public int[][] spiralMatrix(int m, int n, ListNode head) {
        int[][] arr = new int[m][n];
        for(int[] row : arr){
            Arrays.fill(row,-1);
        }
        int t=0,u=0;
        while(head!=null){
            //row
            {
            for(int j=u;j<n;j++){
                if(head!=null){arr[t][j]=head.val;
                head=head.next;}
            }
            }
            //col
            if(head!=null){
            for(int i=t+1;i<m;i++){
                if(head!=null){arr[i][n-1]=head.val;
                head=head.next;}
            }
            }
            //row
            if(head!=null){
            for(int j=n-2;j>=u;j--){
                if(head!=null){arr[m-1][j]=head.val;
                head=head.next;}
            }
            }
            //col
            if(head!=null){
            for(int i=m-2;i>t;i--){
                if(head!=null){arr[i][u]=head.val;
                head=head.next;}
            }
            }
            t++;u++;m--;n--;
        }
        return arr;
    }
}