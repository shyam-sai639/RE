package com.example.RE3.wallet;

import org.bouncycastle.jcajce.provider.digest.Keccak;
import org.bouncycastle.jce.ECNamedCurveTable;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import org.bouncycastle.jce.spec.ECParameterSpec;

import java.math.BigInteger;
import java.security.*;
import java.security.spec.ECGenParameterSpec;

//Ethereum compatable including secp256k1 which makes it compatable with ethereum network
public class Wallet {

    private PrivateKey privateKey;
    private PublicKey publicKey;

    static {
        // Register BouncyCastle as a security provider
        Security.addProvider(new BouncyCastleProvider());
    }

    public Wallet() {
        try {
            // Generate secp256k1 key pair (Ethereum standard)
            KeyPairGenerator keyGen = KeyPairGenerator.getInstance("EC", "BC");
            ECParameterSpec ecSpec = ECNamedCurveTable.getParameterSpec("secp256k1");
            keyGen.initialize(ecSpec, new SecureRandom());

            KeyPair keyPair = keyGen.generateKeyPair();
            this.privateKey = keyPair.getPrivate();
            this.publicKey = keyPair.getPublic();

        } catch (Exception e) {
            throw new RuntimeException("Error generating Ethereum-compatible wallet keys", e);
        }
    }

    public String getPrivateKeyHex() {
        return null;
    }

    public String getPublicKeyHex() {
        return bytesToHex(publicKey.getEncoded());
    }

    public String getAddress() {
        try {
            // Use Keccak-256 hashing
            Keccak.Digest256 keccak = new Keccak.Digest256();
            byte[] pubKeyBytes = publicKey.getEncoded();
            byte[] hash = keccak.digest(pubKeyBytes);

            // Take the last 20 bytes for the address
            byte[] addressBytes = new byte[20];
            System.arraycopy(hash, hash.length - 20, addressBytes, 0, 20);

            return "0x" + bytesToHex(addressBytes);
        } catch (Exception e) {
            throw new RuntimeException("Error generating Ethereum wallet address", e);
        }
    }

    private static String bytesToHex(byte[] bytes) {
        StringBuilder sb = new StringBuilder();
        for (byte b : bytes) {
            sb.append(String.format("%02x", b));
        }
        return sb.toString();
    }

    // Optional: print wallet info for testing
    public void printWalletInfo() {
        System.out.println("------------------------------------------------");
        System.out.println("🔐 Ethereum-Compatible Wallet Generated:");
        System.out.println("Private Key (HEX): " + getPrivateKeyHex());
        System.out.println("Public Key (HEX):  " + getPublicKeyHex());
        System.out.println("Wallet Address:    " + getAddress());
        System.out.println("------------------------------------------------");
    }

    public static void main(String[] args) {
        Wallet wallet = new Wallet();
        wallet.printWalletInfo();
    }
}
