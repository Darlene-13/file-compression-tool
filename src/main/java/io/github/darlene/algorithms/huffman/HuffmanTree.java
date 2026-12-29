package io.github.darlene.algorithms.huffman;

import io.github.darlene.algorithms.huffman.HuffmanNode;

import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;

public class HuffmanTree {

    private HuffmanNode root;
    private Map<Byte, Integer> frequencies;

    public HuffmanTree(){
        this.frequencies = new HashMap<>();
        this.root = null;
    }
    public HuffmanTree(Map<Byte, Integer> frequencies){
        this.frequencies = frequencies;
        this.root = null;
        buildTree();
    }

    public HuffmanNode getRoot(){
        return this.root;
    }
    public void setRoot(HuffmanNode root){
        this.root = root;
    }

    public Map<Byte, Integer> getFrequencies(){
        return this.frequencies;
    }

    public void buildTree(){
        if(frequencies == null || frequencies.isEmpty()){
            root = new HuffmanNode((byte)0,0);
            return;
        }

        if( frequencies.size() == 1){
            byte singleByte = frequencies.keySet().iterator().next();
            int frequency = frequencies.get(singleByte);
            HuffmanNode leafNode = new HuffmanNode(singleByte,frequency);
            HuffmanNode dummyNode = new HuffmanNode((byte)0,0);
            root = new HuffmanNode(leafNode, dummyNode);
            return;

        }

        PriorityQueue<HuffmanNode> queue = new PriorityQueue<>((n1, n2) ->
        Integer.compare(n1.getFrequency(), n2.getFrequency()));


        for (Map.Entry<Byte, Integer> entry: frequencies.entrySet()){
            HuffmanNode node = new HuffmanNode(entry.getKey(), entry.getValue());
            queue.add(node);
        }

        while (queue.size() > 1){
            HuffmanNode left = queue.poll();
            HuffmanNode right = queue.poll();
            HuffmanNode parent = new HuffmanNode(left, right);
            queue.add(parent);
        }
        root = queue.poll();

    }
}
