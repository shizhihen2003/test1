package defpackage;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import defpackage.mn;
import defpackage.wm;
import java.util.Objects;

/* loaded from: classes.dex */
public class nn {
    public final pn a;
    public final MutableLiveData b;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[wm.a.values().length];
            a = iArr;
            try {
                iArr[wm.a.PENDING_OPEN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[wm.a.OPENING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[wm.a.OPEN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[wm.a.CLOSING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[wm.a.RELEASING.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[wm.a.CLOSED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[wm.a.RELEASED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public nn(pn pnVar) {
        this.a = pnVar;
        MutableLiveData mutableLiveData = new MutableLiveData();
        this.b = mutableLiveData;
        mutableLiveData.postValue(mn.a(mn.b.CLOSED));
    }

    public LiveData a() {
        return this.b;
    }

    public final mn b() {
        return this.a.a() ? mn.a(mn.b.OPENING) : mn.a(mn.b.PENDING_OPEN);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void c(wm.a aVar, mn.a aVar2) {
        mn mnVarB;
        switch (a.a[aVar.ordinal()]) {
            case 1:
                mnVarB = b();
                break;
            case 2:
                mnVarB = mn.b(mn.b.OPENING, aVar2);
                break;
            case 3:
                mnVarB = mn.b(mn.b.OPEN, aVar2);
                break;
            case 4:
            case 5:
                mnVarB = mn.b(mn.b.CLOSING, aVar2);
                break;
            case 6:
            case 7:
                mnVarB = mn.b(mn.b.CLOSED, aVar2);
                break;
            default:
                throw new IllegalStateException("Unknown internal camera state: " + aVar);
        }
        b41.a("CameraStateMachine", "New public camera state " + mnVarB + " from " + aVar + " and " + aVar2);
        if (Objects.equals((mn) this.b.getValue(), mnVarB)) {
            return;
        }
        b41.a("CameraStateMachine", "Publishing new public camera state " + mnVarB);
        this.b.postValue(mnVarB);
    }
}
