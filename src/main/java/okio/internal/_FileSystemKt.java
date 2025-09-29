package okio.internal;

import cn.leancloud.LCException;
import cn.leancloud.LCStatus;
import cn.leancloud.Messages;
import cn.leancloud.ops.BaseOperation;
import com.facebook.react.uimanager.events.TouchesHelper;
import defpackage.ea0;
import defpackage.fx;
import defpackage.hx;
import defpackage.l8;
import defpackage.ly1;
import defpackage.n12;
import defpackage.oy1;
import defpackage.p12;
import defpackage.pi2;
import defpackage.r12;
import defpackage.rt0;
import defpackage.ut0;
import defpackage.vz;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Iterator;
import kotlin.jvm.functions.Function2;
import okio.BufferedSink;
import okio.FileMetadata;
import okio.FileSystem;
import okio.Okio;
import okio.Path;
import okio.Source;

/* loaded from: classes2.dex */
public final class _FileSystemKt {

    @vz(c = "okio.internal._FileSystemKt", f = "-FileSystem.kt", l = {Messages.GenericCommand.REPORTMESSAGE_FIELD_NUMBER, 132, LCException.VALIDATION_ERROR}, m = "collectRecursively")
    /* renamed from: okio.internal._FileSystemKt$collectRecursively$1, reason: invalid class name */
    public static final class AnonymousClass1 extends hx {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        boolean Z$0;
        boolean Z$1;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(fx fxVar) {
            super(fxVar);
        }

        @Override // defpackage.fc
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return _FileSystemKt.collectRecursively(null, null, null, null, false, false, this);
        }
    }

    @vz(c = "okio.internal._FileSystemKt$commonListRecursively$1", f = "-FileSystem.kt", l = {93}, m = "invokeSuspend")
    /* renamed from: okio.internal._FileSystemKt$commonListRecursively$1, reason: invalid class name and case insensitive filesystem */
    public static final class C01441 extends ly1 implements Function2<p12, fx, Object> {
        final /* synthetic */ Path $dir;
        final /* synthetic */ boolean $followSymlinks;
        final /* synthetic */ FileSystem $this_commonListRecursively;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C01441(Path path, FileSystem fileSystem, boolean z, fx fxVar) {
            super(2, fxVar);
            this.$dir = path;
            this.$this_commonListRecursively = fileSystem;
            this.$followSymlinks = z;
        }

        @Override // defpackage.fc
        public final fx create(Object obj, fx fxVar) {
            C01441 c01441 = new C01441(this.$dir, this.$this_commonListRecursively, this.$followSymlinks, fxVar);
            c01441.L$0 = obj;
            return c01441;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(p12 p12Var, fx fxVar) {
            return ((C01441) create(p12Var, fxVar)).invokeSuspend(pi2.a);
        }

        @Override // defpackage.fc
        public final Object invokeSuspend(Object obj) throws Throwable {
            C01441 c01441;
            p12 p12Var;
            l8 l8Var;
            Iterator<Path> it;
            Object objC = ut0.c();
            int i = this.label;
            if (i == 0) {
                oy1.b(obj);
                p12 p12Var2 = (p12) this.L$0;
                l8 l8Var2 = new l8();
                l8Var2.addLast(this.$dir);
                c01441 = this;
                p12Var = p12Var2;
                l8Var = l8Var2;
                it = this.$this_commonListRecursively.list(this.$dir).iterator();
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                it = (Iterator) this.L$2;
                l8 l8Var3 = (l8) this.L$1;
                p12 p12Var3 = (p12) this.L$0;
                oy1.b(obj);
                c01441 = this;
                l8Var = l8Var3;
                p12Var = p12Var3;
            }
            while (it.hasNext()) {
                Path next = it.next();
                FileSystem fileSystem = c01441.$this_commonListRecursively;
                boolean z = c01441.$followSymlinks;
                c01441.L$0 = p12Var;
                c01441.L$1 = l8Var;
                c01441.L$2 = it;
                c01441.label = 1;
                if (_FileSystemKt.collectRecursively(p12Var, fileSystem, l8Var, next, z, false, c01441) == objC) {
                    return objC;
                }
            }
            return pi2.a;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x00dd, code lost:
    
        if (r0 != false) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00df, code lost:
    
        if (r7 != 0) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00e1, code lost:
    
        r6.addLast(r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00e8, code lost:
    
        r7 = r6;
        r10 = r11;
        r11 = r12;
        r6 = r1;
        r1 = r0;
        r0 = r2;
        r2 = r3.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0126, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0127, code lost:
    
        r7 = r6;
     */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object collectRecursively(defpackage.p12 r15, okio.FileSystem r16, defpackage.l8 r17, okio.Path r18, boolean r19, boolean r20, defpackage.fx r21) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 332
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.internal._FileSystemKt.collectRecursively(p12, okio.FileSystem, l8, okio.Path, boolean, boolean, fx):java.lang.Object");
    }

    public static final void commonCopy(FileSystem fileSystem, Path path, Path path2) throws IOException {
        Long lValueOf;
        Long lValueOf2;
        rt0.f(fileSystem, "<this>");
        rt0.f(path, LCStatus.ATTR_SOURCE);
        rt0.f(path2, TouchesHelper.TARGET_KEY);
        Source source = fileSystem.source(path);
        Throwable th = null;
        try {
            BufferedSink bufferedSinkBuffer = Okio.buffer(fileSystem.sink(path2));
            try {
                lValueOf2 = Long.valueOf(bufferedSinkBuffer.writeAll(source));
                th = null;
            } catch (Throwable th2) {
                th = th2;
                lValueOf2 = null;
            }
            if (bufferedSinkBuffer != null) {
                try {
                    bufferedSinkBuffer.close();
                } catch (Throwable th3) {
                    if (th == null) {
                        th = th3;
                    } else {
                        ea0.a(th, th3);
                    }
                }
            }
        } catch (Throwable th4) {
            th = th4;
            lValueOf = null;
        }
        if (th != null) {
            throw th;
        }
        rt0.c(lValueOf2);
        lValueOf = Long.valueOf(lValueOf2.longValue());
        if (source != null) {
            try {
                source.close();
            } catch (Throwable th5) {
                if (th == null) {
                    th = th5;
                } else {
                    ea0.a(th, th5);
                }
            }
        }
        if (th != null) {
            throw th;
        }
        rt0.c(lValueOf);
    }

    public static final void commonCreateDirectories(FileSystem fileSystem, Path path, boolean z) throws IOException {
        rt0.f(fileSystem, "<this>");
        rt0.f(path, "dir");
        l8 l8Var = new l8();
        for (Path pathParent = path; pathParent != null && !fileSystem.exists(pathParent); pathParent = pathParent.parent()) {
            l8Var.addFirst(pathParent);
        }
        if (z && l8Var.isEmpty()) {
            throw new IOException(path + " already exist.");
        }
        Iterator<E> it = l8Var.iterator();
        while (it.hasNext()) {
            fileSystem.createDirectory((Path) it.next());
        }
    }

    public static final void commonDeleteRecursively(FileSystem fileSystem, Path path, boolean z) throws IOException {
        rt0.f(fileSystem, "<this>");
        rt0.f(path, "fileOrDirectory");
        Iterator it = r12.b(new _FileSystemKt$commonDeleteRecursively$sequence$1(fileSystem, path, null)).iterator();
        while (it.hasNext()) {
            fileSystem.delete((Path) it.next(), z && !it.hasNext());
        }
    }

    public static final boolean commonExists(FileSystem fileSystem, Path path) throws IOException {
        rt0.f(fileSystem, "<this>");
        rt0.f(path, BaseOperation.KEY_PATH);
        return fileSystem.metadataOrNull(path) != null;
    }

    public static final n12 commonListRecursively(FileSystem fileSystem, Path path, boolean z) throws IOException {
        rt0.f(fileSystem, "<this>");
        rt0.f(path, "dir");
        return r12.b(new C01441(path, fileSystem, z, null));
    }

    public static final FileMetadata commonMetadata(FileSystem fileSystem, Path path) throws IOException {
        rt0.f(fileSystem, "<this>");
        rt0.f(path, BaseOperation.KEY_PATH);
        FileMetadata fileMetadataMetadataOrNull = fileSystem.metadataOrNull(path);
        if (fileMetadataMetadataOrNull != null) {
            return fileMetadataMetadataOrNull;
        }
        throw new FileNotFoundException("no such file: " + path);
    }

    public static final Path symlinkTarget(FileSystem fileSystem, Path path) throws IOException {
        rt0.f(fileSystem, "<this>");
        rt0.f(path, BaseOperation.KEY_PATH);
        Path symlinkTarget = fileSystem.metadata(path).getSymlinkTarget();
        if (symlinkTarget == null) {
            return null;
        }
        Path pathParent = path.parent();
        rt0.c(pathParent);
        return pathParent.resolve(symlinkTarget);
    }
}
