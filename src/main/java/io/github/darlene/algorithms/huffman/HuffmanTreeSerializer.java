package io.github.darlene.algorithms.huffman;

import java.io.DataOutputStream;
import java.io.DataInputStream;
import java.io.IOException;

public class HuffmanTreeSerializer {

    public void serializeTree(HuffmanNode node, DataOutputStream out) throws IOException {
        if (node.isLeaf()){
            out.writeByte(1);
            out.writeByte(node.getSymbol());
        } else {
            out.writeByte(0);
            serializeTree(node.getLeft(), out);
            serializeTree(node.getRight(), out);
        }
    }

    public HuffmanNode deserializeTree(DataInputStream in) throws IOException {
        byte isLeaf;
        try {
            isLeaf = in.readByte();
        } catch (IOException e) {
            throw new IOException("Unexpected end of the stream");
        }
        if (isLeaf == 1) {
            byte symbol = in.readByte();
            return new HuffmanNode(symbol, 0);
        } else {
            HuffmanNode left = deserializeTree(in);
            HuffmanNode right = deserializeTree(in);
            return new HuffmanNode(left, right);
        }
    }
}
