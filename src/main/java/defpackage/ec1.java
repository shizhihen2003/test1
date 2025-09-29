package defpackage;

import cn.leancloud.LCObject;
import cn.leancloud.LCUser;
import cn.leancloud.im.v2.LCIMConversation;
import cn.leancloud.im.v2.LCIMMessage;
import cn.leancloud.im.v2.messages.LCIMTextMessage;
import java.util.Date;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class ec1 {
    public static final String b = n72.a("JVsgOw==\n", "USJQXszAoRA=\n");
    public static final String c = n72.a("bOwFjOT8Gx4=\n", "CoVp6Yqddns=\n");
    public static final String d = n72.a("NVDc\n", "QjizFpeVV7s=\n");
    public static final String e = n72.a("F0Hdbq3s\n", "dC6yBcSJ/sU=\n");
    public static final String f = n72.a("s41Pq0A=\n", "0uo9ziXSyxE=\n");
    public static final ec1 a = new ec1();

    public static /* synthetic */ su0 b(ec1 ec1Var, LCIMConversation lCIMConversation, String str, String str2, String str3, int i, Object obj) {
        if ((i & 2) != 0) {
            str = "";
        }
        if ((i & 4) != 0) {
            str2 = "";
        }
        if ((i & 8) != 0) {
            str3 = "";
        }
        return ec1Var.a(lCIMConversation, str, str2, str3);
    }

    public final su0 a(LCIMConversation lCIMConversation, String str, String str2, String str3) {
        Date lastMessageAt;
        LCIMMessage lastMessage;
        rt0.f(str, n72.a("+Q6x\n", "jHzdBkuenZ4=\n"));
        rt0.f(str2, n72.a("xOPcWFpVLfs=\n", "sZC5KjQ0QJ4=\n"));
        rt0.f(str3, n72.a("eX26sDNPq9M=\n", "Fh/Q1VA74rc=\n"));
        su0 su0Var = new su0();
        su0Var.put(n72.a("iIi9Xg==\n", "6+fTKMPMfLY=\n"), lCIMConversation);
        su0Var.put(n72.a("7T95fPwENA==\n", "jlAXCJlqQMM=\n"), String.valueOf((lCIMConversation == null || (lastMessage = lCIMConversation.getLastMessage()) == null) ? null : lastMessage.getContent()));
        su0Var.put(n72.a("uYPkLg==\n", "zeqJS/wrzYo=\n"), String.valueOf((lCIMConversation == null || (lastMessageAt = lCIMConversation.getLastMessageAt()) == null) ? null : Long.valueOf(lastMessageAt.getTime())));
        su0Var.put(n72.a("H8/vMQ1Zrbsfz8k=\n", "aqG9VGw97tQ=\n"), String.valueOf(lCIMConversation != null ? Integer.valueOf(lCIMConversation.getUnreadMessagesCount()) : null));
        if (str3.length() > 0) {
            su0Var.put(n72.a("jMe5r+8jW6o=\n", "46XTyoxXEs4=\n"), str3);
        }
        if (str.length() > 0) {
            su0Var.put(n72.a("SzjbEUnW\n", "Kk66ZSik6kE=\n"), str);
        }
        if (str2.length() > 0) {
            su0Var.put(n72.a("nmxFizXWXkU=\n", "6x8g+Vu3MyA=\n"), str2);
        }
        return su0Var;
    }

    public final LCIMTextMessage c(String str, String str2) {
        rt0.f(str, n72.a("lhnI\n", "+2qvxw/tqGE=\n"));
        String str3 = e;
        rt0.f(str2, str3);
        LCUser lCUserH = gn0.a.h();
        String objectId = lCUserH != null ? lCUserH.getObjectId() : null;
        if (objectId == null) {
            objectId = "";
        }
        LCIMTextMessage lCIMTextMessage = new LCIMTextMessage();
        HashMap map = new HashMap();
        map.put(str3, str2);
        map.put(d, objectId);
        map.put(b, 1);
        lCIMTextMessage.setFrom(objectId);
        lCIMTextMessage.setContent(n72.a("JJvtRWQ1IU0rm4gL\n", "X7myKQdBRDU=\n") + str + n72.a("AGAgMX648OdSKSBUP+r5\n", "IkwCbhLbhJ4=\n"));
        lCIMTextMessage.setTimestamp(System.currentTimeMillis());
        lCIMTextMessage.setAttrs(map);
        return lCIMTextMessage;
    }

    public final su0 d(LCIMConversation lCIMConversation, LCObject lCObject) {
        String str;
        String str2;
        rt0.f(lCObject, n72.a("XiS9mgeD\n", "OFbU/2nnAAA=\n"));
        su0 su0Var = new su0();
        String creator = lCIMConversation != null ? lCIMConversation.getCreator() : null;
        LCUser lCUserH = gn0.a.h();
        boolean zA = rt0.a(creator, lCUserH != null ? lCUserH.getObjectId() : null);
        su0Var.put(n72.a("ugtYwWMZl8o=\n", "z3g9sw14+q8=\n"), lCObject.getString(n72.a("I2u6JYKZk00=\n", "VhjfV+z4/ig=\n")));
        su0Var.put(n72.a("XJmZArlU\n", "Pe/4dtgmjQI=\n"), lCObject.getString(n72.a("NwOBuvNu\n", "VnXgzpIcQrI=\n")));
        su0Var.put(n72.a("cRB6\n", "BHkeDPLSOXU=\n"), lCObject.getString(n72.a("rq+frp734sg=\n", "wc31y/2Dq6w=\n")));
        su0Var.put(n72.a("7q/JJfn3OlH1\n", "h9yKV5yWTj4=\n"), Boolean.valueOf(zA));
        String strA = n72.a("ftLXyk7m7w==\n", "Hb25viuImzc=\n");
        if (zA) {
            str = "EhnvCRaTIVhEVP1bfK90KXgtu2wYZg==\n";
            str2 = "97xS7JkYxsw=\n";
        } else {
            str = "O+G7SrlAN1hoq4YM7kB5C2v06Qm1J15k\n";
            str2 = "004MrAjC0e8=\n";
        }
        su0Var.put(strA, n72.a(str, str2));
        su0Var.put(n72.a("I31Hleox\n", "UAkm4Z9CIqs=\n"), String.valueOf(lCIMConversation != null ? lCIMConversation.get(f) : null));
        return su0Var;
    }

    public final LCIMMessage e(String str) {
        rt0.f(str, n72.a("0Ezk\n", "vT+D7Aw2KAc=\n"));
        LCUser lCUserH = gn0.a.h();
        String objectId = lCUserH != null ? lCUserH.getObjectId() : null;
        if (objectId == null) {
            objectId = "";
        }
        LCIMMessage lCIMMessage = new LCIMMessage("", objectId);
        lCIMMessage.setContent(n72.a("cEszHUXz/m9/S1ZT\n", "C2lscSaHmxc=\n") + str + n72.a("qSvVeSlDFlX7YtUcaBEf\n", "iwf3JkUgYiw=\n"));
        lCIMMessage.setTimestamp(System.currentTimeMillis());
        return lCIMMessage;
    }

    public final LCObject f(LCObject lCObject) {
        rt0.f(lCObject, n72.a("dwfeZy/h86I=\n", "G2SRBUWEkNY=\n"));
        LCObject lCObject2 = new LCObject();
        lCObject2.put(n72.a("XklqnQ==\n", "MCgH+B1+Wlk=\n"), lCObject.getString(n72.a("rKygEtWxnJU=\n", "2d/FYLvQ8fA=\n")));
        lCObject2.put(n72.a("YDCF\n", "FULpf/sutzA=\n"), lCObject.getString(n72.a("vgFBor4q\n", "33cg1t9YhXY=\n")));
        lCObject2.put(n72.a("cXPz\n", "BBqXI74CRfY=\n"), lCObject.getObjectId());
        return lCObject2;
    }
}
