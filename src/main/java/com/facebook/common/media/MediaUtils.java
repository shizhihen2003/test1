package com.facebook.common.media;

import cn.leancloud.ops.BaseOperation;
import defpackage.a82;
import defpackage.l81;
import defpackage.rt0;
import defpackage.tg2;
import defpackage.z72;
import java.util.Locale;
import java.util.Map;

/* loaded from: classes.dex */
public final class MediaUtils {
    public static final MediaUtils INSTANCE = new MediaUtils();
    public static final Map<String, String> ADDITIONAL_ALLOWED_MIME_TYPES = l81.e(tg2.a("mkv", "video/x-matroska"), tg2.a("glb", "model/gltf-binary"));

    private MediaUtils() {
    }

    private final String extractExtension(String str) {
        int iV = a82.V(str, '.', 0, false, 6, null);
        if (iV < 0 || iV == str.length() - 1) {
            return null;
        }
        String strSubstring = str.substring(iV + 1);
        rt0.e(strSubstring, "this as java.lang.String).substring(startIndex)");
        return strSubstring;
    }

    public static final String extractMime(String str) {
        rt0.f(str, BaseOperation.KEY_PATH);
        String strExtractExtension = INSTANCE.extractExtension(str);
        if (strExtractExtension == null) {
            return null;
        }
        Locale locale = Locale.US;
        rt0.e(locale, "US");
        String lowerCase = strExtractExtension.toLowerCase(locale);
        rt0.e(lowerCase, "this as java.lang.String).toLowerCase(locale)");
        if (lowerCase == null) {
            return null;
        }
        String mimeTypeFromExtension = MimeTypeMapWrapper.getMimeTypeFromExtension(lowerCase);
        return mimeTypeFromExtension == null ? ADDITIONAL_ALLOWED_MIME_TYPES.get(lowerCase) : mimeTypeFromExtension;
    }

    public static final boolean isNonNativeSupportedMimeType(String str) {
        rt0.f(str, "mimeType");
        return ADDITIONAL_ALLOWED_MIME_TYPES.containsValue(str);
    }

    public static final boolean isPhoto(String str) {
        if (str != null) {
            return z72.B(str, "image/", false, 2, null);
        }
        return false;
    }

    public static final boolean isThreeD(String str) {
        return rt0.a(str, "model/gltf-binary");
    }

    public static final boolean isVideo(String str) {
        if (str != null) {
            return z72.B(str, "video/", false, 2, null);
        }
        return false;
    }
}
