package cn.leancloud.im;

import android.graphics.BitmapFactory;
import android.media.MediaMetadataRetriever;
import android.webkit.MimeTypeMap;
import cn.leancloud.im.v2.messages.LCIMFileMessage;
import java.io.File;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class AndroidFileMetaAccessor implements FileMetaAccessor {
    @Override // cn.leancloud.im.FileMetaAccessor
    public Map<String, Object> getImageMeta(File file) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(file.getAbsolutePath(), options);
        int i = options.outWidth;
        int i2 = options.outHeight;
        String str = options.outMimeType;
        HashMap map = new HashMap();
        map.put(LCIMFileMessage.FORMAT, str);
        map.put("width", Integer.valueOf(i));
        map.put("height", Integer.valueOf(i2));
        return map;
    }

    @Override // cn.leancloud.im.FileMetaAccessor
    public String getMimeType(String str) {
        String fileExtensionFromUrl = MimeTypeMap.getFileExtensionFromUrl(str);
        if (fileExtensionFromUrl != null) {
            return MimeTypeMap.getSingleton().getMimeTypeFromExtension(fileExtensionFromUrl);
        }
        return null;
    }

    @Override // cn.leancloud.im.FileMetaAccessor
    public Map<String, Object> mediaInfo(File file) throws IllegalArgumentException {
        HashMap map = new HashMap();
        try {
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            mediaMetadataRetriever.setDataSource(file.getAbsolutePath());
            String strExtractMetadata = mediaMetadataRetriever.extractMetadata(9);
            map.put(LCIMFileMessage.FORMAT, getMimeType(file.getAbsolutePath()));
            map.put(LCIMFileMessage.DURATION, Double.valueOf(Long.parseLong(strExtractMetadata) / 1000.0d));
        } catch (Exception unused) {
            map.put(LCIMFileMessage.DURATION, 0L);
            map.put(LCIMFileMessage.FORMAT, "");
        }
        return map;
    }
}
