package com.cofbro.qian;

import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import com.cofbro.qian.TextActivity;
import com.cofbro.qian.databinding.ActivityTextBinding;
import defpackage.mi0;
import defpackage.n72;
import defpackage.nc2;
import defpackage.rt0;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import kotlin.jvm.functions.Function1;

/* loaded from: classes.dex */
public final class TextActivity extends BaseActivityLate<ActivityTextBinding> {

    public /* synthetic */ class a extends mi0 implements Function1 {
        public static final a m = new a();

        public a() {
            super(1, ActivityTextBinding.class, n72.a("xtnCeNInUg==\n", "r7ekFLNTNzw=\n"), n72.a("UnFcktXCQH13flSaxtlMMRRpU5vDmWk0QnBPiv3YQzlaa1+Mj59pNlRyFZ3b0EcnVDBLl9XYCjFa\na1uc3dhBPFV4Fb/XwkwjUmtDqtHOURdScV6X2tEe\n", "Ox86/rS2JVU=\n"), 0);
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: l, reason: merged with bridge method [inline-methods] */
        public final ActivityTextBinding invoke(LayoutInflater layoutInflater) {
            rt0.f(layoutInflater, n72.a("egI=\n", "CjJeA5QQKrI=\n"));
            return ActivityTextBinding.inflate(layoutInflater);
        }
    }

    public TextActivity() {
        super(a.m);
    }

    public static final void L(TextActivity textActivity, View view) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        rt0.f(textActivity, n72.a("OptvD8z+\n", "TvMGfOjOxRA=\n"));
        textActivity.getAssets();
        File file = new File(textActivity.getCacheDir(), n72.a("YckW0FyIixphyg==\n", "ALxyuTP7pW0=\n"));
        if (!file.exists()) {
            file.createNewFile();
        }
        byte[] bArrA = nc2.a(textActivity, n72.a("Gixdol+5HM8cNw==\n", "dVkp0irNMq0=\n"));
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        fileOutputStream.write(new byte[44]);
        fileOutputStream.write(bArrA);
        fileOutputStream.close();
        MediaPlayer mediaPlayer = new MediaPlayer();
        mediaPlayer.setDataSource(file.getPath());
        mediaPlayer.prepare();
        mediaPlayer.start();
    }

    public static final void M(TextActivity textActivity, View view) {
        rt0.f(textActivity, n72.a("sohxSqf0\n", "xuAYOYPERsA=\n"));
        textActivity.K();
    }

    @Override // com.cofbro.qian.BaseActivityLate
    public void H() {
        ((ActivityTextBinding) getBinding()).button.setOnClickListener(new View.OnClickListener() { // from class: mc2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
                TextActivity.L(this.a, view);
            }
        });
    }

    public final void K() {
    }

    @Override // com.cofbro.qian.BaseActivityLate, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ((ActivityTextBinding) getBinding()).getRoot().setOnClickListener(new View.OnClickListener() { // from class: lc2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TextActivity.M(this.a, view);
            }
        });
    }
}
