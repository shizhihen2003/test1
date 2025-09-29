package defpackage;

import com.liulishuo.filedownloader.message.MessageSnapshot;
import defpackage.ua1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;

/* loaded from: classes2.dex */
public class va1 {
    public final List a = new ArrayList();
    public final ua1.b b;

    public class a {
        public final List a = new ArrayList();
        public final Executor b;

        /* renamed from: va1$a$a, reason: collision with other inner class name */
        public class RunnableC0113a implements Runnable {
            public final /* synthetic */ MessageSnapshot a;

            public RunnableC0113a(MessageSnapshot messageSnapshot) {
                this.a = messageSnapshot;
            }

            @Override // java.lang.Runnable
            public void run() {
                va1.this.b.c(this.a);
                a.this.a.remove(Integer.valueOf(this.a.b()));
            }
        }

        public a(int i) {
            this.b = bd0.a(1, "Flow-" + i);
        }

        public void b(int i) {
            this.a.add(Integer.valueOf(i));
        }

        public void c(MessageSnapshot messageSnapshot) {
            this.b.execute(new RunnableC0113a(messageSnapshot));
        }
    }

    public va1(int i, ua1.b bVar) {
        this.b = bVar;
        for (int i2 = 0; i2 < i; i2++) {
            this.a.add(new a(i2));
        }
    }

    public void b(MessageSnapshot messageSnapshot) {
        a aVar = null;
        try {
            synchronized (this.a) {
                try {
                    int iB = messageSnapshot.b();
                    Iterator it = this.a.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        a aVar2 = (a) it.next();
                        if (aVar2.a.contains(Integer.valueOf(iB))) {
                            aVar = aVar2;
                            break;
                        }
                    }
                    if (aVar == null) {
                        Iterator it2 = this.a.iterator();
                        int size = 0;
                        while (true) {
                            if (!it2.hasNext()) {
                                break;
                            }
                            a aVar3 = (a) it2.next();
                            if (aVar3.a.size() <= 0) {
                                aVar = aVar3;
                                break;
                            } else if (size == 0 || aVar3.a.size() < size) {
                                size = aVar3.a.size();
                                aVar = aVar3;
                            }
                        }
                    }
                    aVar.b(iB);
                } finally {
                }
            }
        } finally {
            aVar.c(messageSnapshot);
        }
    }
}
