package br.com.dio.exepition;

public class EmptyStorageExeption extends RuntimeException{
    public EmptyStorageExeption(String message){
        super(message);
    }
}
