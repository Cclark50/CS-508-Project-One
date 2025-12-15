package FileManager.Utilities;

import FileManager.ExternalMergeSort.FileTracker;
import FileManager.Name;


public class FTMinHeap {
    private FileTracker[] _arr;
    private int _count;
    private int _capacity;

    public FTMinHeap(int capacity) {
        _capacity = capacity;
        _arr = new FileTracker[capacity];
        _count = 0;
    }

    public FTMinHeap() {
        _capacity = 100;
        _arr = new FileTracker[_capacity];
        _count = 0;
    }

    public int Size(){
        return _count;
    }
    public void Add(FileTracker ft){
        //System.out.println("count: " + _count);
        //if(_count == _capacity || _count == _capacity) System.out.println("Should Resize");
        if(_count == _capacity){
            //Resize();
        }
        _arr[_count] = ft;
        _count++;
        HeapUp(_count - 1);
    }

    private void HeapUp(int index){
        while(index > 0){
            int parent = (index-1)/2;
            if(_arr[index].getName().compareTo(_arr[parent].getName()) < 0){
                FileTracker temp = _arr[index];
                _arr[index] = _arr[parent];
                _arr[parent] = temp;
                index = parent;
            }else{
                break;
            }
        }
    }

    private void Resize(){
        int newCapacity = _capacity * 2;
        FileTracker[] newarr = new FileTracker[newCapacity];
        for(int i = 0; i < _arr.length; i++){
            newarr[i] = _arr[i];
        }
        _arr = newarr;
        _capacity = newCapacity;
    }

    private void MinHeapify(int index){
        //i >= value of parent
        //i <= value of children

        int left = 2*index + 1;
        int right = 2*index + 2;
        int smallest = index;
        if(left < _count && _arr[left].getName().compareTo(_arr[smallest].getName()) < 0){
            smallest = left;
        }
        if(right < _count && _arr[right].getName().compareTo(_arr[smallest].getName()) < 0){
            smallest = right;
        }
        if(smallest != index){
            FileTracker temp = _arr[smallest];
            _arr[smallest] = _arr[index];
            _arr[index] = temp;
            MinHeapify(smallest);
        }
    }

    public void BuildMinHeap(){
        //leaves = A[floor(n/2)+1] to A[n] https://www.youtube.com/watch?v=pAU21g-jBiE
        //int leaves = (int)_count/2 - 1;

        for(int i = _count; i >= 0; i--){
            MinHeapify(i);
        }
    }

    public void PrintAll(){
        if(_count == 0){
            return;
        }
        for (int i = 0; i < _count; i++) {
            System.out.println(_arr[i].toString());
        }
    }

    public FileTracker PeekMin(){
        return _arr[0];
    }

    public FileTracker ExtractMin(){
        FileTracker out = _arr[0];
        _arr[0] = _arr[_count-1];
        _count--;
        MinHeapify(0);
        return out;
    }
}
