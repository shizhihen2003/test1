package okio.internal;

import defpackage.fx;
import defpackage.l8;
import defpackage.ly1;
import defpackage.oy1;
import defpackage.p12;
import defpackage.pi2;
import defpackage.ut0;
import defpackage.vz;
import kotlin.jvm.functions.Function2;
import okio.FileSystem;
import okio.Path;

@vz(c = "okio.internal._FileSystemKt$commonDeleteRecursively$sequence$1", f = "-FileSystem.kt", l = {72}, m = "invokeSuspend")
/* loaded from: classes2.dex */
public final class _FileSystemKt$commonDeleteRecursively$sequence$1 extends ly1 implements Function2<p12, fx, Object> {
    final /* synthetic */ Path $fileOrDirectory;
    final /* synthetic */ FileSystem $this_commonDeleteRecursively;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public _FileSystemKt$commonDeleteRecursively$sequence$1(FileSystem fileSystem, Path path, fx fxVar) {
        super(2, fxVar);
        this.$this_commonDeleteRecursively = fileSystem;
        this.$fileOrDirectory = path;
    }

    @Override // defpackage.fc
    public final fx create(Object obj, fx fxVar) {
        _FileSystemKt$commonDeleteRecursively$sequence$1 _filesystemkt_commondeleterecursively_sequence_1 = new _FileSystemKt$commonDeleteRecursively$sequence$1(this.$this_commonDeleteRecursively, this.$fileOrDirectory, fxVar);
        _filesystemkt_commondeleterecursively_sequence_1.L$0 = obj;
        return _filesystemkt_commondeleterecursively_sequence_1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(p12 p12Var, fx fxVar) {
        return ((_FileSystemKt$commonDeleteRecursively$sequence$1) create(p12Var, fxVar)).invokeSuspend(pi2.a);
    }

    @Override // defpackage.fc
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objC = ut0.c();
        int i = this.label;
        if (i == 0) {
            oy1.b(obj);
            p12 p12Var = (p12) this.L$0;
            FileSystem fileSystem = this.$this_commonDeleteRecursively;
            l8 l8Var = new l8();
            Path path = this.$fileOrDirectory;
            this.label = 1;
            if (_FileSystemKt.collectRecursively(p12Var, fileSystem, l8Var, path, false, true, this) == objC) {
                return objC;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            oy1.b(obj);
        }
        return pi2.a;
    }
}
