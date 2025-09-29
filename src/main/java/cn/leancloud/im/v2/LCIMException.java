package cn.leancloud.im.v2;

import cn.leancloud.LCException;

/* loaded from: classes.dex */
public class LCIMException extends LCException {
    int appCode;

    public LCIMException(int i, int i2, String str) {
        super(i, str);
        this.appCode = i2;
    }

    public static LCIMException wrapperException(Throwable th) {
        if (th == null) {
            return null;
        }
        return th instanceof LCIMException ? (LCIMException) th : new LCIMException(th);
    }

    public int getAppCode() {
        return this.appCode;
    }

    public void setAppCode(int i) {
        this.appCode = i;
    }

    public LCIMException(int i, String str) {
        super(i, str);
    }

    public LCIMException(int i, String str, Throwable th) {
        super(str, th);
        this.appCode = i;
    }

    public LCIMException(String str, Throwable th) {
        super(str, th);
    }

    public LCIMException(int i, Throwable th) {
        super(th);
        this.appCode = i;
    }

    public LCIMException(Throwable th) {
        super(th);
        if (th instanceof LCIMException) {
            this.appCode = ((LCIMException) th).getAppCode();
        }
    }

    public LCIMException(int i, LCException lCException) {
        super(lCException.getMessage(), lCException.getCause());
        this.appCode = i;
    }
}
