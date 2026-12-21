class Solution {
    private void insertAtBottom(Stack<Integer>st,int element){
        if(st.isEmpty()){
            st.push(element);
            return;
        }
        int top=st.pop();
        insertAtBottom(st,element);
        st.push(top);
    }
    public void reverseStack(Stack<Integer> st) {
        // Your code goes here

       if(st.isEmpty()){
        return;
       }
       int num=st.pop();
       reverseStack(st);

       insertAtBottom(st,num);

    }
}
