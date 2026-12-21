class Solution {
    ArrayList<Integer>heap=new ArrayList<>();

    public void initializeHeap() {
        heap.clear();
        
    }

    public void insert(int key) {
        heap.add(key);

        int i=heap.size();
        while(i>0){
            int parent=(i-1)/2;
            if(heap.get(parent)<heap.get(i)){
                Collections.swap(heap,parent,i);
                i=parent;
            }else{
                break;
            }
        }
        
    }

    public void changeKey(int index, int newVal) {
        if(index<0 || index>=heap.size()){
            return;
        }
        int oldVal=heap.get(index);
        heap.set(index,newVal);

        if(newVal>oldVal){

            while(index>0){
                int parent=(index-1)/2;
                if(heap.get(parent)<heap.get(index)){
                    Collections.swap(heap,parent,index);
                    index=parent;
                }else{
                    break;
                }
            }
        }else{
            int n=heap.size();
            while(true){
                int left=2*index+1;
                int right=2*index+2;
                int largest=index;

                if(left<n && heap.get(left)>heap.get(largest)){
                    largest=left;
                    
                }
                if(right<n && heap.get(right)>heap.get(largest)){
                    largest=right;
                }
                if(largest==index){
                    break;
                }
                Collections.swap(heap,index,largest);
                index=largest;

            }
        }
        
    }

    public void extractMax() {
        if(heap.isEmpty()){
            return;
        }
        int last=heap.remove(heap.size()-1);

        if(heap.isEmpty()){
            return;
        }
        heap.set(0,last);

        int i=0;
        int n=heap.size();

        while(true){
            int left=2*i+1;
            int right=2*i+2;
            int largest=i;

            if(left<n && heap.get(left)>heap.get(largest)){
                largest=left;
            }
            if(right<n && heap.get(right)>heap.get(largest)){
                largest=right;
            }
            if(largest==i){
                break;
            }
            Collections.swap(heap,i,largest);
            i=largest;
        }
    }

    public boolean isEmpty() {
        return heap.isEmpty();
        
    }

    public int getMax() {
        if(heap.isEmpty()){
            return -1;
        }
       return heap.get(0);
       
    }

    public int heapSize() {
        return heap.size();
        
    }
}
