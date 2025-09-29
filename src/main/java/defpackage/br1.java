package defpackage;

import android.app.Notification;
import android.content.Context;
import cn.leancloud.LCInstallation;
import cn.leancloud.LCObject;
import cn.leancloud.push.PushService;
import com.cofbro.qian.R;
import com.cofbro.qian.main.MainActivity;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;

/* loaded from: classes.dex */
public final class br1 {
    public static final br1 a = new br1();

    public static final class a implements Observer {
        @Override // io.reactivex.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onNext(LCObject lCObject) {
            rt0.f(lCObject, n72.a("wA==\n", "tJFa9ItMEpk=\n"));
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            rt0.f(th, n72.a("Vg==\n", "M/zH5W+KSyQ=\n"));
            af2.g(th.getMessage());
        }

        @Override // io.reactivex.Observer
        public void onSubscribe(Disposable disposable) {
            rt0.f(disposable, n72.a("NA==\n", "UJhcOTeL8po=\n"));
        }
    }

    public final void a(Context context) {
        rt0.f(context, n72.a("5vmPARGkwA==\n", "hZbhdXTctJU=\n"));
        PushService.setDefaultPushCallback(context, MainActivity.class);
        String strA = n72.a("Cdph3DAnDcwZy3PGOy8+og==\n", "arIAsl5CYZM=\n");
        PushService.setDefaultChannelId(context, strA);
        Notification notificationA = new ye1(context, strA).q(true).t(R.mipmap.logo_2).j(n72.a("62bYX4/WKaCoMPoZ+cxk3bFGvxuQtHSY\n", "DtZXuhxQzDU=\n")).r(4).f(n72.a("VJcY5CfAQw==\n", "J/Jqkk6jJqU=\n")).a();
        rt0.e(notificationA, n72.a("yUtBvH18s4uFFw==\n", "qz4o0BlUnaU=\n"));
        PushService.setForegroundMode(true, 101, notificationA);
        LCInstallation.getCurrentInstallation().saveInBackground().subscribe(new a());
    }
}
