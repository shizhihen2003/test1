package defpackage;

import android.content.Context;
import com.cofbro.qian.rndevelop.data.Subscription;
import java.io.File;
import java.util.LinkedList;

/* loaded from: classes.dex */
public final class kg {
    public static final kg a = new kg();
    public static final int b = 5;
    public static final String c = n72.a("WF3NPxAlRJpPRs0yEidEm05J1z4=\n", "GgiDe1xgG8g=\n");
    public static final String d = n72.a("z9+TasKWjGDZz5A=\n", "jYrdLo7T0yk=\n");
    public static final int e = 1;
    public static final LinkedList f;

    static {
        LinkedList linkedList = new LinkedList();
        Subscription subscription = new Subscription(1, "", 1, n72.a("hUi0gzpVGFbxHJ2nG1UMbK1zJ3XQ3/2vk2Pipw==\n", "wS3C5lY6aAk=\n"), n72.a("mPjnxKRUfcuEu73Wtgc2kd7v/Nn4BybLhbGige5bYtPCuKWB+11k0MS8pIflWGvCluGuhe5ddILN\ny9ry\n", "8IyTtNduUuQ=\n"));
        Subscription subscription2 = new Subscription(1, "", 1, n72.a("R+VuBOfZS2wzsUcjxtlfVm/e/fINU66VUc44Iw==\n", "A4AYYYu2OzM=\n"), n72.a("7TrrCjlqegfxebEYKzkxXast8BdlOSEH8HOnT3hjbRC1d69We2NlGrJ+p0x4djNFuH+mSWw2aG/M\nCA==\n", "hU6fekpQVSg=\n"));
        linkedList.add(subscription);
        linkedList.add(subscription2);
        f = linkedList;
    }

    public final String a() {
        return d;
    }

    public final String b() {
        return c;
    }

    public final String c(String str, Context context) {
        File filesDir;
        StringBuilder sb = new StringBuilder();
        sb.append((context == null || (filesDir = context.getFilesDir()) == null) ? null : filesDir.getAbsolutePath());
        String str2 = File.separator;
        sb.append(str2);
        sb.append(str);
        sb.append(str2);
        sb.append(str);
        sb.append(n72.a("gDoGdClGAA==\n", "rlhzGk0qZe4=\n"));
        return sb.toString();
    }

    public final String d(String str, Context context) {
        File filesDir;
        StringBuilder sb = new StringBuilder();
        sb.append((context == null || (filesDir = context.getFilesDir()) == null) ? null : filesDir.getAbsolutePath());
        sb.append(File.separator);
        sb.append(str);
        sb.append(n72.a("Z1QqQA==\n", "SS5DMNQXui4=\n"));
        return sb.toString();
    }

    public final int e() {
        return b;
    }

    public final LinkedList f() {
        return f;
    }
}
