package defpackage;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Configuration;
import android.media.SoundPool;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import cn.leancloud.websocket.OKWebSocketClient;
import com.facebook.react.uimanager.ViewProps;
import com.luck.picture.lib.R$anim;
import com.luck.picture.lib.R$raw;
import com.luck.picture.lib.R$string;
import com.luck.picture.lib.basic.PictureSelectorSupporterActivity;
import com.luck.picture.lib.basic.PictureSelectorTransparentActivity;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.service.ForegroundService;
import defpackage.wk1;
import defpackage.zl1;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public abstract class fl1 extends Fragment {
    public pk1 a;
    public int b = 1;
    public sm0 c;
    public h12 d;
    public Dialog e;
    public SoundPool f;
    public int g;
    public long i;
    public Dialog j;
    public Context m;

    public class a implements pg1 {
        public a() {
        }

        @Override // defpackage.pg1
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(ArrayList arrayList) {
            fl1.this.t0(arrayList);
        }
    }

    public class b implements wg1 {
        public final /* synthetic */ ConcurrentHashMap a;
        public final /* synthetic */ ArrayList b;

        public b(ConcurrentHashMap concurrentHashMap, ArrayList arrayList) {
            this.a = concurrentHashMap;
            this.b = arrayList;
        }

        @Override // defpackage.wg1
        public void a(String str, String str2) {
            LocalMedia localMedia = (LocalMedia) this.a.get(str);
            if (localMedia != null) {
                localMedia.t0(str2);
                this.a.remove(str);
            }
            if (this.a.size() == 0) {
                fl1.this.e0(this.b);
            }
        }
    }

    public class c implements wg1 {
        public final /* synthetic */ ArrayList a;
        public final /* synthetic */ ConcurrentHashMap b;

        public c(ArrayList arrayList, ConcurrentHashMap concurrentHashMap) {
            this.a = arrayList;
            this.b = concurrentHashMap;
        }

        @Override // defpackage.wg1
        public void a(String str, String str2) {
            if (TextUtils.isEmpty(str)) {
                fl1.this.R(this.a);
                return;
            }
            LocalMedia localMedia = (LocalMedia) this.b.get(str);
            if (localMedia != null) {
                localMedia.u0(str2);
                this.b.remove(str);
            }
            if (this.b.size() == 0) {
                fl1.this.R(this.a);
            }
        }
    }

    public class d extends zl1.e {
        public final /* synthetic */ ConcurrentHashMap f;
        public final /* synthetic */ ArrayList g;

        public class a implements wg1 {
            public a() {
            }

            @Override // defpackage.wg1
            public void a(String str, String str2) {
                LocalMedia localMedia;
                if (TextUtils.isEmpty(str) || (localMedia = (LocalMedia) d.this.f.get(str)) == null) {
                    return;
                }
                if (TextUtils.isEmpty(localMedia.y())) {
                    localMedia.r0(str2);
                }
                if (fl1.this.d.S) {
                    localMedia.m0(str2);
                    localMedia.l0(!TextUtils.isEmpty(str2));
                }
                d.this.f.remove(str);
            }
        }

        public d(ConcurrentHashMap concurrentHashMap, ArrayList arrayList) {
            this.f = concurrentHashMap;
            this.g = arrayList;
        }

        @Override // zl1.f
        /* renamed from: k, reason: merged with bridge method [inline-methods] */
        public ArrayList d() {
            Iterator it = this.f.entrySet().iterator();
            while (it.hasNext()) {
                LocalMedia localMedia = (LocalMedia) ((Map.Entry) it.next()).getValue();
                if (fl1.this.d.S || TextUtils.isEmpty(localMedia.y())) {
                    fl1 fl1Var = fl1.this;
                    fl1Var.d.N0.a(fl1Var.S(), localMedia.v(), localMedia.r(), new a());
                }
            }
            return this.g;
        }

        @Override // zl1.f
        /* renamed from: l, reason: merged with bridge method [inline-methods] */
        public void i(ArrayList arrayList) {
            zl1.d(this);
            fl1.this.Q(arrayList);
        }
    }

    public class e extends zl1.e {
        public final /* synthetic */ ArrayList f;

        public class a {
            public a() {
            }
        }

        public e(ArrayList arrayList) {
            this.f = arrayList;
        }

        @Override // zl1.f
        /* renamed from: k, reason: merged with bridge method [inline-methods] */
        public ArrayList d() {
            if (this.f.size() <= 0) {
                return this.f;
            }
            fl1.this.d.getClass();
            fl1.this.S();
            boolean z = fl1.this.d.S;
            new a();
            throw null;
        }

        @Override // zl1.f
        /* renamed from: l, reason: merged with bridge method [inline-methods] */
        public void i(ArrayList arrayList) {
            zl1.d(this);
            fl1.this.Q(arrayList);
        }
    }

    public class f implements View.OnKeyListener {
        public f() {
        }

        @Override // android.view.View.OnKeyListener
        public boolean onKey(View view, int i, KeyEvent keyEvent) {
            if (i != 4 || keyEvent.getAction() != 1) {
                return false;
            }
            fl1.this.o0();
            return true;
        }
    }

    public class g implements vg1 {
        public g() {
        }

        @Override // defpackage.vg1
        public void a(View view, int i) {
            if (i == 0) {
                fl1.this.d.getClass();
                fl1.this.y0();
            } else {
                if (i != 1) {
                    return;
                }
                fl1.this.d.getClass();
                fl1.this.B0();
            }
        }
    }

    public class h implements wk1.a {
        public h() {
        }

        @Override // wk1.a
        public void a(boolean z, DialogInterface dialogInterface) {
            fl1 fl1Var = fl1.this;
            if (fl1Var.d.b && z) {
                fl1Var.o0();
            }
        }
    }

    public class i implements pk1 {
        public i() {
        }

        @Override // defpackage.pk1
        public void a() {
            fl1.this.P0();
        }

        @Override // defpackage.pk1
        public void b() {
            fl1.this.X(ok1.b);
        }
    }

    public class j implements pk1 {
        public j() {
        }

        @Override // defpackage.pk1
        public void a() {
            fl1.this.Q0();
        }

        @Override // defpackage.pk1
        public void b() {
            fl1.this.X(ok1.b);
        }
    }

    public class k extends zl1.e {
        public final /* synthetic */ Intent f;

        public k(Intent intent) {
            this.f = intent;
        }

        @Override // zl1.f
        /* renamed from: k, reason: merged with bridge method [inline-methods] */
        public LocalMedia d() {
            String strU = fl1.this.U(this.f);
            if (!TextUtils.isEmpty(strU)) {
                fl1.this.d.a0 = strU;
            }
            if (TextUtils.isEmpty(fl1.this.d.a0)) {
                return null;
            }
            if (fl1.this.d.a == f12.b()) {
                fl1.this.E();
            }
            fl1 fl1Var = fl1.this;
            LocalMedia localMediaQ = fl1Var.q(fl1Var.d.a0);
            localMediaQ.O(true);
            return localMediaQ;
        }

        @Override // zl1.f
        /* renamed from: l, reason: merged with bridge method [inline-methods] */
        public void i(LocalMedia localMedia) {
            zl1.d(this);
            if (localMedia != null) {
                fl1.this.u0(localMedia);
                fl1.this.N(localMedia);
            }
            fl1.this.d.a0 = "";
        }
    }

    public class l implements wg1 {
        public final /* synthetic */ ArrayList a;
        public final /* synthetic */ ConcurrentHashMap b;

        public l(ArrayList arrayList, ConcurrentHashMap concurrentHashMap) {
            this.a = arrayList;
            this.b = concurrentHashMap;
        }

        @Override // defpackage.wg1
        public void a(String str, String str2) {
            if (TextUtils.isEmpty(str)) {
                fl1.this.t0(this.a);
                return;
            }
            LocalMedia localMedia = (LocalMedia) this.b.get(str);
            if (localMedia != null) {
                if (!k02.f()) {
                    localMedia.R(str2);
                    localMedia.S(!TextUtils.isEmpty(str2));
                } else if (!TextUtils.isEmpty(str2) && (str2.contains("Android/data/") || str2.contains("data/user/"))) {
                    localMedia.R(str2);
                    localMedia.S(!TextUtils.isEmpty(str2));
                    localMedia.r0(localMedia.h());
                }
                this.b.remove(str);
            }
            if (this.b.size() == 0) {
                fl1.this.t0(this.a);
            }
        }
    }

    public static String W(Context context, String str, int i2) {
        return ol1.j(str) ? context.getString(R$string.ps_message_video_max_num, String.valueOf(i2)) : ol1.e(str) ? context.getString(R$string.ps_message_audio_max_num, String.valueOf(i2)) : context.getString(R$string.ps_message_max_num, String.valueOf(i2));
    }

    public boolean A() {
        this.d.getClass();
        return false;
    }

    public void A0() {
        this.d.getClass();
        throw new NullPointerException(kh1.class.getSimpleName() + " interface needs to be implemented for recording");
    }

    public boolean B(LocalMedia localMedia, boolean z, String str, int i2, long j2, long j3) {
        h12 h12Var = this.d;
        long j4 = h12Var.z;
        if (j4 > 0 && j2 > j4) {
            h12Var.getClass();
            O0(getString(R$string.ps_select_max_size, il1.g(this.d.z)));
            return true;
        }
        long j5 = h12Var.A;
        if (j5 > 0 && j2 < j5) {
            h12Var.getClass();
            O0(getString(R$string.ps_select_min_size, il1.g(this.d.A)));
            return true;
        }
        if (!ol1.j(str)) {
            h12 h12Var2 = this.d;
            if (h12Var2.j != 2 || z) {
                return false;
            }
            int size = h12Var2.h().size();
            h12 h12Var3 = this.d;
            if (size < h12Var3.k) {
                return false;
            }
            h12Var3.getClass();
            O0(getString(R$string.ps_message_max_num, Integer.valueOf(this.d.k)));
            return true;
        }
        h12 h12Var4 = this.d;
        if (h12Var4.j == 2) {
            if (h12Var4.m <= 0) {
                h12Var4.getClass();
                O0(getString(R$string.ps_rule));
                return true;
            }
            if (!z) {
                int size2 = h12Var4.h().size();
                h12 h12Var5 = this.d;
                if (size2 >= h12Var5.k) {
                    h12Var5.getClass();
                    O0(getString(R$string.ps_message_max_num, Integer.valueOf(this.d.k)));
                    return true;
                }
            }
            if (!z) {
                h12 h12Var6 = this.d;
                if (i2 >= h12Var6.m) {
                    h12Var6.getClass();
                    O0(W(S(), str, this.d.m));
                    return true;
                }
            }
        }
        if (!z && this.d.t > 0) {
            long jI = qz.i(j3);
            h12 h12Var7 = this.d;
            if (jI < h12Var7.t) {
                h12Var7.getClass();
                O0(getString(R$string.ps_select_video_min_second, Integer.valueOf(this.d.t / OKWebSocketClient.CODE.NORMAL_CLOSE)));
                return true;
            }
        }
        if (z || this.d.s <= 0) {
            return false;
        }
        long jI2 = qz.i(j3);
        h12 h12Var8 = this.d;
        if (jI2 <= h12Var8.s) {
            return false;
        }
        h12Var8.getClass();
        O0(getString(R$string.ps_select_video_max_second, Integer.valueOf(this.d.s / OKWebSocketClient.CODE.NORMAL_CLOSE)));
        return true;
    }

    public void B0() {
        String[] strArr = ok1.b;
        r0(true, strArr);
        this.d.getClass();
        mk1.b().m(this, strArr, new j());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int C(LocalMedia localMedia, boolean z) {
        this.d.getClass();
        if (a0(localMedia, z) != 200) {
            return -1;
        }
        ArrayList arrayListH = this.d.h();
        int i2 = 1;
        if (z) {
            arrayListH.remove(localMedia);
        } else {
            if (this.d.j == 1 && arrayListH.size() > 0) {
                F0((LocalMedia) arrayListH.get(0));
                arrayListH.clear();
            }
            arrayListH.add(localMedia);
            localMedia.k0(arrayListH.size());
            C0();
            i2 = 0;
        }
        G0(i2 ^ 1, localMedia);
        return i2;
    }

    public final void C0() {
        SoundPool soundPool = this.f;
        if (soundPool == null || !this.d.M) {
            return;
        }
        soundPool.play(this.g, 0.1f, 0.5f, 0, 1, 1.0f);
    }

    public final void D(ArrayList arrayList) {
        N0();
        zl1.h(new e(arrayList));
    }

    public final void D0() {
        try {
            SoundPool soundPool = this.f;
            if (soundPool != null) {
                soundPool.release();
                this.f = null;
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void E() {
        String str;
        try {
            if (TextUtils.isEmpty(this.d.X)) {
                return;
            }
            InputStream inputStreamA = ol1.d(this.d.a0) ? gl1.a(S(), Uri.parse(this.d.a0)) : new FileInputStream(this.d.a0);
            if (TextUtils.isEmpty(this.d.V)) {
                str = "";
            } else {
                h12 h12Var = this.d;
                if (h12Var.b) {
                    str = h12Var.V;
                } else {
                    str = System.currentTimeMillis() + "_" + this.d.V;
                }
            }
            Context contextS = S();
            h12 h12Var2 = this.d;
            File fileB = il1.b(contextS, h12Var2.a, str, "", h12Var2.X);
            if (il1.r(inputStreamA, new FileOutputStream(fileB.getAbsolutePath()))) {
                aa1.b(S(), this.d.a0);
                this.d.a0 = fileB.getAbsolutePath();
            }
        } catch (FileNotFoundException e2) {
            e2.printStackTrace();
        }
    }

    public void E0(boolean z) {
    }

    public final void F() {
        h12 h12Var = this.d;
        if (h12Var.t0) {
            if (h12Var.M0 == null) {
                dl1.c().a();
            }
            this.d.getClass();
            dl1.c().a();
        }
    }

    public void F0(LocalMedia localMedia) {
        if (m2.c(getActivity())) {
            return;
        }
        List listU0 = getActivity().getSupportFragmentManager().u0();
        for (int i2 = 0; i2 < listU0.size(); i2++) {
            Fragment fragment = (Fragment) listU0.get(i2);
            if (fragment instanceof fl1) {
                ((fl1) fragment).m0(localMedia);
            }
        }
    }

    public final void G() {
        if (this.d.L0 == null) {
            dl1.c().a();
        }
    }

    public void G0(boolean z, LocalMedia localMedia) {
        if (m2.c(getActivity())) {
            return;
        }
        List listU0 = getActivity().getSupportFragmentManager().u0();
        for (int i2 = 0; i2 < listU0.size(); i2++) {
            Fragment fragment = (Fragment) listU0.get(i2);
            if (fragment instanceof fl1) {
                ((fl1) fragment).w0(z, localMedia);
            }
        }
    }

    public final void H() {
        h12 h12Var = this.d;
        if (h12Var.r0) {
            h12Var.getClass();
            dl1.c().a();
        }
    }

    public void H0() {
        if (m2.c(getActivity())) {
            return;
        }
        List listU0 = getActivity().getSupportFragmentManager().u0();
        for (int i2 = 0; i2 < listU0.size(); i2++) {
            Fragment fragment = (Fragment) listU0.get(i2);
            if (fragment instanceof fl1) {
                ((fl1) fragment).f0();
            }
        }
    }

    public final void I() {
        h12 h12Var = this.d;
        if (h12Var.u0) {
            h12Var.getClass();
            dl1.c().a();
        }
        h12 h12Var2 = this.d;
        if (h12Var2.v0) {
            h12Var2.getClass();
            dl1.c().a();
        }
    }

    public void I0(long j2) {
        this.i = j2;
    }

    public final void J() {
        h12 h12Var = this.d;
        if (h12Var.q0 && h12Var.P0 == null) {
            dl1.c().a();
        }
    }

    public void J0(pk1 pk1Var) {
        this.a = pk1Var;
    }

    public final void K() {
        h12 h12Var = this.d;
        if (h12Var.w0) {
            if (h12Var.N0 == null) {
                dl1.c().a();
            }
            this.d.getClass();
            dl1.c().a();
        }
    }

    public void K0() {
        if (m2.c(getActivity())) {
            return;
        }
        getActivity().setRequestedOrientation(this.d.h);
    }

    public final void L() {
        if (this.d.O0 == null) {
            dl1.c().a();
        }
    }

    public void L0(View view) {
        view.setFocusableInTouchMode(true);
        view.requestFocus();
        view.setOnKeyListener(new f());
    }

    public void M() {
        try {
            if (!m2.c(getActivity()) && this.e.isShowing()) {
                this.e.dismiss();
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void M0() {
        h12 h12Var = this.d;
        if (h12Var.K) {
            nr0.c(requireActivity(), h12Var.K0.c().W());
        }
    }

    public void N(LocalMedia localMedia) {
    }

    public void N0() {
        try {
            if (m2.c(getActivity()) || this.e.isShowing()) {
                return;
            }
            this.e.show();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void O(Intent intent) {
        zl1.h(new k(intent));
    }

    public final void O0(String str) {
        if (m2.c(getActivity())) {
            return;
        }
        try {
            Dialog dialog = this.j;
            if (dialog == null || !dialog.isShowing()) {
                iw1 iw1VarA = iw1.a(S(), str);
                this.j = iw1VarA;
                iw1VarA.show();
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void P() {
        if (!s() && isAdded()) {
            ArrayList arrayList = new ArrayList(this.d.h());
            if (u()) {
                h0(arrayList);
                return;
            }
            if (w()) {
                q0(arrayList);
                return;
            }
            if (t()) {
                g0(arrayList);
            } else if (v()) {
                p0(arrayList);
            } else {
                t0(arrayList);
            }
        }
    }

    public void P0() {
        if (m2.c(getActivity())) {
            return;
        }
        r0(false, null);
        this.d.getClass();
        Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
        if (intent.resolveActivity(getActivity().getPackageManager()) != null) {
            ForegroundService.c(S(), this.d.p0);
            Uri uriC = y91.c(S(), this.d);
            if (uriC != null) {
                if (this.d.i) {
                    intent.putExtra("android.intent.extras.CAMERA_FACING", 1);
                }
                intent.putExtra("output", uriC);
                startActivityForResult(intent, 909);
            }
        }
    }

    public final void Q(ArrayList arrayList) {
        N0();
        if (r()) {
            p(arrayList);
        } else if (A()) {
            S0(arrayList);
        } else {
            e0(arrayList);
        }
    }

    public void Q0() {
        if (m2.c(getActivity())) {
            return;
        }
        r0(false, null);
        this.d.getClass();
        Intent intent = new Intent("android.media.action.VIDEO_CAPTURE");
        if (intent.resolveActivity(getActivity().getPackageManager()) != null) {
            ForegroundService.c(S(), this.d.p0);
            Uri uriD = y91.d(S(), this.d);
            if (uriD != null) {
                intent.putExtra("output", uriD);
                if (this.d.i) {
                    intent.putExtra("android.intent.extras.CAMERA_FACING", 1);
                }
                intent.putExtra("android.intent.extra.quickCapture", this.d.j0);
                intent.putExtra("android.intent.extra.durationLimit", this.d.u);
                intent.putExtra("android.intent.extra.videoQuality", this.d.p);
                startActivityForResult(intent, 909);
            }
        }
    }

    public final void R(ArrayList arrayList) {
        if (A()) {
            S0(arrayList);
        } else {
            e0(arrayList);
        }
    }

    public final void R0(ArrayList arrayList) {
        N0();
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            LocalMedia localMedia = (LocalMedia) arrayList.get(i2);
            concurrentHashMap.put(localMedia.v(), localMedia);
        }
        if (concurrentHashMap.size() == 0) {
            Q(arrayList);
        } else {
            zl1.h(new d(concurrentHashMap, arrayList));
        }
    }

    public Context S() {
        Context context = getContext();
        if (context != null) {
            return context;
        }
        Context contextB = dl1.c().b();
        return contextB != null ? contextB : this.m;
    }

    public final void S0(ArrayList arrayList) {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            LocalMedia localMedia = (LocalMedia) arrayList.get(i2);
            String strE = localMedia.e();
            if (ol1.j(localMedia.r()) || ol1.o(strE)) {
                concurrentHashMap.put(strE, localMedia);
            }
        }
        if (concurrentHashMap.size() == 0) {
            e0(arrayList);
            return;
        }
        Iterator it = concurrentHashMap.entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            this.d.getClass();
            S();
            new b(concurrentHashMap, arrayList);
            throw null;
        }
    }

    public long T() {
        long j2 = this.i;
        if (j2 > 50) {
            j2 -= 50;
        }
        if (j2 >= 0) {
            return j2;
        }
        return 0L;
    }

    public String U(Intent intent) {
        if (intent == null) {
            return null;
        }
        Uri data = (Uri) intent.getParcelableExtra("output");
        String str = this.d.a0;
        boolean z = TextUtils.isEmpty(str) || ol1.d(str) || new File(str).exists();
        if ((this.d.a == f12.b() || !z) && data == null) {
            data = intent.getData();
        }
        if (data == null) {
            return null;
        }
        return ol1.d(data.toString()) ? data.toString() : data.getPath();
    }

    public int V() {
        return 0;
    }

    public void X(String[] strArr) {
        ok1.a = strArr;
        if (strArr != null && strArr.length > 0) {
            s52.b(S(), strArr[0], true);
        }
        this.d.getClass();
        tk1.a(this, 1102);
    }

    public void Y(String[] strArr) {
    }

    public void Z() {
        if (this.d == null) {
            this.d = i12.c().d();
        }
        h12 h12Var = this.d;
        if (h12Var == null || h12Var.B == -2) {
            return;
        }
        FragmentActivity activity = getActivity();
        h12 h12Var2 = this.d;
        ll1.d(activity, h12Var2.B, h12Var2.C);
    }

    public int a0(LocalMedia localMedia, boolean z) {
        String strR = localMedia.r();
        long jN = localMedia.n();
        long jZ = localMedia.z();
        ArrayList arrayListH = this.d.h();
        h12 h12Var = this.d;
        if (!h12Var.P) {
            return y(localMedia, z, strR, h12Var.f(), jZ, jN) ? -1 : 200;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < arrayListH.size(); i3++) {
            if (ol1.j(((LocalMedia) arrayListH.get(i3)).r())) {
                i2++;
            }
        }
        return B(localMedia, z, strR, i2, jZ, jN) ? -1 : 200;
    }

    public boolean b0() {
        return (getActivity() instanceof PictureSelectorSupporterActivity) || (getActivity() instanceof PictureSelectorTransparentActivity);
    }

    public final void c0(ArrayList arrayList) {
        if (this.d.S) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                LocalMedia localMedia = (LocalMedia) arrayList.get(i2);
                localMedia.l0(true);
                localMedia.m0(localMedia.v());
            }
        }
    }

    public void d0() {
        if (m2.c(getActivity())) {
            return;
        }
        if (!isStateSaved()) {
            this.d.getClass();
            getActivity().getSupportFragmentManager().b1();
        }
        List listU0 = getActivity().getSupportFragmentManager().u0();
        for (int i2 = 0; i2 < listU0.size(); i2++) {
            Fragment fragment = (Fragment) listU0.get(i2);
            if (fragment instanceof fl1) {
                ((fl1) fragment).n0();
            }
        }
    }

    public final void e0(ArrayList arrayList) {
        if (m2.c(getActivity())) {
            return;
        }
        M();
        h12 h12Var = this.d;
        if (h12Var.s0) {
            getActivity().setResult(-1, tl1.g(arrayList));
            v0(-1, arrayList);
        } else {
            qh1 qh1Var = h12Var.P0;
            if (qh1Var != null) {
                qh1Var.b(arrayList);
            }
        }
        l0();
    }

    public void f0() {
    }

    public void g0(ArrayList arrayList) {
        N0();
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        ArrayList arrayList2 = new ArrayList();
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            LocalMedia localMedia = (LocalMedia) arrayList.get(i2);
            String strE = localMedia.e();
            if (!ol1.h(strE)) {
                h12 h12Var = this.d;
                if ((!h12Var.S || !h12Var.H0) && ol1.i(localMedia.r())) {
                    arrayList2.add(ol1.d(strE) ? Uri.parse(strE) : Uri.fromFile(new File(strE)));
                    concurrentHashMap.put(strE, localMedia);
                }
            }
        }
        if (concurrentHashMap.size() == 0) {
            t0(arrayList);
        } else {
            this.d.M0.a(S(), arrayList2, new l(arrayList, concurrentHashMap));
        }
    }

    public void h0(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        Uri uriFromFile = null;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            LocalMedia localMedia = (LocalMedia) arrayList.get(i2);
            arrayList2.add(localMedia.e());
            if (uriFromFile == null && ol1.i(localMedia.r())) {
                String strE = localMedia.e();
                uriFromFile = (ol1.d(strE) || ol1.h(strE)) ? Uri.parse(strE) : Uri.fromFile(new File(strE));
                Uri.fromFile(new File(new File(wc0.b(S(), 1)).getAbsolutePath(), qz.c("CROP_") + ".jpg"));
            }
        }
        this.d.getClass();
        throw null;
    }

    public void i0(Intent intent) {
    }

    public void j0() {
    }

    public void k0() {
    }

    public void l0() {
        if (!m2.c(getActivity())) {
            if (b0()) {
                this.d.getClass();
                getActivity().finish();
            } else {
                List listU0 = getActivity().getSupportFragmentManager().u0();
                for (int i2 = 0; i2 < listU0.size(); i2++) {
                    if (((Fragment) listU0.get(i2)) instanceof fl1) {
                        d0();
                    }
                }
            }
        }
        i12.c().b();
    }

    public void m0(LocalMedia localMedia) {
    }

    public void n0() {
    }

    public void o0() {
        if (m2.c(getActivity())) {
            return;
        }
        h12 h12Var = this.d;
        if (h12Var.s0) {
            getActivity().setResult(0);
            v0(0, null);
        } else {
            qh1 qh1Var = h12Var.P0;
            if (qh1Var != null) {
                qh1Var.a();
            }
        }
        l0();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i2, int i3, Intent intent) {
        super.onActivityResult(i2, i3, intent);
        ForegroundService.d(S());
        if (i3 != -1) {
            if (i3 == 96) {
                Throwable thA = intent != null ? ny.a(intent) : new Throwable("image crop error");
                if (thA != null) {
                    ze2.c(S(), thA.getMessage());
                    return;
                }
                return;
            }
            if (i3 == 0) {
                if (i2 != 909) {
                    if (i2 == 1102) {
                        Y(ok1.a);
                        return;
                    }
                    return;
                } else {
                    if (TextUtils.isEmpty(this.d.a0)) {
                        return;
                    }
                    aa1.b(S(), this.d.a0);
                    this.d.a0 = "";
                    return;
                }
            }
            return;
        }
        if (i2 == 909) {
            O(intent);
            return;
        }
        if (i2 == 696) {
            i0(intent);
            return;
        }
        if (i2 == 69) {
            ArrayList arrayListH = this.d.h();
            try {
                if (arrayListH.size() == 1) {
                    LocalMedia localMedia = (LocalMedia) arrayListH.get(0);
                    Uri uriB = ny.b(intent);
                    localMedia.a0(uriB != null ? uriB.getPath() : "");
                    localMedia.Z(!TextUtils.isEmpty(localMedia.l()));
                    localMedia.U(ny.h(intent));
                    localMedia.T(ny.e(intent));
                    localMedia.V(ny.f(intent));
                    localMedia.W(ny.g(intent));
                    localMedia.X(ny.c(intent));
                    localMedia.Y(ny.d(intent));
                    localMedia.r0(localMedia.l());
                } else {
                    String stringExtra = intent.getStringExtra("output");
                    if (TextUtils.isEmpty(stringExtra)) {
                        stringExtra = intent.getStringExtra("com.yalantis.ucrop.OutputUri");
                    }
                    JSONArray jSONArray = new JSONArray(stringExtra);
                    if (jSONArray.length() == arrayListH.size()) {
                        for (int i4 = 0; i4 < arrayListH.size(); i4++) {
                            LocalMedia localMedia2 = (LocalMedia) arrayListH.get(i4);
                            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i4);
                            localMedia2.a0(jSONObjectOptJSONObject.optString("outPutPath"));
                            localMedia2.Z(!TextUtils.isEmpty(localMedia2.l()));
                            localMedia2.U(jSONObjectOptJSONObject.optInt("imageWidth"));
                            localMedia2.T(jSONObjectOptJSONObject.optInt("imageHeight"));
                            localMedia2.V(jSONObjectOptJSONObject.optInt("offsetX"));
                            localMedia2.W(jSONObjectOptJSONObject.optInt("offsetY"));
                            localMedia2.X((float) jSONObjectOptJSONObject.optDouble(ViewProps.ASPECT_RATIO));
                            localMedia2.Y(jSONObjectOptJSONObject.optString("customExtraData"));
                            localMedia2.r0(localMedia2.l());
                        }
                    }
                }
            } catch (Exception e2) {
                e2.printStackTrace();
                ze2.c(S(), e2.getMessage());
            }
            ArrayList arrayList = new ArrayList(arrayListH);
            if (t()) {
                g0(arrayList);
            } else if (v()) {
                p0(arrayList);
            } else {
                t0(arrayList);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        Z();
        s0();
        super.onAttach(context);
        this.m = context;
        getParentFragment();
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        Z();
    }

    @Override // androidx.fragment.app.Fragment
    public Animation onCreateAnimation(int i2, boolean z, int i3) {
        Animation animationLoadAnimation;
        am1 am1VarE = this.d.K0.e();
        if (z) {
            animationLoadAnimation = am1VarE.a != 0 ? AnimationUtils.loadAnimation(S(), am1VarE.a) : AnimationUtils.loadAnimation(S(), R$anim.ps_anim_alpha_enter);
            I0(animationLoadAnimation.getDuration());
            j0();
        } else {
            animationLoadAnimation = am1VarE.b != 0 ? AnimationUtils.loadAnimation(S(), am1VarE.b) : AnimationUtils.loadAnimation(S(), R$anim.ps_anim_alpha_exit);
            k0();
        }
        return animationLoadAnimation;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return V() != 0 ? layoutInflater.inflate(V(), viewGroup, false) : super.onCreateView(layoutInflater, viewGroup, bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        D0();
        super.onDestroy();
    }

    @Override // androidx.fragment.app.Fragment
    public void onRequestPermissionsResult(int i2, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i2, strArr, iArr);
        if (this.a != null) {
            mk1.b().k(iArr, this.a);
            this.a = null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.d = i12.c().d();
        wc0.c(view.getContext());
        this.d.getClass();
        this.d.getClass();
        this.e = new ml1(S());
        K0();
        M0();
        L0(requireView());
        h12 h12Var = this.d;
        if (!h12Var.M || h12Var.b) {
            return;
        }
        SoundPool soundPool = new SoundPool(1, 3, 0);
        this.f = soundPool;
        this.g = soundPool.load(S(), R$raw.ps_click_music, 1);
    }

    public final void p(ArrayList arrayList) {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            LocalMedia localMedia = (LocalMedia) arrayList.get(i2);
            if (!ol1.e(localMedia.r())) {
                concurrentHashMap.put(localMedia.e(), localMedia);
            }
        }
        if (concurrentHashMap.size() == 0) {
            R(arrayList);
            return;
        }
        Iterator it = concurrentHashMap.entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            LocalMedia localMedia2 = (LocalMedia) entry.getValue();
            this.d.getClass();
            S();
            localMedia2.r();
            new c(arrayList, concurrentHashMap);
            throw null;
        }
    }

    public void p0(ArrayList arrayList) {
        N0();
        h12 h12Var = this.d;
        if (h12Var.S && h12Var.H0) {
            t0(arrayList);
            return;
        }
        h12Var.getClass();
        S();
        new a();
        throw null;
    }

    public LocalMedia q(String str) {
        LocalMedia localMediaD = LocalMedia.d(S(), str);
        localMediaD.Q(this.d.a);
        if (!k02.f() || ol1.d(str)) {
            localMediaD.r0(null);
        } else {
            localMediaD.r0(str);
        }
        if (this.d.k0 && ol1.i(localMediaD.r())) {
            je.e(S(), str);
        }
        return localMediaD;
    }

    public void q0(ArrayList arrayList) {
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            if (ol1.i(((LocalMedia) arrayList.get(i2)).r())) {
                break;
            }
        }
        this.d.getClass();
        throw null;
    }

    public boolean r() {
        this.d.getClass();
        return false;
    }

    public void r0(boolean z, String[] strArr) {
        this.d.getClass();
    }

    public final boolean s() {
        h12 h12Var = this.d;
        if (h12Var.j == 2 && !h12Var.b) {
            if (h12Var.P) {
                ArrayList arrayListH = h12Var.h();
                int i2 = 0;
                int i3 = 0;
                for (int i4 = 0; i4 < arrayListH.size(); i4++) {
                    if (ol1.j(((LocalMedia) arrayListH.get(i4)).r())) {
                        i3++;
                    } else {
                        i2++;
                    }
                }
                h12 h12Var2 = this.d;
                int i5 = h12Var2.l;
                if (i5 > 0 && i2 < i5) {
                    h12Var2.getClass();
                    O0(getString(R$string.ps_min_img_num, String.valueOf(this.d.l)));
                    return true;
                }
                int i6 = h12Var2.n;
                if (i6 > 0 && i3 < i6) {
                    h12Var2.getClass();
                    O0(getString(R$string.ps_min_video_num, String.valueOf(this.d.n)));
                    return true;
                }
            } else {
                String strF = h12Var.f();
                if (ol1.i(strF)) {
                    h12 h12Var3 = this.d;
                    if (h12Var3.l > 0) {
                        int iG = h12Var3.g();
                        h12 h12Var4 = this.d;
                        if (iG < h12Var4.l) {
                            h12Var4.getClass();
                            O0(getString(R$string.ps_min_img_num, String.valueOf(this.d.l)));
                            return true;
                        }
                    }
                }
                if (ol1.j(strF)) {
                    h12 h12Var5 = this.d;
                    if (h12Var5.n > 0) {
                        int iG2 = h12Var5.g();
                        h12 h12Var6 = this.d;
                        if (iG2 < h12Var6.n) {
                            h12Var6.getClass();
                            O0(getString(R$string.ps_min_video_num, String.valueOf(this.d.n)));
                            return true;
                        }
                    }
                }
                if (ol1.e(strF)) {
                    h12 h12Var7 = this.d;
                    if (h12Var7.o > 0) {
                        int iG3 = h12Var7.g();
                        h12 h12Var8 = this.d;
                        if (iG3 < h12Var8.o) {
                            h12Var8.getClass();
                            O0(getString(R$string.ps_min_audio_num, String.valueOf(this.d.o)));
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public void s0() {
        G();
        L();
        F();
        K();
        I();
        J();
        H();
    }

    public boolean t() {
        if (this.d.M0 != null) {
            for (int i2 = 0; i2 < this.d.g(); i2++) {
                if (ol1.i(((LocalMedia) this.d.h().get(i2)).r())) {
                    return true;
                }
            }
        }
        return false;
    }

    public void t0(ArrayList arrayList) {
        if (z()) {
            R0(arrayList);
        } else if (x()) {
            D(arrayList);
        } else {
            c0(arrayList);
            Q(arrayList);
        }
    }

    public boolean u() {
        this.d.getClass();
        return false;
    }

    public final void u0(LocalMedia localMedia) {
        if (m2.c(getActivity())) {
            return;
        }
        if (k02.f()) {
            if (ol1.j(localMedia.r()) && ol1.d(localMedia.v())) {
                new nl1(getActivity(), localMedia.x());
                return;
            }
            return;
        }
        String strX = ol1.d(localMedia.v()) ? localMedia.x() : localMedia.v();
        new nl1(getActivity(), strX);
        if (ol1.i(localMedia.r())) {
            int iE = aa1.e(S(), new File(strX).getParent());
            if (iE != -1) {
                aa1.o(S(), iE);
            }
        }
    }

    public boolean v() {
        this.d.getClass();
        return false;
    }

    public void v0(int i2, ArrayList arrayList) {
    }

    public boolean w() {
        this.d.getClass();
        return false;
    }

    public void w0(boolean z, LocalMedia localMedia) {
    }

    public boolean x() {
        if (!k02.f()) {
            return false;
        }
        this.d.getClass();
        return false;
    }

    public void x0() {
        wk1 wk1VarN = wk1.n();
        wk1VarN.setOnItemClickListener(new g());
        wk1VarN.setOnDismissListener(new h());
        wk1VarN.show(getChildFragmentManager(), "PhotoItemSelectedDialog");
    }

    public boolean y(LocalMedia localMedia, boolean z, String str, String str2, long j2, long j3) {
        if (!ol1.l(str2, str)) {
            this.d.getClass();
            O0(getString(R$string.ps_rule));
            return true;
        }
        h12 h12Var = this.d;
        long j4 = h12Var.z;
        if (j4 > 0 && j2 > j4) {
            h12Var.getClass();
            O0(getString(R$string.ps_select_max_size, il1.g(this.d.z)));
            return true;
        }
        long j5 = h12Var.A;
        if (j5 > 0 && j2 < j5) {
            h12Var.getClass();
            O0(getString(R$string.ps_select_min_size, il1.g(this.d.A)));
            return true;
        }
        if (ol1.j(str)) {
            h12 h12Var2 = this.d;
            if (h12Var2.j == 2) {
                int i2 = h12Var2.m;
                if (i2 <= 0) {
                    i2 = h12Var2.k;
                }
                h12Var2.m = i2;
                if (!z) {
                    int iG = h12Var2.g();
                    h12 h12Var3 = this.d;
                    if (iG >= h12Var3.m) {
                        h12Var3.getClass();
                        O0(W(S(), str, this.d.m));
                        return true;
                    }
                }
            }
            if (!z && this.d.t > 0) {
                long jI = qz.i(j3);
                h12 h12Var4 = this.d;
                if (jI < h12Var4.t) {
                    h12Var4.getClass();
                    O0(getString(R$string.ps_select_video_min_second, Integer.valueOf(this.d.t / OKWebSocketClient.CODE.NORMAL_CLOSE)));
                    return true;
                }
            }
            if (z || this.d.s <= 0) {
                return false;
            }
            long jI2 = qz.i(j3);
            h12 h12Var5 = this.d;
            if (jI2 <= h12Var5.s) {
                return false;
            }
            h12Var5.getClass();
            O0(getString(R$string.ps_select_video_max_second, Integer.valueOf(this.d.s / OKWebSocketClient.CODE.NORMAL_CLOSE)));
            return true;
        }
        if (!ol1.e(str)) {
            h12 h12Var6 = this.d;
            if (h12Var6.j != 2 || z) {
                return false;
            }
            int size = h12Var6.h().size();
            h12 h12Var7 = this.d;
            if (size < h12Var7.k) {
                return false;
            }
            h12Var7.getClass();
            O0(W(S(), str, this.d.k));
            return true;
        }
        h12 h12Var8 = this.d;
        if (h12Var8.j == 2 && !z) {
            int size2 = h12Var8.h().size();
            h12 h12Var9 = this.d;
            if (size2 >= h12Var9.k) {
                h12Var9.getClass();
                O0(W(S(), str, this.d.k));
                return true;
            }
        }
        if (!z && this.d.t > 0) {
            long jI3 = qz.i(j3);
            h12 h12Var10 = this.d;
            if (jI3 < h12Var10.t) {
                h12Var10.getClass();
                O0(getString(R$string.ps_select_audio_min_second, Integer.valueOf(this.d.t / OKWebSocketClient.CODE.NORMAL_CLOSE)));
                return true;
            }
        }
        if (z || this.d.s <= 0) {
            return false;
        }
        long jI4 = qz.i(j3);
        h12 h12Var11 = this.d;
        if (jI4 <= h12Var11.s) {
            return false;
        }
        h12Var11.getClass();
        O0(getString(R$string.ps_select_audio_max_second, Integer.valueOf(this.d.s / OKWebSocketClient.CODE.NORMAL_CLOSE)));
        return true;
    }

    public void y0() {
        String[] strArr = ok1.b;
        r0(true, strArr);
        this.d.getClass();
        mk1.b().m(this, strArr, new i());
    }

    public boolean z() {
        return k02.f() && this.d.N0 != null;
    }

    public void z0() {
        h12 h12Var = this.d;
        int i2 = h12Var.a;
        if (i2 == 0) {
            if (h12Var.n0 == f12.c()) {
                y0();
                return;
            } else if (this.d.n0 == f12.d()) {
                B0();
                return;
            } else {
                x0();
                return;
            }
        }
        if (i2 == 1) {
            y0();
        } else if (i2 == 2) {
            B0();
        } else {
            if (i2 != 3) {
                return;
            }
            A0();
        }
    }
}
