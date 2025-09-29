package defpackage;

import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* loaded from: classes.dex */
public class z21 extends y21 {
    public final LifecycleOwner a;
    public final a b;

    public static class a extends ViewModel {
        public static final ViewModelProvider.Factory c = new C0121a();
        public w52 a = new w52();
        public boolean b = false;

        /* renamed from: z21$a$a, reason: collision with other inner class name */
        public static class C0121a implements ViewModelProvider.Factory {
            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public ViewModel create(Class cls) {
                return new a();
            }
        }

        public static a b(ViewModelStore viewModelStore) {
            return (a) new ViewModelProvider(viewModelStore, c).get(a.class);
        }

        public void a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            if (this.a.l() > 0) {
                printWriter.print(str);
                printWriter.println("Loaders:");
                StringBuilder sb = new StringBuilder();
                sb.append(str);
                sb.append("    ");
                if (this.a.l() <= 0) {
                    return;
                }
                df2.a(this.a.m(0));
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(this.a.j(0));
                printWriter.print(": ");
                throw null;
            }
        }

        public void c() {
            if (this.a.l() <= 0) {
                return;
            }
            df2.a(this.a.m(0));
            throw null;
        }

        @Override // androidx.lifecycle.ViewModel
        public void onCleared() {
            super.onCleared();
            if (this.a.l() <= 0) {
                this.a.b();
            } else {
                df2.a(this.a.m(0));
                throw null;
            }
        }
    }

    public z21(LifecycleOwner lifecycleOwner, ViewModelStore viewModelStore) {
        this.a = lifecycleOwner;
        this.b = a.b(viewModelStore);
    }

    @Override // defpackage.y21
    public void a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        this.b.a(str, fileDescriptor, printWriter, strArr);
    }

    @Override // defpackage.y21
    public void c() {
        this.b.c();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("LoaderManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        zz.a(this.a, sb);
        sb.append("}}");
        return sb.toString();
    }
}
