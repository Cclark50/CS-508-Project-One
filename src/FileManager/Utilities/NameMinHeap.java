package FileManager.Utilities;
import FileManager.Name;

public class NameMinHeap {

   private Name[] _arr;
   private int _count;
   private int _capacity;

   public NameMinHeap(int capacity) {
      _capacity = capacity;
      _arr = new Name[capacity];
      _count = 0;
   }

   public NameMinHeap() {
      _capacity = 100;
      _arr = new Name[_capacity];
      _count = 0;
   }

   public void Add(Name name){
      _arr[_count] = name;
      _count++;
      MinHeapify(0);
   }

   private void MinHeapify(int index){
      //i >= value of parent
      //i <= value of children

      int left = 2*index;
      int right = 2*index+1;
      int smallest = index;
      if(left < _count && _arr[left].CompareTo(_arr[index]) < 0){
         smallest = left;
      }
      if(right < _count && _arr[right].CompareTo(_arr[index]) < 0){
         smallest = right;
      }
      if(smallest != index){
         Name temp = _arr[smallest];
         _arr[smallest] = _arr[index];
         _arr[index] = temp;
         MinHeapify(smallest);
      }
   }
}
