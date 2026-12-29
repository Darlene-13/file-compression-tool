package io.github.darlene.exception;

public class FileNotFoundException extends RuntimeException {

    public FileNotFoundException(String name){
        super("File not found:" + name);
    }

    public FileNotFoundException(String name , Throwable cause){
        super("File not found: " + name, cause);
    }

}
