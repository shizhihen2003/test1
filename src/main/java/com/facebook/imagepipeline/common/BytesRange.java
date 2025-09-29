package com.facebook.imagepipeline.common;

import com.facebook.common.internal.Preconditions;
import defpackage.a11;
import defpackage.f11;
import defpackage.m72;
import defpackage.rt0;
import java.util.Arrays;
import java.util.regex.Pattern;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* loaded from: classes.dex */
public final class BytesRange {
    public static final int TO_END_OF_CONTENT = Integer.MAX_VALUE;
    public final int from;
    public final int to;
    public static final Companion Companion = new Companion(null);
    private static final a11 headerParsingRegEx$delegate = f11.a(BytesRange$Companion$headerParsingRegEx$2.INSTANCE);

    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final Pattern getHeaderParsingRegEx() {
            Object value = BytesRange.headerParsingRegEx$delegate.getValue();
            rt0.e(value, "<get-headerParsingRegEx>(...)");
            return (Pattern) value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String valueOrEmpty(int i) {
            return i == Integer.MAX_VALUE ? "" : String.valueOf(i);
        }

        public final BytesRange from(int i) {
            Preconditions.checkArgument(Boolean.valueOf(i >= 0));
            return new BytesRange(i, Integer.MAX_VALUE);
        }

        public final BytesRange fromContentRangeHeader(String str) throws IllegalArgumentException {
            if (str == null) {
                return null;
            }
            try {
                String[] strArrSplit = getHeaderParsingRegEx().split(str);
                Preconditions.checkArgument(Boolean.valueOf(strArrSplit.length == 4));
                Preconditions.checkArgument(Boolean.valueOf(rt0.a(strArrSplit[0], "bytes")));
                String str2 = strArrSplit[1];
                rt0.e(str2, "headerParts[1]");
                int i = Integer.parseInt(str2);
                String str3 = strArrSplit[2];
                rt0.e(str3, "headerParts[2]");
                int i2 = Integer.parseInt(str3);
                String str4 = strArrSplit[3];
                rt0.e(str4, "headerParts[3]");
                int i3 = Integer.parseInt(str4);
                Preconditions.checkArgument(Boolean.valueOf(i2 > i));
                Preconditions.checkArgument(Boolean.valueOf(i3 > i2));
                return i2 < i3 - 1 ? new BytesRange(i, i2) : new BytesRange(i, Integer.MAX_VALUE);
            } catch (IllegalArgumentException e) {
                m72 m72Var = m72.a;
                String str5 = String.format(null, "Invalid Content-Range header value: \"%s\"", Arrays.copyOf(new Object[]{str}, 1));
                rt0.e(str5, "format(locale, format, *args)");
                throw new IllegalArgumentException(str5, e);
            }
        }

        public final BytesRange toMax(int i) {
            Preconditions.checkArgument(Boolean.valueOf(i > 0));
            return new BytesRange(0, i);
        }
    }

    public BytesRange(int i, int i2) {
        this.from = i;
        this.to = i2;
    }

    public static /* synthetic */ BytesRange copy$default(BytesRange bytesRange, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = bytesRange.from;
        }
        if ((i3 & 2) != 0) {
            i2 = bytesRange.to;
        }
        return bytesRange.copy(i, i2);
    }

    public static final BytesRange from(int i) {
        return Companion.from(i);
    }

    public static final BytesRange fromContentRangeHeader(String str) throws IllegalArgumentException {
        return Companion.fromContentRangeHeader(str);
    }

    public static final BytesRange toMax(int i) {
        return Companion.toMax(i);
    }

    public final int component1() {
        return this.from;
    }

    public final int component2() {
        return this.to;
    }

    public final boolean contains(BytesRange bytesRange) {
        return bytesRange != null && this.from <= bytesRange.from && bytesRange.to <= this.to;
    }

    public final BytesRange copy(int i, int i2) {
        return new BytesRange(i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!rt0.a(BytesRange.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        rt0.d(obj, "null cannot be cast to non-null type com.facebook.imagepipeline.common.BytesRange");
        BytesRange bytesRange = (BytesRange) obj;
        return this.from == bytesRange.from && this.to == bytesRange.to;
    }

    public int hashCode() {
        return (this.from * 31) + this.to;
    }

    public final String toHttpRangeHeaderValue() {
        m72 m72Var = m72.a;
        Companion companion = Companion;
        String str = String.format(null, "bytes=%s-%s", Arrays.copyOf(new Object[]{companion.valueOrEmpty(this.from), companion.valueOrEmpty(this.to)}, 2));
        rt0.e(str, "format(locale, format, *args)");
        return str;
    }

    public String toString() {
        m72 m72Var = m72.a;
        Companion companion = Companion;
        String str = String.format(null, "%s-%s", Arrays.copyOf(new Object[]{companion.valueOrEmpty(this.from), companion.valueOrEmpty(this.to)}, 2));
        rt0.e(str, "format(locale, format, *args)");
        return str;
    }
}
