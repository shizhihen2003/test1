package defpackage;

import com.liulishuo.filedownloader.message.MessageSnapshot;

/* loaded from: classes2.dex */
public class ua1 {
    public volatile va1 a;
    public volatile b b;

    public static final class a {
        public static final ua1 a = new ua1();
    }

    public interface b {
        void c(MessageSnapshot messageSnapshot);
    }

    public static ua1 a() {
        return a.a;
    }

    public void b(MessageSnapshot messageSnapshot) {
        if (messageSnapshot instanceof en0) {
            if (this.b != null) {
                this.b.c(messageSnapshot);
            }
        } else if (this.a != null) {
            this.a.b(messageSnapshot);
        }
    }

    public void c(b bVar) {
        this.b = bVar;
        if (bVar == null) {
            this.a = null;
        } else {
            this.a = new va1(5, bVar);
        }
    }
}
