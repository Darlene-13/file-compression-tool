package io.github.darlene.manager;



import io.github.darlene.core.CompressionStrategy;
import io.github.darlene.core.CompressionFormat;
import io.github.darlene.factory.CompressionStrategyFactory;
import io.github.darlene.exception.CompressionException;
import io.github.darlene.exception.DecompressionException;
import io.github.darlene.factory.FileTypeDetector;

import java.io.IOException;


public class FileCompressionManager {

    private int compressionLevel;
    private CompressionStrategy lastCompressionStrategy;
    private CompressionStrategy lastDecompressionStrategy;

    public FileCompressionManager(int defaultCompressionLevel){
        this.compressionLevel = defaultCompressionLevel;
        this.lastCompressionStrategy = null;
        this.lastDecompressionStrategy = null;
    }

    public boolean compress(String sourceFile, String destFile, CompressionFormat format) throws IOException {
        try {

            CompressionFormat fileFormat = FileTypeDetector.detectFormat(destFile);

            CompressionStrategy strategy = CompressionStrategyFactory.getStrategy(format);
            strategy.compressFile(sourceFile, destFile, compressionLevel);

            this.lastCompressionStrategy = strategy;
            strategy.displayCompressionDetails();
            return strategy.getCompressionSuccessStatus();

        } catch (CompressionException e){
            throw new CompressionException("Compression error occurred in file: \" + name, cause");
        }
    }

    public boolean decompression(String sourceFile, String destFile, CompressionFormat format) throws IOException {
        try{
            CompressionStrategy strategy = CompressionStrategyFactory.getStrategy(format);
            strategy.decompressFile(sourceFile, destFile);
            this.lastDecompressionStrategy = strategy;
            strategy.displayDecompressionDetails();
            return strategy.getDecompressionSuccessStatus();
        }catch (DecompressionException e){
            throw new DecompressionException("Decompression error occured in the file: \" + name, cause");
        }
    }

    public CompressionStrategy getLastCompressionDetails(){
        if (lastCompressionStrategy !=null){
            return lastCompressionStrategy;
        } else {
            return null;
        }
    }

}