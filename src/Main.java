//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Heap <Integer> heap=new MaxHeap<>();
        heap.add(1);
        heap.add(0);
        heap.add(3);

        while(!heap.isEmpty()){
            System.out.println(heap.pop()+" ");
        }

        Heap <String> heap1=new MaxHeap<>();
        heap1.add("Shivam");
        heap1.add("Amar");
        heap1.add("Shubh");

        while(!heap1.isEmpty()){
            System.out.println(heap1.pop()+" ");
        }

        Heap <Integer> heap2=new MinHeap<>();
        heap2.add(1);
        heap2.add(0);
        heap2.add(3);

        while(!heap2.isEmpty()){
            System.out.println(heap2.pop()+" ");
        }

        Heap <String> heap3=new MinHeap<>();
        heap3.add("Shivam");
        heap3.add("Amar");
        heap3.add("Shubh");

        while(!heap3.isEmpty()){
            System.out.println(heap3.pop()+" ");
        }







//        CustomHashMap<String,Integer> map= new CustomHashMap<>();
//        map.put("Shivam", 90);
//        map.put("ALok",74);
//        map.put("Srijan",87);
//        map.put("Harsh",98);
//        map.put("Anish",05);
//        System.out.println(map.get("Shivam"));
//        System.out.println(map.get("Amarjeet"));




        }

}