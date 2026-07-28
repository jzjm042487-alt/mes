package com.wechatpay.util;

import com.google.gson.*;
import org.apache.commons.codec.binary.Base64;
import org.apache.http.HttpResponse;
import org.apache.http.client.HttpClient;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.util.EntityUtils;

import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.security.*;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.security.spec.PKCS8EncodedKeySpec;
import java.util.Properties;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class WeChatPayV3Validator {

    private static final ConcurrentHashMap<String, CachedCertificate> CERT_CACHE = new ConcurrentHashMap<>();
    private static final Properties config = loadConfig();

    private static class CachedCertificate {
        PublicKey publicKey;
        long expireTimestamp;

        CachedCertificate(PublicKey publicKey, long expireTimestamp) {
            this.publicKey = publicKey;
            this.expireTimestamp = expireTimestamp;
        }
    }

    public static boolean verify(String body, String signature, String serialNo, String timestamp, String nonce) {
        try {
            if (!isCertValid(serialNo)) {
                refreshCertificates();
            }
            String signMessage = buildSignMessage(timestamp, nonce, body);
            PublicKey publicKey = CERT_CACHE.get(serialNo).publicKey;
            return verifySignature(signMessage, signature, publicKey);
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    private static String buildSignMessage(String timestamp, String nonce, String body) {
        return timestamp + "\n" + nonce + "\n" + body + "\n";
    }

    private static boolean verifySignature(String message, String signature, PublicKey publicKey) throws Exception {
        Signature verifier = Signature.getInstance("SHA256withRSA");
        verifier.initVerify(publicKey);
        verifier.update(message.getBytes(StandardCharsets.UTF_8));
        return verifier.verify(Base64.decodeBase64(signature));
    }

    private static boolean isCertValid(String serialNo) {
        CachedCertificate cert = CERT_CACHE.get(serialNo);
        if (cert == null) return false;
        return System.currentTimeMillis() / 1000 < (cert.expireTimestamp - 300);
    }

    private static synchronized void refreshCertificates() throws Exception {
        String url = "https://api.mch.weixin.qq.com/v3/certificates";
        String authHeader = buildAuthHeader("GET", url);

        HttpClient client = HttpClients.createDefault();
        HttpGet request = new HttpGet(url);
        request.addHeader("Authorization", authHeader);
        request.addHeader("Accept", "application/json");

        HttpResponse response = client.execute(request);
        String json = EntityUtils.toString(response.getEntity());
        processCertResponse(json);
    }

    private static void processCertResponse(String json) {
        JsonObject jsonObject = JsonParser.parseString(json).getAsJsonObject();
        JsonArray data = jsonObject.getAsJsonArray("data");
        data.forEach(item -> {
            JsonObject certData = item.getAsJsonObject();
            String serialNo = certData.get("serial_no").getAsString();
            JsonObject encryptCert = certData.getAsJsonObject("encrypt_certificate");

            try {
                PublicKey publicKey = decryptCertificate(
                        encryptCert.get("ciphertext").getAsString(),
                        encryptCert.get("nonce").getAsString(),
                        encryptCert.get("associated_data").getAsString()
                );
                CERT_CACHE.put(serialNo, new CachedCertificate(publicKey, System.currentTimeMillis() / 1000 + 86400));
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    private static PublicKey decryptCertificate(String ciphertext, String nonce, String associatedData) throws Exception {
        byte[] decrypted = decryptAesGcm(
                Base64.decodeBase64(ciphertext),
                nonce.getBytes(StandardCharsets.UTF_8),
                associatedData.getBytes(StandardCharsets.UTF_8)
        );
        String pem = new String(decrypted)
                .replace("-----BEGIN CERTIFICATE-----", "")
                .replace("-----END CERTIFICATE-----", "")
                .replaceAll("\\s", "");
        return getPublicKeyFromPem(pem);
    }

    private static PublicKey getPublicKeyFromPem(String pem) throws CertificateException {
        byte[] certBytes = Base64.decodeBase64(pem);
        CertificateFactory cf = CertificateFactory.getInstance("X.509");
        X509Certificate cert = (X509Certificate) cf.generateCertificate(new ByteArrayInputStream(certBytes));
        return cert.getPublicKey();
    }

    private static byte[] decryptAesGcm(byte[] ciphertext, byte[] nonce, byte[] associatedData) throws Exception {
        SecretKeySpec keySpec = new SecretKeySpec(config.getProperty("api_v3_key").getBytes(), "AES");
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        cipher.init(Cipher.DECRYPT_MODE, keySpec, new GCMParameterSpec(128, nonce));
        cipher.updateAAD(associatedData);
        return cipher.doFinal(ciphertext);
    }

    private static String buildAuthHeader(String method, String url) throws Exception {
        String nonce = UUID.randomUUID().toString().replace("-", "");
        long timestamp = System.currentTimeMillis() / 1000;
        String signature = signRequest(method, url, timestamp, nonce);
        return String.format(
                "WECHATPAY2-SHA256-RSA2048 mchid=\"%s\",nonce_str=\"%s\",timestamp=\"%d\",serial_no=\"%s\",signature=\"%s\"",
                config.getProperty("merchant_id"), nonce, timestamp, config.getProperty("merchant_serial_no"), signature
        );
    }

    private static String signRequest(String method, String url, long timestamp, String nonce) throws Exception {
        String message = method + "\n" + url + "\n" + timestamp + "\n" + nonce + "\n\n";
        PrivateKey privateKey = PemUtils.loadPrivateKey(config.getProperty("private_key_path"));
        Signature signer = Signature.getInstance("SHA256withRSA");
        signer.initSign(privateKey);
        signer.update(message.getBytes(StandardCharsets.UTF_8));
        return Base64.encodeBase64String(signer.sign());
    }

    private static Properties loadConfig() {
        Properties props = new Properties();
        try (InputStream is = WeChatPayV3Validator.class.getResourceAsStream("/config.properties")) {
            props.load(is);
        } catch (IOException e) {
            throw new RuntimeException("加载配置文件失败", e);
        }
        return props;
    }
}