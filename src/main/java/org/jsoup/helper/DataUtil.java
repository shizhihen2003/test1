package org.jsoup.helper;

import com.facebook.common.util.UriUtil;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.IllegalCharsetNameException;
import java.util.Locale;
import java.util.Random;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.apache.commons.codec.CharEncoding;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.nodes.XmlDeclaration;
import org.jsoup.parser.Parser;

/* loaded from: classes3.dex */
public final class DataUtil {
    static final int boundaryLength = 32;
    private static final int bufferSize = 60000;
    static final String defaultCharset = "UTF-8";
    private static final Pattern charsetPattern = Pattern.compile("(?i)\\bcharset=\\s*(?:\"|')?([^\\s,;\"']*)");
    private static final char[] mimeBoundaryChars = "-_1234567890abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ".toCharArray();

    private DataUtil() {
    }

    public static void crossStreams(InputStream inputStream, OutputStream outputStream) throws IOException {
        byte[] bArr = new byte[bufferSize];
        while (true) {
            int i = inputStream.read(bArr);
            if (i == -1) {
                return;
            } else {
                outputStream.write(bArr, 0, i);
            }
        }
    }

    private static String detectCharsetFromBom(ByteBuffer byteBuffer, String str) {
        byteBuffer.mark();
        byte[] bArr = new byte[4];
        if (byteBuffer.remaining() >= 4) {
            byteBuffer.get(bArr);
            byteBuffer.rewind();
        }
        byte b = bArr[0];
        if ((b == 0 && bArr[1] == 0 && bArr[2] == -2 && bArr[3] == -1) || (b == -1 && bArr[1] == -2 && bArr[2] == 0 && bArr[3] == 0)) {
            return "UTF-32";
        }
        if ((b == -2 && bArr[1] == -1) || (b == -1 && bArr[1] == -2)) {
            return CharEncoding.UTF_16;
        }
        if (b != -17 || bArr[1] != -69 || bArr[2] != -65) {
            return str;
        }
        byteBuffer.position(3);
        return "UTF-8";
    }

    public static ByteBuffer emptyByteBuffer() {
        return ByteBuffer.allocate(0);
    }

    public static String getCharsetFromContentType(String str) {
        if (str == null) {
            return null;
        }
        Matcher matcher = charsetPattern.matcher(str);
        if (matcher.find()) {
            return validateCharset(matcher.group(1).trim().replace("charset=", ""));
        }
        return null;
    }

    public static Document load(File file, String str, String str2) throws IOException {
        return parseByteData(readFileToByteBuffer(file), str, str2, Parser.htmlParser());
    }

    public static String mimeBoundary() {
        StringBuilder sb = new StringBuilder(32);
        Random random = new Random();
        for (int i = 0; i < 32; i++) {
            char[] cArr = mimeBoundaryChars;
            sb.append(cArr[random.nextInt(cArr.length)]);
        }
        return sb.toString();
    }

    public static Document parseByteData(ByteBuffer byteBuffer, String str, String str2, Parser parser) {
        String string;
        String strAttr;
        String strDetectCharsetFromBom = detectCharsetFromBom(byteBuffer, str);
        Document document = null;
        if (strDetectCharsetFromBom == null) {
            string = Charset.forName("UTF-8").decode(byteBuffer).toString();
            Document input = parser.parseInput(string, str2);
            Element elementFirst = input.select("meta[http-equiv=content-type], meta[charset]").first();
            if (elementFirst != null) {
                strAttr = elementFirst.hasAttr("http-equiv") ? getCharsetFromContentType(elementFirst.attr(UriUtil.LOCAL_CONTENT_SCHEME)) : null;
                if (strAttr == null && elementFirst.hasAttr("charset")) {
                    strAttr = elementFirst.attr("charset");
                }
            } else {
                strAttr = null;
            }
            if (strAttr == null && input.childNodeSize() > 0 && (input.childNode(0) instanceof XmlDeclaration)) {
                XmlDeclaration xmlDeclaration = (XmlDeclaration) input.childNode(0);
                if (xmlDeclaration.name().equals("xml")) {
                    strAttr = xmlDeclaration.attr("encoding");
                }
            }
            String strValidateCharset = validateCharset(strAttr);
            if (strValidateCharset == null || strValidateCharset.equals("UTF-8")) {
                document = input;
            } else {
                strDetectCharsetFromBom = strValidateCharset.trim().replaceAll("[\"']", "");
                byteBuffer.rewind();
                string = Charset.forName(strDetectCharsetFromBom).decode(byteBuffer).toString();
            }
        } else {
            Validate.notEmpty(strDetectCharsetFromBom, "Must set charset arg to character set of file to parse. Set to null to attempt to detect from HTML");
            string = Charset.forName(strDetectCharsetFromBom).decode(byteBuffer).toString();
        }
        if (document != null) {
            return document;
        }
        Document input2 = parser.parseInput(string, str2);
        input2.outputSettings().charset(strDetectCharsetFromBom);
        return input2;
    }

    public static ByteBuffer readFileToByteBuffer(File file) throws Throwable {
        RandomAccessFile randomAccessFile;
        RandomAccessFile randomAccessFile2 = null;
        try {
            randomAccessFile = new RandomAccessFile(file, "r");
        } catch (Throwable th) {
            th = th;
        }
        try {
            byte[] bArr = new byte[(int) randomAccessFile.length()];
            randomAccessFile.readFully(bArr);
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
            randomAccessFile.close();
            return byteBufferWrap;
        } catch (Throwable th2) {
            th = th2;
            randomAccessFile2 = randomAccessFile;
            if (randomAccessFile2 != null) {
                randomAccessFile2.close();
            }
            throw th;
        }
    }

    public static ByteBuffer readToByteBuffer(InputStream inputStream, int i) throws IOException {
        int i2;
        Validate.isTrue(i >= 0, "maxSize must be 0 (unlimited) or larger");
        boolean z = i > 0;
        int i3 = bufferSize;
        byte[] bArr = new byte[(!z || i >= bufferSize) ? bufferSize : i];
        if (z) {
            i3 = i;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(i3);
        while (true) {
            if (Thread.interrupted() || (i2 = inputStream.read(bArr)) == -1) {
                break;
            }
            if (z) {
                if (i2 > i) {
                    byteArrayOutputStream.write(bArr, 0, i);
                    break;
                }
                i -= i2;
            }
            byteArrayOutputStream.write(bArr, 0, i2);
        }
        return ByteBuffer.wrap(byteArrayOutputStream.toByteArray());
    }

    private static String validateCharset(String str) {
        if (str != null && str.length() != 0) {
            String strReplaceAll = str.trim().replaceAll("[\"']", "");
            try {
                if (Charset.isSupported(strReplaceAll)) {
                    return strReplaceAll;
                }
                String upperCase = strReplaceAll.toUpperCase(Locale.ENGLISH);
                if (Charset.isSupported(upperCase)) {
                    return upperCase;
                }
            } catch (IllegalCharsetNameException unused) {
            }
        }
        return null;
    }

    public static Document load(InputStream inputStream, String str, String str2) throws IOException {
        return parseByteData(readToByteBuffer(inputStream), str, str2, Parser.htmlParser());
    }

    public static Document load(InputStream inputStream, String str, String str2, Parser parser) throws IOException {
        return parseByteData(readToByteBuffer(inputStream), str, str2, parser);
    }

    public static ByteBuffer readToByteBuffer(InputStream inputStream) throws IOException {
        return readToByteBuffer(inputStream, 0);
    }
}
