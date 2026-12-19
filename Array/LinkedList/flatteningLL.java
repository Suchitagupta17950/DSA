/*Definition for singly Linked List
class ListNode {
    int val;
    ListNode next;
    ListNode child;

    ListNode() {
        val = 0;
        next = null;
        child = null;
    }

    ListNode(int data1) {
        val = data1;
        next = null;
        child = null;
    }

    ListNode(int data1, ListNode next1, ListNode next2) {
        val = data1;
        next = next1;
        child = next2;
    }
}
*/
class Solution {
    private ListNode merge2Lists(ListNode list1 , ListNode list2){
        
        ListNode dummy=new ListNode(-1);
        ListNode res=dummy;
        ListNode t1=list1;
        ListNode t2=list2;
        while(t1!=null && t2!=null){
            if(t1.val<t2.val){
                res.child=t1;
                res=t1;
                t1=t1.child;
            }else{
                res.child=t2;
                res=t2;
                t2=t2.child;
            }
            res.next=null;
        }
        if(t1!=null){
            res.child=t1;
            t1=t1.child;
            
        }
        else{
            res.child=t2;
            t2=t2.child;
            
        }
        return dummy.child;
    }
    public ListNode flattenLinkedList(ListNode head) {
        if(head==null || head.next==null){
            return head;
        }
        
        ListNode mergeHead=flattenLinkedList(head.next);
        return merge2Lists(head,mergeHead);

       // return newHead;
        


    }
}