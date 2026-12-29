package io.github.darlene.core;


public interface CompressionStrategy {

    public void compressFile(String sourceFilePath, String destinationFilePath, int compressionLevel);

    public boolean getCompressionSuccessStatus();

    public double getCompressionRatio();

    public long getCompressionTime();

    public long getOriginalFileSize();

    public long getCompressedFileSize();

    public void displayCompressionDetails();

    public void decompressFile(String sourceFilePath, String destinationFilePath);

    public boolean getDecompressionSuccessStatus();

    public void displayDecompressionDetails();
}
