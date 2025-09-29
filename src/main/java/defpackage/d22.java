package defpackage;

/* loaded from: classes.dex */
public enum d22 {
    QuoteFieldNames,
    UseSingleQuotes,
    WriteMapNullValue,
    WriteEnumUsingToString,
    WriteEnumUsingName,
    UseISO8601DateFormat,
    WriteNullListAsEmpty,
    WriteNullStringAsEmpty,
    WriteNullNumberAsZero,
    WriteNullBooleanAsFalse,
    SkipTransientField,
    SortField,
    WriteTabAsSpecial,
    PrettyFormat,
    WriteClassName,
    DisableCircularReferenceDetect,
    WriteSlashAsSpecial,
    BrowserCompatible,
    WriteDateUseDateFormat,
    NotWriteRootClassName,
    DisableCheckSpecialChar,
    BeanToArray,
    WriteNonStringKeyAsString,
    NotWriteDefaultValue,
    BrowserSecure,
    IgnoreNonFieldGetter,
    WriteNonStringValueAsString,
    IgnoreErrorGetter,
    WriteBigDecimalAsPlain,
    MapSortField;

    public static final d22[] J;
    public static final int K;
    public final int a = 1 << ordinal();

    static {
        d22 d22Var = WriteMapNullValue;
        d22 d22Var2 = WriteNullListAsEmpty;
        d22 d22Var3 = WriteNullStringAsEmpty;
        d22 d22Var4 = WriteNullNumberAsZero;
        d22 d22Var5 = WriteNullBooleanAsFalse;
        J = new d22[0];
        K = d22Var.a() | d22Var5.a() | d22Var2.a() | d22Var4.a() | d22Var3.a();
    }

    d22() {
    }

    public static boolean b(int i, int i2, d22 d22Var) {
        int i3 = d22Var.a;
        return ((i & i3) == 0 && (i2 & i3) == 0) ? false : true;
    }

    public static boolean c(int i, d22 d22Var) {
        return (i & d22Var.a) != 0;
    }

    public static int d(d22[] d22VarArr) {
        if (d22VarArr == null) {
            return 0;
        }
        int i = 0;
        for (d22 d22Var : d22VarArr) {
            i |= d22Var.a;
        }
        return i;
    }

    public final int a() {
        return this.a;
    }
}
