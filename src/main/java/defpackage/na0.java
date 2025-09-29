package defpackage;

import android.os.Build;
import android.util.Pair;
import androidx.camera.core.j;
import com.facebook.imageutils.TiffUtil;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import okhttp3.internal.ws.WebSocketProtocol;

/* loaded from: classes.dex */
public class na0 {
    public static final String[] c = {"", "BYTE", "STRING", "USHORT", "ULONG", "URATIONAL", "SBYTE", "UNDEFINED", "SSHORT", "SLONG", "SRATIONAL", "SINGLE", "DOUBLE", "IFD"};
    public static final va0[] d;
    public static final va0[] e;
    public static final va0[] f;
    public static final va0[] g;
    public static final va0[] h;
    public static final va0[][] i;
    public static final HashSet j;
    public final List a;
    public final ByteOrder b;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[c.values().length];
            b = iArr;
            try {
                iArr[c.AUTO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                b[c.MANUAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[uk.values().length];
            a = iArr2;
            try {
                iArr2[uk.READY.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[uk.NONE.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[uk.FIRED.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public static final class b {
        public static final Pattern c = Pattern.compile("^(\\d{2}):(\\d{2}):(\\d{2})$");
        public static final Pattern d = Pattern.compile("^(\\d{4}):(\\d{2}):(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
        public static final Pattern e = Pattern.compile("^(\\d{4})-(\\d{2})-(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
        public static final List f = Collections.list(new a());
        public final List a = Collections.list(new C0104b());
        public final ByteOrder b;

        public class a implements Enumeration {
            public int a = 0;

            @Override // java.util.Enumeration
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public HashMap nextElement() {
                HashMap map = new HashMap();
                for (va0 va0Var : na0.i[this.a]) {
                    map.put(va0Var.b, va0Var);
                }
                this.a++;
                return map;
            }

            @Override // java.util.Enumeration
            public boolean hasMoreElements() {
                return this.a < na0.i.length;
            }
        }

        /* renamed from: na0$b$b, reason: collision with other inner class name */
        public class C0104b implements Enumeration {
            public int a = 0;

            public C0104b() {
            }

            @Override // java.util.Enumeration
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Map nextElement() {
                this.a++;
                return new HashMap();
            }

            @Override // java.util.Enumeration
            public boolean hasMoreElements() {
                return this.a < na0.i.length;
            }
        }

        public class c implements Enumeration {
            public final Enumeration a;

            public c() {
                this.a = Collections.enumeration(b.this.a);
            }

            @Override // java.util.Enumeration
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Map nextElement() {
                return new HashMap((Map) this.a.nextElement());
            }

            @Override // java.util.Enumeration
            public boolean hasMoreElements() {
                return this.a.hasMoreElements();
            }
        }

        public b(ByteOrder byteOrder) {
            this.b = byteOrder;
        }

        public static Pair b(String str) throws NumberFormatException {
            if (str.contains(",")) {
                String[] strArrSplit = str.split(",", -1);
                Pair pairB = b(strArrSplit[0]);
                if (((Integer) pairB.first).intValue() == 2) {
                    return pairB;
                }
                for (int i = 1; i < strArrSplit.length; i++) {
                    Pair pairB2 = b(strArrSplit[i]);
                    int iIntValue = (((Integer) pairB2.first).equals(pairB.first) || ((Integer) pairB2.second).equals(pairB.first)) ? ((Integer) pairB.first).intValue() : -1;
                    int iIntValue2 = (((Integer) pairB.second).intValue() == -1 || !(((Integer) pairB2.first).equals(pairB.second) || ((Integer) pairB2.second).equals(pairB.second))) ? -1 : ((Integer) pairB.second).intValue();
                    if (iIntValue == -1 && iIntValue2 == -1) {
                        return new Pair(2, -1);
                    }
                    if (iIntValue == -1) {
                        pairB = new Pair(Integer.valueOf(iIntValue2), -1);
                    } else if (iIntValue2 == -1) {
                        pairB = new Pair(Integer.valueOf(iIntValue), -1);
                    }
                }
                return pairB;
            }
            if (!str.contains("/")) {
                try {
                    try {
                        long j = Long.parseLong(str);
                        return (j < 0 || j > WebSocketProtocol.PAYLOAD_SHORT_MAX) ? j < 0 ? new Pair(9, -1) : new Pair(4, -1) : new Pair(3, 4);
                    } catch (NumberFormatException unused) {
                        Double.parseDouble(str);
                        return new Pair(12, -1);
                    }
                } catch (NumberFormatException unused2) {
                    return new Pair(2, -1);
                }
            }
            String[] strArrSplit2 = str.split("/", -1);
            if (strArrSplit2.length == 2) {
                try {
                    long j2 = (long) Double.parseDouble(strArrSplit2[0]);
                    long j3 = (long) Double.parseDouble(strArrSplit2[1]);
                    if (j2 >= 0 && j3 >= 0) {
                        if (j2 <= 2147483647L && j3 <= 2147483647L) {
                            return new Pair(10, 5);
                        }
                        return new Pair(5, -1);
                    }
                    return new Pair(10, -1);
                } catch (NumberFormatException unused3) {
                }
            }
            return new Pair(2, -1);
        }

        public na0 a() throws NumberFormatException {
            ArrayList list = Collections.list(new c());
            if (!((Map) list.get(1)).isEmpty()) {
                d("ExposureProgram", String.valueOf(0), list);
                d("ExifVersion", "0230", list);
                d("ComponentsConfiguration", "1,2,3,0", list);
                d("MeteringMode", String.valueOf(0), list);
                d("LightSource", String.valueOf(0), list);
                d("FlashpixVersion", "0100", list);
                d("FocalPlaneResolutionUnit", String.valueOf(2), list);
                d("FileSource", String.valueOf(3), list);
                d("SceneType", String.valueOf(1), list);
                d("CustomRendered", String.valueOf(0), list);
                d("SceneCaptureType", String.valueOf(0), list);
                d("Contrast", String.valueOf(0), list);
                d("Saturation", String.valueOf(0), list);
                d("Sharpness", String.valueOf(0), list);
            }
            if (!((Map) list.get(2)).isEmpty()) {
                d("GPSVersionID", "2300", list);
                d("GPSSpeedRef", "K", list);
                d("GPSTrackRef", "T", list);
                d("GPSImgDirectionRef", "T", list);
                d("GPSDestBearingRef", "T", list);
                d("GPSDestDistanceRef", "K", list);
            }
            return new na0(this.b, list);
        }

        public b c(String str, String str2) throws NumberFormatException {
            e(str, str2, this.a);
            return this;
        }

        public final void d(String str, String str2, List list) throws NumberFormatException {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (((Map) it.next()).containsKey(str)) {
                    return;
                }
            }
            e(str, str2, list);
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        public final void e(String str, String str2, List list) throws NumberFormatException {
            int i;
            int i2;
            int i3;
            b bVar = this;
            String str3 = str;
            String strReplaceAll = str2;
            if (("DateTime".equals(str3) || "DateTimeOriginal".equals(str3) || "DateTimeDigitized".equals(str3)) && strReplaceAll != null) {
                boolean zFind = d.matcher(strReplaceAll).find();
                boolean zFind2 = e.matcher(strReplaceAll).find();
                if (str2.length() != 19 || (!zFind && !zFind2)) {
                    b41.k("ExifData", "Invalid value for " + str3 + " : " + strReplaceAll);
                    return;
                }
                if (zFind2) {
                    strReplaceAll = strReplaceAll.replaceAll("-", ":");
                }
            }
            if ("ISOSpeedRatings".equals(str3)) {
                str3 = "PhotographicSensitivity";
            }
            String str4 = str3;
            int i4 = 2;
            int i5 = 1;
            if (strReplaceAll != null && na0.j.contains(str4)) {
                if (str4.equals("GPSTimeStamp")) {
                    Matcher matcher = c.matcher(strReplaceAll);
                    if (!matcher.find()) {
                        b41.k("ExifData", "Invalid value for " + str4 + " : " + strReplaceAll);
                        return;
                    }
                    strReplaceAll = Integer.parseInt((String) rn1.g(matcher.group(1))) + "/1," + Integer.parseInt((String) rn1.g(matcher.group(2))) + "/1," + Integer.parseInt((String) rn1.g(matcher.group(3))) + "/1";
                } else {
                    try {
                        strReplaceAll = new p41(Double.parseDouble(strReplaceAll)).toString();
                    } catch (NumberFormatException e2) {
                        b41.l("ExifData", "Invalid value for " + str4 + " : " + strReplaceAll, e2);
                        return;
                    }
                }
            }
            int i6 = 0;
            int i7 = 0;
            while (i7 < na0.i.length) {
                va0 va0Var = (va0) ((HashMap) f.get(i7)).get(str4);
                if (va0Var == null) {
                    i = i7;
                    i2 = i5;
                } else {
                    if (strReplaceAll != null) {
                        Pair pairB = b(strReplaceAll);
                        if (va0Var.c == ((Integer) pairB.first).intValue() || va0Var.c == ((Integer) pairB.second).intValue()) {
                            i3 = va0Var.c;
                        } else {
                            int i8 = va0Var.d;
                            if (i8 == -1 || !(i8 == ((Integer) pairB.first).intValue() || va0Var.d == ((Integer) pairB.second).intValue())) {
                                i3 = va0Var.c;
                                if (i3 == i5 || i3 == 7 || i3 == i4) {
                                }
                            } else {
                                i3 = va0Var.d;
                            }
                        }
                        String str5 = "/";
                        switch (i3) {
                            case 1:
                                i = i7;
                                i2 = i5;
                                ((Map) list.get(i)).put(str4, ma0.a(strReplaceAll));
                                break;
                            case 2:
                            case 7:
                                i = i7;
                                i2 = i5;
                                ((Map) list.get(i)).put(str4, ma0.e(strReplaceAll));
                                break;
                            case 3:
                                i = i7;
                                i2 = i5;
                                String[] strArrSplit = strReplaceAll.split(",", -1);
                                int[] iArr = new int[strArrSplit.length];
                                for (int i9 = 0; i9 < strArrSplit.length; i9++) {
                                    iArr[i9] = Integer.parseInt(strArrSplit[i9]);
                                }
                                ((Map) list.get(i)).put(str4, ma0.i(iArr, bVar.b));
                                break;
                            case 4:
                                i = i7;
                                i2 = i5;
                                String[] strArrSplit2 = strReplaceAll.split(",", -1);
                                long[] jArr = new long[strArrSplit2.length];
                                for (int i10 = 0; i10 < strArrSplit2.length; i10++) {
                                    jArr[i10] = Long.parseLong(strArrSplit2[i10]);
                                }
                                ((Map) list.get(i)).put(str4, ma0.g(jArr, bVar.b));
                                break;
                            case 5:
                                String str6 = "/";
                                String[] strArrSplit3 = strReplaceAll.split(",", -1);
                                p41[] p41VarArr = new p41[strArrSplit3.length];
                                int i11 = i6;
                                while (i11 < strArrSplit3.length) {
                                    String str7 = str6;
                                    String[] strArrSplit4 = strArrSplit3[i11].split(str7, -1);
                                    p41VarArr[i11] = new p41((long) Double.parseDouble(strArrSplit4[i6]), (long) Double.parseDouble(strArrSplit4[1]));
                                    i11++;
                                    str6 = str7;
                                    i7 = i7;
                                    i6 = 0;
                                }
                                i = i7;
                                i2 = 1;
                                ((Map) list.get(i)).put(str4, ma0.h(p41VarArr, bVar.b));
                                break;
                            case 9:
                                String[] strArrSplit5 = strReplaceAll.split(",", -1);
                                int[] iArr2 = new int[strArrSplit5.length];
                                for (int i12 = i6; i12 < strArrSplit5.length; i12++) {
                                    iArr2[i12] = Integer.parseInt(strArrSplit5[i12]);
                                }
                                ((Map) list.get(i7)).put(str4, ma0.c(iArr2, bVar.b));
                                i = i7;
                                i2 = 1;
                                break;
                            case 10:
                                String[] strArrSplit6 = strReplaceAll.split(",", -1);
                                p41[] p41VarArr2 = new p41[strArrSplit6.length];
                                int i13 = i6;
                                while (i13 < strArrSplit6.length) {
                                    String[] strArrSplit7 = strArrSplit6[i13].split(str5, -1);
                                    p41VarArr2[i13] = new p41((long) Double.parseDouble(strArrSplit7[i6]), (long) Double.parseDouble(strArrSplit7[i5]));
                                    i13++;
                                    str5 = str5;
                                    i5 = 1;
                                }
                                bVar = this;
                                ((Map) list.get(i7)).put(str4, ma0.d(p41VarArr2, bVar.b));
                                i = i7;
                                i2 = 1;
                                break;
                            case 12:
                                String[] strArrSplit8 = strReplaceAll.split(",", -1);
                                double[] dArr = new double[strArrSplit8.length];
                                for (int i14 = i6; i14 < strArrSplit8.length; i14++) {
                                    dArr[i14] = Double.parseDouble(strArrSplit8[i14]);
                                }
                                ((Map) list.get(i7)).put(str4, ma0.b(dArr, bVar.b));
                                break;
                        }
                    } else {
                        ((Map) list.get(i7)).remove(str4);
                    }
                    i = i7;
                    i2 = i5;
                }
                i7 = i + 1;
                i5 = i2;
                i4 = 2;
                i6 = 0;
            }
        }

        public b f(long j) {
            return c("ExposureTime", String.valueOf(j / TimeUnit.SECONDS.toNanos(1L)));
        }

        public b g(uk ukVar) {
            int i;
            if (ukVar == uk.UNKNOWN) {
                return this;
            }
            int i2 = a.a[ukVar.ordinal()];
            if (i2 == 1) {
                i = 0;
            } else if (i2 == 2) {
                i = 32;
            } else {
                if (i2 != 3) {
                    b41.k("ExifData", "Unknown flash state: " + ukVar);
                    return this;
                }
                i = 1;
            }
            if ((i & 1) == 1) {
                c("LightSource", String.valueOf(4));
            }
            return c("Flash", String.valueOf(i));
        }

        public b h(float f2) {
            return c("FocalLength", new p41((long) (f2 * 1000.0f), 1000L).toString());
        }

        public b i(int i) {
            return c("ImageLength", String.valueOf(i));
        }

        public b j(int i) {
            return c("ImageWidth", String.valueOf(i));
        }

        public b k(int i) {
            return c("SensitivityType", String.valueOf(3)).c("PhotographicSensitivity", String.valueOf(Math.min(65535, i)));
        }

        public b l(float f2) {
            return c("FNumber", String.valueOf(f2));
        }

        public b m(int i) {
            int i2;
            if (i == 0) {
                i2 = 1;
            } else if (i == 90) {
                i2 = 6;
            } else if (i == 180) {
                i2 = 3;
            } else if (i != 270) {
                b41.k("ExifData", "Unexpected orientation value: " + i + ". Must be one of 0, 90, 180, 270.");
                i2 = 0;
            } else {
                i2 = 8;
            }
            return c("Orientation", String.valueOf(i2));
        }

        public b n(c cVar) {
            int i = a.b[cVar.ordinal()];
            return c("WhiteBalance", i != 1 ? i != 2 ? null : String.valueOf(1) : String.valueOf(0));
        }
    }

    public enum c {
        AUTO,
        MANUAL
    }

    static {
        va0[] va0VarArr = {new va0("ImageWidth", 256, 3, 4), new va0("ImageLength", 257, 3, 4), new va0("Make", 271, 2), new va0("Model", 272, 2), new va0("Orientation", TiffUtil.TIFF_TAG_ORIENTATION, 3), new va0("XResolution", 282, 5), new va0("YResolution", 283, 5), new va0("ResolutionUnit", 296, 3), new va0("Software", 305, 2), new va0("DateTime", 306, 2), new va0("YCbCrPositioning", 531, 3), new va0("SubIFDPointer", 330, 4), new va0("ExifIFDPointer", 34665, 4), new va0("GPSInfoIFDPointer", 34853, 4)};
        d = va0VarArr;
        va0[] va0VarArr2 = {new va0("ExposureTime", 33434, 5), new va0("FNumber", 33437, 5), new va0("ExposureProgram", 34850, 3), new va0("PhotographicSensitivity", 34855, 3), new va0("SensitivityType", 34864, 3), new va0("ExifVersion", 36864, 2), new va0("DateTimeOriginal", 36867, 2), new va0("DateTimeDigitized", 36868, 2), new va0("ComponentsConfiguration", 37121, 7), new va0("ShutterSpeedValue", 37377, 10), new va0("ApertureValue", 37378, 5), new va0("BrightnessValue", 37379, 10), new va0("ExposureBiasValue", 37380, 10), new va0("MaxApertureValue", 37381, 5), new va0("MeteringMode", 37383, 3), new va0("LightSource", 37384, 3), new va0("Flash", 37385, 3), new va0("FocalLength", 37386, 5), new va0("SubSecTime", 37520, 2), new va0("SubSecTimeOriginal", 37521, 2), new va0("SubSecTimeDigitized", 37522, 2), new va0("FlashpixVersion", 40960, 7), new va0("ColorSpace", 40961, 3), new va0("PixelXDimension", 40962, 3, 4), new va0("PixelYDimension", 40963, 3, 4), new va0("InteroperabilityIFDPointer", 40965, 4), new va0("FocalPlaneResolutionUnit", 41488, 3), new va0("SensingMethod", 41495, 3), new va0("FileSource", 41728, 7), new va0("SceneType", 41729, 7), new va0("CustomRendered", 41985, 3), new va0("ExposureMode", 41986, 3), new va0("WhiteBalance", 41987, 3), new va0("SceneCaptureType", 41990, 3), new va0("Contrast", 41992, 3), new va0("Saturation", 41993, 3), new va0("Sharpness", 41994, 3)};
        e = va0VarArr2;
        va0[] va0VarArr3 = {new va0("GPSVersionID", 0, 1), new va0("GPSLatitudeRef", 1, 2), new va0("GPSLatitude", 2, 5, 10), new va0("GPSLongitudeRef", 3, 2), new va0("GPSLongitude", 4, 5, 10), new va0("GPSAltitudeRef", 5, 1), new va0("GPSAltitude", 6, 5), new va0("GPSTimeStamp", 7, 5), new va0("GPSSpeedRef", 12, 2), new va0("GPSTrackRef", 14, 2), new va0("GPSImgDirectionRef", 16, 2), new va0("GPSDestBearingRef", 23, 2), new va0("GPSDestDistanceRef", 25, 2)};
        f = va0VarArr3;
        g = new va0[]{new va0("SubIFDPointer", 330, 4), new va0("ExifIFDPointer", 34665, 4), new va0("GPSInfoIFDPointer", 34853, 4), new va0("InteroperabilityIFDPointer", 40965, 4)};
        va0[] va0VarArr4 = {new va0("InteroperabilityIndex", 1, 2)};
        h = va0VarArr4;
        i = new va0[][]{va0VarArr, va0VarArr2, va0VarArr3, va0VarArr4};
        j = new HashSet(Arrays.asList("FNumber", "ExposureTime", "GPSTimeStamp"));
    }

    public na0(ByteOrder byteOrder, List list) {
        rn1.j(list.size() == i.length, "Malformed attributes list. Number of IFDs mismatch.");
        this.b = byteOrder;
        this.a = list;
    }

    public static b a() {
        return new b(ByteOrder.BIG_ENDIAN).c("Orientation", String.valueOf(1)).c("XResolution", "72/1").c("YResolution", "72/1").c("ResolutionUnit", String.valueOf(2)).c("YCbCrPositioning", String.valueOf(1)).c("Make", Build.MANUFACTURER).c("Model", Build.MODEL);
    }

    public static na0 b(j jVar, int i2) {
        b bVarA = a();
        jVar.getImageInfo().a(bVarA);
        bVarA.m(i2);
        return bVarA.j(jVar.getWidth()).i(jVar.getHeight()).a();
    }

    public Map c(int i2) {
        rn1.c(i2, 0, i.length, "Invalid IFD index: " + i2 + ". Index should be between [0, EXIF_TAGS.length] ");
        return (Map) this.a.get(i2);
    }

    public ByteOrder d() {
        return this.b;
    }
}
