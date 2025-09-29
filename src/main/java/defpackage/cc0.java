package defpackage;

/* loaded from: classes.dex */
public enum cc0 {
    AutoCloseSource,
    AllowComment,
    AllowUnQuotedFieldNames,
    AllowSingleQuotes,
    InternFieldNames,
    AllowISO8601DateFormat,
    AllowArbitraryCommas,
    UseBigDecimal,
    IgnoreNotMatch,
    SortFeidFastMatch,
    DisableASM,
    DisableCircularReferenceDetect,
    InitStringFieldAsEmpty,
    SupportArrayToBean,
    OrderedField,
    DisableSpecialKeyDetect,
    UseObjectArray,
    SupportNonPublicField,
    IgnoreAutoType,
    DisableFieldSmartMatch,
    SupportAutoType,
    NonStringKeyAsString,
    CustomMapDeserializer,
    ErrorOnEnumNotMatch,
    SafeMode,
    TrimStringFieldValue;

    public final int a = 1 << ordinal();

    cc0() {
    }

    public static boolean b(int i, cc0 cc0Var) {
        return (i & cc0Var.a) != 0;
    }

    public static int c(cc0[] cc0VarArr) {
        if (cc0VarArr == null) {
            return 0;
        }
        int i = 0;
        for (cc0 cc0Var : cc0VarArr) {
            i |= cc0Var.a;
        }
        return i;
    }

    public final int a() {
        return this.a;
    }
}
