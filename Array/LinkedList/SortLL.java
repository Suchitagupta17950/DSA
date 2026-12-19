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
    public ListNode sortList(ListNode head) {
        ArrayList<Integer>arr=new ArrayList<>();
        ListNode temp=head;

        while(temp!=null){
            arr.add(temp.val);
            temp=temp.next;
        }
        Collections.sort(arr);

        int i=0;
        temp=head;
        while(temp!=null){
            temp.val=arr.get(i);
            i+=1;
            temp=temp.next;
        }
        return head;





    }
}

//optimal approach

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
    private ListNode findMiddleHead(ListNode head){
        int t=1;
        ListNode temp=head;
        while(temp!=null){
            t++;
            temp=temp.next;
        }
        int midd=t/2;
        temp=head;
        while(temp!=null){
            midd--;
            if(midd==0) break;
            temp=temp.next;
        }
        return temp;

    }
    private ListNode merge2List(ListNode list1,ListNode list2){
        if(list1==null && list2==null){
            return null;
        }
        ListNode t1=list1;
        ListNode t2=list2;
        ListNode dummy=new ListNode(-1);
        ListNode res=dummy;

        while(t1!=null && t2!=null){
            if(t1.val<t2.val){
                res.next=t1;
                res=t1;
                t1=t1.next;

            }else{
                res.next=t2;
                res=t2;
                t2=t2.next;
            }
        }
        if(t1!=null){
            res.next=t1;
            t1=t1.next;
        }
        else{
            res.next=t2;
            t2=t2.next;
        }
        return dummy.next;


    }
    public ListNode sortList(ListNode head) {
        if(head==null || head.next==null){
            return head;
        }
        ListNode middle=findMiddleHead(head);
        ListNode firstHead=head;
        ListNode secondHead=middle.next;
        middle.next=null;

        firstHead=sortList(firstHead);
        secondHead=sortList(secondHead);

        return merge2List(firstHead,secondHead);





    }
}
