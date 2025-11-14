package com.example.RE3.blockchain;

import org.web3j.protocol.Web3j;
import org.web3j.protocol.http.HttpService;
import org.web3j.crypto.Credentials;
import org.web3j.tx.gas.DefaultGasProvider;
import org.web3j.tx.gas.ContractGasProvider;
import org.web3j.protocol.core.methods.response.Web3ClientVersion;

public class BlockchainConnector {

    private static final String GANACHE_URL = "http://127.0.0.1:7545"; // Local blockchain
    private Web3j web3j;
    private Credentials credentials;
    private ContractGasProvider gasProvider;

    public BlockchainConnector(String privateKeyHex) {
        try {
            web3j = Web3j.build(new HttpService(GANACHE_URL));

            // Load your wallet (private key from your Wallet.java)
            credentials = Credentials.create(privateKeyHex);

            // Optional: check network connection
            Web3ClientVersion clientVersion = web3j.web3ClientVersion().send();
            System.out.println("✅ Connected to: " + clientVersion.getWeb3ClientVersion());

            gasProvider = new DefaultGasProvider();

            System.out.println("🔑 Wallet loaded: " + credentials.getAddress());
        } catch (Exception e) {
            throw new RuntimeException("Error connecting to Ganache", e);
        }
    }

    public Web3j getWeb3j() {
        return web3j;
    }

    public Credentials getCredentials() {
        return credentials;
    }

    public ContractGasProvider getGasProvider() {
        return gasProvider;
    }
}
