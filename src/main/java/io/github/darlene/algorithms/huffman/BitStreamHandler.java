package io.github.darlene.algorithms.huffman;

import java.util.ArrayList;

public class BitStreamHandler {

    String bitString;
    private int paddingNeeded;

    public BitStreamHandler(String bitString){
        this.bitString = bitString;
    }


    public byte[] stringToBitArray(String bitString){
        if (bitString == null || bitString.isEmpty()){
            return new byte[0];
        }

        ArrayList<Byte> byteList = new ArrayList<>();

        int remainder = bitString.length() % 8;
        this.paddingNeeded = 0;
        if(remainder != 0){
            this.paddingNeeded = 8 - remainder;
        }

        bitString = bitString + "0".repeat(paddingNeeded);

        for (int i = 0; i < bitString.length(); i+=8 ){
            String eightBits = bitString.substring(i,i+8);
            int byteValue = Integer.parseInt(eightBits,2);
            byteList.add((byte) byteValue);
        }

        byte[] result = new byte[byteList.size()];
        for (int i = 0; i < byteList.size(); i++){
            result[i] = byteList.get(i);
        }

        return result;

    }


    public String bitArrayToString(byte[] data, int paddingToRemove){
        if(data == null){
            return "";
        }

        StringBuilder sb = new StringBuilder();
        for (byte b: data){
            String bits = String.format("%8s", Integer.toBinaryString(b & 0xFF)).replace(' ', '0');
            sb.append(bits);
        }

        String result = sb.toString();

        if (paddingToRemove > 0){
            result = result.substring(0, result.length() - paddingNeeded);
        }
        return result;

    }

    public int getPaddingInfo(){
        return paddingNeeded;
    }

}
