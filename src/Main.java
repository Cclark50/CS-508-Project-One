import FileManager.Interfaces.IComparable;
import FileManager.Name;
import FileManager.NamesReader;
import FileManager.NamesWriter;
import FileManager.Utilities.List;

public class Main {
    public static void main(String args[]){
        int numNamesBefore = 0;
        List<Name> names = null;
        List<Name> namesIS = null;
        List<Name> namesQS = null;
        String filename = "AttendeeList.txt";
        try(NamesReader reader = new NamesReader(filename)){
            names = reader.ReadFile();
            numNamesBefore = reader.GetNamesBefore();
        }catch(Exception ex){
            ex.printStackTrace();
            System.exit(1);
        }

        int numNamesAfter = names.size();

        namesIS = new List<Name>(names);
        namesQS = new List<Name>(names);

        for(Name name : names){
            System.out.println(name);
        }

        long startTime = System.nanoTime();


        // This uses timsort and I should use my own sorting algo for this
        //names.sort(Comparator.comparing(Name::GetFirstName));
        //names.sort(Comparator.comparing(Name::GetLastName));

        //mergeSort(names, Comparator.comparing(Name::GetFirstName));
        //mergeSort(names, Comparator.comparing(Name::GetLastName)); // Double comparing is 6ms
        //mergeSort(names, Comparator.comparing(Name::GetLastName).thenComparing(Name::GetFirstName)); // But using thenComparing is 5ms
        mergeSort(names); //With a custom IComparator interface I get a 4ms (3ms sometimes) sort time

        long endTime = System.nanoTime();
        long elapsedTime = (endTime - startTime) / 1000000;

        for(Name name : names){
            System.out.println(name);
        }
        System.out.println("Merge Sort Time: " + elapsedTime + " ms");

        startTime = System.nanoTime();
        InsertionSort(namesIS);
        endTime = System.nanoTime();
        elapsedTime = (endTime - startTime) / 1000000;

        System.out.println("Insertion Sort Time: " + elapsedTime + " ms");

        startTime = System.nanoTime();
        QuickSortInPlace(namesQS, 0, namesQS.size() - 1);
        //Quick sort gave a 2 ms sort time
        endTime = System.nanoTime();
        elapsedTime = (endTime - startTime) / 1000000;
        System.out.println("Quick Sort Time: " + elapsedTime + " ms");

        System.out.println("Names before removing duplicates: " + numNamesBefore);
        System.out.println("Names after removing duplicates: " + numNamesAfter);
        int totalNamesRemoved = numNamesBefore - numNamesAfter;
        System.out.println("Total Names Removed: " + totalNamesRemoved);
        //Insertion Sort gives a time of 25 ms.

        NamesWriter writer = new NamesWriter("out.csv", names);
        writer.WriteFile();
    }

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

    public static <T extends IComparable<T>> void QuickSortInPlace(List<T> list, int a, int b){
        if (a >= b) return;
        T pivot = list.get(b);
        T temp;
        int left = a;
        int right = b - 1;
        while (left <= right){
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
            }
        }
        temp = list.get(left);
        list.set(left, list.get(b));
        list.set(b, temp);

        QuickSortInPlace(list, a, left - 1);
        QuickSortInPlace(list, left + 1, b);
    }
}
