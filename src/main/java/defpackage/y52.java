package defpackage;

import android.app.Activity;
import android.content.Context;
import android.media.AudioRecord;
import com.alibaba.idst.nui.AsrResult;
import com.alibaba.idst.nui.CommonUtils;
import com.alibaba.idst.nui.Constants;
import com.alibaba.idst.nui.INativeNuiCallback;
import com.alibaba.idst.nui.KwsResult;
import com.alibaba.idst.nui.NativeNui;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes.dex */
public final class y52 implements INativeNuiCallback {
    public static boolean g;
    public static AudioRecord i;
    public static Function2 k;
    public static Function1 l;
    public static Function0 m;
    public static final y52 a = new y52();
    public static String b = n72.a("VWRah/b6d7RFe1iM/OhAow==\n", "JhQ/4pWSJdE=\n");
    public static String c = "";
    public static String d = "";
    public static String e = "";
    public static String f = "";
    public static NativeNui h = new NativeNui();
    public static final String[] j = {n72.a("T4HqNhVDSBleivwpE1lfXkGBoBY/aWNlarDPET5jYw==\n", "Lu+ORHoqLDc=\n")};

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[Constants.AudioState.values().length];
            try {
                iArr[Constants.AudioState.STATE_OPEN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Constants.AudioState.STATE_CLOSE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Constants.AudioState.STATE_PAUSE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    public final double a(double d2) {
        return 20 * Math.log10(d2 / 2.0E-5d);
    }

    public final void b(Activity activity) {
        rt0.f(activity, n72.a("kbJZZOxJmBE=\n", "8NEtDZog7Gg=\n"));
        String[] strArr = j;
        if (yw.a(activity, strArr[0]) != 0) {
            activity.requestPermissions(strArr, 321);
        }
        while (yw.a(activity, j[0]) != 0) {
        }
    }

    public final void c() {
        h.release();
        AudioRecord audioRecord = i;
        if (audioRecord != null) {
            audioRecord.release();
        }
    }

    public final void d() throws IllegalStateException {
        AudioRecord audioRecord = i;
        if (audioRecord != null) {
            audioRecord.stop();
        }
    }

    public final String e() {
        try {
            String string = new su0().toString();
            rt0.e(string, n72.a("KvUExebadZN2tHmfvQ==\n", "XppXsZSzG/Q=\n"));
            return string;
        } catch (ou0 e2) {
            e2.printStackTrace();
            return "";
        }
    }

    public final String f(Context context) {
        String modelPath = CommonUtils.getModelPath(context);
        try {
            su0 su0Var = new su0();
            su0Var.put(n72.a("YjM9QUJYCA==\n", "A0NNHik9cbg=\n"), c);
            su0Var.put(n72.a("2AQ82nA=\n", "uW9jsxR/yMo=\n"), e);
            su0Var.put(n72.a("tytprLaKb6mi\n", "1kA239PpHcw=\n"), d);
            su0Var.put(n72.a("lWMIk30=\n", "4Qxj9hO+1jg=\n"), f);
            su0Var.put(n72.a("bGCwFvAl8eVs\n", "CAXGf5NArow=\n"), hk2.a.a());
            su0Var.put(n72.a("RvBOp3PbGupU\n", "MZ88zACre4k=\n"), modelPath);
            su0Var.put(n72.a("3HxKCOYfLqHCdlwb\n", "rxk4fo98S/4=\n"), n72.a("5Q==\n", "0XnIVDJ/Syg=\n"));
            su0Var.put(n72.a("V7xn\n", "Is4L47hTkwg=\n"), n72.a("9LLAmhk8xifw7NTBQnbfKvrv0M4bYMAq7abbwV89ySfquMbOVWCGKOysiZQCIIc88O7FkQ==\n", "g8GzoDYTqEs=\n"));
            su0Var.put(n72.a("cSyOtBFyEbpjOYY=\n", "Ak3jxH0XTsg=\n"), n72.a("DGwxLTI=\n", "PVoBHQIpsOI=\n"));
            su0Var.put(n72.a("bFU/Ufa+\n", "CjpNPJfKUro=\n"), n72.a("S8Nt7A==\n", "JLMYn2xTm2Q=\n"));
            String strE = su0Var.e();
            rt0.e(strE, n72.a("HW9EE8QBW6UbaWAno2Em/0A=\n", "aQAOQItPCNE=\n"));
            return strE;
        } catch (ou0 e2) {
            e2.printStackTrace();
            return "";
        }
    }

    public final String g() {
        try {
            su0 su0Var = new su0();
            String strA = n72.a("QqHaLi3lpCxSodg4NOGPNUih5Dwz5Z81RLvSIy8=\n", "J8+7TEGA+1w=\n");
            Boolean bool = Boolean.TRUE;
            su0Var.put(strA, bool);
            su0Var.put(n72.a("70PuLDV1HZvlROwrBnQnme9O+yc2fg==\n", "ii2PTlkQQu0=\n"), bool);
            su0Var.put(n72.a("JjqKTEsRVbo/BIF6VABaqy4=\n", "S1vyEzhlNMg=\n"), 10000);
            su0Var.put(n72.a("xz807+xbcxnZNyDV51Zy\n", "ql5MsIk1F0Y=\n"), 800);
            su0 su0Var2 = new su0();
            su0Var2.put(n72.a("1NJngktco7nT2Q==\n", "ur4U3Sgzzd8=\n"), su0Var);
            su0Var2.put(n72.a("M3+GlHnczEc0Y4SH\n", "QBr04hC/qRg=\n"), 0);
            String string = su0Var2.toString();
            rt0.e(string, n72.a("hmIoinRb7vbaI1XQLw==\n", "8g17/gYygJE=\n"));
            return string;
        } catch (ou0 e2) {
            e2.printStackTrace();
            return "";
        }
    }

    public final double h(byte[] bArr) {
        double d2 = 0.0d;
        for (byte b2 : bArr) {
            d2 += b2 * b2;
        }
        return Math.sqrt(d2 / bArr.length);
    }

    public final void i(Activity activity, String str, String str2, String str3, String str4) {
        rt0.f(activity, n72.a("XSOBJDVOsw==\n", "PkzvUFA2x8s=\n"));
        rt0.f(str, n72.a("3cHx3i5e\n", "vLGBlUsnpNs=\n"));
        rt0.f(str2, n72.a("CSnGzRZjGwA=\n", "aEKVqHURfnQ=\n"));
        rt0.f(str3, n72.a("Bxxe3A==\n", "ZncXuMtoVVQ=\n"));
        rt0.f(str4, n72.a("UGXYrSg=\n", "JAqzyEY4wMw=\n"));
        if (yw.a(activity, n72.a("F1HQ92HAI28GWsboZ9o0KBlRmtdL6ggTMmD10ErgCA==\n", "dj+0hQ6pR0E=\n")) != 0) {
            return;
        }
        c = str;
        d = str2;
        e = str3;
        f = str4;
        i = j();
        if (CommonUtils.copyAssetsData(activity)) {
            n72.a("BOs0LLRzicgC8Dd18HOO2kfgKzvx\n", "Z4REVZQS+rs=\n");
            if (h.initialize(this, f(activity), Constants.LogLevel.LOG_LEVEL_VERBOSE, false) == 0) {
                af2.g(n72.a("7bBXjE+Hgcye3kL5DYb7r7S5\n", "CDjKaegMZEA=\n"));
                g = true;
            }
        }
    }

    public final AudioRecord j() {
        return new AudioRecord(0, 16000, 16, 2, 2560);
    }

    public final void k(Function0 function0) {
        rt0.f(function0, n72.a("KsX6w0J3Zj8=\n", "RqyJtycZA00=\n"));
        m = function0;
    }

    public final void l(Function2 function2) {
        rt0.f(function2, n72.a("O2cynyCzBCw=\n", "Vw5B60XdYV4=\n"));
        k = function2;
    }

    public final void m(Function1 function1) {
        rt0.f(function1, n72.a("g6pdhJt55lw=\n", "78Mu8P4Xgy4=\n"));
        l = function1;
    }

    public final void n() {
        h.setParams(g());
        h.startDialog(Constants.VadMode.TYPE_P2T, e());
    }

    public final void o() throws IllegalStateException {
        h.stopDialog();
        AudioRecord audioRecord = i;
        if (audioRecord != null) {
            audioRecord.stop();
        }
    }

    @Override // com.alibaba.idst.nui.INativeNuiCallback
    public void onNuiAudioRMSChanged(float f2) {
    }

    @Override // com.alibaba.idst.nui.INativeNuiCallback
    public void onNuiAudioStateChanged(Constants.AudioState audioState) throws IllegalStateException {
        n72.a("wDZkVUqYR1nGN3lUQq1Xfsc5REdGvQ==\n", "r1gqICPZMj0=\n");
        int i2 = audioState == null ? -1 : a.a[audioState.ordinal()];
        if (i2 == 1) {
            n72.a("QS2WmmORXwVDN4CXacMNE1Q5gIc=\n", "IFjy8wyxLWA=\n");
            AudioRecord audioRecord = i;
            if (audioRecord != null) {
                audioRecord.startRecording();
            }
            n72.a("OcNiQe8XLAw72XRM5UV+GizXdFygUzEHPQ==\n", "WLYGKIA3Xmk=\n");
            return;
        }
        if (i2 == 2) {
            n72.a("/iob7/8oxvv8MA3i9XqU/fMwDOM=\n", "n19/hpAItJ4=\n");
            AudioRecord audioRecord2 = i;
            if (audioRecord2 != null) {
                audioRecord2.release();
            }
            Function0 function0 = m;
            if (function0 != null) {
                function0.invoke();
            }
            i = j();
            return;
        }
        if (i2 != 3) {
            return;
        }
        n72.a("aCZqef0xOZ9qPHx092NrimgmfXU=\n", "CVMOEJIRS/o=\n");
        Function0 function02 = m;
        if (function02 != null) {
            function02.invoke();
        }
        AudioRecord audioRecord3 = i;
        if (audioRecord3 != null) {
            audioRecord3.stop();
        }
    }

    @Override // com.alibaba.idst.nui.INativeNuiCallback
    public void onNuiEventCallback(Constants.NuiEvent nuiEvent, int i2, int i3, KwsResult kwsResult, AsrResult asrResult) {
        Function2 function2;
        String str;
        su0 su0VarI;
        if (nuiEvent != Constants.NuiEvent.EVENT_ASR_RESULT) {
            if (nuiEvent != Constants.NuiEvent.EVENT_ASR_ERROR || (function2 = k) == null) {
                return;
            }
            function2.invoke(null, asrResult != null ? asrResult.asrResult : null);
            return;
        }
        String strG = (asrResult == null || (str = asrResult.asrResult) == null || (su0VarI = bb0.i(str)) == null) ? null : bb0.g(su0VarI, n72.a("5LaNPbicj9Hmsocku4k=\n", "lNf0Udf96/8=\n"), null, 2, null);
        Function2 function22 = k;
        if (function22 != null) {
            function22.invoke(strG, null);
        }
    }

    @Override // com.alibaba.idst.nui.INativeNuiCallback
    public int onNuiNeedAudioData(byte[] bArr, int i2) {
        AudioRecord audioRecord = i;
        int i3 = -1;
        if (audioRecord == null || audioRecord.getState() != 1) {
            n72.a("8kkKT2RK9wfwUxxCbhilDPxITk9lA/E=\n", "kzxuJgtqhWI=\n");
            return -1;
        }
        AudioRecord audioRecord2 = i;
        if (audioRecord2 != null) {
            rt0.c(bArr);
            i3 = audioRecord2.read(bArr, 0, i2);
        }
        if (bArr != null) {
            double dA = a(h(bArr));
            StringBuilder sb = new StringBuilder();
            sb.append(n72.a("f35WSb99mht0UW1Yv1y7H2RxIhw=\n", "EBAYPNYz/34=\n"));
            sb.append(dA);
            Function1 function1 = l;
            if (function1 != null) {
                function1.invoke(Double.valueOf(dA));
            }
        }
        return i3;
    }

    @Override // com.alibaba.idst.nui.INativeNuiCallback
    public void onNuiVprEventCallback(Constants.NuiVprEvent nuiVprEvent) {
    }
}
