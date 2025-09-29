package defpackage;

import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;

/* loaded from: classes.dex */
public final class z70 {
    public final b a;
    public int b = Integer.MAX_VALUE;
    public int c = 0;

    public static class a extends b {
        public final EditText a;
        public final h80 b;

        public a(EditText editText, boolean z) {
            this.a = editText;
            h80 h80Var = new h80(editText, z);
            this.b = h80Var;
            editText.addTextChangedListener(h80Var);
            editText.setEditableFactory(a80.getInstance());
        }

        @Override // z70.b
        public KeyListener a(KeyListener keyListener) {
            if (keyListener instanceof d80) {
                return keyListener;
            }
            if (keyListener == null) {
                return null;
            }
            return keyListener instanceof NumberKeyListener ? keyListener : new d80(keyListener);
        }

        @Override // z70.b
        public boolean b() {
            return this.b.b();
        }

        @Override // z70.b
        public InputConnection c(InputConnection inputConnection, EditorInfo editorInfo) {
            return inputConnection instanceof b80 ? inputConnection : new b80(this.a, inputConnection, editorInfo);
        }

        @Override // z70.b
        public void d(boolean z) {
            this.b.d(z);
        }
    }

    public static class b {
        public abstract KeyListener a(KeyListener keyListener);

        public abstract boolean b();

        public abstract InputConnection c(InputConnection inputConnection, EditorInfo editorInfo);

        public abstract void d(boolean z);
    }

    public z70(EditText editText, boolean z) {
        rn1.h(editText, "editText cannot be null");
        this.a = new a(editText, z);
    }

    public KeyListener a(KeyListener keyListener) {
        return this.a.a(keyListener);
    }

    public boolean b() {
        return this.a.b();
    }

    public InputConnection c(InputConnection inputConnection, EditorInfo editorInfo) {
        if (inputConnection == null) {
            return null;
        }
        return this.a.c(inputConnection, editorInfo);
    }

    public void d(boolean z) {
        this.a.d(z);
    }
}
