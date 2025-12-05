package FileManager.Utilities;

import java.lang.reflect.Array;

public class HashTable<T extends Comparable<T>>{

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
        int hash = value.hashCode();
        hash = Math.abs(hash);
        int index = hash % _capacity;
        HashTableNode<T> newNode = new HashTableNode<>(value);
        if (_table[index] == null) {
            _table[index] = newNode;
            _size++;
            return true;
        }
        else {
            HashTableNode<T> currNode = _table[index];
            if(currNode.GetValue().compareTo(value) == 0) {
                return false;
            }
            while (currNode.GetNext() != null) {
                if (currNode.GetValue().compareTo(value) == 0) {
                    return false;
                }
                currNode = currNode.GetNext();
            }
            if(currNode.GetValue().compareTo(value) == 0) {
                return false;
            }
            currNode.SetNext(newNode);
            _size++;
            return true;
        }
    }

    public T[] ToArray(Class<T> clazz) {
        @SuppressWarnings("unchecked")
        T[] array = (T[]) Array.newInstance(clazz, _size);
        int i = 0;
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
