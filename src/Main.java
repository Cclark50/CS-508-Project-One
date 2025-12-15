import FileManager.ExternalMergeSort;
import FileManager.Name;
import FileManager.NamesReader;
import FileManager.NamesWriter;
import FileManager.Utilities.List;
import FileManager.Utilities.Sort;



public class Main {
    public static void main(String args[]){
        String inFile = "AttendeeList.txt";
        String outFile = "mergeout.csv";

        long startTime = System.nanoTime();
        try{
            ExternalMergeSort sort = new ExternalMergeSort(inFile, outFile);
            sort.Run();
        }catch (Exception ex){
            ex.printStackTrace();
        }

        long endTime = System.nanoTime();
        long elapsedTime = (endTime - startTime) / 1000000;

        System.out.println("External Merge Sort Time: " + elapsedTime + " ms");

        OldMain(null);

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


        long startTime = System.nanoTime();


        Sort.mergeSort(names); //With a custom IComparator interface I get a 4ms sort time

        long endTime = System.nanoTime();
        long elapsedTime = (endTime - startTime) / 1000000;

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
