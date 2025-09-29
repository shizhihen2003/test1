package defpackage;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import java.io.File;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public abstract class t03 {
    public String a;
    public File b;
    public Handler e;
    public String f;
    public boolean g;
    public boolean c = false;
    public Map d = new ConcurrentHashMap();
    public Runnable h = new b();

    public class a implements Comparator {
        public a() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final int compare(String str, String str2) {
            return t03.a(((c) t03.this.d.get(str2)).c, ((c) t03.this.d.get(str)).c);
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() throws IOException {
            if (t03.this.c) {
                if (t03.this.g) {
                    t03.this.s();
                    t03.t(t03.this);
                }
                if (t03.this.e != null) {
                    t03.this.e.postDelayed(t03.this.h, 60000L);
                }
            }
        }
    }

    public static class c {
        public int a;
        public long b;
        public long c;

        public c(int i, long j, long j2) {
            this.a = i;
            this.b = j;
            this.c = j2;
        }
    }

    public t03(Context context, String str, Handler handler) {
        this.f = null;
        if (context == null) {
            return;
        }
        this.e = handler;
        this.a = TextUtils.isEmpty(str) ? "unknow" : str;
        this.f = l23.d0(context);
        try {
            this.b = new File(context.getFilesDir().getPath(), this.a);
        } catch (Throwable th) {
            th.printStackTrace();
        }
        p();
    }

    public static int a(long j, long j2) {
        if (j < j2) {
            return -1;
        }
        return j == j2 ? 0 : 1;
    }

    public static /* synthetic */ boolean t(t03 t03Var) {
        t03Var.g = false;
        return false;
    }

    public final void c() {
        Handler handler;
        if (!this.c && (handler = this.e) != null) {
            handler.removeCallbacks(this.h);
            this.e.postDelayed(this.h, 60000L);
        }
        this.c = true;
    }

    public final void d(Object obj) {
        j(obj, l23.A());
    }

    public abstract void e(Object obj, long j);

    public final void f(List list) {
        long jA = l23.A();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            j(it.next(), jA);
        }
        if (this.d.size() >= list.size()) {
            this.g = true;
        }
        if (this.d.size() > 16384 || m() <= 0) {
            this.d.clear();
            for (Object obj : list) {
                this.d.put(i(obj), new c(l(obj), o(obj), jA));
            }
        }
    }

    public final void g(boolean z) {
        Handler handler = this.e;
        if (handler != null) {
            handler.removeCallbacks(this.h);
        }
        if (!z) {
            this.h.run();
        }
        this.c = false;
    }

    public abstract long h();

    public abstract String i(Object obj);

    public final void j(Object obj, long j) {
        if (obj == null || o(obj) < 0) {
            return;
        }
        String strI = i(obj);
        c cVar = (c) this.d.get(strI);
        if (cVar == null) {
            e(obj, j);
            this.d.put(strI, new c(l(obj), o(obj), j));
            this.g = true;
            return;
        }
        cVar.c = j;
        if (cVar.a == l(obj)) {
            e(obj, cVar.b);
            return;
        }
        e(obj, j);
        cVar.a = l(obj);
        cVar.b = o(obj);
        this.g = true;
    }

    public abstract int l(Object obj);

    public abstract long m();

    public abstract long o(Object obj);

    public final void p() {
        try {
            Iterator it = l23.k(this.b).iterator();
            while (it.hasNext()) {
                try {
                    String[] strArrSplit = new String(r13.h(cv2.g((String) it.next()), this.f), "UTF-8").split(",");
                    this.d.put(strArrSplit[0], new c(Integer.parseInt(strArrSplit[1]), Long.parseLong(strArrSplit[2]), strArrSplit.length >= 4 ? Long.parseLong(strArrSplit[3]) : l23.A()));
                } catch (Throwable th) {
                    if (this.b.exists()) {
                        this.b.delete();
                    }
                    th.printStackTrace();
                }
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    public final long r(Object obj) {
        return (l23.A() - o(obj)) / 1000;
    }

    public final void s() throws IOException {
        if (m() > 0) {
            this.d.size();
            if (h() > 0) {
                long jA = l23.A();
                Iterator it = this.d.entrySet().iterator();
                while (it.hasNext()) {
                    if (jA - ((c) this.d.get(((Map.Entry) it.next()).getKey())).c > h()) {
                        it.remove();
                    }
                }
            }
            if (this.d.size() > m()) {
                ArrayList arrayList = new ArrayList(this.d.keySet());
                Collections.sort(arrayList, new a());
                for (int iM = (int) m(); iM < arrayList.size(); iM++) {
                    this.d.remove(arrayList.get(iM));
                }
            }
        }
        StringBuilder sb = new StringBuilder();
        for (Map.Entry entry : this.d.entrySet()) {
            try {
                sb.append(cv2.f(r13.e((((String) entry.getKey()) + "," + ((c) entry.getValue()).a + "," + ((c) entry.getValue()).b + "," + ((c) entry.getValue()).c).getBytes("UTF-8"), this.f)) + ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
            } catch (UnsupportedEncodingException e) {
                e.printStackTrace();
            }
        }
        String string = sb.toString();
        if (TextUtils.isEmpty(string)) {
            return;
        }
        l23.l(this.b, string);
    }
}
