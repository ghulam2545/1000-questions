package oop;

/*
Write a Java program to create an interface Encryptable with methods encrypt (String data) and decrypt (String encryptedData) that define encryption and decryption operations. Create two classes AES and RSA that implement the Encryptable interface and provide their own encryption and decryption algorithms.
*/

import java.util.Collections;

public class Question015 {
    public static void main(String[] args) {
        Encryptable aes = new AESAlgo();
        String encrypted = aes.encrypt("some message for AES");
        String out = aes.decrypt(encrypted);
        System.out.println(out);

        Encryptable rsa = new RSAAlgo();
        String encrypted1 = rsa.encrypt("some message for RSA");
        String out1 = rsa.decrypt(encrypted1);
        System.out.println(out1);
    }
}

interface Encryptable {
    String encrypt(String data);

    String decrypt(String encryptedData);

    default String reverse(String string) {
        return new StringBuilder(string).reverse().toString();
    }
}

final class AESAlgo implements Encryptable {
    @Override
    public String encrypt(String data) {
        return reverse(data); // actual logic
    }

    @Override
    public String decrypt(String encryptedData) {
        return reverse(encryptedData); // actual logic
    }
}

final class RSAAlgo implements Encryptable {
    @Override
    public String encrypt(String data) {
        return reverse(data); // actual logic
    }

    @Override
    public String decrypt(String encryptedData) {
        return reverse(encryptedData); // actual logic
    }
}