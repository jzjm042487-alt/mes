package com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.utils;

import java.io.UnsupportedEncodingException;
import java.util.Arrays;

public class SM3Utils2 {
    private static final String ENCODING = "UTF-8";
    private static final int BYTE_LENGTH = 64;  // 512 bits
    private static final int HASH_LENGTH = 32;  // 256 bits
    private static final int[] IV = {
            0x7380166f, 0x4914b2b9, 0x172442d7, 0xda8a0600,
            0xa96f30bc, 0x163138aa, 0xe38dee4d, 0xb0fb0e4e
    };

    private static final int[] T_j = new int[64];

    static {
        for (int i = 0; i < 16; i++) {
            T_j[i] = 0x79cc4519;
        }
        for (int i = 16; i < 64; i++) {
            T_j[i] = 0x7a879d8a;
        }
    }

    private static int rotateLeft(int x, int n) {
        return (x << n) | (x >>> (32 - n));
    }

    private static int FF(int x, int y, int z, int j) {
        if (j >= 0 && j <= 15) {
            return x ^ y ^ z;
        } else {
            return (x & y) | (x & z) | (y & z);
        }
    }

    private static int GG(int x, int y, int z, int j) {
        if (j >= 0 && j <= 15) {
            return x ^ y ^ z;
        } else {
            return (x & y) | (~x & z);
        }
    }

    private static int P0(int x) {
        return x ^ rotateLeft(x, 9) ^ rotateLeft(x, 17);
    }

    private static int P1(int x) {
        return x ^ rotateLeft(x, 15) ^ rotateLeft(x, 23);
    }

    public static byte[] hash(byte[] message) {
        int[] V = Arrays.copyOf(IV, IV.length);
        byte[] padded = padding(message);
        int blockCount = padded.length / BYTE_LENGTH;

        for (int i = 0; i < blockCount; i++) {
            byte[] block = Arrays.copyOfRange(padded, i * BYTE_LENGTH, (i + 1) * BYTE_LENGTH);
            V = compress(V, block);
        }

        byte[] result = new byte[HASH_LENGTH];
        for (int i = 0; i < V.length; i++) {
            result[i * 4] = (byte) (V[i] >>> 24);
            result[i * 4 + 1] = (byte) (V[i] >>> 16);
            result[i * 4 + 2] = (byte) (V[i] >>> 8);
            result[i * 4 + 3] = (byte) V[i];
        }
        return result;
    }

    private static int[] compress(int[] V, byte[] B) {
        int[] W = new int[68];
        int[] W1 = new int[64];

        for (int i = 0; i < 16; i++) {
            W[i] = ((B[i * 4] & 0xff) << 24) |
                    ((B[i * 4 + 1] & 0xff) << 16) |
                    ((B[i * 4 + 2] & 0xff) << 8) |
                    (B[i * 4 + 3] & 0xff);
        }

        for (int i = 16; i < 68; i++) {
            W[i] = P1(W[i - 16] ^ W[i - 9] ^ rotateLeft(W[i - 3], 15)) ^
                    rotateLeft(W[i - 13], 7) ^ W[i - 6];
        }

        for (int i = 0; i < 64; i++) {
            W1[i] = W[i] ^ W[i + 4];
        }

        int A = V[0];
        int B_ = V[1];
        int C = V[2];
        int D = V[3];
        int E = V[4];
        int F = V[5];
        int G = V[6];
        int H = V[7];

        for (int j = 0; j < 64; j++) {
            int SS1 = rotateLeft((rotateLeft(A, 12) + E + rotateLeft(T_j[j], j)) & 0xffffffff, 7);
            int SS2 = SS1 ^ rotateLeft(A, 12);
            int TT1 = (FF(A, B_, C, j) + D + SS2 + W1[j]) & 0xffffffff;
            int TT2 = (GG(E, F, G, j) + H + SS1 + W[j]) & 0xffffffff;

            D = C;
            C = rotateLeft(B_, 9);
            B_ = A;
            A = TT1;
            H = G;
            G = rotateLeft(F, 19);
            F = E;
            E = P0(TT2);
        }

        return new int[]{
                A ^ V[0], B_ ^ V[1], C ^ V[2], D ^ V[3],
                E ^ V[4], F ^ V[5], G ^ V[6], H ^ V[7]
        };
    }

    private static byte[] padding(byte[] message) {
        int mLen = message.length;
        long bitLen = mLen * 8L;

        int k = (448 - (mLen * 8 + 1)) % 512;
        if (k < 0) k += 512;

        int totalLen = mLen + 1 + k / 8 + 8;
        byte[] padded = Arrays.copyOf(message, totalLen);
        padded[mLen] = (byte) 0x80;

        for (int i = 0; i < 8; i++) {
            padded[totalLen - 8 + i] = (byte) ((bitLen >>> (56 - 8 * i)) & 0xff);
        }

        return padded;
    }

    // 可选：十六进制输出
    public static String toHexString(byte[] hash) {
        StringBuilder sb = new StringBuilder();
        for (byte b : hash) {
            sb.append(String.format("%02x", b & 0xff));
        }
        return sb.toString();
    }


    /**
     * sm3算法加密
     * @explain
     * @param paramStr 待加密字符串
     * @return 返回加密后，固定长度=32的16进制字符串
     */
    public static String encrypt(String paramStr){
        // 将返回的hash值转换成16进制字符串
        String resultHexString = "";
        try {
            // 将字符串转换成byte数组
            byte[] srcData = paramStr.getBytes(ENCODING);
            // 调用hash()
            byte[] resultHash = hash(srcData);
            // 将返回的hash值转换成16进制字符串
            resultHexString = toHexString(resultHash);
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
        }
        return resultHexString;
    }

}

