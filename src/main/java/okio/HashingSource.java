package okio;

import cn.leancloud.LCStatus;
import cn.leancloud.command.ConversationControlPacket;
import defpackage.pi2;
import defpackage.rt0;
import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/* loaded from: classes2.dex */
public final class HashingSource extends ForwardingSource {
    public static final Companion Companion = new Companion(null);
    private final Mac mac;
    private final MessageDigest messageDigest;

    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final HashingSource hmacSha1(Source source, ByteString byteString) {
            rt0.f(source, LCStatus.ATTR_SOURCE);
            rt0.f(byteString, "key");
            return new HashingSource(source, byteString, "HmacSHA1");
        }

        public final HashingSource hmacSha256(Source source, ByteString byteString) {
            rt0.f(source, LCStatus.ATTR_SOURCE);
            rt0.f(byteString, "key");
            return new HashingSource(source, byteString, "HmacSHA256");
        }

        public final HashingSource hmacSha512(Source source, ByteString byteString) {
            rt0.f(source, LCStatus.ATTR_SOURCE);
            rt0.f(byteString, "key");
            return new HashingSource(source, byteString, "HmacSHA512");
        }

        public final HashingSource md5(Source source) {
            rt0.f(source, LCStatus.ATTR_SOURCE);
            return new HashingSource(source, MessageDigestAlgorithms.MD5);
        }

        public final HashingSource sha1(Source source) {
            rt0.f(source, LCStatus.ATTR_SOURCE);
            return new HashingSource(source, MessageDigestAlgorithms.SHA_1);
        }

        public final HashingSource sha256(Source source) {
            rt0.f(source, LCStatus.ATTR_SOURCE);
            return new HashingSource(source, MessageDigestAlgorithms.SHA_256);
        }

        public final HashingSource sha512(Source source) {
            rt0.f(source, LCStatus.ATTR_SOURCE);
            return new HashingSource(source, MessageDigestAlgorithms.SHA_512);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HashingSource(Source source, MessageDigest messageDigest) {
        super(source);
        rt0.f(source, LCStatus.ATTR_SOURCE);
        rt0.f(messageDigest, "digest");
        this.messageDigest = messageDigest;
        this.mac = null;
    }

    public static final HashingSource hmacSha1(Source source, ByteString byteString) {
        return Companion.hmacSha1(source, byteString);
    }

    public static final HashingSource hmacSha256(Source source, ByteString byteString) {
        return Companion.hmacSha256(source, byteString);
    }

    public static final HashingSource hmacSha512(Source source, ByteString byteString) {
        return Companion.hmacSha512(source, byteString);
    }

    public static final HashingSource md5(Source source) {
        return Companion.md5(source);
    }

    public static final HashingSource sha1(Source source) {
        return Companion.sha1(source);
    }

    public static final HashingSource sha256(Source source) {
        return Companion.sha256(source);
    }

    public static final HashingSource sha512(Source source) {
        return Companion.sha512(source);
    }

    /* renamed from: -deprecated_hash, reason: not valid java name */
    public final ByteString m199deprecated_hash() {
        return hash();
    }

    public final ByteString hash() throws IllegalStateException {
        byte[] bArrDoFinal;
        MessageDigest messageDigest = this.messageDigest;
        if (messageDigest != null) {
            bArrDoFinal = messageDigest.digest();
        } else {
            Mac mac = this.mac;
            rt0.c(mac);
            bArrDoFinal = mac.doFinal();
        }
        rt0.e(bArrDoFinal, ConversationControlPacket.ConversationControlOp.MEMBER_COUNT_QUERY_RESULT);
        return new ByteString(bArrDoFinal);
    }

    @Override // okio.ForwardingSource, okio.Source
    public long read(Buffer buffer, long j) throws IllegalStateException, IOException {
        rt0.f(buffer, "sink");
        long j2 = super.read(buffer, j);
        if (j2 != -1) {
            long size = buffer.size() - j2;
            long size2 = buffer.size();
            Segment segment = buffer.head;
            rt0.c(segment);
            while (size2 > size) {
                segment = segment.prev;
                rt0.c(segment);
                size2 -= segment.limit - segment.pos;
            }
            while (size2 < buffer.size()) {
                int i = (int) ((segment.pos + size) - size2);
                MessageDigest messageDigest = this.messageDigest;
                if (messageDigest != null) {
                    messageDigest.update(segment.data, i, segment.limit - i);
                } else {
                    Mac mac = this.mac;
                    rt0.c(mac);
                    mac.update(segment.data, i, segment.limit - i);
                }
                size2 += segment.limit - segment.pos;
                segment = segment.next;
                rt0.c(segment);
                size = size2;
            }
        }
        return j2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public HashingSource(Source source, String str) throws NoSuchAlgorithmException {
        rt0.f(source, LCStatus.ATTR_SOURCE);
        rt0.f(str, "algorithm");
        MessageDigest messageDigest = MessageDigest.getInstance(str);
        rt0.e(messageDigest, "getInstance(algorithm)");
        this(source, messageDigest);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HashingSource(Source source, Mac mac) {
        super(source);
        rt0.f(source, LCStatus.ATTR_SOURCE);
        rt0.f(mac, "mac");
        this.mac = mac;
        this.messageDigest = null;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public HashingSource(Source source, ByteString byteString, String str) throws NoSuchAlgorithmException, InvalidKeyException {
        rt0.f(source, LCStatus.ATTR_SOURCE);
        rt0.f(byteString, "key");
        rt0.f(str, "algorithm");
        try {
            Mac mac = Mac.getInstance(str);
            mac.init(new SecretKeySpec(byteString.toByteArray(), str));
            pi2 pi2Var = pi2.a;
            rt0.e(mac, "try {\n      Mac.getInsta…rgumentException(e)\n    }");
            this(source, mac);
        } catch (InvalidKeyException e) {
            throw new IllegalArgumentException(e);
        }
    }
}
