/*Definition of singly linked list:
class ListNode {
    int val;
    ListNode next;

    ListNode() {
        val = 0;
        next = null;
    }

    ListNode(int data1) {
        val = data1;
        next = null;
    }

    ListNode(int data1, ListNode next1) {
        val = data1;
        next = next1;
    }
}
 */

class Solution {
    public ListNode findkthNode(ListNode temp,int k){
        k-=1;
        while(temp!=null && k>0){
            k--;
            temp=temp.next;
        }
        return temp;
    }
  
    public ListNode reverseKGroup(ListNode head, int k) {
        if(head==null || k==1)  return head;

        ListNode temp=head;
        ListNode prevNode=null;
        while(temp !=null){
            ListNode kthNode=findkthNode(temp,k);
            if(kthNode==null){
                prevNode.next=temp;
                break;z ``
            }
            ListNode nextNode=kthNode.next;
            kthNode.next=null;
            reverse(temp);
            if(temp==head){
                kthNode=head;
            }else{
                prevNode.next=temp;
            }
            prevNode=temp;
            temp=nextNode;
        }
        return head;

    }
}
