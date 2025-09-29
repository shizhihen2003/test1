package defpackage;

import android.app.Application;
import com.hyphenate.EMCallBack;
import com.hyphenate.EMMessageListener;
import com.hyphenate.chat.EMClient;
import com.hyphenate.chat.EMMessage;
import com.hyphenate.chat.EMOptions;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.List;
import java.util.Map;
import javax.crypto.NoSuchPaddingException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* loaded from: classes.dex */
public final class g70 {
    public static final g70 a = new g70();
    public static EMMessageListener b;

    public static final class a implements EMCallBack {
        public final /* synthetic */ Function0 a;
        public final /* synthetic */ Function0 b;

        public a(Function0 function0, Function0 function02) {
            this.a = function0;
            this.b = function02;
        }

        @Override // com.hyphenate.EMCallBack
        public void onError(int i, String str) {
            this.b.invoke();
        }

        @Override // com.hyphenate.EMCallBack
        public void onProgress(int i, String str) {
        }

        @Override // com.hyphenate.EMCallBack
        public void onSuccess() {
            this.a.invoke();
        }
    }

    public static final class b implements EMMessageListener {
        public final /* synthetic */ Function1 a;

        public b(Function1 function1) {
            this.a = function1;
        }

        @Override // com.hyphenate.EMMessageListener
        public void onCmdMessageReceived(List list) {
        }

        @Override // com.hyphenate.EMMessageListener
        public void onMessageChanged(EMMessage eMMessage, Object obj) {
        }

        @Override // com.hyphenate.EMMessageListener
        public void onMessageDelivered(List list) {
        }

        @Override // com.hyphenate.EMMessageListener
        public void onMessageRead(List list) {
        }

        @Override // com.hyphenate.EMMessageListener
        public void onMessageRecalled(List list) {
        }

        @Override // com.hyphenate.EMMessageListener
        public void onMessageReceived(List list) {
            EMMessage eMMessage;
            Map<String, Object> mapExt;
            Object obj = (list == null || (eMMessage = (EMMessage) list.get(0)) == null || (mapExt = eMMessage.ext()) == null) ? null : mapExt.get(n72.a("zqsIF8/o/AjBqw==\n", "r998dqyAkW0=\n"));
            String str = obj instanceof String ? (String) obj : null;
            su0 su0VarI = str != null ? bb0.i(str) : null;
            this.a.invoke(su0VarI != null ? su0VarI.B(n72.a("XtiTFJg0glpgz4g+iS+G\n", "P6znS/tc4y4=\n")) : null);
        }
    }

    public final void a(Application application) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        rt0.f(application, n72.a("HTwCx4p8b8MVIxzojHF60gQ4\n", "fExyq+MfDrc=\n"));
        EMOptions eMOptions = new EMOptions();
        eMOptions.setAppKey(n72.a("Y62IcY0kt0p4ptFgjCs=\n", "ANWlFehSlCk=\n"));
        eMOptions.setAutoLogin(false);
        EMClient.getInstance().init(application, eMOptions);
    }

    public final void b(Function0 function0, Function0 function02) {
        rt0.f(function0, n72.a("/dKLdBaUZjHh\n", "krzYAXX3A0I=\n"));
        rt0.f(function02, n72.a("Tji0dXuh7A9E\n", "IVbyFBLNmX0=\n"));
        su0 su0VarE = e();
        String strG = bb0.g(su0VarE, n72.a("n6HIO+0BjQ==\n", "9sycVIZk4w4=\n"), null, 2, null);
        EMClient.getInstance().loginWithToken(bb0.g(su0VarE, n72.a("G2XN\n", "bwypxXNvuqo=\n"), null, 2, null), strG, new a(function0, function02));
    }

    public final void c(Function1 function1) {
        rt0.f(function1, n72.a("KnqSDdHFaIQgRroLx99/hg==\n", "RRTfaKK2CeM=\n"));
        b = new b(function1);
        EMClient.getInstance().chatManager().addMessageListener(b);
    }

    public final Response d(String str) {
        pd1 pd1Var = pd1.a;
        return (Response) pd1Var.j(pd1.b(pd1Var, str, null, 2, null)).getData();
    }

    public final su0 e() {
        String strString;
        ResponseBody responseBodyBody;
        Response responseD = d(di2.a.n());
        if (responseD == null || (responseBodyBody = responseD.body()) == null || (strString = responseBodyBody.string()) == null) {
            strString = "";
        }
        return mm0.a.d(strString);
    }

    public final void f() {
        if (b != null) {
            EMClient.getInstance().chatManager().removeMessageListener(b);
        }
    }
}
