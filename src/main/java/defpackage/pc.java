package defpackage;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;

/* loaded from: classes3.dex */
public abstract class pc implements x21 {
    public Context a;

    public class a implements DialogInterface.OnClickListener {
        public a() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            pc.this.c();
        }
    }

    public class b implements DialogInterface.OnClickListener {
        public b() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            pc.this.c();
        }
    }

    public class c implements DialogInterface.OnClickListener {
        public c() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            pc.this.c();
        }
    }

    public class d implements DialogInterface.OnClickListener {
        public final /* synthetic */ ft0 a;

        public d(ft0 ft0Var) {
            this.a = ft0Var;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            this.a.a();
        }
    }

    public class e implements DialogInterface.OnClickListener {
        public final /* synthetic */ ft0 a;

        public e(ft0 ft0Var) {
            this.a = ft0Var;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            this.a.cancel();
        }
    }

    public class f implements DialogInterface.OnClickListener {
        public final /* synthetic */ ft0 a;

        public f(ft0 ft0Var) {
            this.a = ft0Var;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            this.a.b();
        }
    }

    public class g implements DialogInterface.OnClickListener {
        public final /* synthetic */ ft0 a;

        public g(ft0 ft0Var) {
            this.a = ft0Var;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            this.a.cancel();
        }
    }

    public pc(Context context) {
        this.a = context;
    }

    @Override // defpackage.x21
    public void a(int i) {
        if (i != 0) {
            if (i == 2) {
                AlertDialog alertDialogCreate = new AlertDialog.Builder(this.a).create();
                alertDialogCreate.setTitle("OpenCV Manager");
                alertDialogCreate.setMessage("Package installation failed!");
                alertDialogCreate.setCancelable(false);
                alertDialogCreate.setButton(-1, "OK", new a());
                alertDialogCreate.show();
                return;
            }
            if (i == 3) {
                c();
                return;
            }
            if (i != 4) {
                AlertDialog alertDialogCreate2 = new AlertDialog.Builder(this.a).create();
                alertDialogCreate2.setTitle("OpenCV error");
                alertDialogCreate2.setMessage("OpenCV was not initialised correctly. Application will be shut down");
                alertDialogCreate2.setCancelable(false);
                alertDialogCreate2.setButton(-1, "OK", new c());
                alertDialogCreate2.show();
                return;
            }
            AlertDialog alertDialogCreate3 = new AlertDialog.Builder(this.a).create();
            alertDialogCreate3.setTitle("OpenCV Manager");
            alertDialogCreate3.setMessage("OpenCV Manager service is incompatible with this app. Try to update it via Google Play.");
            alertDialogCreate3.setCancelable(false);
            alertDialogCreate3.setButton(-1, "OK", new b());
            alertDialogCreate3.show();
        }
    }

    @Override // defpackage.x21
    public void b(int i, ft0 ft0Var) {
        if (i != 0) {
            if (i != 1) {
                return;
            }
            AlertDialog alertDialogCreate = new AlertDialog.Builder(this.a).create();
            alertDialogCreate.setTitle("OpenCV is not ready");
            alertDialogCreate.setMessage("Installation is in progress. Wait or exit?");
            alertDialogCreate.setCancelable(false);
            alertDialogCreate.setButton(-1, "Wait", new f(ft0Var));
            alertDialogCreate.setButton(-2, "Exit", new g(ft0Var));
            alertDialogCreate.show();
            return;
        }
        AlertDialog alertDialogCreate2 = new AlertDialog.Builder(this.a).create();
        alertDialogCreate2.setTitle("Package not found");
        alertDialogCreate2.setMessage(ft0Var.c() + " package was not found! Try to install it?");
        alertDialogCreate2.setCancelable(false);
        alertDialogCreate2.setButton(-1, "Yes", new d(ft0Var));
        alertDialogCreate2.setButton(-2, "No", new e(ft0Var));
        alertDialogCreate2.show();
    }

    public void c() {
        ((Activity) this.a).finish();
    }
}
