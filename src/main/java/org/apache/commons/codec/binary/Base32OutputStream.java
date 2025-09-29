package org.apache.commons.codec.binary;

import java.io.OutputStream;

/* JADX WARN: Classes with same name are omitted:
  classes2.dex
 */
/* loaded from: target20240506160345.apk.1:lib/commons-codec-1.8.jar:org/apache/commons/codec/binary/Base32OutputStream.class */
public class Base32OutputStream extends BaseNCodecOutputStream {
    /* JADX WARN: Multi-variable type inference failed */
    public Base32OutputStream(OutputStream outputStream) {
        super/*a41*/.b(outputStream);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r2v0 ??, still in use, count: 1, list:
          (r2v0 ?? I:a41) from 0x0007: INVOKE 
          (r2v0 ?? I:a41)
          (null java.lang.String)
          (r6v0 'this' org.apache.commons.codec.binary.Base32OutputStream A[D('this' org.apache.commons.codec.binary.Base32OutputStream), IMMUTABLE_TYPE, THIS])
          (r6v0 'this' org.apache.commons.codec.binary.Base32OutputStream A[D('this' org.apache.commons.codec.binary.Base32OutputStream), IMMUTABLE_TYPE, THIS])
         SUPER call: a41.d(java.lang.String, java.lang.Object, java.lang.Object):void A[MD:(java.lang.String, java.lang.Object, java.lang.Object):void (m)] (LINE:61)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:91)
        	at jadx.core.utils.InsnRemover.addAndUnbind(InsnRemover.java:57)
        	at jadx.core.dex.visitors.ModVisitor.removeStep(ModVisitor.java:463)
        	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:97)
        */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [a41, org.apache.commons.codec.binary.Base32] */
    public Base32OutputStream(java.io.OutputStream r7, boolean r8) {
        /*
            r6 = this;
            r0 = r6
            r1 = r7
            org.apache.commons.codec.binary.Base32 r2 = new org.apache.commons.codec.binary.Base32
            r3 = r2
            r4 = 0
            super/*a41*/.d(r4, r0, r0)
            r3 = r8
            super/*a41*/.e()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.codec.binary.Base32OutputStream.<init>(java.io.OutputStream, boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r2v0 ??, still in use, count: 1, list:
          (r2v0 ?? I:a41) from 0x0009: INVOKE (r2v0 ?? I:a41), (r10v0 int A[D('lineLength' int)]), (r11v0 byte[] A[D('lineSeparator' byte[])]) SUPER call: a41.f(java.lang.String, java.lang.Throwable):void A[MD:(java.lang.String, java.lang.Throwable):void (m)]
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:91)
        	at jadx.core.utils.InsnRemover.addAndUnbind(InsnRemover.java:57)
        	at jadx.core.dex.visitors.ModVisitor.removeStep(ModVisitor.java:463)
        	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:97)
        */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [a41, org.apache.commons.codec.binary.Base32] */
    public Base32OutputStream(java.io.OutputStream r8, boolean r9, int r10, byte[] r11) {
        /*
            r7 = this;
            r0 = r7
            r1 = r8
            org.apache.commons.codec.binary.Base32 r2 = new org.apache.commons.codec.binary.Base32
            r3 = r2
            r4 = r10
            r5 = r11
            super/*a41*/.f(r4, r5)
            r3 = r9
            super/*a41*/.e()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.codec.binary.Base32OutputStream.<init>(java.io.OutputStream, boolean, int, byte[]):void");
    }
}
