package defpackage;

import android.content.Context;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.a;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

/* loaded from: classes.dex */
public class o10 extends RecyclerView.d0 {
    public final ql2 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o10(ql2 ql2Var) {
        super(ql2Var.getRoot());
        rt0.f(ql2Var, n72.a("KQiKw90mPm8rDZrCzw==\n", "RWnzrKhSfAY=\n"));
        this.a = ql2Var;
    }

    public final long b() throws ParseException {
        Date date = new Date();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(n72.a("/4AB3l9Hax3inQ==\n", "hvl4p3IKJjA=\n"));
        String str = simpleDateFormat.format(Long.valueOf(date.getTime()));
        long jCurrentTimeMillis = System.currentTimeMillis();
        Date date2 = simpleDateFormat.parse(str);
        return jCurrentTimeMillis - (date2 != null ? date2.getTime() : 0L);
    }

    public void c(int i, Object obj) {
    }

    public final String d(long j) throws ParseException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        Date date = new Date(j);
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(n72.a("Wau9ah0=\n", "EeOHB3D/PH4=\n"));
        long jB = b();
        long j2 = jCurrentTimeMillis - j;
        long j3 = 86400000 + jB;
        if (j2 >= j3) {
            String str = new SimpleDateFormat(n72.a("HTuHWj0Gw+pqG8c=\n", "UHaqPlkmi6I=\n")).format(date);
            rt0.c(str);
            return str;
        }
        if (j2 >= j3 || j2 < jB) {
            String str2 = simpleDateFormat.format(date);
            rt0.c(str2);
            return str2;
        }
        return n72.a("/toT8HAngw==\n", "GEK7FdSOo3A=\n") + simpleDateFormat.format(date);
    }

    public final Context e() {
        Context context = this.a.getRoot().getContext();
        rt0.e(context, n72.a("/eof3Rxlbxji+0OwXSUy\n", "mo9rnnMLG30=\n"));
        return context;
    }

    public final void f(ImageView imageView, int i) {
        if (imageView == null) {
            return;
        }
        gx1 gx1Var = new gx1();
        Context context = this.a.getRoot().getContext();
        rt0.e(context, n72.a("D5fOoYEAn0QQhpLMwEDC\n", "aPK64u5u6yE=\n"));
        xc xcVarD0 = gx1Var.d0(new oq(), new yy1(e60.a(context, 25)));
        rt0.e(xcVarD0, n72.a("rE/JrXr3qiO1FYbtJ7g=\n", "2D2owwmRxVE=\n"));
        a.u(this.a.getRoot()).s(Integer.valueOf(i)).a((gx1) xcVarD0).q0(imageView);
    }

    public final void g(ImageView imageView, String str) {
        if (str == null || str.length() == 0 || imageView == null) {
            return;
        }
        gx1 gx1Var = new gx1();
        Context context = this.a.getRoot().getContext();
        rt0.e(context, n72.a("V4LksSvJ3QtIk7jcaomA\n", "MOeQ8kSnqW4=\n"));
        xc xcVarD0 = gx1Var.d0(new oq(), new yy1(e60.a(context, 25)));
        rt0.e(xcVarD0, n72.a("+yR7DpQCB2vifjROyU0=\n", "j1YaYOdkaBk=\n"));
        a.u(this.a.getRoot()).t(str).a((gx1) xcVarD0).q0(imageView);
    }
}
