package okio;

import cn.leancloud.LCStatus;
import cn.leancloud.ops.BaseOperation;
import com.facebook.react.uimanager.events.TouchesHelper;
import defpackage.ea0;
import defpackage.n12;
import defpackage.rt0;
import java.io.IOException;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import okio.Path;
import okio.internal.ResourceFileSystem;
import okio.internal._FileSystemKt;

/* loaded from: classes2.dex */
public abstract class FileSystem {
    public static final Companion Companion = new Companion(null);
    public static final FileSystem RESOURCES;
    public static final FileSystem SYSTEM;
    public static final Path SYSTEM_TEMPORARY_DIRECTORY;

    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* renamed from: -write$default, reason: not valid java name */
    public static /* synthetic */ Object m191write$default(FileSystem fileSystem, Path path, boolean z, Function1 function1, int i, Object obj) throws Throwable {
        Object objInvoke;
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: write");
        }
        if ((i & 2) != 0) {
            z = false;
        }
        rt0.f(path, "file");
        rt0.f(function1, "writerAction");
        BufferedSink bufferedSinkBuffer = Okio.buffer(fileSystem.sink(path, z));
        Throwable th = null;
        try {
            objInvoke = function1.invoke(bufferedSinkBuffer);
        } catch (Throwable th2) {
            objInvoke = null;
            th = th2;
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
        if (th != null) {
            throw th;
        }
        rt0.c(objInvoke);
        return objInvoke;
    }

    static {
        FileSystem jvmSystemFileSystem;
        try {
            Class.forName("java.nio.file.Files");
            jvmSystemFileSystem = new NioSystemFileSystem();
        } catch (ClassNotFoundException unused) {
            jvmSystemFileSystem = new JvmSystemFileSystem();
        }
        SYSTEM = jvmSystemFileSystem;
        Path.Companion companion = Path.Companion;
        String property = System.getProperty("java.io.tmpdir");
        rt0.e(property, "getProperty(\"java.io.tmpdir\")");
        SYSTEM_TEMPORARY_DIRECTORY = Path.Companion.get$default(companion, property, false, 1, (Object) null);
        ClassLoader classLoader = ResourceFileSystem.class.getClassLoader();
        rt0.e(classLoader, "ResourceFileSystem::class.java.classLoader");
        RESOURCES = new ResourceFileSystem(classLoader, false);
    }

    public static /* synthetic */ Sink appendingSink$default(FileSystem fileSystem, Path path, boolean z, int i, Object obj) throws IOException {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: appendingSink");
        }
        if ((i & 2) != 0) {
            z = false;
        }
        return fileSystem.appendingSink(path, z);
    }

    public static /* synthetic */ void createDirectories$default(FileSystem fileSystem, Path path, boolean z, int i, Object obj) throws IOException {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createDirectories");
        }
        if ((i & 2) != 0) {
            z = false;
        }
        fileSystem.createDirectories(path, z);
    }

    public static /* synthetic */ void createDirectory$default(FileSystem fileSystem, Path path, boolean z, int i, Object obj) throws IOException {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createDirectory");
        }
        if ((i & 2) != 0) {
            z = false;
        }
        fileSystem.createDirectory(path, z);
    }

    public static /* synthetic */ void delete$default(FileSystem fileSystem, Path path, boolean z, int i, Object obj) throws IOException {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: delete");
        }
        if ((i & 2) != 0) {
            z = false;
        }
        fileSystem.delete(path, z);
    }

    public static /* synthetic */ void deleteRecursively$default(FileSystem fileSystem, Path path, boolean z, int i, Object obj) throws IOException {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: deleteRecursively");
        }
        if ((i & 2) != 0) {
            z = false;
        }
        fileSystem.deleteRecursively(path, z);
    }

    public static /* synthetic */ n12 listRecursively$default(FileSystem fileSystem, Path path, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: listRecursively");
        }
        if ((i & 2) != 0) {
            z = false;
        }
        return fileSystem.listRecursively(path, z);
    }

    public static /* synthetic */ FileHandle openReadWrite$default(FileSystem fileSystem, Path path, boolean z, boolean z2, int i, Object obj) throws IOException {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: openReadWrite");
        }
        if ((i & 2) != 0) {
            z = false;
        }
        if ((i & 4) != 0) {
            z2 = false;
        }
        return fileSystem.openReadWrite(path, z, z2);
    }

    public static /* synthetic */ Sink sink$default(FileSystem fileSystem, Path path, boolean z, int i, Object obj) throws IOException {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sink");
        }
        if ((i & 2) != 0) {
            z = false;
        }
        return fileSystem.sink(path, z);
    }

    /* renamed from: -read, reason: not valid java name */
    public final <T> T m192read(Path path, Function1<? super BufferedSource, ? extends T> function1) throws Throwable {
        T tInvoke;
        rt0.f(path, "file");
        rt0.f(function1, "readerAction");
        BufferedSource bufferedSourceBuffer = Okio.buffer(source(path));
        Throwable th = null;
        try {
            tInvoke = function1.invoke(bufferedSourceBuffer);
        } catch (Throwable th2) {
            th = th2;
            tInvoke = null;
        }
        if (bufferedSourceBuffer != null) {
            try {
                bufferedSourceBuffer.close();
            } catch (Throwable th3) {
                if (th == null) {
                    th = th3;
                } else {
                    ea0.a(th, th3);
                }
            }
        }
        if (th != null) {
            throw th;
        }
        rt0.c(tInvoke);
        return tInvoke;
    }

    /* renamed from: -write, reason: not valid java name */
    public final <T> T m193write(Path path, boolean z, Function1<? super BufferedSink, ? extends T> function1) throws Throwable {
        T tInvoke;
        rt0.f(path, "file");
        rt0.f(function1, "writerAction");
        BufferedSink bufferedSinkBuffer = Okio.buffer(sink(path, z));
        Throwable th = null;
        try {
            tInvoke = function1.invoke(bufferedSinkBuffer);
        } catch (Throwable th2) {
            tInvoke = null;
            th = th2;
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
        if (th != null) {
            throw th;
        }
        rt0.c(tInvoke);
        return tInvoke;
    }

    public final Sink appendingSink(Path path) throws IOException {
        rt0.f(path, "file");
        return appendingSink(path, false);
    }

    public abstract Sink appendingSink(Path path, boolean z) throws IOException;

    public abstract void atomicMove(Path path, Path path2) throws IOException;

    public abstract Path canonicalize(Path path) throws IOException;

    public void copy(Path path, Path path2) throws IOException {
        rt0.f(path, LCStatus.ATTR_SOURCE);
        rt0.f(path2, TouchesHelper.TARGET_KEY);
        _FileSystemKt.commonCopy(this, path, path2);
    }

    public final void createDirectories(Path path, boolean z) throws IOException {
        rt0.f(path, "dir");
        _FileSystemKt.commonCreateDirectories(this, path, z);
    }

    public final void createDirectory(Path path) throws IOException {
        rt0.f(path, "dir");
        createDirectory(path, false);
    }

    public abstract void createDirectory(Path path, boolean z) throws IOException;

    public abstract void createSymlink(Path path, Path path2) throws IOException;

    public final void delete(Path path) throws IOException {
        rt0.f(path, BaseOperation.KEY_PATH);
        delete(path, false);
    }

    public abstract void delete(Path path, boolean z) throws IOException;

    public void deleteRecursively(Path path, boolean z) throws IOException {
        rt0.f(path, "fileOrDirectory");
        _FileSystemKt.commonDeleteRecursively(this, path, z);
    }

    public final boolean exists(Path path) throws IOException {
        rt0.f(path, BaseOperation.KEY_PATH);
        return _FileSystemKt.commonExists(this, path);
    }

    public abstract List<Path> list(Path path) throws IOException;

    public abstract List<Path> listOrNull(Path path);

    public n12 listRecursively(Path path, boolean z) {
        rt0.f(path, "dir");
        return _FileSystemKt.commonListRecursively(this, path, z);
    }

    public final FileMetadata metadata(Path path) throws IOException {
        rt0.f(path, BaseOperation.KEY_PATH);
        return _FileSystemKt.commonMetadata(this, path);
    }

    public abstract FileMetadata metadataOrNull(Path path) throws IOException;

    public abstract FileHandle openReadOnly(Path path) throws IOException;

    public final FileHandle openReadWrite(Path path) throws IOException {
        rt0.f(path, "file");
        return openReadWrite(path, false, false);
    }

    public abstract FileHandle openReadWrite(Path path, boolean z, boolean z2) throws IOException;

    public final Sink sink(Path path) throws IOException {
        rt0.f(path, "file");
        return sink(path, false);
    }

    public abstract Sink sink(Path path, boolean z) throws IOException;

    public abstract Source source(Path path) throws IOException;

    public final void createDirectories(Path path) throws IOException {
        rt0.f(path, "dir");
        createDirectories(path, false);
    }

    public final void deleteRecursively(Path path) throws IOException {
        rt0.f(path, "fileOrDirectory");
        deleteRecursively(path, false);
    }

    public final n12 listRecursively(Path path) {
        rt0.f(path, "dir");
        return listRecursively(path, false);
    }
}
