package cn.leancloud.cache;

import cn.leancloud.codec.MDFive;
import cn.leancloud.core.AppConfiguration;
import java.io.File;

/* loaded from: classes.dex */
public class FileCache extends LocalStorage {
    private static FileCache INSTANCE = null;
    private static final int MAX_FILE_BUF_SIZE = 4194304;

    private FileCache() {
        super(AppConfiguration.getFileCacheDir());
    }

    public static synchronized FileCache getIntance() {
        try {
            if (INSTANCE == null) {
                INSTANCE = new FileCache();
            }
        } catch (Throwable th) {
            throw th;
        }
        return INSTANCE;
    }

    @Override // cn.leancloud.cache.LocalStorage
    public File getCacheFile(String str) {
        if (isDisableLocalCache()) {
            return null;
        }
        return super.getCacheFile(MDFive.computeMD5(str.getBytes()));
    }

    public String saveLocalFile(String str, File file) {
        return super.saveFile(str, file);
    }
}
