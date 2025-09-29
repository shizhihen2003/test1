package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.ParcelFileDescriptor;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

/* loaded from: classes.dex */
public interface qq0 {

    public static final class a implements qq0 {
        public final ByteBuffer a;
        public final List b;
        public final r8 c;

        public a(ByteBuffer byteBuffer, List list, r8 r8Var) {
            this.a = byteBuffer;
            this.b = list;
            this.c = r8Var;
        }

        @Override // defpackage.qq0
        public int a() {
            return com.bumptech.glide.load.a.c(this.b, ah.d(this.a), this.c);
        }

        @Override // defpackage.qq0
        public Bitmap b(BitmapFactory.Options options) {
            return BitmapFactory.decodeStream(e(), null, options);
        }

        @Override // defpackage.qq0
        public void c() {
        }

        @Override // defpackage.qq0
        public ImageHeaderParser.ImageType d() {
            return com.bumptech.glide.load.a.g(this.b, ah.d(this.a));
        }

        public final InputStream e() {
            return ah.g(ah.d(this.a));
        }
    }

    public static final class b implements qq0 {
        public final com.bumptech.glide.load.data.c a;
        public final r8 b;
        public final List c;

        public b(InputStream inputStream, List list, r8 r8Var) {
            this.b = (r8) qn1.d(r8Var);
            this.c = (List) qn1.d(list);
            this.a = new com.bumptech.glide.load.data.c(inputStream, r8Var);
        }

        @Override // defpackage.qq0
        public int a() {
            return com.bumptech.glide.load.a.b(this.c, this.a.a(), this.b);
        }

        @Override // defpackage.qq0
        public Bitmap b(BitmapFactory.Options options) {
            return BitmapFactory.decodeStream(this.a.a(), null, options);
        }

        @Override // defpackage.qq0
        public void c() {
            this.a.c();
        }

        @Override // defpackage.qq0
        public ImageHeaderParser.ImageType d() {
            return com.bumptech.glide.load.a.f(this.c, this.a.a(), this.b);
        }
    }

    public static final class c implements qq0 {
        public final r8 a;
        public final List b;
        public final ParcelFileDescriptorRewinder c;

        public c(ParcelFileDescriptor parcelFileDescriptor, List list, r8 r8Var) {
            this.a = (r8) qn1.d(r8Var);
            this.b = (List) qn1.d(list);
            this.c = new ParcelFileDescriptorRewinder(parcelFileDescriptor);
        }

        @Override // defpackage.qq0
        public int a() {
            return com.bumptech.glide.load.a.a(this.b, this.c, this.a);
        }

        @Override // defpackage.qq0
        public Bitmap b(BitmapFactory.Options options) {
            return BitmapFactory.decodeFileDescriptor(this.c.a().getFileDescriptor(), null, options);
        }

        @Override // defpackage.qq0
        public void c() {
        }

        @Override // defpackage.qq0
        public ImageHeaderParser.ImageType d() {
            return com.bumptech.glide.load.a.e(this.b, this.c, this.a);
        }
    }

    int a();

    Bitmap b(BitmapFactory.Options options);

    void c();

    ImageHeaderParser.ImageType d();
}
