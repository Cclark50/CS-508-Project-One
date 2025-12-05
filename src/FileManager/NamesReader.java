package FileManager;
import FileManager.Utilities.List;
import FileManager.Utilities.HashTable;
import java.io.BufferedReader;
import java.io.FileReader;

public class NamesReader implements AutoCloseable{

    private String _fileName;
    private List<Name> _names;

    public NamesReader(String fileName){
        _fileName = fileName;
    }

    public List<Name> ReadFile(){
        HashTable<Name> names = new HashTable<Name>(10005);

        try(BufferedReader br = new BufferedReader(new FileReader(_fileName))){
            String line;
            String[] split;
            while((line = br.readLine()) != null){
                line = line.trim();
                line = line.replaceAll("\\s+"," ");
                line = line.replaceAll("[^a-zA-Z ]","");
                split = line.split(" ");
                if(split.length > 2){
                    throw new RuntimeException("The name " + split[0] + " Has too many spaces.");
                }
                else if(split.length < 2){
                    throw new RuntimeException("The name " + split[0] + " has no spaces.");
                }
                split[0] = split[0].toLowerCase();
                split[1] = split[1].toLowerCase();
                char firstchar = split[0].charAt(0);
                char secondchar = split[1].charAt(0);
                split[0] = split[0].replaceFirst(String.valueOf(firstchar), String.valueOf(Character.toUpperCase(firstchar)));
                split[1] = split[1].replaceFirst(String.valueOf(secondchar), String.valueOf(Character.toUpperCase(secondchar)));
                names.add(new Name(split[0], split[1]));
            }
        }catch(Exception ex){
            throw new RuntimeException(ex);
        }

        List<Name> namesList = new List<Name>((Name[])names.ToArray(Name.class));
        _names = namesList;
        return namesList;
    }

    @Override
    public void close() throws Exception {

    }
}
