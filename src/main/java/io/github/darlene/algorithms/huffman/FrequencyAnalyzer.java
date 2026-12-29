
package io.github.darlene.algorithms.huffman;

import java.util.HashMap;
import java.util.Map;


public class FrequencyAnalyzer {

    Map<Byte, Integer> frequencyTable;

    public FrequencyAnalyzer(byte[] data){
        this.frequencyTable = new HashMap<>();
        analyze(data);
    }

    public void analyze(byte[] data){
        for (byte b: data){
            if (frequencyTable.containsKey(b)){
                frequencyTable.put(b, frequencyTable.get(b) +1);
            } else{
                frequencyTable.put(b, 1 );
            }
        }
    }

    public Map<Byte, Integer> getFrequencyTable(){
        return frequencyTable;
    }
}


