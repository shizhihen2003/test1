package defpackage;

/* loaded from: classes2.dex */
public class ak1 extends IllegalAccessException {
    public final String a;
    public final String b;
    public final int c;

    public ak1(int i, String str, String str2) {
        super(td0.n("There is an another running task(%d) with the same downloading path(%s), because of they are with the same target-file-path(%s), so if the current task is started, the path of the file is sure to be written by multiple tasks, it is wrong, then you receive this exception to avoid such conflict.", Integer.valueOf(i), str, str2));
        this.c = i;
        this.a = str;
        this.b = str2;
    }
}
