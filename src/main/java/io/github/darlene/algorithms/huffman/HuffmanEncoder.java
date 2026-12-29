package io.github.darlene.algorithms.huffman;

import java.util.HashMap;
import java.util.Map;

public class HuffmanEncoder {
    private HuffmanNode root;
    Map<Byte, String> codingTable;

    public HuffmanEncoder(HuffmanTree tree){
        this.root = tree.getRoot();
        this.codingTable = new HashMap<>();
        generateCodes();
    }
    public void generateCodes(){
        buildCodingTable(this.root,"");
    }

    public void buildCodingTable(HuffmanNode node, String code){
        if (node == null){
            return;
        }
        if (node.isLeaf()){
            codingTable.put(node.getSymbol(), code);
            return;
        }
        buildCodingTable(node.getLeft(), code + "0");
        buildCodingTable(node.getRight(), code + "1");


    }
    public String getCode(byte symbol){
        return codingTable.get(symbol);
    }

    public String encode(byte[] fileData){
        StringBuilder sb = new StringBuilder();
        for (byte symbol: fileData){
            String code = codingTable.get(symbol);
            sb.append(code);
        }

        return sb.toString();

    }

}
