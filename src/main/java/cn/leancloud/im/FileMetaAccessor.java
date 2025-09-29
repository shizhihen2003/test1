package cn.leancloud.im;

import java.io.File;
import java.util.Map;

/* loaded from: classes.dex */
public interface FileMetaAccessor {
    Map<String, Object> getImageMeta(File file);

    String getMimeType(String str);

    Map<String, Object> mediaInfo(File file);
}
