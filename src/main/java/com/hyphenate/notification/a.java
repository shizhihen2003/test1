package com.hyphenate.notification;

import android.R;
import android.app.Notification;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RemoteViews;
import android.widget.TextView;
import java.lang.reflect.Field;
import java.util.Stack;

/* loaded from: classes2.dex */
final class a {
    private static final boolean a = true;
    private static final int b = 0;
    private Context o;
    private final int c = -1;
    private final int d = -6710887;
    private final int e = -570425344;
    private final int f = -1979711488;
    private final int g = -1;
    private final int h = -6710887;
    private final int i = -16777216;
    private final int j = -10066330;
    private final String k = "fakeContentTitle";
    private final String l = "fakeContentText";
    private int m = 0;
    private int n = 0;
    private String p = "";

    public a(Context context) {
        this.o = context;
        b("start ->" + toString());
    }

    private void h() {
        this.p = "BySdkVersion";
        this.m = -570425344;
        this.n = -1979711488;
    }

    public int a() {
        return this.m;
    }

    public int b() {
        return this.n;
    }

    public a c() {
        RemoteViews remoteViewsB = b(this.o);
        if (!a(remoteViewsB) && !b(remoteViewsB) && !c(remoteViewsB)) {
            h();
        }
        b("end ->" + toString());
        return this;
    }

    public a d() {
        a(b(this.o));
        b("end ->" + toString());
        return this;
    }

    public a e() {
        b(b(this.o));
        b("end ->" + toString());
        return this;
    }

    public a f() {
        c(b(this.o));
        b("end ->" + toString());
        return this;
    }

    public a g() {
        h();
        b("end ->" + toString());
        return this;
    }

    public String toString() {
        return "NotificationTextColorCompat." + this.p + "\ncontentTitleColor=#" + Integer.toHexString(this.m) + "\ncontentTextColor=#" + Integer.toHexString(this.n) + "";
    }

    public static int a(String str) throws NoSuchFieldException, SecurityException {
        int identifier = Resources.getSystem().getIdentifier(str, "id", "android");
        if (identifier > 0) {
            return identifier;
        }
        try {
            Field field = Class.forName("com.android.internal.R$id").getField(str);
            field.setAccessible(true);
            return field.getInt(null);
        } catch (Exception unused) {
            return 0;
        }
    }

    private static int b(int i) {
        return (int) ((((Color.red(i) + Color.green(i)) + Color.blue(i)) / 3.0f) + 0.5f);
    }

    private static boolean c(int i) {
        return i >= 128;
    }

    public static a a(Context context) {
        return new a(context).c();
    }

    private RemoteViews b(Context context) {
        Notification.Builder builder = new Notification.Builder(context);
        builder.setContentTitle("fakeContentTitle").setContentText("fakeContentText").setTicker("fackTicker").setSmallIcon(R.drawable.stat_sys_warning);
        return builder.getNotification().contentView;
    }

    private boolean c(RemoteViews remoteViews) {
        this.p = "ByAnyTextView";
        if (remoteViews != null) {
            try {
                if (remoteViews.getLayoutId() > 0) {
                    TextView textView = null;
                    View viewInflate = LayoutInflater.from(this.o).inflate(remoteViews.getLayoutId(), (ViewGroup) null);
                    Stack stack = new Stack();
                    stack.push(viewInflate);
                    while (true) {
                        if (stack.isEmpty()) {
                            break;
                        }
                        View view = (View) stack.pop();
                        if (view instanceof TextView) {
                            textView = (TextView) view;
                            break;
                        }
                        if (view instanceof ViewGroup) {
                            ViewGroup viewGroup = (ViewGroup) view;
                            int childCount = viewGroup.getChildCount();
                            for (int i = 0; i < childCount; i++) {
                                stack.push(viewGroup.getChildAt(i));
                            }
                        }
                    }
                    stack.clear();
                    if (textView != null) {
                        if (a(textView.getTextColors().getDefaultColor())) {
                            this.m = -1;
                            this.n = -6710887;
                            return true;
                        }
                        this.m = -570425344;
                        this.n = -1979711488;
                        return true;
                    }
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        return false;
    }

    public a a(RemoteViews remoteViews, int i) {
        remoteViews.setTextColor(i, this.m);
        return this;
    }

    public a b(RemoteViews remoteViews, int i) {
        remoteViews.setTextColor(i, this.n);
        return this;
    }

    public a a(RemoteViews remoteViews, int... iArr) {
        for (int i : iArr) {
            remoteViews.setTextColor(i, this.m);
        }
        return this;
    }

    public a b(RemoteViews remoteViews, int... iArr) {
        for (int i : iArr) {
            remoteViews.setTextColor(i, this.n);
        }
        return this;
    }

    private static boolean a(int i) {
        return c(b(i));
    }

    private void b(String str) {
    }

    private boolean a(RemoteViews remoteViews) {
        b("fetchNotificationTextColorByText");
        this.p = "ByText";
        if (remoteViews != null) {
            try {
                View viewApply = remoteViews.apply(this.o, new FrameLayout(this.o));
                Stack stack = new Stack();
                stack.push(viewApply);
                TextView textView = null;
                TextView textView2 = null;
                while (!stack.isEmpty()) {
                    View view = (View) stack.pop();
                    if (view instanceof TextView) {
                        TextView textView3 = (TextView) view;
                        CharSequence text = textView3.getText();
                        if (TextUtils.equals("fakeContentTitle", text)) {
                            b("fetchNotificationTextColorByText -> contentTitleTextView -> OK");
                            textView = textView3;
                        } else if (TextUtils.equals("fakeContentText", text)) {
                            b("fetchNotificationTextColorByText -> contentTextTextView -> OK");
                            textView2 = textView3;
                        }
                        if (textView != null && textView2 != null) {
                            break;
                        }
                    }
                    if (view instanceof ViewGroup) {
                        ViewGroup viewGroup = (ViewGroup) view;
                        int childCount = viewGroup.getChildCount();
                        for (int i = 0; i < childCount; i++) {
                            stack.push(viewGroup.getChildAt(i));
                        }
                    }
                }
                stack.clear();
                return a(textView, textView2);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        return false;
    }

    private boolean b(RemoteViews remoteViews) {
        b("fetchNotificationTextColorById");
        this.p = "ById";
        try {
            int iA = a("text");
            b("systemNotificationContentId -> #" + Integer.toHexString(iA));
            if (remoteViews == null || remoteViews.getLayoutId() <= 0) {
                return false;
            }
            View viewInflate = LayoutInflater.from(this.o).inflate(remoteViews.getLayoutId(), (ViewGroup) null);
            View viewFindViewById = viewInflate.findViewById(R.id.title);
            return a(viewFindViewById instanceof TextView ? (TextView) viewFindViewById : null, iA > 0 ? (TextView) viewInflate.findViewById(iA) : null);
        } catch (Throwable th) {
            th.printStackTrace();
            return false;
        }
    }

    private boolean a(TextView textView, TextView textView2) {
        if (textView != null) {
            this.m = textView.getTextColors().getDefaultColor();
        }
        if (textView2 != null) {
            this.n = textView2.getTextColors().getDefaultColor();
        }
        b("checkAndGuessColor-> beforeGuess->" + toString());
        int i = this.m;
        if (i != 0 && this.n != 0) {
            return true;
        }
        if (i != 0) {
            this.n = a(i) ? -6710887 : -10066330;
            return true;
        }
        int i2 = this.n;
        if (i2 == 0) {
            return false;
        }
        this.m = a(i2) ? -1 : -16777216;
        return true;
    }
}
