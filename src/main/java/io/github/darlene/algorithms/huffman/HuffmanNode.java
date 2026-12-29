package io.github.darlene.algorithms.huffman;


public class HuffmanNode {
    private byte symbol;
    private int frequency;
    private HuffmanNode left;
    private HuffmanNode right;



    public HuffmanNode(byte symbol, int frequency){
        this.symbol = symbol;
        this.frequency = frequency;
        this.left = null;
        this.right = null;
    }

    public HuffmanNode (HuffmanNode left, HuffmanNode right){
        this.left = left;
        this.right = right;
        this.frequency = left.getFrequency() + right.getFrequency();
    }

    public byte getSymbol(){
        return symbol;
    }
    public int getFrequency(){
        return frequency;
    }
    public HuffmanNode getLeft(){
        return left;
    }
    public HuffmanNode getRight(){
        return right;
    }

    public void setLeft(HuffmanNode left){
        this.left = left;
    }
    public void setRight(HuffmanNode right){
        this.right = right;
    }

    public boolean isLeaf(){
        return this.left == null && this.right == null;
    }

    @Override
    public String toString(){
        return "Symbol: " + symbol + "Frequency: " + frequency;
    }

    public static class HuffmanNodeComparator implements java.util.Comparator<HuffmanNode>{
        @Override
        public int compare(HuffmanNode node1, HuffmanNode node2){
            return Integer.compare(node1.getFrequency(), node2.getFrequency());
        }
    }

}
