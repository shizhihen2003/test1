package defpackage;

/* loaded from: classes.dex */
public class wh implements th {
    public final boolean a;
    public final int b;
    public final vh c;

    public wh(String str, sl slVar) throws NumberFormatException {
        boolean z;
        int i;
        try {
            i = Integer.parseInt(str);
            z = true;
        } catch (NumberFormatException unused) {
            b41.k("Camera2CamcorderProfileProvider", "Camera id is not an integer: " + str + ", unable to create CamcorderProfileProvider");
            z = false;
            i = -1;
        }
        this.a = z;
        this.b = i;
        this.c = new vh((uh) hn.a(str, slVar).b(uh.class));
    }
}
