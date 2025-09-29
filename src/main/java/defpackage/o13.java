package defpackage;

import android.content.Context;
import android.location.Location;
import android.os.Handler;
import android.text.TextUtils;
import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import java.io.File;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class o13 {
    public File b;
    public Handler d;
    public String e;
    public boolean f;
    public LinkedList a = new LinkedList();
    public boolean c = false;
    public Runnable g = new a();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() throws IOException {
            if (o13.this.c) {
                return;
            }
            if (o13.this.f) {
                o13.this.f();
                o13.k(o13.this);
            }
            if (o13.this.d != null) {
                o13.this.d.postDelayed(o13.this.g, 60000L);
            }
        }
    }

    public o13(Context context, Handler handler) {
        this.e = null;
        this.d = handler;
        String path = context.getFilesDir().getPath();
        if (this.e == null) {
            this.e = l23.d0(context);
        }
        try {
            this.b = new File(path, "hisloc");
        } catch (Throwable th) {
            f03.a(th);
        }
        b();
        Handler handler2 = this.d;
        if (handler2 != null) {
            handler2.removeCallbacks(this.g);
            this.d.postDelayed(this.g, 60000L);
        }
    }

    public static boolean h(ArrayList arrayList, ArrayList arrayList2) {
        return arrayList == null || arrayList.size() <= 0 || arrayList2 == null || arrayList2.size() <= 0 || (((long) arrayList.size()) < 4 && ((long) arrayList2.size()) < 20);
    }

    public static /* synthetic */ boolean k(o13 o13Var) {
        o13Var.f = false;
        return false;
    }

    public final List a(ArrayList arrayList, ArrayList arrayList2) {
        if (!h(arrayList, arrayList2)) {
            return null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList3 = new ArrayList();
        Iterator it = this.a.iterator();
        int i = 0;
        while (it.hasNext()) {
            n13 n13Var = (n13) it.next();
            if (jCurrentTimeMillis - n13Var.d < 21600000000L) {
                arrayList3.add(n13Var);
                i++;
            }
            if (i == 10) {
                break;
            }
        }
        return arrayList3;
    }

    public final void b() {
        LinkedList linkedList = this.a;
        if (linkedList == null || linkedList.size() <= 0) {
            Iterator it = l23.k(this.b).iterator();
            while (it.hasNext()) {
                try {
                    String str = new String(r13.h(cv2.g((String) it.next()), this.e), "UTF-8");
                    n13 n13Var = new n13();
                    n13Var.b(new JSONObject(str));
                    this.a.add(n13Var);
                } catch (UnsupportedEncodingException e) {
                    e.printStackTrace();
                } catch (JSONException e2) {
                    e2.printStackTrace();
                }
            }
        }
    }

    public final void c(n13 n13Var) {
        Iterator it = this.a.iterator();
        n13 n13Var2 = null;
        n13 n13Var3 = null;
        int i = 0;
        while (it.hasNext()) {
            n13 n13Var4 = (n13) it.next();
            if (n13Var4.a == 1) {
                if (n13Var3 == null) {
                    n13Var3 = n13Var4;
                }
                i++;
                n13Var2 = n13Var4;
            }
        }
        if (n13Var2 != null) {
            new Location("gps");
            if (n13Var.d - n13Var2.d < 20000 && l23.d(new double[]{n13Var.b, n13Var.c, n13Var2.b, n13Var2.c}) < 20.0f) {
                return;
            }
        }
        if (i >= 5) {
            this.a.remove(n13Var3);
        }
        if (this.a.size() >= 10) {
            this.a.removeFirst();
        }
        this.a.add(n13Var);
        this.f = true;
    }

    public final void d(boolean z) {
        if (!z) {
            this.g.run();
        }
        Handler handler = this.d;
        if (handler != null) {
            handler.removeCallbacks(this.g);
        }
        this.c = true;
    }

    public final void f() throws IOException {
        StringBuilder sb = new StringBuilder();
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            try {
                sb.append(cv2.f(r13.e(((n13) it.next()).a().getBytes("UTF-8"), this.e)) + ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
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

    public final void g(n13 n13Var) {
        if (this.a.size() > 0) {
            int i = n13Var.a;
            if (i != 6 && i != 5) {
                if (this.a.contains(n13Var)) {
                    return;
                }
                if (this.a.size() >= 10) {
                    this.a.removeFirst();
                }
                this.a.add(n13Var);
                this.f = true;
                return;
            }
            n13 n13Var2 = (n13) this.a.getLast();
            if (n13Var2.c == n13Var.c && n13Var2.b == n13Var.b && n13Var2.e == n13Var.e) {
                return;
            }
            if (this.a.size() >= 10) {
                this.a.removeFirst();
            }
            this.a.add(n13Var);
            this.f = true;
        }
    }
}
