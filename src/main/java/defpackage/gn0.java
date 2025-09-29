package defpackage;

import cn.leancloud.LCObject;
import cn.leancloud.LCQuery;
import cn.leancloud.LCUser;
import cn.leancloud.im.v2.LCIMClient;
import cn.leancloud.im.v2.LCIMClientEventHandler;
import cn.leancloud.im.v2.LCIMConversation;
import cn.leancloud.im.v2.LCIMConversationsQuery;
import cn.leancloud.im.v2.LCIMException;
import cn.leancloud.im.v2.LCIMMessage;
import cn.leancloud.im.v2.callback.LCIMClientCallback;
import cn.leancloud.im.v2.callback.LCIMConversationCallback;
import cn.leancloud.im.v2.callback.LCIMConversationCreatedCallback;
import cn.leancloud.im.v2.callback.LCIMConversationQueryCallback;
import cn.leancloud.im.v2.callback.LCIMMessagesQueryCallback;
import cn.leancloud.im.v2.messages.LCIMTextMessage;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes.dex */
public final class gn0 {
    public static final gn0 a = new gn0();
    public static final String b = n72.a("5YtRZIWHRnv5sntknw==\n", "rMYSCOziKA8=\n");
    public static LCIMClient c;
    public static LCUser d;

    public static final class a implements Observer {
        public final Function1 a;
        public final Function1 b;

        public a(Function1 function1, Function1 function12) {
            this.a = function1;
            this.b = function12;
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            rt0.f(th, n72.a("hw==\n", "4u0VOX24ccs=\n"));
            Function1 function1 = this.b;
            if (function1 != null) {
                function1.invoke(String.valueOf(th.getMessage()));
            }
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
            rt0.f(obj, n72.a("gA==\n", "9Adis/oxB+E=\n"));
            Function1 function1 = this.a;
            if (function1 != null) {
                function1.invoke(obj);
            }
        }

        @Override // io.reactivex.Observer
        public void onSubscribe(Disposable disposable) {
            rt0.f(disposable, n72.a("gA==\n", "5NifzwSAZ+M=\n"));
        }
    }

    public static final class b extends u01 implements Function1 {
        public static final b a = new b();

        public b() {
            super(1);
        }

        public final void invoke(LCObject lCObject) {
            rt0.f(lCObject, n72.a("zK4=\n", "pdpAAYkCEyQ=\n"));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((LCObject) obj);
            return pi2.a;
        }
    }

    public static final class c extends u01 implements Function1 {
        public static final c a = new c();

        public c() {
            super(1);
        }

        public final void a(String str) {
            rt0.f(str, n72.a("/Xs=\n", "lA9FKSkyPx0=\n"));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((String) obj);
            return pi2.a;
        }
    }

    public static final class d extends LCIMConversationCreatedCallback {
        public final /* synthetic */ Function1 a;
        public final /* synthetic */ Function1 b;

        public d(Function1 function1, Function1 function12) {
            this.a = function1;
            this.b = function12;
        }

        @Override // cn.leancloud.im.v2.callback.LCIMConversationCreatedCallback
        public void done(LCIMConversation lCIMConversation, LCIMException lCIMException) {
            if (lCIMException == null) {
                this.a.invoke(lCIMConversation);
            } else {
                this.b.invoke(String.valueOf(lCIMException.getMessage()));
            }
        }
    }

    public static final class e extends LCIMClientEventHandler {
        @Override // cn.leancloud.im.v2.LCIMClientEventHandler
        public void onClientOffline(LCIMClient lCIMClient, int i) {
            String unused = gn0.b;
            n72.a("8e8RUi4fFu3R5zRSLhQdo74=\n", "noFSPkd6eJk=\n");
        }

        @Override // cn.leancloud.im.v2.LCIMClientEventHandler
        public void onConnectionPaused(LCIMClient lCIMClient) {
            String unused = gn0.b;
            n72.a("ecXqqpvfvZZiwsarpdCthnPPk+U=\n", "FqupxfWx2PU=\n");
        }

        @Override // cn.leancloud.im.v2.LCIMClientEventHandler
        public void onConnectionResume(LCIMClient lCIMClient) {
            String unused = gn0.b;
            n72.a("2bYkIGKe+nTCsQghXpXsYtu9XW8=\n", "tthnTwzwnxc=\n");
        }
    }

    public static final class f extends u01 implements Function1 {
        public final /* synthetic */ Function1 a;

        public static final class a extends LCIMClientCallback {
            public final /* synthetic */ LCUser a;
            public final /* synthetic */ Function1 b;

            public a(LCUser lCUser, Function1 function1) {
                this.a = lCUser;
                this.b = function1;
            }

            @Override // cn.leancloud.im.v2.callback.LCIMClientCallback
            public void done(LCIMClient lCIMClient, LCIMException lCIMException) {
                rt0.f(lCIMClient, n72.a("j1B6sIdJDRGAUg==\n", "7iYT3cQlZHQ=\n"));
                gn0.c = lCIMClient;
                gn0.d = this.a;
                this.b.invoke(this.a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(Function1 function1) {
            super(1);
            this.a = function1;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((LCUser) obj);
            return pi2.a;
        }

        public final void invoke(LCUser lCUser) {
            rt0.f(lCUser, n72.a("6Ws=\n", "gB8KnOvRt9g=\n"));
            LCIMClient lCIMClient = LCIMClient.getInstance(lCUser);
            rt0.e(lCIMClient, n72.a("qvHNsZzCJqGj99zQ3J986Q==\n", "zZS5+PKxUsA=\n"));
            lCIMClient.open(new a(lCUser, this.a));
        }
    }

    public static final class g extends LCIMConversationQueryCallback {
        public final /* synthetic */ Function1 a;
        public final /* synthetic */ Function1 b;

        public g(Function1 function1, Function1 function12) {
            this.a = function1;
            this.b = function12;
        }

        @Override // cn.leancloud.im.v2.callback.LCIMConversationQueryCallback
        public void done(List list, LCIMException lCIMException) {
            if (lCIMException == null) {
                this.a.invoke(list);
            } else {
                this.b.invoke(String.valueOf(lCIMException.getMessage()));
            }
        }
    }

    public static final class h extends LCIMMessagesQueryCallback {
        public final /* synthetic */ Function1 a;
        public final /* synthetic */ Function1 b;

        public h(Function1 function1, Function1 function12) {
            this.a = function1;
            this.b = function12;
        }

        @Override // cn.leancloud.im.v2.callback.LCIMMessagesQueryCallback
        public void done(List list, LCIMException lCIMException) {
            if (lCIMException == null) {
                this.a.invoke(list);
            } else {
                this.b.invoke(String.valueOf(lCIMException.getMessage()));
            }
        }
    }

    public static final class i extends LCIMMessagesQueryCallback {
        public final /* synthetic */ Function1 a;
        public final /* synthetic */ Function1 b;

        public i(Function1 function1, Function1 function12) {
            this.a = function1;
            this.b = function12;
        }

        @Override // cn.leancloud.im.v2.callback.LCIMMessagesQueryCallback
        public void done(List list, LCIMException lCIMException) {
            if (lCIMException == null) {
                this.a.invoke(list);
            } else {
                this.b.invoke(String.valueOf(lCIMException.getMessage()));
            }
        }
    }

    public static final class j extends u01 implements Function0 {
        public static final j a = new j();

        public j() {
            super(0);
        }

        /* renamed from: invoke, reason: collision with other method in class */
        public final void m42invoke() {
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m42invoke();
            return pi2.a;
        }
    }

    public static final class k extends u01 implements Function1 {
        public static final k a = new k();

        public k() {
            super(1);
        }

        public final void a(String str) {
            rt0.f(str, n72.a("MDw=\n", "WUjlP4NQftI=\n"));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((String) obj);
            return pi2.a;
        }
    }

    public static final class l extends LCIMConversationCallback {
        public final /* synthetic */ Function0 a;
        public final /* synthetic */ Function1 b;

        public l(Function0 function0, Function1 function1) {
            this.a = function0;
            this.b = function1;
        }

        @Override // cn.leancloud.im.v2.callback.LCIMConversationCallback
        public void done(LCIMException lCIMException) {
            if (lCIMException == null) {
                this.a.invoke();
            } else {
                this.b.invoke(String.valueOf(lCIMException.getMessage()));
            }
        }
    }

    public static final class m extends LCIMConversationCallback {
        public final /* synthetic */ Function0 a;
        public final /* synthetic */ Function1 b;

        public m(Function0 function0, Function1 function1) {
            this.a = function0;
            this.b = function1;
        }

        @Override // cn.leancloud.im.v2.callback.LCIMConversationCallback
        public void done(LCIMException lCIMException) {
            if (lCIMException == null) {
                this.a.invoke();
            } else {
                this.b.invoke(String.valueOf(lCIMException.getMessage()));
            }
        }
    }

    public static final class n extends LCIMConversationCallback {
        public final /* synthetic */ Function0 a;
        public final /* synthetic */ Function1 b;

        public n(Function0 function0, Function1 function1) {
            this.a = function0;
            this.b = function1;
        }

        @Override // cn.leancloud.im.v2.callback.LCIMConversationCallback
        public void done(LCIMException lCIMException) {
            if (lCIMException == null) {
                this.a.invoke();
            } else {
                this.b.invoke(String.valueOf(lCIMException.getMessage()));
            }
        }
    }

    public static /* synthetic */ void e(gn0 gn0Var, String str, String str2, Function1 function1, Function1 function12, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            function1 = b.a;
        }
        if ((i2 & 8) != 0) {
            function12 = c.a;
        }
        gn0Var.d(str, str2, function1, function12);
    }

    public static /* synthetic */ void v(gn0 gn0Var, LCIMConversation lCIMConversation, String str, Function0 function0, Function1 function1, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            function0 = j.a;
        }
        if ((i2 & 8) != 0) {
            function1 = k.a;
        }
        gn0Var.u(lCIMConversation, str, function0, function1);
    }

    public final void d(String str, String str2, Function1 function1, Function1 function12) {
        rt0.f(str, n72.a("1PKGP/c2\n", "t5P0W75SNVM=\n"));
        rt0.f(str2, n72.a("4HSMKih9\n", "gxvjQUEY8u4=\n"));
        rt0.f(function1, n72.a("ktBPDyMGc8WO\n", "/b4cekBlFrY=\n"));
        rt0.f(function12, n72.a("K5Cv9OU1oQ==\n", "RP7qhpda0xY=\n"));
        LCObject lCObject = new LCObject(n72.a("GKCUQoOmhrApqw==\n", "W8/7KerDxdE=\n"));
        lCObject.put(n72.a("oErP7wMU\n", "wyu9i0pwWLw=\n"), str);
        lCObject.put(n72.a("322nIVMJ\n", "vALISjps/8Y=\n"), str2);
        lCObject.put(n72.a("TJTHRC0=\n", "LfO1IUgoX/M=\n"), "");
        lCObject.saveInBackground().subscribe(new a(function1, function12));
    }

    public final void f(String str, Function1 function1, Function1 function12) {
        rt0.f(str, n72.a("QF9E\n", "NTYgLcJNS3c=\n"));
        rt0.f(function1, n72.a("sm31L9yBo0Gu\n", "3QOmWr/ixjI=\n"));
        rt0.f(function12, n72.a("0O+UPDM5BA==\n", "v4HRTkFWdsM=\n"));
        LCIMClient lCIMClientI = i();
        if (lCIMClientI != null) {
            List<String> listK = nt.k(str);
            StringBuilder sb = new StringBuilder();
            LCUser lCUserH = h();
            String objectId = lCUserH != null ? lCUserH.getObjectId() : null;
            if (objectId == null) {
                objectId = "";
            }
            sb.append(objectId);
            sb.append(n72.a("pvEB\n", "htchSmNKA3s=\n"));
            sb.append(str);
            lCIMClientI.createConversation(listK, sb.toString(), null, false, false, new d(function1, function12));
        }
    }

    public final void g(String str, Function1 function1, Function1 function12) {
        rt0.f(str, n72.a("MDD8Ym7D\n", "U1GOBienqLw=\n"));
        rt0.f(function1, n72.a("MEKcklRYWYos\n", "XyzP5zc7PPk=\n"));
        rt0.f(function12, n72.a("pF7R9WuCDQ==\n", "yzCUhxntf3A=\n"));
        LCQuery lCQuery = new LCQuery(n72.a("7t4s9pu15KLf1Q==\n", "rbFDnfLQp8M=\n"));
        lCQuery.whereEqualTo(n72.a("iXmWzDj2\n", "6hjkqHGSd0Q=\n"), str);
        lCQuery.findInBackground().subscribe(new a(function1, function12));
    }

    public final LCUser h() {
        return d;
    }

    public final LCIMClient i() {
        return c;
    }

    public final void j() {
        LCIMClient.setClientEventHandler(new e());
    }

    public final void k(String str, String str2, Function1 function1, Function1 function12) {
        rt0.f(str, n72.a("ELY+UPsMRU0Z\n", "fONNNYliJCA=\n"));
        rt0.f(str2, n72.a("s20NJD+FZkO7\n", "3z1sV0zyCTE=\n"));
        rt0.f(function1, n72.a("ZuAe8eYyFch6\n", "CY5NhIVRcLs=\n"));
        rt0.f(function12, n72.a("GGvVC5O7VQ==\n", "dwWQeeHUJzI=\n"));
        LCUser.logIn(str, str2).subscribe(new a(new f(function1), function12));
    }

    public final void l(String str, Function1 function1, Function1 function12) {
        rt0.f(str, n72.a("rqyF\n", "28XhznGbJOQ=\n"));
        rt0.f(function1, n72.a("RUV/VILxrptZ\n", "KissIeGSy+g=\n"));
        rt0.f(function12, n72.a("W2B6IE2sOQ==\n", "NA4/Uj/DS/U=\n"));
        LCQuery lCQuery = new LCQuery(n72.a("DLdCY14=\n", "U+IxBizCXfI=\n"));
        lCQuery.whereEqualTo(n72.a("XDeFy3JAjmo=\n", "M1XvrhE0xw4=\n"), str);
        lCQuery.findInBackground().subscribe(new a(function1, function12));
    }

    public final void m(List list, Function1 function1, Function1 function12) {
        rt0.f(list, n72.a("kDuqrpg=\n", "8UnYz+FOsfc=\n"));
        rt0.f(function1, n72.a("/md6R3costni\n", "kQkpMhRL16o=\n"));
        rt0.f(function12, n72.a("SX7J4FpQTQ==\n", "JhCMkig/P0E=\n"));
        if (list.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            LCQuery lCQuery = new LCQuery(n72.a("v9heArs=\n", "4I0tZ8nVPkQ=\n"));
            lCQuery.whereEqualTo(n72.a("CzcHuXP0Ei4=\n", "ZFVt3BCAW0o=\n"), str);
            arrayList.add(lCQuery);
        }
        LCQuery.or(arrayList).findInBackground().subscribe(new a(function1, function12));
    }

    public final void n(Function1 function1, Function1 function12) {
        rt0.f(function1, n72.a("TcsnBqwVWP1R\n", "IqV0c892PY4=\n"));
        rt0.f(function12, n72.a("xRbJE5tqMw==\n", "qniMYekFQQ0=\n"));
        LCIMClient lCIMClientI = i();
        LCIMConversationsQuery conversationsQuery = lCIMClientI != null ? lCIMClientI.getConversationsQuery() : null;
        if (conversationsQuery != null) {
            conversationsQuery.setQueryPolicy(LCQuery.CachePolicy.NETWORK_ELSE_CACHE);
        }
        if (conversationsQuery != null) {
            String strA = n72.a("Gw==\n", "dkLYX9MBg7M=\n");
            String[] strArr = new String[1];
            LCUser lCUserH = h();
            String objectId = lCUserH != null ? lCUserH.getObjectId() : null;
            if (objectId == null) {
                objectId = "";
            }
            strArr[0] = objectId;
            conversationsQuery.whereContainedIn(strA, nt.k(strArr));
        }
        if (conversationsQuery != null) {
            conversationsQuery.findInBackground(new g(function1, function12));
        }
    }

    public final void o(LCIMConversation lCIMConversation, int i2, LCIMMessage lCIMMessage, Function1 function1, Function1 function12) {
        rt0.f(lCIMConversation, n72.a("CL/9dQ==\n", "a9CTAzN81l4=\n"));
        rt0.f(lCIMMessage, n72.a("x5URNF/N\n", "qPl1eSyqty0=\n"));
        rt0.f(function1, n72.a("6BuWCgmxtiL0\n", "h3XFf2rS01E=\n"));
        rt0.f(function12, n72.a("RdDyeE2bbw==\n", "Kr63Cj/0HaI=\n"));
        lCIMConversation.queryMessages(lCIMMessage.getMessageId(), lCIMMessage.getTimestamp(), i2, new i(function1, function12));
    }

    public final void p(LCIMConversation lCIMConversation, int i2, Function1 function1, Function1 function12) {
        rt0.f(lCIMConversation, n72.a("JCIOiw==\n", "R01g/YiaL/0=\n"));
        rt0.f(function1, n72.a("VhUnIeTc1JhK\n", "OXt0VIe/ses=\n"));
        rt0.f(function12, n72.a("ueRux4JtdQ==\n", "1oortfACB7w=\n"));
        lCIMConversation.queryMessages(i2, new h(function1, function12));
    }

    public final void q(String str, Function1 function1, Function1 function12) {
        rt0.f(str, n72.a("zdu1+tkIWyA=\n", "uKjQiLdpNkU=\n"));
        rt0.f(function1, n72.a("mgNrnetg5/uG\n", "9W046IgDgog=\n"));
        rt0.f(function12, n72.a("qxHSqNCeCQ==\n", "xH+X2qLxezk=\n"));
        LCQuery lCQuery = new LCQuery(n72.a("VE/ks3A=\n", "CxqX1gKn90o=\n"));
        lCQuery.whereContains(n72.a("g1iY6xqBALk=\n", "9iv9mXTgbdw=\n"), str);
        lCQuery.findInBackground().subscribe(new a(function1, function12));
    }

    public final void r(String str, Function1 function1, Function1 function12) {
        rt0.f(str, n72.a("nFWgPxwqO8A=\n", "+ifJWnJOcqQ=\n"));
        rt0.f(function1, n72.a("KRk0GPKZqgM1\n", "RndnbZH6z3A=\n"));
        rt0.f(function12, n72.a("ZdSSpZSsmQ==\n", "CrrX1+bD60Y=\n"));
        LCQuery lCQuery = new LCQuery(n72.a("y6uIIO/UW8D1nI4h9w==\n", "lOjnTpmxKbM=\n"));
        String strA = n72.a("FLdyHQ==\n", "etYfeD43Uog=\n");
        StringBuilder sb = new StringBuilder();
        LCUser lCUserH = h();
        sb.append(lCUserH != null ? lCUserH.getObjectId() : null);
        sb.append(n72.a("j1iN\n", "r36t6TDxchc=\n"));
        sb.append(str);
        lCQuery.whereEqualTo(strA, sb.toString());
        LCQuery lCQuery2 = new LCQuery(n72.a("0FuVDy1G5QbubJMONQ==\n", "jxj6YVsjl3U=\n"));
        String strA2 = n72.a("YWpHRQ==\n", "DwsqIIBPEho=\n");
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append(n72.a("eA/G\n", "WCnmfBuP7jU=\n"));
        LCUser lCUserH2 = h();
        sb2.append(lCUserH2 != null ? lCUserH2.getObjectId() : null);
        lCQuery2.whereEqualTo(strA2, sb2.toString());
        LCQuery.or(nt.i(lCQuery, lCQuery2)).findInBackground().subscribe(new a(function1, function12));
    }

    public final void s(Function1 function1, Function1 function12) {
        rt0.f(function1, n72.a("jAnk1pmPmJWQ\n", "42e3o/rs/eY=\n"));
        rt0.f(function12, n72.a("v0kIsvN//A==\n", "0CdNwIEQju8=\n"));
        LCQuery lCQuery = new LCQuery(n72.a("w/Zet2hCrg0=\n", "kZMy1hwrwWM=\n"));
        String strA = n72.a("uJdMo40DXw==\n", "1+Aixv9KO8c=\n");
        LCUser lCUserH = h();
        String objectId = lCUserH != null ? lCUserH.getObjectId() : null;
        if (objectId == null) {
            objectId = "";
        }
        lCQuery.whereEqualTo(strA, objectId);
        LCQuery lCQuery2 = new LCQuery(n72.a("eecEmhq9SQ4=\n", "K4Jo+27UJmA=\n"));
        String strA2 = n72.a("kDKozhwiKVk=\n", "5FPaqXlWYD0=\n");
        LCUser lCUserH2 = h();
        String objectId2 = lCUserH2 != null ? lCUserH2.getObjectId() : null;
        lCQuery2.whereEqualTo(strA2, objectId2 != null ? objectId2 : "");
        LCQuery.or(nt.i(lCQuery, lCQuery2)).findInBackground().subscribe(new a(function1, function12));
    }

    public final void t(LCIMConversation lCIMConversation, String str, HashMap map, Function0 function0, Function1 function1) {
        rt0.f(lCIMConversation, n72.a("VGwkc81iFTVDaiVr\n", "NwNKBagQZlQ=\n"));
        rt0.f(str, n72.a("tU7XIg==\n", "wSuvVlSE4io=\n"));
        rt0.f(map, n72.a("qDOl\n", "zUvRekIO2nw=\n"));
        rt0.f(function0, n72.a("6kz38MUWCSX2\n", "hSKkhaZ1bFY=\n"));
        rt0.f(function1, n72.a("LJG/1Y6gOw==\n", "Q//6p/zPSS0=\n"));
        LCIMTextMessage lCIMTextMessage = new LCIMTextMessage();
        lCIMTextMessage.setText(str);
        lCIMTextMessage.setAttrs(map);
        lCIMConversation.sendMessage(lCIMTextMessage, new m(function0, function1));
    }

    public final void u(LCIMConversation lCIMConversation, String str, Function0 function0, Function1 function1) {
        rt0.f(lCIMConversation, n72.a("kX4hJpEMflaGeCA+\n", "8hFPUPR+DTc=\n"));
        rt0.f(str, n72.a("RwPIwg==\n", "M2awtmK9a8Q=\n"));
        rt0.f(function0, n72.a("CzpZkpnl4bUX\n", "ZFQK5/qGhMY=\n"));
        rt0.f(function1, n72.a("sdfO5wKJjA==\n", "3rmLlXDm/j0=\n"));
        LCIMTextMessage lCIMTextMessage = new LCIMTextMessage();
        lCIMTextMessage.setText(str);
        lCIMConversation.sendMessage(lCIMTextMessage, new l(function0, function1));
    }

    public final void w(LCIMConversation lCIMConversation, boolean z, Function0 function0, Function1 function1) {
        String str;
        String str2;
        rt0.f(lCIMConversation, n72.a("QSpiuo6hYR1WLGOi\n", "IkUMzOvTEnw=\n"));
        rt0.f(function0, n72.a("hcf+Ig9HrMuZ\n", "6qmtV2wkybg=\n"));
        rt0.f(function1, n72.a("oGx9+pO5xw==\n", "zwI4iOHWtQA=\n"));
        if (z) {
            str = "7FdvOfSQ\n";
            str2 = "jTAdXJH0Yeo=\n";
        } else {
            str = "3BbLv5D47g==\n";
            str2 = "rnOtyuOdioI=\n";
        }
        lCIMConversation.set(n72.a("dvO1rkI=\n", "F5THyyf0z48=\n"), n72.a(str, str2));
        lCIMConversation.updateInfoInBackground(new n(function0, function1));
    }

    public final void x(String str, boolean z, Function1 function1, Function1 function12) {
        String str2;
        String str3;
        rt0.f(str, n72.a("uhzqLLY4SRU=\n", "1X6ASdVMAHE=\n"));
        rt0.f(function1, n72.a("ZWIgFLB0g6d5\n", "CgxzYdMX5tQ=\n"));
        rt0.f(function12, n72.a("Pn/vzxHfbw==\n", "URGqvWOwHfQ=\n"));
        if (z) {
            str2 = "VlEYZjA=\n";
            str3 = "NzZqA1V4tf0=\n";
        } else {
            str2 = "2ptOzzvh\n";
            str3 = "qP4oukiEN/U=\n";
        }
        String strA = n72.a(str2, str3);
        LCObject lCObjectCreateWithoutData = LCObject.createWithoutData(n72.a("0SF+X5BzKQrgKg==\n", "kk4RNPkWams=\n"), str);
        lCObjectCreateWithoutData.put(n72.a("N45wa2c=\n", "VukCDgIA5A0=\n"), strA);
        lCObjectCreateWithoutData.saveInBackground().subscribe(new a(function1, function12));
    }
}
