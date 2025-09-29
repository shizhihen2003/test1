package okhttp3.internal.concurrent;

import cn.leancloud.command.BlacklistCommandPacket;
import cn.leancloud.websocket.OKWebSocketClient;
import defpackage.gs0;
import defpackage.m72;
import defpackage.rt0;
import java.util.Arrays;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.jvm.functions.Function0;
import okhttp3.internal.http2.Http2Connection;

/* loaded from: classes2.dex */
public final class TaskLoggerKt {
    public static final String formatDuration(long j) {
        String str;
        if (j <= -999500000) {
            str = ((j - 500000000) / Http2Connection.DEGRADED_PONG_TIMEOUT_NS) + " s ";
        } else if (j <= -999500) {
            str = ((j - 500000) / 1000000) + " ms";
        } else if (j <= 0) {
            str = ((j - 500) / OKWebSocketClient.CODE.NORMAL_CLOSE) + " µs";
        } else if (j < 999500) {
            str = ((j + 500) / OKWebSocketClient.CODE.NORMAL_CLOSE) + " µs";
        } else if (j < 999500000) {
            str = ((j + 500000) / 1000000) + " ms";
        } else {
            str = ((j + 500000000) / Http2Connection.DEGRADED_PONG_TIMEOUT_NS) + " s ";
        }
        m72 m72Var = m72.a;
        String str2 = String.format("%6s", Arrays.copyOf(new Object[]{str}, 1));
        rt0.e(str2, "format(format, *args)");
        return str2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void log(Task task, TaskQueue taskQueue, String str) {
        Logger logger = TaskRunner.Companion.getLogger();
        StringBuilder sb = new StringBuilder();
        sb.append(taskQueue.getName$okhttp());
        sb.append(' ');
        m72 m72Var = m72.a;
        String str2 = String.format("%-22s", Arrays.copyOf(new Object[]{str}, 1));
        rt0.e(str2, "format(format, *args)");
        sb.append(str2);
        sb.append(": ");
        sb.append(task.getName());
        logger.fine(sb.toString());
    }

    public static final <T> T logElapsed(Task task, TaskQueue taskQueue, Function0<? extends T> function0) {
        long jNanoTime;
        rt0.f(task, "task");
        rt0.f(taskQueue, "queue");
        rt0.f(function0, BlacklistCommandPacket.BlacklistCommandOp.BLOCK);
        boolean zIsLoggable = TaskRunner.Companion.getLogger().isLoggable(Level.FINE);
        if (zIsLoggable) {
            jNanoTime = taskQueue.getTaskRunner$okhttp().getBackend().nanoTime();
            log(task, taskQueue, "starting");
        } else {
            jNanoTime = -1;
        }
        try {
            T tInvoke = function0.invoke();
            gs0.b(1);
            if (zIsLoggable) {
                log(task, taskQueue, rt0.m("finished run in ", formatDuration(taskQueue.getTaskRunner$okhttp().getBackend().nanoTime() - jNanoTime)));
            }
            gs0.a(1);
            return tInvoke;
        } catch (Throwable th) {
            gs0.b(1);
            if (zIsLoggable) {
                log(task, taskQueue, rt0.m("failed a run in ", formatDuration(taskQueue.getTaskRunner$okhttp().getBackend().nanoTime() - jNanoTime)));
            }
            gs0.a(1);
            throw th;
        }
    }

    public static final void taskLog(Task task, TaskQueue taskQueue, Function0<String> function0) {
        rt0.f(task, "task");
        rt0.f(taskQueue, "queue");
        rt0.f(function0, "messageBlock");
        if (TaskRunner.Companion.getLogger().isLoggable(Level.FINE)) {
            log(task, taskQueue, function0.invoke());
        }
    }
}
