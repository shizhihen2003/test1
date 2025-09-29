package defpackage;

import android.app.Application;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import java.io.IOException;
import java.util.Map;

/* loaded from: classes.dex */
public class ro0 {
    public static final Object d = new Object();
    public final Context a;
    public final String b;
    public final Map c;

    public ro0(Drawable.Callback callback, String str, qo0 qo0Var, Map map) {
        if (TextUtils.isEmpty(str) || str.charAt(str.length() - 1) == '/') {
            this.b = str;
        } else {
            this.b = str + '/';
        }
        this.c = map;
        d(qo0Var);
        if (callback instanceof View) {
            this.a = ((View) callback).getContext().getApplicationContext();
        } else {
            this.a = null;
        }
    }

    public Bitmap a(String str) {
        a61 a61Var = (a61) this.c.get(str);
        if (a61Var == null) {
            return null;
        }
        Bitmap bitmapA = a61Var.a();
        if (bitmapA != null) {
            return bitmapA;
        }
        Context context = this.a;
        if (context == null) {
            return null;
        }
        String strB = a61Var.b();
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inScaled = true;
        options.inDensity = 160;
        if (strB.startsWith("data:") && strB.indexOf("base64,") > 0) {
            try {
                byte[] bArrDecode = Base64.decode(strB.substring(strB.indexOf(44) + 1), 0);
                return c(str, BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length, options));
            } catch (IllegalArgumentException e) {
                z31.d("data URL did not have correct base64 format.", e);
                return null;
            }
        }
        try {
            if (TextUtils.isEmpty(this.b)) {
                throw new IllegalStateException("You must set an images folder before loading an image. Set it with LottieComposition#setImagesFolder or LottieDrawable#setImagesFolder");
            }
            try {
                Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(context.getAssets().open(this.b + strB), null, options);
                if (bitmapDecodeStream != null) {
                    return c(str, gk2.l(bitmapDecodeStream, a61Var.e(), a61Var.c()));
                }
                z31.c("Decoded image `" + str + "` is null.");
                return null;
            } catch (IllegalArgumentException e2) {
                z31.d("Unable to decode image `" + str + "`.", e2);
                return null;
            }
        } catch (IOException e3) {
            z31.d("Unable to open asset.", e3);
            return null;
        }
    }

    public boolean b(Context context) {
        if (this.a instanceof Application) {
            context = context.getApplicationContext();
        }
        return context == this.a;
    }

    public final Bitmap c(String str, Bitmap bitmap) {
        synchronized (d) {
            ((a61) this.c.get(str)).f(bitmap);
        }
        return bitmap;
    }

    public void d(qo0 qo0Var) {
    }
}
