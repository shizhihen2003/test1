package okio;

import cn.leancloud.LCException;
import cn.leancloud.LCStatus;
import cn.leancloud.ops.BaseOperation;
import com.facebook.react.uimanager.events.TouchesHelper;
import defpackage.n12;
import defpackage.rt;
import defpackage.rt0;
import defpackage.u01;
import defpackage.v12;
import defpackage.vv1;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes2.dex */
public abstract class ForwardingFileSystem extends FileSystem {
    private final FileSystem delegate;

    /* renamed from: okio.ForwardingFileSystem$listRecursively$1, reason: invalid class name */
    public static final class AnonymousClass1 extends u01 implements Function1<Path, Path> {
        public AnonymousClass1() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Path invoke(Path path) {
            rt0.f(path, "it");
            return ForwardingFileSystem.this.onPathResult(path, "listRecursively");
        }
    }

    public ForwardingFileSystem(FileSystem fileSystem) {
        rt0.f(fileSystem, "delegate");
        this.delegate = fileSystem;
    }

    @Override // okio.FileSystem
    public Sink appendingSink(Path path, boolean z) throws IOException {
        rt0.f(path, "file");
        return this.delegate.appendingSink(onPathParameter(path, "appendingSink", "file"), z);
    }

    @Override // okio.FileSystem
    public void atomicMove(Path path, Path path2) throws IOException {
        rt0.f(path, LCStatus.ATTR_SOURCE);
        rt0.f(path2, TouchesHelper.TARGET_KEY);
        this.delegate.atomicMove(onPathParameter(path, "atomicMove", LCStatus.ATTR_SOURCE), onPathParameter(path2, "atomicMove", TouchesHelper.TARGET_KEY));
    }

    @Override // okio.FileSystem
    public Path canonicalize(Path path) throws IOException {
        rt0.f(path, BaseOperation.KEY_PATH);
        return onPathResult(this.delegate.canonicalize(onPathParameter(path, "canonicalize", BaseOperation.KEY_PATH)), "canonicalize");
    }

    @Override // okio.FileSystem
    public void createDirectory(Path path, boolean z) throws IOException {
        rt0.f(path, "dir");
        this.delegate.createDirectory(onPathParameter(path, "createDirectory", "dir"), z);
    }

    @Override // okio.FileSystem
    public void createSymlink(Path path, Path path2) throws IOException {
        rt0.f(path, LCStatus.ATTR_SOURCE);
        rt0.f(path2, TouchesHelper.TARGET_KEY);
        this.delegate.createSymlink(onPathParameter(path, "createSymlink", LCStatus.ATTR_SOURCE), onPathParameter(path2, "createSymlink", TouchesHelper.TARGET_KEY));
    }

    public final FileSystem delegate() {
        return this.delegate;
    }

    @Override // okio.FileSystem
    public void delete(Path path, boolean z) throws IOException {
        rt0.f(path, BaseOperation.KEY_PATH);
        this.delegate.delete(onPathParameter(path, "delete", BaseOperation.KEY_PATH), z);
    }

    @Override // okio.FileSystem
    public List<Path> list(Path path) throws IOException {
        rt0.f(path, "dir");
        List<Path> list = this.delegate.list(onPathParameter(path, "list", "dir"));
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(onPathResult((Path) it.next(), "list"));
        }
        rt.r(arrayList);
        return arrayList;
    }

    @Override // okio.FileSystem
    public List<Path> listOrNull(Path path) {
        rt0.f(path, "dir");
        List<Path> listListOrNull = this.delegate.listOrNull(onPathParameter(path, "listOrNull", "dir"));
        if (listListOrNull == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listListOrNull.iterator();
        while (it.hasNext()) {
            arrayList.add(onPathResult((Path) it.next(), "listOrNull"));
        }
        rt.r(arrayList);
        return arrayList;
    }

    @Override // okio.FileSystem
    public n12 listRecursively(Path path, boolean z) {
        rt0.f(path, "dir");
        return v12.n(this.delegate.listRecursively(onPathParameter(path, "listRecursively", "dir"), z), new AnonymousClass1());
    }

    @Override // okio.FileSystem
    public FileMetadata metadataOrNull(Path path) throws IOException {
        rt0.f(path, BaseOperation.KEY_PATH);
        FileMetadata fileMetadataMetadataOrNull = this.delegate.metadataOrNull(onPathParameter(path, "metadataOrNull", BaseOperation.KEY_PATH));
        if (fileMetadataMetadataOrNull == null) {
            return null;
        }
        return fileMetadataMetadataOrNull.getSymlinkTarget() == null ? fileMetadataMetadataOrNull : fileMetadataMetadataOrNull.copy((LCException.INVALID_LINKED_SESSION & 1) != 0 ? fileMetadataMetadataOrNull.isRegularFile : false, (LCException.INVALID_LINKED_SESSION & 2) != 0 ? fileMetadataMetadataOrNull.isDirectory : false, (LCException.INVALID_LINKED_SESSION & 4) != 0 ? fileMetadataMetadataOrNull.symlinkTarget : onPathResult(fileMetadataMetadataOrNull.getSymlinkTarget(), "metadataOrNull"), (LCException.INVALID_LINKED_SESSION & 8) != 0 ? fileMetadataMetadataOrNull.size : null, (LCException.INVALID_LINKED_SESSION & 16) != 0 ? fileMetadataMetadataOrNull.createdAtMillis : null, (LCException.INVALID_LINKED_SESSION & 32) != 0 ? fileMetadataMetadataOrNull.lastModifiedAtMillis : null, (LCException.INVALID_LINKED_SESSION & 64) != 0 ? fileMetadataMetadataOrNull.lastAccessedAtMillis : null, (LCException.INVALID_LINKED_SESSION & 128) != 0 ? fileMetadataMetadataOrNull.extras : null);
    }

    public Path onPathParameter(Path path, String str, String str2) {
        rt0.f(path, BaseOperation.KEY_PATH);
        rt0.f(str, "functionName");
        rt0.f(str2, "parameterName");
        return path;
    }

    public Path onPathResult(Path path, String str) {
        rt0.f(path, BaseOperation.KEY_PATH);
        rt0.f(str, "functionName");
        return path;
    }

    @Override // okio.FileSystem
    public FileHandle openReadOnly(Path path) throws IOException {
        rt0.f(path, "file");
        return this.delegate.openReadOnly(onPathParameter(path, "openReadOnly", "file"));
    }

    @Override // okio.FileSystem
    public FileHandle openReadWrite(Path path, boolean z, boolean z2) throws IOException {
        rt0.f(path, "file");
        return this.delegate.openReadWrite(onPathParameter(path, "openReadWrite", "file"), z, z2);
    }

    @Override // okio.FileSystem
    public Sink sink(Path path, boolean z) throws IOException {
        rt0.f(path, "file");
        return this.delegate.sink(onPathParameter(path, "sink", "file"), z);
    }

    @Override // okio.FileSystem
    public Source source(Path path) throws IOException {
        rt0.f(path, "file");
        return this.delegate.source(onPathParameter(path, LCStatus.ATTR_SOURCE, "file"));
    }

    public String toString() {
        return vv1.b(getClass()).b() + '(' + this.delegate + ')';
    }
}
