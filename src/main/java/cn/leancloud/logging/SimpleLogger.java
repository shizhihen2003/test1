package cn.leancloud.logging;

import cn.leancloud.LCLogger;
import java.util.logging.Level;
import java.util.logging.LogRecord;
import java.util.logging.Logger;

/* loaded from: classes.dex */
public class SimpleLogger extends InternalLogger {
    private Logger logger;

    /* renamed from: cn.leancloud.logging.SimpleLogger$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$cn$leancloud$LCLogger$Level;

        static {
            int[] iArr = new int[LCLogger.Level.values().length];
            $SwitchMap$cn$leancloud$LCLogger$Level = iArr;
            try {
                iArr[LCLogger.Level.OFF.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$cn$leancloud$LCLogger$Level[LCLogger.Level.ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$cn$leancloud$LCLogger$Level[LCLogger.Level.WARNING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$cn$leancloud$LCLogger$Level[LCLogger.Level.INFO.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$cn$leancloud$LCLogger$Level[LCLogger.Level.DEBUG.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$cn$leancloud$LCLogger$Level[LCLogger.Level.VERBOSE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public SimpleLogger(Logger logger) {
        this.logger = null;
        if (logger == null) {
            throw new IllegalArgumentException("Logger is null.");
        }
        this.logger = logger;
    }

    private Level getNativeLevel(LCLogger.Level level) {
        switch (AnonymousClass1.$SwitchMap$cn$leancloud$LCLogger$Level[level.ordinal()]) {
            case 1:
                return Level.OFF;
            case 2:
                return Level.SEVERE;
            case 3:
                return Level.WARNING;
            case 4:
                return Level.INFO;
            case 5:
                return Level.FINE;
            case 6:
                return Level.FINER;
            default:
                return Level.ALL;
        }
    }

    @Override // cn.leancloud.logging.InternalLogger
    public void internalWriteLog(LCLogger.Level level, String str) {
        Level nativeLevel = getNativeLevel(level);
        this.logger.log(nativeLevel, "[Thread-" + Thread.currentThread().getId() + "] " + str);
    }

    @Override // cn.leancloud.logging.InternalLogger
    public void setLevel(LCLogger.Level level) throws SecurityException {
        super.setLevel(level);
        this.logger.setLevel(getNativeLevel(level));
    }

    @Override // cn.leancloud.logging.InternalLogger
    public void internalWriteLog(LCLogger.Level level, String str, Throwable th) {
        Level nativeLevel = getNativeLevel(level);
        this.logger.log(nativeLevel, "[Thread-" + Thread.currentThread().getId() + "] " + str, th);
    }

    @Override // cn.leancloud.logging.InternalLogger
    public void internalWriteLog(LCLogger.Level level, Throwable th) {
        LogRecord logRecord = new LogRecord(getNativeLevel(level), "");
        logRecord.setThrown(th);
        this.logger.log(logRecord);
    }
}
