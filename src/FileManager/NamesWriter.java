package FileManager;
import FileManager.Utilities.List;

import java.io.BufferedWriter;
import java.io.FileWriter;

public class NamesWriter {

    private String _fileName;
    private List<Name> _names;

    public NamesWriter(String fileName, List<Name> names) {
        this._fileName = fileName;
        this._names = names;
    }

    public void WriteFile(){
        try(BufferedWriter bw = new BufferedWriter(new FileWriter(_fileName))){
            bw.write("First Name,Last Name\n");
            for(Name name : _names){
                bw.write(name + "\n");
            }
        }catch (Exception ex){
            throw new RuntimeException(ex);
        }
    }

}
