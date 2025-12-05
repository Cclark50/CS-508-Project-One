package FileManager.Utilities;

public class HashTableNode<T> {

    T _value;
    HashTableNode<T> _next;

    public HashTableNode(T value) {
        this._value = value;
        this._next = null;
    }

    public HashTableNode(T value, HashTableNode<T> next) {
        this._value = value;
        this._next = next;
    }

    public void SetNext(HashTableNode<T> next) {
        this._next = next;
    }

    public HashTableNode<T> GetNext() {
        return this._next;
    }

    public T GetValue() {
        return this._value;
    }

}
