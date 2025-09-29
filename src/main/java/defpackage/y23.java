package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.alibaba.idst.nui.Constants;
import com.amap.api.col.p0002sl.mt;
import com.hyphenate.util.HanziToPinyin;
import java.nio.ByteBuffer;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class y23 {
    public StringBuilder a = new StringBuilder();

    public final mt a(String str, Context context, mx2 mx2Var) {
        mt mtVar = new mt("");
        mtVar.B(7);
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (!jSONObject.has("status") || !jSONObject.has("info")) {
                this.a.append("json is error ".concat(String.valueOf(str)));
            }
            String string = jSONObject.getString("status");
            String string2 = jSONObject.getString("info");
            if (string.equals(Constants.ModeFullMix)) {
                this.a.append("auth fail:".concat(String.valueOf(string2)));
            }
        } catch (Throwable th) {
            this.a.append("json exception error:" + th.getMessage());
            k33.b(th, "MapParser", "paseAuthFailurJson");
        }
        try {
            StringBuilder sb = this.a;
            sb.append("#SHA1AndPackage#");
            sb.append(yu2.i(context));
            String str2 = (String) ((List) mx2Var.b.get("gsid")).get(0);
            if (!TextUtils.isEmpty(str2)) {
                StringBuilder sb2 = this.a;
                sb2.append(" #gsid#");
                sb2.append(str2);
            }
            String str3 = mx2Var.c;
            if (!TextUtils.isEmpty(str3)) {
                this.a.append(" #csid#".concat(String.valueOf(str3)));
            }
        } catch (Throwable unused) {
        }
        mtVar.F(this.a.toString());
        if (this.a.length() > 0) {
            StringBuilder sb3 = this.a;
            sb3.delete(0, sb3.length());
        }
        return mtVar;
    }

    public final mt b(byte[] bArr) {
        mt mtVar;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        ByteBuffer byteBuffer = null;
        try {
            mtVar = new mt("");
        } catch (Throwable th) {
            try {
                mt mtVar2 = new mt("");
                mtVar2.B(5);
                this.a.append("parser data error:" + th.getMessage());
                mtVar2.F(this.a.toString());
                mtVar = mtVar2;
            } finally {
                if (0 != 0) {
                    byteBuffer.clear();
                }
            }
        }
        if (bArr == null) {
            mtVar.B(5);
            this.a.append("byte[] is null");
            mtVar.F(this.a.toString());
            StringBuilder sb = this.a;
            sb.delete(0, sb.length());
            return mtVar;
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        if (byteBufferWrap.get() == 0) {
            mtVar.R(String.valueOf((int) byteBufferWrap.getShort()));
            byteBufferWrap.clear();
            byteBufferWrap.clear();
            return mtVar;
        }
        mtVar.setLongitude(o33.a(byteBufferWrap.getInt() / 1000000.0d));
        mtVar.setLatitude(o33.a(byteBufferWrap.getInt() / 1000000.0d));
        mtVar.setAccuracy(byteBufferWrap.getShort());
        mtVar.T(String.valueOf((int) byteBufferWrap.get()));
        mtVar.V(String.valueOf((int) byteBufferWrap.get()));
        if (byteBufferWrap.get() == 1) {
            byte[] bArr2 = new byte[byteBufferWrap.get() & 255];
            byteBufferWrap.get(bArr2);
            try {
                mtVar.z(new String(bArr2, "UTF-8"));
            } catch (Throwable unused) {
            }
            byte[] bArr3 = new byte[byteBufferWrap.get() & 255];
            byteBufferWrap.get(bArr3);
            try {
                str = new String(bArr3, "UTF-8");
                try {
                    mtVar.K(str);
                } catch (Throwable unused2) {
                }
            } catch (Throwable unused3) {
                str = "";
            }
            byte[] bArr4 = new byte[byteBufferWrap.get() & 255];
            byteBufferWrap.get(bArr4);
            try {
                str2 = new String(bArr4, "UTF-8");
                try {
                    mtVar.x(str2);
                } catch (Throwable unused4) {
                }
            } catch (Throwable unused5) {
                str2 = "";
            }
            byte[] bArr5 = new byte[byteBufferWrap.get() & 255];
            byteBufferWrap.get(bArr5);
            try {
                str3 = new String(bArr5, "UTF-8");
                try {
                    mtVar.A(str3);
                } catch (Throwable unused6) {
                }
            } catch (Throwable unused7) {
                str3 = "";
            }
            byte[] bArr6 = new byte[byteBufferWrap.get() & 255];
            byteBufferWrap.get(bArr6);
            try {
                str4 = new String(bArr6, "UTF-8");
                try {
                    mtVar.N(str4);
                    mtVar.L(str4);
                } catch (Throwable unused8) {
                }
            } catch (Throwable unused9) {
                str4 = "";
            }
            byte[] bArr7 = new byte[byteBufferWrap.get() & 255];
            byteBufferWrap.get(bArr7);
            try {
                mtVar.H(new String(bArr7, "UTF-8"));
            } catch (Throwable unused10) {
            }
            byte[] bArr8 = new byte[byteBufferWrap.get() & 255];
            byteBufferWrap.get(bArr8);
            try {
                str5 = new String(bArr8, "UTF-8");
                try {
                    mtVar.J(str5);
                } catch (Throwable unused11) {
                }
            } catch (Throwable unused12) {
                str5 = "";
            }
            byte[] bArr9 = new byte[byteBufferWrap.get() & 255];
            byteBufferWrap.get(bArr9);
            try {
                mtVar.v(new String(bArr9, "UTF-8"));
            } catch (Throwable unused13) {
            }
            byte[] bArr10 = new byte[byteBufferWrap.get() & 255];
            byteBufferWrap.get(bArr10);
            try {
                str6 = new String(bArr10, "UTF-8");
                try {
                    mtVar.t(str6);
                } catch (Throwable unused14) {
                }
            } catch (Throwable unused15) {
                str6 = "";
            }
            byte[] bArr11 = new byte[byteBufferWrap.get() & 255];
            byteBufferWrap.get(bArr11);
            try {
                mtVar.y(new String(bArr11, "UTF-8"));
            } catch (Throwable unused16) {
            }
            StringBuilder sb2 = new StringBuilder();
            if (!TextUtils.isEmpty(str)) {
                sb2.append(str);
                sb2.append(HanziToPinyin.Token.SEPARATOR);
            }
            if (!TextUtils.isEmpty(str2) && (!str.contains("市") || !str.equals(str2))) {
                sb2.append(str2);
                sb2.append(HanziToPinyin.Token.SEPARATOR);
            }
            if (!TextUtils.isEmpty(str3)) {
                sb2.append(str3);
                sb2.append(HanziToPinyin.Token.SEPARATOR);
            }
            if (!TextUtils.isEmpty(str4)) {
                sb2.append(str4);
                sb2.append(HanziToPinyin.Token.SEPARATOR);
            }
            if (!TextUtils.isEmpty(str5)) {
                if (!TextUtils.isEmpty(str6)) {
                    sb2.append("靠近");
                }
                sb2.append(str5);
                sb2.append(HanziToPinyin.Token.SEPARATOR);
            }
            Bundle bundle = new Bundle();
            bundle.putString("citycode", mtVar.h());
            bundle.putString("desc", sb2.toString());
            bundle.putString("adcode", mtVar.c());
            mtVar.setExtras(bundle);
            mtVar.X(sb2.toString());
            String strC = mtVar.c();
            mtVar.u((strC == null || strC.trim().length() <= 0) ? sb2.toString() : sb2.toString().replace(HanziToPinyin.Token.SEPARATOR, ""));
        }
        byteBufferWrap.get(new byte[byteBufferWrap.get() & 255]);
        if (byteBufferWrap.get() == 1) {
            byteBufferWrap.getInt();
            byteBufferWrap.getInt();
            byteBufferWrap.getShort();
        }
        if (byteBufferWrap.get() == 1) {
            byte[] bArr12 = new byte[byteBufferWrap.get() & 255];
            byteBufferWrap.get(bArr12);
            try {
                mtVar.w(new String(bArr12, "UTF-8"));
            } catch (Throwable unused17) {
            }
            byte[] bArr13 = new byte[byteBufferWrap.get() & 255];
            byteBufferWrap.get(bArr13);
            try {
                mtVar.D(new String(bArr13, "UTF-8"));
            } catch (Throwable unused18) {
            }
        }
        if (byteBufferWrap.get() == 1) {
            byteBufferWrap.get();
            byteBufferWrap.getInt();
            byteBufferWrap.get();
        }
        if (byteBufferWrap.get() == 1) {
            mtVar.setTime(byteBufferWrap.getLong());
        }
        byte[] bArr14 = new byte[byteBufferWrap.getShort()];
        byteBufferWrap.get(bArr14);
        try {
            mtVar.P(new String(bArr14, "UTF-8"));
        } catch (Throwable unused19) {
        }
        byteBufferWrap.clear();
        if (this.a.length() > 0) {
            StringBuilder sb3 = this.a;
            sb3.delete(0, sb3.length());
        }
        return mtVar;
    }
}
