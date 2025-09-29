package com.bumptech.glide.load;

import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import defpackage.mv1;
import defpackage.r8;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: com.bumptech.glide.load.a$a, reason: collision with other inner class name */
    public class C0043a implements h {
        public final /* synthetic */ InputStream a;

        public C0043a(InputStream inputStream) {
            this.a = inputStream;
        }

        @Override // com.bumptech.glide.load.a.h
        public ImageHeaderParser.ImageType a(ImageHeaderParser imageHeaderParser) throws IOException {
            try {
                return imageHeaderParser.b(this.a);
            } finally {
                this.a.reset();
            }
        }
    }

    public class b implements h {
        public final /* synthetic */ ByteBuffer a;

        public b(ByteBuffer byteBuffer) {
            this.a = byteBuffer;
        }

        @Override // com.bumptech.glide.load.a.h
        public ImageHeaderParser.ImageType a(ImageHeaderParser imageHeaderParser) {
            return imageHeaderParser.a(this.a);
        }
    }

    public class c implements h {
        public final /* synthetic */ ParcelFileDescriptorRewinder a;
        public final /* synthetic */ r8 b;

        public c(ParcelFileDescriptorRewinder parcelFileDescriptorRewinder, r8 r8Var) {
            this.a = parcelFileDescriptorRewinder;
            this.b = r8Var;
        }

        @Override // com.bumptech.glide.load.a.h
        public ImageHeaderParser.ImageType a(ImageHeaderParser imageHeaderParser) throws Throwable {
            mv1 mv1Var;
            mv1 mv1Var2 = null;
            try {
                mv1Var = new mv1(new FileInputStream(this.a.a().getFileDescriptor()), this.b);
            } catch (Throwable th) {
                th = th;
            }
            try {
                ImageHeaderParser.ImageType imageTypeB = imageHeaderParser.b(mv1Var);
                try {
                    mv1Var.close();
                } catch (IOException unused) {
                }
                this.a.a();
                return imageTypeB;
            } catch (Throwable th2) {
                th = th2;
                mv1Var2 = mv1Var;
                if (mv1Var2 != null) {
                    try {
                        mv1Var2.close();
                    } catch (IOException unused2) {
                    }
                }
                this.a.a();
                throw th;
            }
        }
    }

    public class d implements g {
        public final /* synthetic */ ByteBuffer a;
        public final /* synthetic */ r8 b;

        public d(ByteBuffer byteBuffer, r8 r8Var) {
            this.a = byteBuffer;
            this.b = r8Var;
        }

        @Override // com.bumptech.glide.load.a.g
        public int a(ImageHeaderParser imageHeaderParser) {
            return imageHeaderParser.d(this.a, this.b);
        }
    }

    public class e implements g {
        public final /* synthetic */ InputStream a;
        public final /* synthetic */ r8 b;

        public e(InputStream inputStream, r8 r8Var) {
            this.a = inputStream;
            this.b = r8Var;
        }

        @Override // com.bumptech.glide.load.a.g
        public int a(ImageHeaderParser imageHeaderParser) throws IOException {
            try {
                return imageHeaderParser.c(this.a, this.b);
            } finally {
                this.a.reset();
            }
        }
    }

    public class f implements g {
        public final /* synthetic */ ParcelFileDescriptorRewinder a;
        public final /* synthetic */ r8 b;

        public f(ParcelFileDescriptorRewinder parcelFileDescriptorRewinder, r8 r8Var) {
            this.a = parcelFileDescriptorRewinder;
            this.b = r8Var;
        }

        @Override // com.bumptech.glide.load.a.g
        public int a(ImageHeaderParser imageHeaderParser) throws Throwable {
            mv1 mv1Var;
            mv1 mv1Var2 = null;
            try {
                mv1Var = new mv1(new FileInputStream(this.a.a().getFileDescriptor()), this.b);
            } catch (Throwable th) {
                th = th;
            }
            try {
                int iC = imageHeaderParser.c(mv1Var, this.b);
                try {
                    mv1Var.close();
                } catch (IOException unused) {
                }
                this.a.a();
                return iC;
            } catch (Throwable th2) {
                th = th2;
                mv1Var2 = mv1Var;
                if (mv1Var2 != null) {
                    try {
                        mv1Var2.close();
                    } catch (IOException unused2) {
                    }
                }
                this.a.a();
                throw th;
            }
        }
    }

    public interface g {
        int a(ImageHeaderParser imageHeaderParser);
    }

    public interface h {
        ImageHeaderParser.ImageType a(ImageHeaderParser imageHeaderParser);
    }

    public static int a(List list, ParcelFileDescriptorRewinder parcelFileDescriptorRewinder, r8 r8Var) {
        return d(list, new f(parcelFileDescriptorRewinder, r8Var));
    }

    public static int b(List list, InputStream inputStream, r8 r8Var) {
        if (inputStream == null) {
            return -1;
        }
        if (!inputStream.markSupported()) {
            inputStream = new mv1(inputStream, r8Var);
        }
        inputStream.mark(5242880);
        return d(list, new e(inputStream, r8Var));
    }

    public static int c(List list, ByteBuffer byteBuffer, r8 r8Var) {
        if (byteBuffer == null) {
            return -1;
        }
        return d(list, new d(byteBuffer, r8Var));
    }

    public static int d(List list, g gVar) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            int iA = gVar.a((ImageHeaderParser) list.get(i));
            if (iA != -1) {
                return iA;
            }
        }
        return -1;
    }

    public static ImageHeaderParser.ImageType e(List list, ParcelFileDescriptorRewinder parcelFileDescriptorRewinder, r8 r8Var) {
        return h(list, new c(parcelFileDescriptorRewinder, r8Var));
    }

    public static ImageHeaderParser.ImageType f(List list, InputStream inputStream, r8 r8Var) {
        if (inputStream == null) {
            return ImageHeaderParser.ImageType.UNKNOWN;
        }
        if (!inputStream.markSupported()) {
            inputStream = new mv1(inputStream, r8Var);
        }
        inputStream.mark(5242880);
        return h(list, new C0043a(inputStream));
    }

    public static ImageHeaderParser.ImageType g(List list, ByteBuffer byteBuffer) {
        return byteBuffer == null ? ImageHeaderParser.ImageType.UNKNOWN : h(list, new b(byteBuffer));
    }

    public static ImageHeaderParser.ImageType h(List list, h hVar) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            ImageHeaderParser.ImageType imageTypeA = hVar.a((ImageHeaderParser) list.get(i));
            if (imageTypeA != ImageHeaderParser.ImageType.UNKNOWN) {
                return imageTypeA;
            }
        }
        return ImageHeaderParser.ImageType.UNKNOWN;
    }
}
