package cn.leancloud.session;

import cn.leancloud.utils.StringUtil;

/* loaded from: classes.dex */
public class StaleMessageDepot {
    private static final int MAXLENGTH = 50;
    PersistentQueue<String> messageDepot;

    public StaleMessageDepot(String str) {
        this.messageDepot = new PersistentQueue<>(str, String.class);
    }

    public synchronized boolean putStableMessage(String str) {
        if (StringUtil.isEmpty(str)) {
            return true;
        }
        boolean zContains = this.messageDepot.contains(str);
        if (!zContains) {
            this.messageDepot.offer(str);
            while (this.messageDepot.size() > 50) {
                this.messageDepot.poll();
            }
        }
        return !zContains;
    }
}
