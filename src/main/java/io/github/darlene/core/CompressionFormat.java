package io.github.darlene.core;

import java.util.Set;

public enum CompressionFormat {

    ZIP(Set.of(CompressionType.DEFLATE), ".zip", 9),
    TAR(Set.of(), ".tar", 9),
    GZIP(Set.of(CompressionType.DEFLATE), ".gz", 9),
    TAR_GZ(Set.of(CompressionType.DEFLATE), ".tar.gz", 9),
    BZIP2(Set.of(CompressionType.BWT, CompressionType.MTF, CompressionType.HUFFMAN), ".bz2", 9),
    XZ(Set.of(CompressionType.LZMA2), ".xz", 9),
    RAR(Set.of(CompressionType.PPM, CompressionType.LZSS, CompressionType.RANGE), ".rar", 9);


    private final Set<CompressionType> algorithms;
    private final String fileExtension;
    private final int defaultCompressionLevel;



    CompressionFormat (Set<CompressionType> algorithms, String fileExtension, int defaultCompressionLevel){
        this.algorithms = algorithms;
        this.fileExtension = fileExtension;
        this.defaultCompressionLevel = defaultCompressionLevel;
    }

    public Set<CompressionType> getAlgorithms(){
        return algorithms;
    }

    public int getDefaultCompressionLevel() {
        return defaultCompressionLevel;
    }

    public static CompressionFormat getCompressionFormatByExtension(String extension){
        for (CompressionFormat format: CompressionFormat.values()){
            if(format.fileExtension.equalsIgnoreCase(extension)){
                return format;
            }
        }
        return null;
    }
}
