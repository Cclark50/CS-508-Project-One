package FileManager.Utilities;

//this array reflection import is necessary because creating arrays from generic
//classes is a pain and feels unnecessary to build my own of for this project
import java.lang.reflect.Array;
import FileManager.Interfaces.IComparable;

public class HashTable<T extends IComparable<T>>{

    private HashTableNode[] _table;
    private int _capacity;
    private int _size;

    public HashTable() {
        _table = new HashTableNode[2000];
        _capacity = 2000;
        _size = 0;
    }

    public HashTable(int capacity) {
        _capacity = capacity;
        _table = new HashTableNode[capacity];
        _size = 0;
    }

    public boolean isEmpty() {
        return _size == 0;
    }

    public boolean add(T value) {
        //get the hashcode and it's absolute value
        int hash = value.hashCode();
        hash = Math.abs(hash);
        //then find the index
        int index = hash % _capacity;
        //create the node to add to it
        HashTableNode<T> newNode = new HashTableNode<>(value);
        //if this is the first node
        if (_table[index] == null) {
            _table[index] = newNode;
            _size++;
            return true;
        }
        else {
            //check if the first node has an empty next
            HashTableNode<T> currNode = _table[index];
            if(currNode.GetValue().CompareTo(value) == 0) {
                return false;
            }
            //then iterate through the nodes
            while (currNode.GetNext() != null) {
                if (currNode.GetValue().CompareTo(value) == 0) {
                    return false;
                }
                currNode = currNode.GetNext();
            }
            //check if the last node has an empty next
            if(currNode.GetValue().CompareTo(value) == 0) {
                return false;
            }
            currNode.SetNext(newNode);
            _size++;
            return true;
        }
    }

    //creates an array of the hashtable
    public T[] ToArray(Class<T> clazz) {
        @SuppressWarnings("unchecked")
        //T[] array = (T[]) new Object[_size];
        T[] array = (T[]) Array.newInstance(clazz, _size);
        int i = 0;
        //goes through the table and adds all nodes to an array
        for (HashTableNode<T> node : _table) {
            if (node == null) {
                continue;
            }
            HashTableNode<T> currNode = node;
            while (currNode != null) {
                array[i] = currNode.GetValue();
                i++;
                currNode = currNode.GetNext();
            }
        }
        return array;
    }
}
