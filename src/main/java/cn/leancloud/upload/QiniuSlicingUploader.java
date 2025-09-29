package cn.leancloud.upload;

import cn.leancloud.LCFile;
import cn.leancloud.LCLogger;
import cn.leancloud.callback.ProgressCallback;
import cn.leancloud.upload.FileUploader;
import cn.leancloud.utils.LogUtil;

/* loaded from: classes.dex */
class QiniuSlicingUploader extends HttpClientUploader {
    private static LCLogger LOGGER = LogUtil.getLogger(QiniuSlicingUploader.class);
    private String fileKey;
    private FileUploader.ProgressCalculator progressCalculator;
    private QiniuAccessor qiniuAccessor;
    private final String token;
    private int uploadChunkSize;

    public QiniuSlicingUploader(LCFile lCFile, String str, String str2, ProgressCallback progressCallback) {
        super(lCFile, progressCallback);
        this.uploadChunkSize = 262144;
        this.fileKey = null;
        this.token = str;
        this.fileKey = lCFile.getKey();
        this.qiniuAccessor = new QiniuAccessor(getOKHttpClient(), str, this.fileKey, str2);
        LOGGER.d("Constructor with token=" + str + ", key=" + this.fileKey + ", accessor=" + this.qiniuAccessor);
    }

    /* JADX WARN: Removed duplicated region for block: B:90:0x0215 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // cn.leancloud.upload.Uploader
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public cn.leancloud.LCException execute() throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 537
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.leancloud.upload.QiniuSlicingUploader.execute():cn.leancloud.LCException");
    }
}
