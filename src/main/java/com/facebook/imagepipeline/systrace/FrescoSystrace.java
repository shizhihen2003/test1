package com.facebook.imagepipeline.systrace;

import cn.leancloud.command.BlacklistCommandPacket;
import cn.leancloud.im.v2.Conversation;
import defpackage.gs0;
import defpackage.rt0;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final class FrescoSystrace {
    public static final FrescoSystrace INSTANCE = new FrescoSystrace();
    public static final ArgsBuilder NO_OP_ARGS_BUILDER = new NoOpArgsBuilder();
    private static Systrace _instance;

    public interface ArgsBuilder {
        ArgsBuilder arg(String str, double d);

        ArgsBuilder arg(String str, int i);

        ArgsBuilder arg(String str, long j);

        ArgsBuilder arg(String str, Object obj);

        void flush();
    }

    public static final class NoOpArgsBuilder implements ArgsBuilder {
        @Override // com.facebook.imagepipeline.systrace.FrescoSystrace.ArgsBuilder
        public ArgsBuilder arg(String str, double d) {
            rt0.f(str, "key");
            return this;
        }

        @Override // com.facebook.imagepipeline.systrace.FrescoSystrace.ArgsBuilder
        public void flush() {
        }

        @Override // com.facebook.imagepipeline.systrace.FrescoSystrace.ArgsBuilder
        public ArgsBuilder arg(String str, int i) {
            rt0.f(str, "key");
            return this;
        }

        @Override // com.facebook.imagepipeline.systrace.FrescoSystrace.ArgsBuilder
        public ArgsBuilder arg(String str, long j) {
            rt0.f(str, "key");
            return this;
        }

        @Override // com.facebook.imagepipeline.systrace.FrescoSystrace.ArgsBuilder
        public ArgsBuilder arg(String str, Object obj) {
            rt0.f(str, "key");
            rt0.f(obj, "value");
            return this;
        }
    }

    public interface Systrace {
        void beginSection(String str);

        ArgsBuilder beginSectionWithArgs(String str);

        void endSection();

        boolean isTracing();
    }

    private FrescoSystrace() {
    }

    public static final void beginSection(String str) {
        rt0.f(str, Conversation.NAME);
        INSTANCE.getInstance().beginSection(str);
    }

    public static final ArgsBuilder beginSectionWithArgs(String str) {
        rt0.f(str, Conversation.NAME);
        return INSTANCE.getInstance().beginSectionWithArgs(str);
    }

    public static final void endSection() {
        INSTANCE.getInstance().endSection();
    }

    private final Systrace getInstance() {
        DefaultFrescoSystrace defaultFrescoSystrace;
        Systrace systrace = _instance;
        if (systrace != null) {
            return systrace;
        }
        synchronized (FrescoSystrace.class) {
            defaultFrescoSystrace = new DefaultFrescoSystrace();
            _instance = defaultFrescoSystrace;
        }
        return defaultFrescoSystrace;
    }

    public static final boolean isTracing() {
        return INSTANCE.getInstance().isTracing();
    }

    public static final void provide(Systrace systrace) {
        _instance = systrace;
    }

    public final <T> T traceSection(String str, Function0<? extends T> function0) {
        rt0.f(str, Conversation.NAME);
        rt0.f(function0, BlacklistCommandPacket.BlacklistCommandOp.BLOCK);
        if (!isTracing()) {
            return function0.invoke();
        }
        beginSection(str);
        try {
            return function0.invoke();
        } finally {
            gs0.b(1);
            endSection();
            gs0.a(1);
        }
    }
}
