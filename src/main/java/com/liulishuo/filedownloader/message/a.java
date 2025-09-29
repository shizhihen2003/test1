package com.liulishuo.filedownloader.message;

import com.liulishuo.filedownloader.message.LargeMessageSnapshot;
import com.liulishuo.filedownloader.message.MessageSnapshot;
import com.liulishuo.filedownloader.message.SmallMessageSnapshot;
import com.liulishuo.filedownloader.model.FileDownloadModel;
import defpackage.fd0;
import defpackage.td0;
import defpackage.v50;
import java.io.File;

/* loaded from: classes2.dex */
public abstract class a {
    public static MessageSnapshot a(int i, File file, boolean z) {
        long length = file.length();
        return length > 2147483647L ? z ? new LargeMessageSnapshot.CompletedFlowDirectlySnapshot(i, true, length) : new LargeMessageSnapshot.CompletedSnapshot(i, true, length) : z ? new SmallMessageSnapshot.CompletedFlowDirectlySnapshot(i, true, (int) length) : new SmallMessageSnapshot.CompletedSnapshot(i, true, (int) length);
    }

    public static MessageSnapshot b(int i, long j, Throwable th) {
        return j > 2147483647L ? new LargeMessageSnapshot.ErrorMessageSnapshot(i, j, th) : new SmallMessageSnapshot.ErrorMessageSnapshot(i, (int) j, th);
    }

    public static MessageSnapshot c(int i, long j, long j2, boolean z) {
        return j2 > 2147483647L ? z ? new LargeMessageSnapshot.WarnFlowDirectlySnapshot(i, j, j2) : new LargeMessageSnapshot.WarnMessageSnapshot(i, j, j2) : z ? new SmallMessageSnapshot.WarnFlowDirectlySnapshot(i, (int) j, (int) j2) : new SmallMessageSnapshot.WarnMessageSnapshot(i, (int) j, (int) j2);
    }

    public static MessageSnapshot d(byte b, FileDownloadModel fileDownloadModel, v50.a aVar) {
        MessageSnapshot completedSnapshot;
        int iF = fileDownloadModel.f();
        if (b == -4) {
            throw new IllegalStateException(td0.n("please use #catchWarn instead %d", Integer.valueOf(iF)));
        }
        if (b == -3) {
            completedSnapshot = fileDownloadModel.p() ? new LargeMessageSnapshot.CompletedSnapshot(iF, false, fileDownloadModel.l()) : new SmallMessageSnapshot.CompletedSnapshot(iF, false, (int) fileDownloadModel.l());
        } else if (b == -1) {
            completedSnapshot = fileDownloadModel.p() ? new LargeMessageSnapshot.ErrorMessageSnapshot(iF, fileDownloadModel.h(), aVar.a()) : new SmallMessageSnapshot.ErrorMessageSnapshot(iF, (int) fileDownloadModel.h(), aVar.a());
        } else {
            if (b == 1) {
                return fileDownloadModel.p() ? new LargeMessageSnapshot.PendingMessageSnapshot(iF, fileDownloadModel.h(), fileDownloadModel.l()) : new SmallMessageSnapshot.PendingMessageSnapshot(iF, (int) fileDownloadModel.h(), (int) fileDownloadModel.l());
            }
            if (b == 2) {
                String strE = fileDownloadModel.q() ? fileDownloadModel.e() : null;
                return fileDownloadModel.p() ? new LargeMessageSnapshot.ConnectedMessageSnapshot(iF, aVar.c(), fileDownloadModel.l(), fileDownloadModel.c(), strE) : new SmallMessageSnapshot.ConnectedMessageSnapshot(iF, aVar.c(), (int) fileDownloadModel.l(), fileDownloadModel.c(), strE);
            }
            if (b == 3) {
                return fileDownloadModel.p() ? new LargeMessageSnapshot.ProgressMessageSnapshot(iF, fileDownloadModel.h()) : new SmallMessageSnapshot.ProgressMessageSnapshot(iF, (int) fileDownloadModel.h());
            }
            if (b != 5) {
                if (b == 6) {
                    return new MessageSnapshot.StartedMessageSnapshot(iF);
                }
                String strN = td0.n("it can't takes a snapshot for the task(%s) when its status is %d,", fileDownloadModel, Byte.valueOf(b));
                fd0.i(a.class, "it can't takes a snapshot for the task(%s) when its status is %d,", fileDownloadModel, Byte.valueOf(b));
                IllegalStateException illegalStateException = aVar.a() != null ? new IllegalStateException(strN, aVar.a()) : new IllegalStateException(strN);
                return fileDownloadModel.p() ? new LargeMessageSnapshot.ErrorMessageSnapshot(iF, fileDownloadModel.h(), illegalStateException) : new SmallMessageSnapshot.ErrorMessageSnapshot(iF, (int) fileDownloadModel.h(), illegalStateException);
            }
            completedSnapshot = fileDownloadModel.p() ? new LargeMessageSnapshot.RetryMessageSnapshot(iF, fileDownloadModel.h(), aVar.a(), aVar.b()) : new SmallMessageSnapshot.RetryMessageSnapshot(iF, (int) fileDownloadModel.h(), aVar.a(), aVar.b());
        }
        return completedSnapshot;
    }
}
