package FileManager.Utilities;

//using an iterator here because I don't personally want to build the iterator
//class from scratch right now
import java.util.Iterator;

public class List<T> implements Iterable<T> {

    private T[] _list;
    private int _capacity;
    private int _size;

    public List(int intialSize) {
        _list = (T[]) new Object[intialSize];
        _capacity = intialSize;
        _size = 0;
    }

    public List(){
        _list = (T[]) new Object[10];
        _capacity = 10;
        _size = 0;
    }

    public List(T[] arr){
        _list = arr;
        _size = arr.length;
        _capacity = arr.length;
    }

    public List(List<T> list){
        _list = list.ToArray();
        _capacity = list.capacity();
        _size = list.size();
    }

    //proper copy of the array
    public T[] ToArray(){
        T[] out =  (T[]) new Object[_size];
        for(int i = 0; i < _size; i++){
            out[i] = _list[i];
        }
        return out;
    }

    public void set(int index, T value){
        if(index >= _size || index < 0){
            throw new IndexOutOfBoundsException();
        }
        _list[index] = value;
    }

    public void add(T item){
        if(_size == _capacity){
            resize();
        }
        _list[_size] = item;
        _size++;
        if(_size == _capacity){
            resize();
        }
    }

    public List<T> subList(int fromIndex, int toIndex){
        int newSize = toIndex - fromIndex;
        if(newSize <= 0){
            throw new IndexOutOfBoundsException();
        }
        if(newSize > _capacity){
            throw new IndexOutOfBoundsException();
        }
        if(toIndex > _capacity || fromIndex < 0){
            throw new IndexOutOfBoundsException();
        }
        List<T> subList = new List<>(newSize);
        for(int i = fromIndex; i < toIndex; i++){
            subList.add(_list[i]);
        }
        return subList;
    }

    public T get(int index){
        return _list[index];
    }

    private void resize(){
        int newSize = _list.length * 2;
        @SuppressWarnings("unchecked")
        T[] newList = (T[]) new Object[newSize];
        for(int i = 0; i < _size; i++){
            newList[i] = _list[i];
        }
        _list = newList;
        _capacity = newSize;
    }

    public int size(){
        return _size;
    }

    public int capacity(){
        return _capacity;
    }

    public boolean isEmpty(){
        return _capacity == 0;
    }

    public boolean remove(int index){
        if(index < 0 || index >= _size){
            return false;
        }
        for(int i = index; i < _size -1; i++){
            _list[i] = _list[i+1];
        }
        _size--;
        return true;
    }

    @Override
    public Iterator<T> iterator() {
        return new ListIterator();
    }

    private class ListIterator implements Iterator<T>{

        private int _index = 0;

        @Override
        public boolean hasNext() {
            return _index < _size;
        }

        @Override
        public T next() {
            if(!hasNext()){
                throw new ArrayIndexOutOfBoundsException();
            }
            int oldIndex = _index;
            _index++;
            return _list[oldIndex];
        }

        @Override
        public void remove() {
            throw new UnsupportedOperationException();
        }
    }
}
