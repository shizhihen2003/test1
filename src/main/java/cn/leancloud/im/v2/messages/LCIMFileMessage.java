package cn.leancloud.im.v2.messages;

import cn.leancloud.LCException;
import cn.leancloud.LCFile;
import cn.leancloud.LCLogger;
import cn.leancloud.callback.ProgressCallback;
import cn.leancloud.callback.SaveCallback;
import cn.leancloud.convertor.ObserverBuilder;
import cn.leancloud.core.PaasClient;
import cn.leancloud.im.v2.LCIMTypedMessage;
import cn.leancloud.im.v2.annotation.LCIMMessageField;
import cn.leancloud.im.v2.annotation.LCIMMessageType;
import cn.leancloud.json.JSON;
import cn.leancloud.json.JSONObject;
import cn.leancloud.utils.LogUtil;
import cn.leancloud.utils.StringUtil;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

@LCIMMessageType(type = LCIMMessageType.FILE_MESSAGE_TYPE)
/* loaded from: classes.dex */
public class LCIMFileMessage extends LCIMTypedMessage {
    public static final String DURATION = "duration";
    static final String FILE_META = "metaData";
    static final String FILE_SIZE = "size";
    static final String FILE_URL = "url";
    public static final String FORMAT = "format";
    private static final String LOCAL_PATH = "local_path";
    private static final LCLogger LOGGER = LogUtil.getLogger(LCIMFileMessage.class);
    static final String OBJECT_ID = "objId";
    LCFile actualFile;

    @LCIMMessageField(name = "_lcattrs")
    Map<String, Object> attrs;

    @LCIMMessageField(name = "_lcfile")
    protected Map<String, Object> file;
    boolean hasAdditionalMetaAttr;
    boolean keepFileName;
    File localFile;
    ProgressCallback progressCallback;

    @LCIMMessageField(name = "_lctext")
    String text;

    public LCIMFileMessage() {
        this.keepFileName = false;
        this.hasAdditionalMetaAttr = false;
    }

    public static boolean isExternalLCFile(LCFile lCFile) {
        return lCFile != null && lCFile.getMetaData() != null && lCFile.getMetaData().containsKey("__source") && lCFile.getMetaData().get("__source").equals("external");
    }

    public void attachLCFile(LCFile lCFile, boolean z) {
        this.actualFile = lCFile;
        this.keepFileName = z;
    }

    @Override // cn.leancloud.im.v2.LCIMTypedMessage, cn.leancloud.im.v2.LCIMMessage
    public boolean equals(Object obj) {
        return super.equals(obj);
    }

    public void fulFillFileInfo(final SaveCallback saveCallback) {
        if (this.actualFile == null) {
            saveCallback.internalDone(new LCException(new RuntimeException("cannot find the file!")));
            return;
        }
        Map<String, Object> map = getFile() == null ? new HashMap<>() : getFile();
        this.file = map;
        map.put(OBJECT_ID, this.actualFile.getObjectId());
        this.file.put("url", this.actualFile.getUrl());
        this.file.remove(LOCAL_PATH);
        final Map<String, Object> map2 = getFileMetaData() == null ? new HashMap<>() : getFileMetaData();
        if (!map2.containsKey("size")) {
            map2.put("size", Integer.valueOf(this.actualFile.getSize()));
        }
        getAdditionalMetaData(map2, new SaveCallback() { // from class: cn.leancloud.im.v2.messages.LCIMFileMessage.2
            @Override // cn.leancloud.callback.SaveCallback
            public void done(LCException lCException) {
                LCIMFileMessage.this.file.put(LCIMFileMessage.FILE_META, map2);
                SaveCallback saveCallback2 = saveCallback;
                if (saveCallback2 != null) {
                    saveCallback2.internalDone(lCException);
                }
            }
        });
    }

    public void getAdditionalMetaData(final Map<String, Object> map, final SaveCallback saveCallback) {
        if (!this.hasAdditionalMetaAttr) {
            saveCallback.internalDone(null);
            return;
        }
        if (StringUtil.isEmpty(this.actualFile.getUrl()) || this.localFile != null || isExternalLCFile(this.actualFile)) {
            saveCallback.internalDone(null);
            return;
        }
        OkHttpClient globalOkHttpClient = PaasClient.getGlobalOkHttpClient();
        Request.Builder builder = new Request.Builder();
        final String str = this.actualFile.getUrl() + getQueryName();
        globalOkHttpClient.newCall(builder.url(str).get().build()).enqueue(new Callback() { // from class: cn.leancloud.im.v2.messages.LCIMFileMessage.3
            @Override // okhttp3.Callback
            public void onFailure(Call call, IOException iOException) {
                LCIMFileMessage.LOGGER.d("error encountered while accessing qiniu with url:" + str);
                saveCallback.internalDone(null);
            }

            @Override // okhttp3.Callback
            public void onResponse(Call call, Response response) throws IOException {
                try {
                    LCIMFileMessage.this.parseAdditionalMetaData(map, JSON.parseObject(response.body().string()));
                    saveCallback.internalDone(null);
                } catch (Exception e) {
                    saveCallback.internalDone(new LCException(e));
                }
            }
        });
    }

    public Map<String, Object> getAttrs() {
        return this.attrs;
    }

    public Map<String, Object> getFile() {
        return this.file;
    }

    public Map<String, Object> getFileMetaData() {
        if (this.file == null) {
            this.file = new HashMap();
        }
        if (this.file.containsKey(FILE_META)) {
            return (Map) this.file.get(FILE_META);
        }
        HashMap map = new HashMap();
        map.put("size", Integer.valueOf(this.actualFile.getSize()));
        this.file.put(FILE_META, map);
        return map;
    }

    public String getFileUrl() {
        Map<String, Object> map = this.file;
        if (map != null) {
            return (String) map.get("url");
        }
        return null;
    }

    public LCFile getLCFile() {
        LCFile lCFile = this.actualFile;
        if (lCFile != null) {
            return lCFile;
        }
        Map<String, Object> map = this.file;
        if (map == null || !map.containsKey("url")) {
            return null;
        }
        LCFile lCFile2 = new LCFile(null, (String) this.file.get("url"), this.file.containsKey(FILE_META) ? (Map) this.file.get(FILE_META) : null);
        if (this.file.containsKey(OBJECT_ID)) {
            lCFile2.setObjectId((String) this.file.get(OBJECT_ID));
        }
        return lCFile2;
    }

    public String getLocalFilePath() {
        File file = this.localFile;
        if (file == null || !file.exists()) {
            return null;
        }
        return this.localFile.getPath();
    }

    public String getQueryName() {
        return "";
    }

    public long getSize() {
        Map<String, Object> fileMetaData = getFileMetaData();
        if (fileMetaData == null || !fileMetaData.containsKey("size")) {
            return 0L;
        }
        return Long.parseLong(fileMetaData.get("size").toString());
    }

    public String getText() {
        return this.text;
    }

    @Override // cn.leancloud.im.v2.LCIMTypedMessage, cn.leancloud.im.v2.LCIMMessage
    public int hashCode() {
        return super.hashCode();
    }

    public void parseAdditionalMetaData(Map<String, Object> map, JSONObject jSONObject) {
    }

    public void setAttrs(Map<String, Object> map) {
        this.attrs = map;
    }

    public void setFile(Map<String, Object> map) {
        this.file = map;
        LCFile lCFile = new LCFile(null, (String) map.get("url"), (Map) map.get(FILE_META));
        this.actualFile = lCFile;
        lCFile.setObjectId((String) map.get(OBJECT_ID));
        if (map.containsKey(LOCAL_PATH)) {
            this.localFile = new File((String) map.get(LOCAL_PATH));
        }
    }

    public void setHasAdditionalMetaAttr(boolean z) {
        this.hasAdditionalMetaAttr = z;
    }

    public void setProgressCallback(ProgressCallback progressCallback) {
        this.progressCallback = progressCallback;
    }

    public void setText(String str) {
        this.text = str;
    }

    public void upload(final SaveCallback saveCallback) {
        LCFile lCFile = this.actualFile;
        if (lCFile != null) {
            lCFile.saveInBackground(this.keepFileName).subscribeOn(Schedulers.io()).subscribe(ObserverBuilder.buildSingleObserver(new SaveCallback() { // from class: cn.leancloud.im.v2.messages.LCIMFileMessage.1
                @Override // cn.leancloud.callback.SaveCallback
                public void done(LCException lCException) {
                    if (lCException != null) {
                        saveCallback.internalDone(lCException);
                    } else {
                        LCIMFileMessage.this.fulFillFileInfo(saveCallback);
                    }
                }
            }));
        } else {
            saveCallback.internalDone(new LCException(new RuntimeException("cannot find the file!")));
        }
    }

    public LCIMFileMessage(String str) throws IOException {
        this(new File(str));
    }

    public LCIMFileMessage(File file) throws IOException {
        this.keepFileName = false;
        this.hasAdditionalMetaAttr = false;
        this.localFile = file;
        this.actualFile = new LCFile(file.getName(), file);
        HashMap map = new HashMap();
        this.file = map;
        map.put(LOCAL_PATH, file.getPath());
    }

    public LCIMFileMessage(LCFile lCFile) {
        this.keepFileName = false;
        this.hasAdditionalMetaAttr = false;
        this.actualFile = lCFile;
    }
}
