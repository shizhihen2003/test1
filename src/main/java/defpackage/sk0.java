package defpackage;

import defpackage.z82;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public abstract class sk0 {
    public static List a(int i, boolean z, boolean z2) {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(d());
        if (i == 0 || i == 1 || i == 3) {
            arrayList.addAll(f());
        }
        if (i == 1 || i == 3) {
            arrayList.addAll(c());
        }
        if (z) {
            arrayList.addAll(g());
        }
        if (z2 && i == 0) {
            arrayList.addAll(b());
        }
        if (i == 3) {
            arrayList.addAll(e());
        }
        return arrayList;
    }

    public static List b() {
        ArrayList arrayList = new ArrayList();
        y82 y82Var = new y82();
        z82.b bVar = z82.b.PRIV;
        z82.a aVar = z82.a.PREVIEW;
        y82Var.a(z82.a(bVar, aVar));
        z82.a aVar2 = z82.a.MAXIMUM;
        y82Var.a(z82.a(bVar, aVar2));
        arrayList.add(y82Var);
        y82 y82Var2 = new y82();
        y82Var2.a(z82.a(bVar, aVar));
        z82.b bVar2 = z82.b.YUV;
        y82Var2.a(z82.a(bVar2, aVar2));
        arrayList.add(y82Var2);
        y82 y82Var3 = new y82();
        y82Var3.a(z82.a(bVar2, aVar));
        y82Var3.a(z82.a(bVar2, aVar2));
        arrayList.add(y82Var3);
        return arrayList;
    }

    public static List c() {
        ArrayList arrayList = new ArrayList();
        y82 y82Var = new y82();
        z82.b bVar = z82.b.PRIV;
        z82.a aVar = z82.a.PREVIEW;
        y82Var.a(z82.a(bVar, aVar));
        z82.a aVar2 = z82.a.MAXIMUM;
        y82Var.a(z82.a(bVar, aVar2));
        arrayList.add(y82Var);
        y82 y82Var2 = new y82();
        y82Var2.a(z82.a(bVar, aVar));
        z82.b bVar2 = z82.b.YUV;
        y82Var2.a(z82.a(bVar2, aVar2));
        arrayList.add(y82Var2);
        y82 y82Var3 = new y82();
        y82Var3.a(z82.a(bVar2, aVar));
        y82Var3.a(z82.a(bVar2, aVar2));
        arrayList.add(y82Var3);
        y82 y82Var4 = new y82();
        y82Var4.a(z82.a(bVar, aVar));
        y82Var4.a(z82.a(bVar, aVar));
        y82Var4.a(z82.a(z82.b.JPEG, aVar2));
        arrayList.add(y82Var4);
        y82 y82Var5 = new y82();
        z82.a aVar3 = z82.a.VGA;
        y82Var5.a(z82.a(bVar2, aVar3));
        y82Var5.a(z82.a(bVar, aVar));
        y82Var5.a(z82.a(bVar2, aVar2));
        arrayList.add(y82Var5);
        y82 y82Var6 = new y82();
        y82Var6.a(z82.a(bVar2, aVar3));
        y82Var6.a(z82.a(bVar2, aVar));
        y82Var6.a(z82.a(bVar2, aVar2));
        arrayList.add(y82Var6);
        return arrayList;
    }

    public static List d() {
        ArrayList arrayList = new ArrayList();
        y82 y82Var = new y82();
        z82.b bVar = z82.b.PRIV;
        z82.a aVar = z82.a.MAXIMUM;
        y82Var.a(z82.a(bVar, aVar));
        arrayList.add(y82Var);
        y82 y82Var2 = new y82();
        z82.b bVar2 = z82.b.JPEG;
        y82Var2.a(z82.a(bVar2, aVar));
        arrayList.add(y82Var2);
        y82 y82Var3 = new y82();
        z82.b bVar3 = z82.b.YUV;
        y82Var3.a(z82.a(bVar3, aVar));
        arrayList.add(y82Var3);
        y82 y82Var4 = new y82();
        z82.a aVar2 = z82.a.PREVIEW;
        y82Var4.a(z82.a(bVar, aVar2));
        y82Var4.a(z82.a(bVar2, aVar));
        arrayList.add(y82Var4);
        y82 y82Var5 = new y82();
        y82Var5.a(z82.a(bVar3, aVar2));
        y82Var5.a(z82.a(bVar2, aVar));
        arrayList.add(y82Var5);
        y82 y82Var6 = new y82();
        y82Var6.a(z82.a(bVar, aVar2));
        y82Var6.a(z82.a(bVar, aVar2));
        arrayList.add(y82Var6);
        y82 y82Var7 = new y82();
        y82Var7.a(z82.a(bVar, aVar2));
        y82Var7.a(z82.a(bVar3, aVar2));
        arrayList.add(y82Var7);
        y82 y82Var8 = new y82();
        y82Var8.a(z82.a(bVar, aVar2));
        y82Var8.a(z82.a(bVar3, aVar2));
        y82Var8.a(z82.a(bVar2, aVar));
        arrayList.add(y82Var8);
        return arrayList;
    }

    public static List e() {
        ArrayList arrayList = new ArrayList();
        y82 y82Var = new y82();
        z82.b bVar = z82.b.PRIV;
        z82.a aVar = z82.a.PREVIEW;
        y82Var.a(z82.a(bVar, aVar));
        z82.a aVar2 = z82.a.VGA;
        y82Var.a(z82.a(bVar, aVar2));
        z82.b bVar2 = z82.b.YUV;
        z82.a aVar3 = z82.a.MAXIMUM;
        y82Var.a(z82.a(bVar2, aVar3));
        z82.b bVar3 = z82.b.RAW;
        y82Var.a(z82.a(bVar3, aVar3));
        arrayList.add(y82Var);
        y82 y82Var2 = new y82();
        y82Var2.a(z82.a(bVar, aVar));
        y82Var2.a(z82.a(bVar, aVar2));
        y82Var2.a(z82.a(z82.b.JPEG, aVar3));
        y82Var2.a(z82.a(bVar3, aVar3));
        arrayList.add(y82Var2);
        return arrayList;
    }

    public static List f() {
        ArrayList arrayList = new ArrayList();
        y82 y82Var = new y82();
        z82.b bVar = z82.b.PRIV;
        z82.a aVar = z82.a.PREVIEW;
        y82Var.a(z82.a(bVar, aVar));
        z82.a aVar2 = z82.a.RECORD;
        y82Var.a(z82.a(bVar, aVar2));
        arrayList.add(y82Var);
        y82 y82Var2 = new y82();
        y82Var2.a(z82.a(bVar, aVar));
        z82.b bVar2 = z82.b.YUV;
        y82Var2.a(z82.a(bVar2, aVar2));
        arrayList.add(y82Var2);
        y82 y82Var3 = new y82();
        y82Var3.a(z82.a(bVar2, aVar));
        y82Var3.a(z82.a(bVar2, aVar2));
        arrayList.add(y82Var3);
        y82 y82Var4 = new y82();
        y82Var4.a(z82.a(bVar, aVar));
        y82Var4.a(z82.a(bVar, aVar2));
        z82.b bVar3 = z82.b.JPEG;
        y82Var4.a(z82.a(bVar3, aVar2));
        arrayList.add(y82Var4);
        y82 y82Var5 = new y82();
        y82Var5.a(z82.a(bVar, aVar));
        y82Var5.a(z82.a(bVar2, aVar2));
        y82Var5.a(z82.a(bVar3, aVar2));
        arrayList.add(y82Var5);
        y82 y82Var6 = new y82();
        y82Var6.a(z82.a(bVar2, aVar));
        y82Var6.a(z82.a(bVar2, aVar));
        y82Var6.a(z82.a(bVar3, z82.a.MAXIMUM));
        arrayList.add(y82Var6);
        return arrayList;
    }

    public static List g() {
        ArrayList arrayList = new ArrayList();
        y82 y82Var = new y82();
        z82.b bVar = z82.b.RAW;
        z82.a aVar = z82.a.MAXIMUM;
        y82Var.a(z82.a(bVar, aVar));
        arrayList.add(y82Var);
        y82 y82Var2 = new y82();
        z82.b bVar2 = z82.b.PRIV;
        z82.a aVar2 = z82.a.PREVIEW;
        y82Var2.a(z82.a(bVar2, aVar2));
        y82Var2.a(z82.a(bVar, aVar));
        arrayList.add(y82Var2);
        y82 y82Var3 = new y82();
        z82.b bVar3 = z82.b.YUV;
        y82Var3.a(z82.a(bVar3, aVar2));
        y82Var3.a(z82.a(bVar, aVar));
        arrayList.add(y82Var3);
        y82 y82Var4 = new y82();
        y82Var4.a(z82.a(bVar2, aVar2));
        y82Var4.a(z82.a(bVar2, aVar2));
        y82Var4.a(z82.a(bVar, aVar));
        arrayList.add(y82Var4);
        y82 y82Var5 = new y82();
        y82Var5.a(z82.a(bVar2, aVar2));
        y82Var5.a(z82.a(bVar3, aVar2));
        y82Var5.a(z82.a(bVar, aVar));
        arrayList.add(y82Var5);
        y82 y82Var6 = new y82();
        y82Var6.a(z82.a(bVar3, aVar2));
        y82Var6.a(z82.a(bVar3, aVar2));
        y82Var6.a(z82.a(bVar, aVar));
        arrayList.add(y82Var6);
        y82 y82Var7 = new y82();
        y82Var7.a(z82.a(bVar2, aVar2));
        z82.b bVar4 = z82.b.JPEG;
        y82Var7.a(z82.a(bVar4, aVar));
        y82Var7.a(z82.a(bVar, aVar));
        arrayList.add(y82Var7);
        y82 y82Var8 = new y82();
        y82Var8.a(z82.a(bVar3, aVar2));
        y82Var8.a(z82.a(bVar4, aVar));
        y82Var8.a(z82.a(bVar, aVar));
        arrayList.add(y82Var8);
        return arrayList;
    }
}
