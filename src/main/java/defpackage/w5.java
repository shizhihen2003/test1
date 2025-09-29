package defpackage;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.load.ImageHeaderParser;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

/* loaded from: classes.dex */
public final class w5 {
    public final List a;
    public final r8 b;

    public static final class a implements px1 {
        public final AnimatedImageDrawable a;

        public a(AnimatedImageDrawable animatedImageDrawable) {
            this.a = animatedImageDrawable;
        }

        @Override // defpackage.px1
        public Class a() {
            return Drawable.class;
        }

        @Override // defpackage.px1
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AnimatedImageDrawable get() {
            return this.a;
        }

        @Override // defpackage.px1
        public int getSize() {
            return this.a.getIntrinsicWidth() * this.a.getIntrinsicHeight() * ck2.i(Bitmap.Config.ARGB_8888) * 2;
        }

        @Override // defpackage.px1
        public void recycle() {
            this.a.stop();
            this.a.clearAnimationCallbacks();
        }
    }

    public static final class b implements vx1 {
        public final w5 a;

        public b(w5 w5Var) {
            this.a = w5Var;
        }

        @Override // defpackage.vx1
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public px1 b(ByteBuffer byteBuffer, int i, int i2, ji1 ji1Var) {
            return this.a.b(ImageDecoder.createSource(byteBuffer), i, i2, ji1Var);
        }

        @Override // defpackage.vx1
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public boolean a(ByteBuffer byteBuffer, ji1 ji1Var) {
            return this.a.d(byteBuffer);
        }
    }

    public static final class c implements vx1 {
        public final w5 a;

        public c(w5 w5Var) {
            this.a = w5Var;
        }

        @Override // defpackage.vx1
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public px1 b(InputStream inputStream, int i, int i2, ji1 ji1Var) {
            return this.a.b(ImageDecoder.createSource(ah.b(inputStream)), i, i2, ji1Var);
        }

        @Override // defpackage.vx1
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public boolean a(InputStream inputStream, ji1 ji1Var) {
            return this.a.c(inputStream);
        }
    }

    public w5(List list, r8 r8Var) {
        this.a = list;
        this.b = r8Var;
    }

    public static vx1 a(List list, r8 r8Var) {
        return new b(new w5(list, r8Var));
    }

    public static vx1 f(List list, r8 r8Var) {
        return new c(new w5(list, r8Var));
    }

    public px1 b(ImageDecoder.Source source, int i, int i2, ji1 ji1Var) throws IOException {
        Drawable drawableDecodeDrawable = ImageDecoder.decodeDrawable(source, new h10(i, i2, ji1Var));
        if (q5.a(drawableDecodeDrawable)) {
            return new a(r5.a(drawableDecodeDrawable));
        }
        throw new IOException("Received unexpected drawable type for animated webp, failing: " + drawableDecodeDrawable);
    }

    public boolean c(InputStream inputStream) {
        return e(com.bumptech.glide.load.a.f(this.a, inputStream, this.b));
    }

    public boolean d(ByteBuffer byteBuffer) {
        return e(com.bumptech.glide.load.a.g(this.a, byteBuffer));
    }

    public final boolean e(ImageHeaderParser.ImageType imageType) {
        return imageType == ImageHeaderParser.ImageType.ANIMATED_WEBP;
    }
}
