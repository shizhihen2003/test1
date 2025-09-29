package defpackage;

import android.widget.ListView;

/* loaded from: classes.dex */
public abstract class q21 {

    public static class a {
        public static boolean a(ListView listView, int i) {
            return listView.canScrollList(i);
        }

        public static void b(ListView listView, int i) {
            listView.scrollListBy(i);
        }
    }

    public static boolean a(ListView listView, int i) {
        return a.a(listView, i);
    }

    public static void b(ListView listView, int i) {
        a.b(listView, i);
    }
}
