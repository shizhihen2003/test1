package org.opencv.android;

import java.util.StringTokenizer;
import org.opencv.core.Core;

/* loaded from: classes3.dex */
abstract class StaticHelper {
    public static boolean a(boolean z) {
        String libraryList;
        if (z) {
            c("cudart");
            c("nppc");
            c("nppi");
            c("npps");
            c("cufft");
            c("cublas");
        }
        try {
            System.loadLibrary("opencv_info");
            libraryList = getLibraryList();
        } catch (UnsatisfiedLinkError unused) {
            libraryList = "";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Library list: \"");
        sb.append(libraryList);
        sb.append("\"");
        if (!b(libraryList)) {
            return false;
        }
        for (String str : Core.b().split(System.getProperty("line.separator"))) {
        }
        return true;
    }

    public static boolean b(String str) {
        if (str == null || str.length() == 0) {
            return c("opencv_java4");
        }
        StringTokenizer stringTokenizer = new StringTokenizer(str, ";");
        boolean zC = true;
        while (stringTokenizer.hasMoreTokens()) {
            zC &= c(stringTokenizer.nextToken());
        }
        return zC;
    }

    public static boolean c(String str) {
        StringBuilder sb = new StringBuilder();
        sb.append("Trying to load library ");
        sb.append(str);
        try {
            System.loadLibrary(str);
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Library ");
            sb2.append(str);
            sb2.append(" loaded");
            return true;
        } catch (UnsatisfiedLinkError e) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append("Cannot load library \"");
            sb3.append(str);
            sb3.append("\"");
            e.printStackTrace();
            return false;
        }
    }

    private static native String getLibraryList();
}
