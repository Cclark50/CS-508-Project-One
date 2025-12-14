package FileManager;
import FileManager.Utilities.List;
import FileManager.Utilities.HashTable;
import FileManager.Utilities.NameMinHeap;
//Necessary because reading from files in java without a library requires
//A lot more work that would be reasonably required for this project
import java.io.BufferedReader;
import java.io.FileReader;

public class NamesReader implements AutoCloseable{

    private String _fileName;
    private List<Name> _names;
    private NameMinHeap _minHeap;
    private int numNamesBefore;


    public NamesReader(String fileName){
        numNamesBefore = 0;
        _fileName = fileName;
    }

    public NameMinHeap ReadFileHeap(){
        NameMinHeap names = new NameMinHeap();
        int count = 0;

        //buffered reader because it's near impossible to realistically implement my own reading and writing from files without using java libraries
        try(BufferedReader br = new BufferedReader(new FileReader(_fileName))){
            String line;
            String[] split;
            while((line = br.readLine()) != null){
                numNamesBefore++;
                line = line.trim(); //trim all spaces from the ends
                line = line.replaceAll("\\s+"," "); //then replace all remaining whitespace with a single space
                line = line.replaceAll("[^a-zA-Z ]",""); //then erase all special characters
                split = line.split(" "); //get the first and last name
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
                //add to the hashtable
                names.Add(new Name(split[0], split[1]));
            }
        }catch(Exception ex){
            throw new RuntimeException(ex);
        }
        _minHeap = names;
        names.BuildMinHeap();
        return names;
    }

    public List<Name> ReadFile(){
        //Hashtable so we can insert and compare at near O(1) speed
        //because I use chaining we only need to check about 1-3~ entries per insert
        HashTable<Name> names = new HashTable<Name>(10005);

        //buffered reader because it's near impossible to realistically implement my own reading and writing from files without using java libraries
        try(BufferedReader br = new BufferedReader(new FileReader(_fileName))){
            String line;
            String[] split;
            while((line = br.readLine()) != null){
                numNamesBefore++;
                line = line.trim(); //trim all spaces from the ends
                line = line.replaceAll("\\s+"," "); //then replace all remaining whitespace with a single space
                line = line.replaceAll("[^a-zA-Z ]",""); //then erase all special characters
                split = line.split(" "); //get the first and last name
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
                //add to the hashtable
                names.add(new Name(split[0], split[1]));
            }
        }catch(Exception ex){
            throw new RuntimeException(ex);
        }

        //create new name, set it to the internal name then return it
        List<Name> namesList = new List<Name>((Name[])names.ToArray(Name.class));
        _names = namesList;
        return namesList;
    }

    //This is needed so we can use autocloseable so i can use this class in a try with resources block
    @Override
    public void close() throws Exception {

    }

    public int GetNamesBefore() { return numNamesBefore;}
}
