package com.cofbro.qian.feedback.feed.ai;

import android.content.Context;
import android.media.MediaPlayer;
import android.media.audiofx.Visualizer;
import androidx.lifecycle.ViewModelKt;
import cn.leancloud.LCCloud;
import cn.leancloud.LCObject;
import cn.leancloud.LCUser;
import com.chaquo.python.PyObject;
import com.cofbro.hymvvmutils.base.BaseViewModel;
import com.cofbro.qian.feedback.feed.ai.AiPhoneChatViewModel;
import com.cofbro.qian.utils.DefaultRepository;
import com.facebook.imageutils.JfifUtil;
import defpackage.bb0;
import defpackage.eg;
import defpackage.ey;
import defpackage.fa2;
import defpackage.fx;
import defpackage.gj1;
import defpackage.gn0;
import defpackage.n72;
import defpackage.oy1;
import defpackage.pi2;
import defpackage.q40;
import defpackage.rt0;
import defpackage.u01;
import defpackage.ut0;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes.dex */
public final class AiPhoneChatViewModel extends BaseViewModel<DefaultRepository> {
    private boolean isPaused;
    private boolean isPrepared;
    private MediaPlayer mediaPlayer;
    private Function1<? super Double, pi2> onDbUpdated;
    private Visualizer visualizer;
    private boolean voiceDataIsReady;
    private String akId = "";
    private String akSecret = "";
    private String appKey = "";
    private String token = "";
    private String gptKey = "";
    private HashMap<String, Object> params = new HashMap<>();

    public static final class a implements Observer {
        public final /* synthetic */ Function1 a;
        public final /* synthetic */ Function1 b;

        public a(Function1 function1, Function1 function12) {
            this.a = function1;
            this.b = function12;
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            rt0.f(th, n72.a("SA==\n", "LUQLvJRENx0=\n"));
            this.a.invoke(String.valueOf(th.getMessage()));
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
            rt0.f(obj, n72.a("Jw==\n", "U5td2R0k0Q8=\n"));
            this.b.invoke(obj);
        }

        @Override // io.reactivex.Observer
        public void onSubscribe(Disposable disposable) {
            rt0.f(disposable, n72.a("8g==\n", "ltvaS+S16f4=\n"));
        }
    }

    public static final class b extends u01 implements Function1 {
        public final /* synthetic */ Function0 b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Function0 function0) {
            super(1);
            this.b = function0;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m15invoke(obj);
            return pi2.a;
        }

        /* renamed from: invoke, reason: collision with other method in class */
        public final void m15invoke(Object obj) {
            rt0.f(obj, n72.a("67M=\n", "gsfDtjkfRXA=\n"));
            HashMap map = obj instanceof HashMap ? (HashMap) obj : null;
            AiPhoneChatViewModel.this.gptKey = String.valueOf(map != null ? map.get(n72.a("3DzV4jSaJA==\n", "m2yBvX/ffa0=\n")) : null);
            AiPhoneChatViewModel.this.setAkId(String.valueOf(map != null ? map.get(n72.a("0s34vditcXrY3vig\n", "k4Gx5I3jLjs=\n")) : null));
            AiPhoneChatViewModel.this.setAkSecret(String.valueOf(map != null ? map.get(n72.a("QUjBw/7yyYlLW9vf6O7TnA==\n", "AASImqu8lsg=\n")) : null));
            AiPhoneChatViewModel.this.setAppKey(String.valueOf(map != null ? map.get(n72.a("w0wzzYGKgg==\n", "ghxjksrP27g=\n")) : null));
            AiPhoneChatViewModel.this.setToken(String.valueOf(map != null ? map.get(n72.a("Y+3osWU=\n", "N4KD1Asg3RA=\n")) : null));
            this.b.invoke();
        }
    }

    public static final class c implements Observer {
        public final /* synthetic */ Function1 a;
        public final /* synthetic */ Function1 b;

        public c(Function1 function1, Function1 function12) {
            this.a = function1;
            this.b = function12;
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            rt0.f(th, n72.a("fw==\n", "GjWMHY9eZ44=\n"));
            this.a.invoke(String.valueOf(th.getMessage()));
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
            rt0.f(obj, n72.a("hg==\n", "8uNFXQtDXRs=\n"));
            Function1 function1 = this.b;
            String strD = bb0.i(obj.toString()).D(n72.a("x6WlOBok\n", "tcDWTXZQQOk=\n"));
            if (strD == null) {
                strD = obj.toString();
            }
            function1.invoke(strD);
        }

        @Override // io.reactivex.Observer
        public void onSubscribe(Disposable disposable) {
            rt0.f(disposable, n72.a("gA==\n", "5HaTr7JKeow=\n"));
        }
    }

    public static final class d implements Visualizer.OnDataCaptureListener {
        public d() {
        }

        @Override // android.media.audiofx.Visualizer.OnDataCaptureListener
        public void onFftDataCapture(Visualizer visualizer, byte[] bArr, int i) {
            Function1 function1;
            rt0.f(visualizer, n72.a("p50enZu/cQK0hg==\n", "0fRt6PrTGHg=\n"));
            rt0.f(bArr, n72.a("YBsL\n", "Bn1/lbfbE4g=\n"));
            double dAbs = Math.abs(AiPhoneChatViewModel.this.calculateDecibels(bArr));
            if (Double.isInfinite(dAbs) || (function1 = AiPhoneChatViewModel.this.onDbUpdated) == null) {
                return;
            }
            function1.invoke(Double.valueOf(dAbs));
        }

        @Override // android.media.audiofx.Visualizer.OnDataCaptureListener
        public void onWaveFormDataCapture(Visualizer visualizer, byte[] bArr, int i) {
            rt0.f(visualizer, n72.a("FW4qqM4KzmcGdQ==\n", "YwdZ3a9mpx0=\n"));
            rt0.f(bArr, n72.a("x0+WkXdyoGM=\n", "sC7g9BEd0g4=\n"));
        }
    }

    public static final class e extends fa2 implements Function2 {
        public int a;
        public final /* synthetic */ String c;
        public final /* synthetic */ Context d;
        public final /* synthetic */ Function0 e;
        public final /* synthetic */ Function0 f;

        public static final class a extends u01 implements Function2 {
            public final /* synthetic */ AiPhoneChatViewModel a;
            public final /* synthetic */ Function0 b;
            public final /* synthetic */ Function0 c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(AiPhoneChatViewModel aiPhoneChatViewModel, Function0 function0, Function0 function02) {
                super(2);
                this.a = aiPhoneChatViewModel;
                this.b = function0;
                this.c = function02;
            }

            public static final void d(Function0 function0, AiPhoneChatViewModel aiPhoneChatViewModel, MediaPlayer mediaPlayer) throws IllegalStateException {
                rt0.f(function0, n72.a("BVeylTiQSy1ETLmy\n", "ITjc1lf9O0E=\n"));
                rt0.f(aiPhoneChatViewModel, n72.a("UMoW09nk\n", "JKJ/oP3UNEs=\n"));
                function0.invoke();
                aiPhoneChatViewModel.isPrepared = false;
                aiPhoneChatViewModel.voiceDataIsReady = false;
                Visualizer visualizer = aiPhoneChatViewModel.visualizer;
                if (visualizer != null) {
                    visualizer.setEnabled(false);
                }
                Visualizer visualizer2 = aiPhoneChatViewModel.visualizer;
                if (visualizer2 != null) {
                    visualizer2.release();
                }
                MediaPlayer mediaPlayer2 = aiPhoneChatViewModel.mediaPlayer;
                if (mediaPlayer2 != null) {
                    mediaPlayer2.release();
                }
            }

            public static final void e(AiPhoneChatViewModel aiPhoneChatViewModel, Function0 function0, MediaPlayer mediaPlayer) throws IllegalStateException {
                rt0.f(aiPhoneChatViewModel, n72.a("ZS1ZawOh\n", "EUUwGCeRbio=\n"));
                rt0.f(function0, n72.a("D7sGedC4fJlZsQw=\n", "K9RoKaLdDPg=\n"));
                aiPhoneChatViewModel.setupVisualizer();
                function0.invoke();
                aiPhoneChatViewModel.isPrepared = true;
                MediaPlayer mediaPlayer2 = aiPhoneChatViewModel.mediaPlayer;
                if (mediaPlayer2 != null) {
                    mediaPlayer2.start();
                }
            }

            public final void c(PyObject pyObject, String str) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
                rt0.f(pyObject, n72.a("6xWtEXph2DqiB+MOdWrUOLIApgw0KIs=\n", "13TDfhQYtVU=\n"));
                rt0.f(str, n72.a("a9qvOg==\n", "G7vbUvF18c4=\n"));
                this.a.createMediaPlayer();
                MediaPlayer mediaPlayer = this.a.mediaPlayer;
                if (mediaPlayer != null) {
                    final Function0 function0 = this.b;
                    final AiPhoneChatViewModel aiPhoneChatViewModel = this.a;
                    mediaPlayer.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: q3
                        @Override // android.media.MediaPlayer.OnCompletionListener
                        public final void onCompletion(MediaPlayer mediaPlayer2) throws IllegalStateException {
                            AiPhoneChatViewModel.e.a.d(function0, aiPhoneChatViewModel, mediaPlayer2);
                        }
                    });
                }
                MediaPlayer mediaPlayer2 = this.a.mediaPlayer;
                if (mediaPlayer2 != null) {
                    mediaPlayer2.setDataSource(str);
                }
                this.a.voiceDataIsReady = true;
                MediaPlayer mediaPlayer3 = this.a.mediaPlayer;
                if (mediaPlayer3 != null) {
                    final AiPhoneChatViewModel aiPhoneChatViewModel2 = this.a;
                    final Function0 function02 = this.c;
                    mediaPlayer3.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: r3
                        @Override // android.media.MediaPlayer.OnPreparedListener
                        public final void onPrepared(MediaPlayer mediaPlayer4) throws IllegalStateException {
                            AiPhoneChatViewModel.e.a.e(aiPhoneChatViewModel2, function02, mediaPlayer4);
                        }
                    });
                }
                if (this.a.isPaused) {
                    return;
                }
                n72.a("qsXiiH8bREajzca2eRBWSKTI14w=\n", "y6yy4BB1IQU=\n");
                n72.a("fk/Q9BBsuL0gE5uq\n", "Dj21hHEe3dk=\n");
                MediaPlayer mediaPlayer4 = this.a.mediaPlayer;
                if (mediaPlayer4 != null) {
                    mediaPlayer4.prepare();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
                c((PyObject) obj, (String) obj2);
                return pi2.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(String str, Context context, Function0 function0, Function0 function02, fx fxVar) {
            super(2, fxVar);
            this.c = str;
            this.d = context;
            this.e = function0;
            this.f = function02;
        }

        @Override // defpackage.fc
        public final fx create(Object obj, fx fxVar) {
            return AiPhoneChatViewModel.this.new e(this.c, this.d, this.e, this.f, fxVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ey eyVar, fx fxVar) {
            return ((e) create(eyVar, fxVar)).invokeSuspend(pi2.a);
        }

        @Override // defpackage.fc
        public final Object invokeSuspend(Object obj) throws Throwable {
            ut0.c();
            if (this.a != 0) {
                throw new IllegalStateException(n72.a("JX32Jl8H+tNhbv85Ch7w1GZ+/ywQAfDTYXX0PBAY8NRma/M+F1P2nDRz7z4WHfA=\n", "RhyaSn9zlfM=\n"));
            }
            oy1.b(obj);
            gj1.a.a(n72.a("8xPHfETs5f/8Dg==\n", "nXqoECWChpc=\n"), n72.a("zv9/P4fvT/7a/2MtkcJMwNs=\n", "rZARSeKdO6E=\n"), AiPhoneChatViewModel.this.gptKey, this.c, new a(AiPhoneChatViewModel.this, this.e, this.f), this.d, (JfifUtil.MARKER_SOFn & 64) != 0 ? "tts-1" : null, (JfifUtil.MARKER_SOFn & 128) != 0 ? "" : null);
            return pi2.a;
        }
    }

    public static final class f implements Observer {
        public final /* synthetic */ Function0 a;
        public final /* synthetic */ Function1 b;
        public final /* synthetic */ Function0 c;

        public f(Function0 function0, Function1 function1, Function0 function02) {
            this.a = function0;
            this.b = function1;
            this.c = function02;
        }

        @Override // io.reactivex.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onNext(LCObject lCObject) {
            rt0.f(lCObject, n72.a("LQ==\n", "WYPvBjfB768=\n"));
            this.c.invoke();
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            rt0.f(th, n72.a("gg==\n", "58L/trSv3aM=\n"));
            this.b.invoke(String.valueOf(th.getMessage()));
        }

        @Override // io.reactivex.Observer
        public void onSubscribe(Disposable disposable) {
            rt0.f(disposable, n72.a("zw==\n", "q+G0tH5lxfM=\n"));
            this.a.invoke();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final double calculateDecibels(byte[] bArr) {
        int length = bArr.length / 2;
        double[] dArr = new double[length];
        int i = 0;
        int i2 = 0;
        while (i < bArr.length) {
            double d2 = bArr[i];
            double d3 = bArr[i + 1];
            dArr[i2] = Math.sqrt((d2 * d2) + (d3 * d3));
            i += 2;
            i2++;
        }
        double d4 = 0.0d;
        for (int i3 = 0; i3 < length; i3++) {
            d4 += dArr[i3];
        }
        return 20 * Math.log10(d4 / length);
    }

    private final void callCloudMethod(String str, Map<String, ? extends Object> map, Function1<Object, pi2> function1, Function1<? super String, pi2> function12) {
        LCCloud.callFunctionInBackground(str, map).subscribe(new a(function12, function1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void createMediaPlayer() {
        MediaPlayer mediaPlayer = this.mediaPlayer;
        if (mediaPlayer != null) {
            mediaPlayer.release();
        }
        this.mediaPlayer = new MediaPlayer();
        MediaPlayer mediaPlayer2 = this.mediaPlayer;
        rt0.c(mediaPlayer2);
        this.visualizer = new Visualizer(mediaPlayer2.getAudioSessionId());
    }

    private final void requestKeys(Function0<pi2> function0, Function1<? super String, pi2> function1) {
        callCloudMethod(n72.a("O0m23y9L+go9XqP7Mg==\n", "XCzClkEijlo=\n"), new HashMap(), new b(function0), function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setupVisualizer() throws IllegalStateException {
        Visualizer visualizer = this.visualizer;
        if (visualizer != null) {
            visualizer.setCaptureSize(Visualizer.getCaptureSizeRange()[1]);
        }
        Visualizer visualizer2 = this.visualizer;
        if (visualizer2 != null) {
            visualizer2.setDataCaptureListener(new d(), Visualizer.getMaxCaptureRate() / 2, false, true);
        }
        Visualizer visualizer3 = this.visualizer;
        if (visualizer3 == null) {
            return;
        }
        visualizer3.setEnabled(true);
    }

    public final void doDestroy() {
        Visualizer visualizer = this.visualizer;
        if (visualizer != null) {
            visualizer.release();
        }
        MediaPlayer mediaPlayer = this.mediaPlayer;
        if (mediaPlayer != null) {
            mediaPlayer.release();
        }
        this.visualizer = null;
        this.mediaPlayer = null;
    }

    public final String getAkId() {
        return this.akId;
    }

    public final String getAkSecret() {
        return this.akSecret;
    }

    public final String getAppKey() {
        return this.appKey;
    }

    public final String getToken() {
        return this.token;
    }

    public final void initEngine(Function0<pi2> function0, Function1<? super String, pi2> function1) {
        rt0.f(function0, n72.a("pVrNA0gGz5q5\n", "yjSeditlquk=\n"));
        rt0.f(function1, n72.a("gedtoGrf5g==\n", "7oko0hiwlH8=\n"));
        requestKeys(function0, function1);
    }

    public final void pauseMediaPlayer() {
        boolean z = this.isPrepared;
        if (!z || this.isPaused) {
            if (z || this.isPaused) {
                return;
            }
            this.isPaused = true;
            n72.a("m1znLVzeyAmSVMMTWtXaB5VR0ik=\n", "+jW3RTOwrUo=\n");
            n72.a("DihwM9cw1KgEM0E8xSbV\n", "Z1sgUqJDsYg=\n");
            return;
        }
        MediaPlayer mediaPlayer = this.mediaPlayer;
        if (mediaPlayer != null) {
            mediaPlayer.pause();
        }
        this.isPaused = true;
        n72.a("eK4WkCcsMxxxpjKuISchEnajI5Q=\n", "GcdG+EhCVl8=\n");
        n72.a("sBzJXnroXJznEJ0=\n", "x3npLhudL/k=\n");
    }

    public final void requestToAi(String str, Function1<? super String, pi2> function1, Function1<? super String, pi2> function12) {
        rt0.f(str, n72.a("AsFylg==\n", "dqQK4k60Pok=\n"));
        rt0.f(function1, n72.a("vlf2uBkzZzOiXA==\n", "0Tmk3WpDCF0=\n"));
        rt0.f(function12, n72.a("LzdCNAWBUA==\n", "QFkHRnfuIrM=\n"));
        this.params.put(n72.a("A5ycTamr\n", "cOj9OdzY1yU=\n"), n72.a("fVLNVw==\n", "GyCoMniDUsY=\n"));
        this.params.put(n72.a("viKiOrk=\n", "3U7HW8v7dmA=\n"), n72.a("267TifNxaDk=\n", "uMK8+pYuB1c=\n"));
        this.params.put(n72.a("ryPxSg==\n", "20aJPkjtQ1Q=\n"), str);
        this.params.put(n72.a("oRVbiNbqCow=\n", "x3w37YSPa+g=\n"), n72.a("xGpDnKgw\n", "qgUx8clc6hY=\n"));
        LCCloud.callFunctionInBackground(n72.a("7HlT024=\n", "hBw/vwFIBfk=\n"), this.params).subscribe(new c(function12, function1));
    }

    public final void resumeMediaPlayer() {
        boolean z = this.isPrepared;
        if (z && this.isPaused) {
            MediaPlayer mediaPlayer = this.mediaPlayer;
            if (mediaPlayer != null) {
                mediaPlayer.start();
            }
            this.isPaused = false;
            return;
        }
        if (this.voiceDataIsReady && this.isPaused) {
            MediaPlayer mediaPlayer2 = this.mediaPlayer;
            if (mediaPlayer2 != null) {
                mediaPlayer2.prepare();
            }
            this.isPaused = false;
            return;
        }
        if (z || !this.isPaused) {
            return;
        }
        this.isPaused = false;
    }

    public final void setAkId(String str) {
        rt0.f(str, n72.a("DyteooGAlg==\n", "M1g71qy/qMo=\n"));
        this.akId = str;
    }

    public final void setAkSecret(String str) {
        rt0.f(str, n72.a("aNzvKt3bSw==\n", "VK+KXvDkda8=\n"));
        this.akSecret = str;
    }

    public final void setAppKey(String str) {
        rt0.f(str, n72.a("pqc7S3H8qw==\n", "mtReP1zDlTg=\n"));
        this.appKey = str;
    }

    public final void setOnDbUpdateCallback(Function1<? super Double, pi2> function1) {
        rt0.f(function1, n72.a("0yK5VYJvUpY=\n", "v0vKIecBN+Q=\n"));
        this.onDbUpdated = function1;
    }

    public final void setToken(String str) {
        rt0.f(str, n72.a("EXmxquJrrw==\n", "LQrU3s9UkQ4=\n"));
        this.token = str;
    }

    public final void translateToVoice(Context context, String str, Function0<pi2> function0, Function0<pi2> function02) {
        rt0.f(context, n72.a("5JrLf9Y5xA==\n", "h/WlC7NBsGc=\n"));
        rt0.f(str, n72.a("ta3aIg==\n", "wciiVr0KloQ=\n"));
        rt0.f(function0, n72.a("OCcFRdT1+M4yLQ==\n", "V0lVN7GFmbw=\n"));
        rt0.f(function02, n72.a("jqreTmyBOc2Vofk=\n", "4cSdIQHxVag=\n"));
        eg.b(ViewModelKt.getViewModelScope(this), q40.b(), null, new e(str, context, function02, function0, null), 2, null);
    }

    public final void updateAiChatCount(int i, Function0<pi2> function0, Function0<pi2> function02, Function1<? super String, pi2> function1) {
        rt0.f(function0, n72.a("tNPISQe+\n", "272bLGna5LU=\n"));
        rt0.f(function02, n72.a("Ok/yXcUsQ3EmRA==\n", "VSGgOLZcLB8=\n"));
        rt0.f(function1, n72.a("T8x1j/w+qw==\n", "IKIw/Y5R2Zc=\n"));
        LCUser lCUserH = gn0.a.h();
        if (lCUserH != null) {
            lCUserH.put(n72.a("rXT6TUKqnty5c80=\n", "zB25JSPe3bM=\n"), String.valueOf(i));
            lCUserH.put(n72.a("XFfdTVLFv/REQg==\n", "KSe5LCag650=\n"), String.valueOf(System.currentTimeMillis()));
            Observable<? extends LCObject> observableSaveInBackground = lCUserH.saveInBackground();
            if (observableSaveInBackground != null) {
                observableSaveInBackground.subscribe(new f(function0, function1, function02));
            }
        }
    }
}
