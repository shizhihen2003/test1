package cn.leancloud.im;

import cn.leancloud.im.SignatureFactory;
import cn.leancloud.session.SessionCacheHelper;

/* loaded from: classes.dex */
public class SignatureTask implements Runnable {
    private final SignatureCallback callback;
    private final String clientId;

    public SignatureTask(SignatureCallback signatureCallback, String str) {
        this.callback = signatureCallback;
        this.clientId = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        Signature signatureComputeSignature;
        SignatureCallback signatureCallback = this.callback;
        if (signatureCallback == null) {
            return;
        }
        try {
            if (!signatureCallback.useSignatureCache() || (signatureComputeSignature = SessionCacheHelper.SignatureCache.getSessionSignature(this.clientId)) == null || signatureComputeSignature.isExpired()) {
                signatureComputeSignature = this.callback.computeSignature();
            }
            this.callback.onSignatureReady(signatureComputeSignature, null);
            if (this.callback.cacheSignature()) {
                SessionCacheHelper.SignatureCache.addSessionSignature(this.clientId, signatureComputeSignature);
            }
        } catch (SignatureFactory.SignatureException e) {
            this.callback.onSignatureReady(null, e);
        }
    }

    public void start() {
        BackgroundThreadpool.getInstance().execute(this);
    }
}
