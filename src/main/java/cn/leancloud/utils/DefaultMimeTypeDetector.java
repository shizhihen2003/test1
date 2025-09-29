package cn.leancloud.utils;

import cn.leancloud.utils.FileUtil;
import java.io.File;
import java.nio.file.Files;

/* loaded from: classes.dex */
public class DefaultMimeTypeDetector implements FileUtil.MimeTypeDetector {
    @Override // cn.leancloud.utils.FileUtil.MimeTypeDetector
    public String getMimeTypeFromExtension(String str) {
        return StringUtil.isEmpty(str) ? "" : MimeUtils.guessMimeTypeFromExtension(str);
    }

    @Override // cn.leancloud.utils.FileUtil.MimeTypeDetector
    public String getMimeTypeFromPath(String str) {
        try {
            return Files.probeContentType(new File(str).toPath());
        } catch (Exception unused) {
            return "";
        }
    }

    @Override // cn.leancloud.utils.FileUtil.MimeTypeDetector
    public String getMimeTypeFromUrl(String str) {
        if (StringUtil.isEmpty(str)) {
            return "";
        }
        int iLastIndexOf = str.lastIndexOf(35);
        if (iLastIndexOf > 0) {
            str = str.substring(0, iLastIndexOf);
        }
        int iLastIndexOf2 = str.lastIndexOf(63);
        if (iLastIndexOf2 > 0) {
            str = str.substring(0, iLastIndexOf2);
        }
        int iLastIndexOf3 = str.lastIndexOf(47);
        if (iLastIndexOf3 >= 0) {
            str = str.substring(iLastIndexOf3 + 1);
        }
        return getMimeTypeFromExtension(FileUtil.getExtensionFromFilename(str));
    }
}
