// Problem: CSES 1646
// https://cses.fi/problemset/task/1646
import java.io.BufferedReader;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {
    static BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));
    static final int BUF_SIZE = 1 << 16;
    static final DataInputStream in = new DataInputStream(System.in);
    static final byte[] buf = new byte[BUF_SIZE];
    static int bufLen = 0, bufPtr = 0;

    private static int readByte() throws IOException {
        if (bufPtr == bufLen) {
            bufLen = in.read(buf, 0, BUF_SIZE);
            bufPtr = 0;
            if (bufLen <= 0) return -1;
        }
        return buf[bufPtr++];
    }

    private static long readLong() throws IOException {
        int c = readByte();
        while (c != '-' && (c < '0' || c > '9')) c = readByte();
        boolean neg = false;
        if (c == '-') { neg = true; c = readByte(); }
        long res = 0;
        while (c >= '0' && c <= '9') {
            res = res * 10 + (c - '0');
            c = readByte();
        }
        return neg ? -res : res;
    }

    private static int readInt() throws IOException {
        return (int) readLong();
    }

    public static void main(String[] args) throws IOException {
        int n = (int) readLong();
        int q = (int) readLong();

        long[] prefixSum = new long[n + 1];
        prefixSum[0] = 0;

        for (int i = 1 ; i < prefixSum.length; ++i) {
            prefixSum[i] = prefixSum[i - 1] + readLong();
        }


        StringBuilder sb = new StringBuilder();
        for (int i = 0 ; i < q; ++i) {
            int a = readInt();
            int b = readInt();
            sb.append(prefixSum[b] - prefixSum[a-1]).append("\n");
        }
        System.out.print(sb.toString());
    }


}
