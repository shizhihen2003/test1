package com.amap.api.col.p0002sl;

import android.graphics.Bitmap;
import android.text.TextUtils;
import cn.leancloud.im.v2.Conversation;
import defpackage.av2;
import defpackage.dt2;
import defpackage.es2;
import defpackage.ge2;
import defpackage.is2;
import defpackage.it2;
import defpackage.kv2;
import defpackage.ps2;
import defpackage.qr2;
import defpackage.ss2;
import defpackage.tt2;
import defpackage.ut2;
import defpackage.yu2;
import defpackage.z33;
import defpackage.zs2;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;

/* loaded from: classes.dex */
public final class a extends zs2 {
    public es2 p;

    public a(ArrayList arrayList, ge2 ge2Var) {
        super(arrayList);
        this.p = null;
        i(kv2.a(is2.c));
        e(5000);
        l(Conversation.STATUS_ON_MESSAGE);
    }

    public static byte[] T(Bitmap bitmap) {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            bitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
            return byteArrayOutputStream.toByteArray();
        } catch (Throwable th) {
            ut2.j(th, "TileServerHandler", "Bitmap2Bytes");
            return null;
        }
    }

    public static String c(String str) {
        StringBuffer stringBuffer = new StringBuffer();
        if (!TextUtils.isEmpty(str) && !str.startsWith(ps2.a().c())) {
            stringBuffer.append("&key=");
            stringBuffer.append(yu2.j(is2.c));
        }
        stringBuffer.append("&channel=amapapi");
        return stringBuffer.toString();
    }

    @Override // defpackage.zs2
    public final byte[] N() {
        return super.N();
    }

    public final int Q(byte[] bArr, it2 it2Var) {
        es2 es2Var;
        ss2 ss2Var;
        qr2 qr2Var;
        int i = -1;
        if (it2Var == null || bArr == null || (es2Var = this.p) == null || (ss2Var = es2Var.p) == null) {
            return -1;
        }
        try {
            int iB = ss2Var.b(null, bArr, false, it2Var.b());
            if (iB < 0) {
                return -1;
            }
            try {
                S(it2Var, iB);
                es2 es2Var2 = this.p;
                if (es2Var2 == null || !es2Var2.i) {
                    return iB;
                }
                byte[] bArrT = T(es2Var2.p.c(iB));
                es2 es2Var3 = this.p;
                if (es2Var3 == null || (qr2Var = es2Var3.q) == null) {
                    return iB;
                }
                qr2Var.g(bArrT, it2Var);
                return iB;
            } catch (Throwable th) {
                th = th;
                i = iB;
                ut2.j(th, "TileServerHandler", "saveImgToMemory");
                return i;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public final void R(es2 es2Var) {
        this.p = es2Var;
    }

    public final void S(it2 it2Var, int i) {
        es2 es2Var;
        dt2 dt2Var;
        it2 it2Var2;
        if (it2Var == null || i < 0 || (es2Var = this.p) == null || (dt2Var = es2Var.r) == null) {
            return;
        }
        synchronized (es2Var) {
            try {
                int size = dt2Var.size();
                int i2 = 0;
                while (true) {
                    if (i2 < size) {
                        if (i2 < dt2Var.size() && (it2Var2 = (it2) dt2Var.get(i2)) != null && it2Var2.equals(it2Var)) {
                            it2Var2.i = i;
                            break;
                        }
                        i2++;
                    } else {
                        break;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.zs2
    /* renamed from: U, reason: merged with bridge method [inline-methods] */
    public final ArrayList K(byte[] bArr) {
        int i;
        Object obj = this.m;
        ArrayList arrayList = null;
        if (obj != null && bArr != null) {
            try {
                int size = ((ArrayList) obj).size();
                for (int i2 = 0; i2 < size; i2++) {
                    it2 it2Var = (it2) ((ArrayList) this.m).get(i2);
                    if (Q(bArr, it2Var) < 0) {
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        it2 it2Var2 = new it2(it2Var);
                        if (this.p.k && (i = it2Var2.d) > 9 && !tt2.b(it2Var2.b, it2Var2.c, i)) {
                            it2Var2.j = true;
                        }
                        arrayList.add(it2Var2);
                    }
                }
            } catch (Throwable unused) {
            }
        }
        return arrayList;
    }

    @Override // defpackage.zs2
    /* renamed from: V, reason: merged with bridge method [inline-methods] */
    public final ArrayList L() {
        ArrayList arrayList = new ArrayList();
        Iterator it = ((ArrayList) this.m).iterator();
        while (it.hasNext()) {
            arrayList.add(new it2((it2) it.next()));
        }
        return arrayList;
    }

    @Override // defpackage.lx2
    public final Map q() {
        HashMap map = new HashMap();
        map.put("User-Agent", "AMAP_SDK_Android_2DMap_6.0.0");
        map.put("Accept-Encoding", "gzip");
        map.put("platinfo", String.format(Locale.US, "platform=Android&sdkversion=%s&product=%s", "6.0.0", "2dmap"));
        map.put("X-INFO", av2.b(is2.c));
        map.put("key", yu2.j(is2.c));
        map.put("logversion", "2.1");
        return map;
    }

    @Override // defpackage.lx2
    public final Map s() {
        return null;
    }

    @Override // defpackage.lx2
    public final String t() {
        int i = ((it2) ((ArrayList) this.m).get(0)).b;
        int i2 = ((it2) ((ArrayList) this.m).get(0)).c;
        int i3 = ((it2) ((ArrayList) this.m).get(0)).d;
        if (z33.i == 0 && i3 > 9 && !tt2.b(i, i2, i3)) {
            Locale locale = Locale.US;
            ps2.a();
            return String.format(locale, ps2.d(), Integer.valueOf(i3), Integer.valueOf(i), Integer.valueOf(i2));
        }
        int iPow = (int) Math.pow(2.0d, ((it2) ((ArrayList) this.m).get(0)).d);
        int i4 = ((it2) ((ArrayList) this.m).get(0)).b;
        if (i4 >= iPow) {
            i4 -= iPow;
        } else if (i4 < 0) {
            i4 += iPow;
        }
        String strA = this.p.m.a(i4, i2, i3);
        if (TextUtils.isEmpty(z33.h)) {
            strA = strA + c(strA);
        }
        ((it2) ((ArrayList) this.m).get(0)).a();
        return strA;
    }
}
