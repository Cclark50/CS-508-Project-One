package FileManager.Utilities;

import FileManager.Interfaces.IComparable;

public class Sort {

    // Using the MergeSort algorithm from zybooks 4.2.1
    public static <T extends IComparable<T>> void mergeSort(List<T> list){
        int n = list.size();
        if(n < 2) return;

        int mid = n/2;
        List<T> left = new List<>(list.subList(0, mid));
        List<T> right = new List<>(list.subList(mid, list.size()));

        mergeSort(left);
        mergeSort(right);

        merge(list, left, right);
    }

    // Merge algorithm from 4.1.1
    public static <T extends IComparable<T>> void merge(List<T> list, List<T> left, List<T> right){
        int i = 0, j = 0;

        while(i + j < list.size()){
            if(j == right.size() || (i < left.size() && left.get(i).CompareTo(right.get(j)) <= 0)){
                list.set(i + j, left.get(i));
                i++;
            }else{
                list.set(i + j, right.get(j));
                j++;
            }
        }
    }

    // Using the InsertionSort algorithm from zybooks 4.10.1
    public static <T extends IComparable<T>> void InsertionSort(List<T> list){
        for(int i = 1; i < list.size(); i++){
            int j = i;
            while(j > 0 && list.get(j).CompareTo(list.get(j-1)) < 0){
                T temp = list.get(j);
                list.set(j, list.get(j-1));
                list.set(j-1, temp);
                j--;
            }
        }
    }

    public static void InsertionSortString(String arr[]){
        for(int i = 1; i < arr.length; i++){
            int j = i;
            while(j > 0 && arr[j].compareTo(arr[j-1]) < 0){
                String temp = arr[j];
                arr[j] = arr[j-1];
                arr[j-1] = temp;
                j--;
            }
        }
    }

    public static <T extends IComparable<T>> void QuickSortInPlace(List<T> list, int a, int b){
        System.out.println("QuickSortInPlace");
        if (a >= b) return;
        T pivot = list.get(b);
        T temp;
        int left = a;
        int right = b - 1;
        while (left <= right){
            //System.out.println("while loop");
            while(left <= right && list.get(left).CompareTo(pivot) < 0){
                left++;
            }
            while(left <= right && list.get(right).CompareTo(pivot) > 0){
                right--;
            }
            if(left <= right){
                temp = list.get(left);
                list.set(left, list.get(right));
                list.set(right, temp);
                left++;
                right--;
            }
        }
        temp = list.get(left);
        list.set(left, list.get(b));
        list.set(b, temp);

        QuickSortInPlace(list, a, left - 1);
        QuickSortInPlace(list, left + 1, b);
    }
}
