package com.king.camera.scan;

import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.camera.view.PreviewView;
import com.king.camera.scan.b;
import defpackage.a4;
import defpackage.uk1;

/* loaded from: classes2.dex */
public abstract class BaseCameraScanActivity<T> extends AppCompatActivity implements b.a {
    public PreviewView a;
    public View b;
    public b c;

    public abstract a4 H();

    public b I(PreviewView previewView) {
        return new a(this, previewView);
    }

    public b J() {
        return this.c;
    }

    public int K() {
        return R$id.ivFlashlight;
    }

    public int L() {
        return R$layout.camera_scan;
    }

    public int M() {
        return R$id.previewView;
    }

    public void N(b bVar) {
        bVar.f(H()).d(this.b).g(this);
    }

    public void O() {
        this.a = (PreviewView) findViewById(M());
        int iK = K();
        if (iK != -1 && iK != 0) {
            View viewFindViewById = findViewById(iK);
            this.b = viewFindViewById;
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: ec
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        this.a.Q(view);
                    }
                });
            }
        }
        b bVarI = I(this.a);
        this.c = bVarI;
        N(bVarI);
        U();
    }

    public boolean P() {
        return true;
    }

    public final /* synthetic */ void Q(View view) {
        R();
    }

    public void R() {
        V();
    }

    public final void S() {
        b bVar = this.c;
        if (bVar != null) {
            bVar.release();
        }
    }

    public void T(String[] strArr, int[] iArr) {
        if (uk1.d("android.permission.CAMERA", strArr, iArr)) {
            U();
        } else {
            finish();
        }
    }

    public void U() {
        if (this.c != null) {
            if (uk1.a(this, "android.permission.CAMERA")) {
                this.c.a();
            } else {
                uk1.b(this, "android.permission.CAMERA", 134);
            }
        }
    }

    public void V() {
        if (J() != null) {
            boolean zC = J().c();
            J().b(!zC);
            View view = this.b;
            if (view != null) {
                view.setSelected(!zC);
            }
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (P()) {
            setContentView(L());
        }
        O();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        S();
        super.onDestroy();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
        if (i == 134) {
            T(strArr, iArr);
        }
    }
}
