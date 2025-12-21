package FileManager;
import FileManager.Interfaces.IComparable;
import FileManager.Utilities.*;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class ExternalMergeSort {

    private int _chunkSize = 1000;
    private int _count = 0;
    private int _numChunks = 0;
    private int _total = 0;

    private String _inputFile;
    private String _outputFile;
    private List<String> _tempFiles;
    private final String _tempName = "temp";

    public ExternalMergeSort(String _inputFile, String _outputFile){
        this._inputFile = _inputFile;
        this._outputFile = _outputFile;
        _numChunks = 0;
        _tempFiles = new List<String>();
    }

    public ExternalMergeSort(String _inputFile, String _outputFile, int _chunkSize){
        this._inputFile = _inputFile;
        this._outputFile = _outputFile;
        this._chunkSize = _chunkSize;
        _numChunks = 0;
        _tempFiles = new List<String>();
    }

    public void Run(){
        CreateSortedRuns();
        MergeSortedRuns();
        Cleanup();
    }

    private void MergeSortedRuns(){
        int curr = 0;
        //using a min heap because it's far faster than using insertion sort on a small array
        //n number of times, once for each element
        FTMinHeap heap = new FTMinHeap(_numChunks);
        BufferedReader[] readerArr = new BufferedReader[_numChunks];
        String currWritten = ""; //keep track of which name we're writing so we can ignore dupes
        int currDupes = 0;
        for(int i = 0; i < _numChunks; i++){
            try{
                //create an array of buffered readers
                readerArr[i] = new BufferedReader(new FileReader(_tempFiles.get(i)));
                heap.Add(new FileTracker(readerArr[i].readLine(), i));
            }catch (Exception ex){
                ex.printStackTrace();
            }
        }
        try(BufferedWriter bw = new BufferedWriter(new FileWriter(_outputFile))){
            bw.write("Last Name,First Name,Total\n");
            while(curr < _total - 1){
                curr++;
                //we only want the smallest value, so a min heap is perfect
                FileTracker currTracker = heap.ExtractMin();
                int index = currTracker.getIndex();
                String name = currTracker.getName();
                String next = readerArr[index].readLine();
                if(currWritten.equals("")){
                    currWritten = name;
                    currDupes = 1;
                }
                //don't write duplicate names
                else if(name.equals(currWritten)){
                    currDupes++;
                }else{
                    bw.write(currWritten + "," + currDupes + "\n");
                    currWritten = name;
                    currDupes = 1;
                }
                //don't add null names
                if(next != null){
                    heap.Add(new FileTracker(next, index));
                }
            }
        }catch (Exception ex){
            ex.printStackTrace();
        }
        //then close the readers
        for(int i = 0; i < _numChunks; i++){
            try{
                readerArr[i].close();
            }catch (Exception ex){
                ex.printStackTrace();
            }
        }
    }

    //cleans up the temp files we used to create the merged file
    private void Cleanup(){
        for(int i = 0; i < _numChunks; i++){
            Path path = Paths.get(_tempFiles.get(i));
            try{
                Files.deleteIfExists(path);
            }catch (Exception ex){
                ex.printStackTrace();
            }
        }
    }

    //creates a series of sorted files
    private void CreateSortedRuns(){
        //System.out.println("Creating sorted runs");
        String line;
        String[] sanitizedName = null;
        List<Name> names = new List<Name>(_chunkSize);
        try(BufferedReader br = new BufferedReader(new FileReader(this._inputFile))){
            while((line = br.readLine()) != null){
                _count++;
                _total++;
                //System.out.println("total: " + _total);
                try{
                    sanitizedName = SanitizeName(line);
                }catch (Exception ex){
                    ex.printStackTrace();
                }
                names.add(new Name(sanitizedName));
                if(_count == _chunkSize){
                    Sort.QuickSortInPlace(names, 0, names.size() - 1);
                    String tempFile = _tempName + _numChunks + ".txt";
                    CreateRunFile(names,  tempFile);
                    _numChunks++;
                    _tempFiles.add(tempFile);
                    _count = 0;
                    names = new List<Name>(_chunkSize);
                }
            }
        }catch (Exception ex){
            ex.printStackTrace();
        }
    }

    private void CreateRunFile(List<Name> names, String fileName){
        try(BufferedWriter bw = new BufferedWriter(new FileWriter(fileName))){
            for(Name name : names){
                bw.write(name.toString() + "\n");
            }
        }catch (Exception ex){
            throw new RuntimeException(ex);
        }
    }

    //Sanitizes a name removing any special characters and extra spaces
    private String[] SanitizeName(String line){
        line = line.trim(); //trim all spaces from the ends
        line = line.replaceAll("\\s+"," "); //then replace all remaining whitespace with a single space
        line = line.replaceAll("[^a-zA-Z ]",""); //then erase all special characters
        String[] split = line.split(" "); //get the first and last name
        //if we don't have a real name
        if(split.length > 2){
            throw new RuntimeException("The name " + split[0] + " Has too many spaces.");
        }
        else if(split.length < 2){
            throw new RuntimeException("The name " + split[0] + " has no spaces.");
        }
        //this block lowercases the entire string then only capitalizes the first letters
        split[0] = split[0].toLowerCase();
        split[1] = split[1].toLowerCase();
        char firstchar = split[0].charAt(0);
        char secondchar = split[1].charAt(0);
        split[0] = split[0].replaceFirst(String.valueOf(firstchar), String.valueOf(Character.toUpperCase(firstchar)));
        split[1] = split[1].replaceFirst(String.valueOf(secondchar), String.valueOf(Character.toUpperCase(secondchar)));
        return split;
    }

    //insertion sort dedicated to my file tracker
    public static void InsertionSortFT(FileTracker arr[]){
        for(int i = 1; i < arr.length; i++){
            int j = i;
            while(j > 0 && CompareFileTrackers(arr[j], arr[j-1]) < 0){
                FileTracker temp = arr[j];
                arr[j] = arr[j-1];
                arr[j-1] = temp;
                j--;
            }
        }
    }

    //comparison so i can check for null names
    private static int CompareFileTrackers(FileTracker a, FileTracker b){
        if(a.getName() == null) return 1;
        if(b.getName() == null) return -1;
        return a.getName().compareTo(b.getName());
    }

    //class so i can tie names to indexes so when i sort
    //the merge list, i can keep track of which reader to read from
    public class FileTracker{

        int index;
        String name;

        public FileTracker(String name, int index){
            this.name = name;
            this.index = index;
        }

        public String getName(){
            return name;
        }

        public int getIndex(){
            return index;
        }

    }
}
