import FileManager.Name;
import FileManager.NamesReader;
import FileManager.NamesWriter;
import FileManager.Utilities.List;
import FileManager.Utilities.NameMinHeap;
import FileManager.Utilities.Sort;

import java.io.IOException;


public class Main {
    public static void main(String args[]){
        String inFile = "AttendeeList.txt";
        NameMinHeap names = new NameMinHeap();
        try(NamesReader re = new NamesReader(inFile)){
            names = re.ReadFileHeap();
        }catch (Exception ex){
            ex.printStackTrace();
        }
        int size = names.Size();
        for(int i = 0; i < size; i++){
            names.ExtractMin();
        }
        System.out.println(names.Size());
        names.PrintAll();

    }

    public static void OldMain(String args[]){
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
        Sort.mergeSort(names); //With a custom IComparator interface I get a 4ms sort time

        long endTime = System.nanoTime();
        long elapsedTime = (endTime - startTime) / 1000000;

        for(Name name : names){
            System.out.println(name);
        }
        System.out.println("Merge Sort Time: " + elapsedTime + " ms");

        startTime = System.nanoTime();
        Sort.InsertionSort(namesIS);
        //Insertion Sort gives a time of 25 ms.
        endTime = System.nanoTime();
        elapsedTime = (endTime - startTime) / 1000000;

        System.out.println("Insertion Sort Time: " + elapsedTime + " ms");

        startTime = System.nanoTime();
        Sort.QuickSortInPlace(namesQS, 0, namesQS.size() - 1);
        //Quick sort gave a 2 ms sort time
        endTime = System.nanoTime();
        elapsedTime = (endTime - startTime) / 1000000;
        System.out.println("Quick Sort Time: " + elapsedTime + " ms");

        System.out.println("Names before removing duplicates: " + numNamesBefore);
        System.out.println("Names after removing duplicates: " + numNamesAfter);
        int totalNamesRemoved = numNamesBefore - numNamesAfter;
        System.out.println("Total Names Removed: " + totalNamesRemoved);

        NamesWriter writer = new NamesWriter("out.csv", names);
        writer.WriteFile();
    }

}
