import FileManager.Name;
import FileManager.NamesReader;
import java.util.Comparator;

import FileManager.NamesWriter;
import FileManager.Utilities.List;

public class Main {
    public static void main(String args[]){
        List<Name> names = null;
        String filename = "AttendeeList.txt";
        try(NamesReader reader = new NamesReader(filename)){
            names = reader.ReadFile();
        }catch(Exception ex){
            ex.printStackTrace();
        }

        for(Name name : names){
            System.out.println(name);
        }

        long startTime = System.nanoTime();


        // This uses timsort and I should use my own sorting algo for this
        //names.sort(Comparator.comparing(Name::GetFirstName));
        //names.sort(Comparator.comparing(Name::GetLastName));

        //mergeSort(names, Comparator.comparing(Name::GetFirstName));
        //mergeSort(names, Comparator.comparing(Name::GetLastName)); // Double comparing is 6ms
        mergeSort(names, Comparator.comparing(Name::GetLastName).thenComparing(Name::GetFirstName)); // But using thenComparing is 5ms
        //with my custom List class i get a 7ms sort time

        long endTime = System.nanoTime();
        long elapsedTime = (endTime - startTime) / 1000000;

        System.out.println(elapsedTime + " ms");
        for(Name name : names){
            System.out.println(name);
        }

        NamesWriter writer = new NamesWriter("out.csv", names);
        writer.WriteFile();
    }

    // Using the MergeSort algorithm from zybooks 4.2.1
    public static <T> void mergeSort(List<T> list, Comparator<T> comparator){
        int n = list.size();
        if(n < 2) return;

        int mid = n/2;
        List<T> left = new List<>(list.subList(0, mid));
        List<T> right = new List<>(list.subList(mid, list.size()));

        mergeSort(left, comparator);
        mergeSort(right, comparator);

        merge(list, left, right, comparator);
    }

    // Merge algorithm from 4.1.1
    public static <T> void merge(List<T> list, List<T> left, List<T> right, Comparator<T> comparator){
        int i = 0, j = 0;

        while(i + j < list.size()){
            if(j == right.size() || (i < left.size() && comparator.compare(left.get(i), right.get(j)) <= 0)){
                list.set(i + j, left.get(i));
                i++;
            }else{
                list.set(i + j, right.get(j));
                j++;
            }
        }
    }
}
