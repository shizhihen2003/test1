package com.facebook.imageutils;

import defpackage.c9;
import defpackage.fi2;
import defpackage.gt0;
import defpackage.mj1;
import defpackage.rt0;
import java.io.IOException;
import java.io.InputStream;
import java.util.Collection;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class WebpUtil {
    public static final WebpUtil INSTANCE = new WebpUtil();
    private static final String VP8L_HEADER = "VP8L";
    private static final String VP8X_HEADER = "VP8X";
    private static final String VP8_HEADER = "VP8 ";

    private WebpUtil() {
    }

    private final boolean compare(byte[] bArr, String str) {
        if (bArr.length != str.length()) {
            return false;
        }
        Iterable iterableR = c9.r(bArr);
        if (!(iterableR instanceof Collection) || !((Collection) iterableR).isEmpty()) {
            Iterator it = iterableR.iterator();
            while (it.hasNext()) {
                int iA = ((gt0) it).a();
                if (((byte) str.charAt(iA)) != bArr[iA]) {
                    return false;
                }
            }
        }
        return true;
    }

    public static final int get2BytesAsInt(InputStream inputStream) throws IOException {
        rt0.f(inputStream, "stream");
        WebpUtil webpUtil = INSTANCE;
        return (webpUtil.getNextByteAsInt(inputStream) << 8) | webpUtil.getNextByteAsInt(inputStream);
    }

    private final String getHeader(byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        for (byte b : bArr) {
            sb.append((char) (fi2.a(b) & 65535));
        }
        String string = sb.toString();
        rt0.e(string, "str.toString()");
        return string;
    }

    private final int getInt(InputStream inputStream) throws IOException {
        int nextByteAsInt = getNextByteAsInt(inputStream);
        int nextByteAsInt2 = getNextByteAsInt(inputStream);
        return (getNextByteAsInt(inputStream) << 24) | (getNextByteAsInt(inputStream) << 16) | (nextByteAsInt2 << 8) | nextByteAsInt;
    }

    private final int getNextByteAsInt(InputStream inputStream) throws IOException {
        return inputStream.read() & JfifUtil.MARKER_FIRST_BYTE;
    }

    public static final mj1 getSize(InputStream inputStream) {
        WebpUtil webpUtil;
        rt0.f(inputStream, "stream");
        byte[] bArr = new byte[4];
        try {
            try {
                try {
                    inputStream.read(bArr);
                    webpUtil = INSTANCE;
                } finally {
                    try {
                        inputStream.close();
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                }
            } catch (IOException e2) {
                e2.printStackTrace();
                inputStream.close();
            }
        } catch (IOException e3) {
            e3.printStackTrace();
        }
        if (!webpUtil.compare(bArr, "RIFF")) {
            return null;
        }
        webpUtil.getInt(inputStream);
        inputStream.read(bArr);
        if (!webpUtil.compare(bArr, "WEBP")) {
            try {
                inputStream.close();
            } catch (IOException e4) {
                e4.printStackTrace();
            }
            return null;
        }
        inputStream.read(bArr);
        String header = webpUtil.getHeader(bArr);
        int iHashCode = header.hashCode();
        if (iHashCode != 2640674) {
            if (iHashCode != 2640718) {
                if (iHashCode == 2640730 && header.equals(VP8X_HEADER)) {
                    mj1 vP8XDimension = webpUtil.getVP8XDimension(inputStream);
                    try {
                        inputStream.close();
                    } catch (IOException e5) {
                        e5.printStackTrace();
                    }
                    return vP8XDimension;
                }
            } else if (header.equals(VP8L_HEADER)) {
                mj1 vP8LDimension = webpUtil.getVP8LDimension(inputStream);
                try {
                    inputStream.close();
                } catch (IOException e6) {
                    e6.printStackTrace();
                }
                return vP8LDimension;
            }
        } else if (header.equals(VP8_HEADER)) {
            mj1 vP8Dimension = webpUtil.getVP8Dimension(inputStream);
            try {
                inputStream.close();
            } catch (IOException e7) {
                e7.printStackTrace();
            }
            return vP8Dimension;
        }
        inputStream.close();
        return null;
    }

    private final mj1 getVP8Dimension(InputStream inputStream) throws IOException {
        inputStream.skip(7L);
        int nextByteAsInt = getNextByteAsInt(inputStream);
        int nextByteAsInt2 = getNextByteAsInt(inputStream);
        int nextByteAsInt3 = getNextByteAsInt(inputStream);
        if (nextByteAsInt == 157 && nextByteAsInt2 == 1 && nextByteAsInt3 == 42) {
            return new mj1(Integer.valueOf(get2BytesAsInt(inputStream)), Integer.valueOf(get2BytesAsInt(inputStream)));
        }
        return null;
    }

    private final mj1 getVP8LDimension(InputStream inputStream) throws IOException {
        getInt(inputStream);
        if (getNextByteAsInt(inputStream) != 47) {
            return null;
        }
        int i = inputStream.read() & JfifUtil.MARKER_FIRST_BYTE;
        int i2 = inputStream.read();
        return new mj1(Integer.valueOf((i | ((i2 & 63) << 8)) + 1), Integer.valueOf((((inputStream.read() & 15) << 10) | ((inputStream.read() & JfifUtil.MARKER_FIRST_BYTE) << 2) | ((i2 & JfifUtil.MARKER_SOFn) >> 6)) + 1));
    }

    private final mj1 getVP8XDimension(InputStream inputStream) throws IOException {
        inputStream.skip(8L);
        return new mj1(Integer.valueOf(read3Bytes(inputStream) + 1), Integer.valueOf(read3Bytes(inputStream) + 1));
    }

    private final int read3Bytes(InputStream inputStream) throws IOException {
        return (getNextByteAsInt(inputStream) << 16) | (getNextByteAsInt(inputStream) << 8) | getNextByteAsInt(inputStream);
    }
}
