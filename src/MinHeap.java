import java.util.ArrayList;

public class MinHeap <T extends Comparable<T>> implements Heap<T>{

    private  ArrayList<T> list;

    public MinHeap(){
        list=new ArrayList<>();
        list.add(null);
    }

    @Override
    public boolean isEmpty(){
        return list.size()==1;
    }

    @Override
    public void add(T val){
        list.add(val);
        upHeap(list.size()-1);
    }

    @Override
    public T pop(){
        if(isEmpty()){
            return null;
        }

        T res= list.get(1);
        int length= list.size();
        swap(1,length-1);
        list.remove(length-1);
        downHeap(1);
        return res;
    }

    @Override
    public  T peek(){
        if(isEmpty()){
            return null;
        }

        return list.get(1);
    }

    private void swap(int index1, int index2){

        T temp= list.get(index1);
        list.set(index1, list.get(index2));
        list.set(index2,temp);

    }

    private int parent(int index){
        return index/2;
    }

    private int left(int index){
        return index*2;
    }

    private int right(int index){
        return 2*index+1;
    }

    //insertion
    private void upHeap(int index){

        if(index==1){
            return;
        }

        int p=parent(index);


        if(list.get(index).compareTo(list.get(p))<0){
            swap(index,p);
            upHeap(p);
        }

    }

    //deletion
    private void downHeap(int index){
        int min=index;
        int left=left(index);
        int right=right(index);

        if(left< list.size() && list.get(min).compareTo(list.get(left))>0){
            min=left;
        }
        if(right< list.size() && list.get(min).compareTo(list.get(right))>0){
            min=right;
        }
        if(index == min){
            return;
        }

        swap(min,index);
        downHeap(min);

    }




}
