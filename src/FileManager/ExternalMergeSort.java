package FileManager;
import FileManager.Utilities.*;

import java.io.BufferedWriter;
import java.io.FileWriter;

public class ExternalMergeSort {

    private int _chunkSize = 1000;
    private int _count = 0;
    private int _currChunk = 0;
    private int _numChunks;
    private int runCounter = 0;

    private String _inputFile;
    private String _outputFile;
    private String _tempFile;

    public ExternalMergeSort(String _inputFile, String _outputFile){
        this._inputFile = _inputFile;
        this._outputFile = _outputFile;
    }

    public ExternalMergeSort(String _inputFile, String _outputFile, int _chunkSize){
        this._inputFile = _inputFile;
        this._outputFile = _outputFile;
        this._chunkSize = _chunkSize;
    }

    public void Run(){

    }

    private void CreateSortedRuns(){

    }

    private void CreateRunFile(List<Name> names){
        try(BufferedWriter bw = new BufferedWriter(new FileWriter(_outputFile))){

        }catch (Exception ex){
            throw new RuntimeException(ex);
        }
    }
}
