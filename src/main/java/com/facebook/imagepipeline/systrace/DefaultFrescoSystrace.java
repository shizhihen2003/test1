package com.facebook.imagepipeline.systrace;

import android.os.Trace;
import cn.leancloud.im.v2.Conversation;
import com.facebook.imagepipeline.systrace.FrescoSystrace;
import defpackage.rt0;

/* loaded from: classes.dex */
public final class DefaultFrescoSystrace implements FrescoSystrace.Systrace {
    @Override // com.facebook.imagepipeline.systrace.FrescoSystrace.Systrace
    public void beginSection(String str) {
        rt0.f(str, Conversation.NAME);
        if (isTracing()) {
            Trace.beginSection(str);
        }
    }

    @Override // com.facebook.imagepipeline.systrace.FrescoSystrace.Systrace
    public FrescoSystrace.ArgsBuilder beginSectionWithArgs(String str) {
        rt0.f(str, Conversation.NAME);
        return isTracing() ? new DefaultArgsBuilder(str) : FrescoSystrace.NO_OP_ARGS_BUILDER;
    }

    @Override // com.facebook.imagepipeline.systrace.FrescoSystrace.Systrace
    public void endSection() {
        if (isTracing()) {
            Trace.endSection();
        }
    }

    @Override // com.facebook.imagepipeline.systrace.FrescoSystrace.Systrace
    public boolean isTracing() {
        return false;
    }

    public static final class DefaultArgsBuilder implements FrescoSystrace.ArgsBuilder {
        private final StringBuilder stringBuilder;

        public DefaultArgsBuilder(String str) {
            rt0.f(str, Conversation.NAME);
            this.stringBuilder = new StringBuilder(str);
        }

        private final StringBuilder appendArgument(String str, Object obj) {
            StringBuilder sb = this.stringBuilder;
            sb.append(';');
            sb.append(str + '=' + obj);
            return sb;
        }

        @Override // com.facebook.imagepipeline.systrace.FrescoSystrace.ArgsBuilder
        public void flush() {
            if (this.stringBuilder.length() > 127) {
                this.stringBuilder.setLength(127);
            }
            Trace.beginSection(this.stringBuilder.toString());
        }

        @Override // com.facebook.imagepipeline.systrace.FrescoSystrace.ArgsBuilder
        public DefaultArgsBuilder arg(String str, Object obj) {
            rt0.f(str, "key");
            rt0.f(obj, "value");
            appendArgument(str, obj);
            return this;
        }

        @Override // com.facebook.imagepipeline.systrace.FrescoSystrace.ArgsBuilder
        public DefaultArgsBuilder arg(String str, int i) {
            rt0.f(str, "key");
            appendArgument(str, Integer.valueOf(i));
            return this;
        }

        @Override // com.facebook.imagepipeline.systrace.FrescoSystrace.ArgsBuilder
        public DefaultArgsBuilder arg(String str, long j) {
            rt0.f(str, "key");
            appendArgument(str, Long.valueOf(j));
            return this;
        }

        @Override // com.facebook.imagepipeline.systrace.FrescoSystrace.ArgsBuilder
        public DefaultArgsBuilder arg(String str, double d) {
            rt0.f(str, "key");
            appendArgument(str, Double.valueOf(d));
            return this;
        }
    }
}
