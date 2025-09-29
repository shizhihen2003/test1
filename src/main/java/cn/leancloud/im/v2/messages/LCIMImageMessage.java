package cn.leancloud.im.v2.messages;

import cn.leancloud.LCFile;
import cn.leancloud.im.v2.annotation.LCIMMessageType;
import cn.leancloud.json.JSONObject;
import com.hyphenate.chat.MessageEncoder;
import java.io.File;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

@LCIMMessageType(type = -2)
/* loaded from: classes.dex */
public class LCIMImageMessage extends LCIMFileMessage {
    public static final String IMAGE_HEIGHT = "height";
    public static final String IMAGE_WIDTH = "width";

    public LCIMImageMessage() {
        setHasAdditionalMetaAttr(true);
    }

    private static int parseIntValue(Object obj) {
        if (obj == null) {
            return 0;
        }
        if ((obj instanceof Integer) || (obj instanceof Long)) {
            return ((Integer) obj).intValue();
        }
        if (obj instanceof Double) {
            return (int) ((Double) obj).doubleValue();
        }
        if (obj instanceof BigDecimal) {
            return ((BigDecimal) obj).intValue();
        }
        return 0;
    }

    @Override // cn.leancloud.im.v2.messages.LCIMFileMessage
    public Map<String, Object> getFileMetaData() {
        if (this.file == null) {
            this.file = new HashMap();
        }
        if (this.file.containsKey("metaData")) {
            return (Map) this.file.get("metaData");
        }
        File file = this.localFile;
        if (file != null) {
            Map<String, Object> imageMeta = LCIMFileMessageAccessor.getImageMeta(file);
            imageMeta.put(MessageEncoder.ATTR_SIZE, Long.valueOf(this.localFile.length()));
            this.file.put("metaData", imageMeta);
            return imageMeta;
        }
        LCFile lCFile = this.actualFile;
        if (lCFile == null) {
            return null;
        }
        Map<String, Object> metaData = lCFile.getMetaData();
        this.file.put("metaData", metaData);
        return metaData;
    }

    public int getHeight() {
        Map<String, Object> fileMetaData = getFileMetaData();
        if (fileMetaData == null || !fileMetaData.containsKey("height")) {
            return 0;
        }
        return parseIntValue(fileMetaData.get("height"));
    }

    @Override // cn.leancloud.im.v2.messages.LCIMFileMessage
    public String getQueryName() {
        return "?imageInfo";
    }

    public int getWidth() {
        Map<String, Object> fileMetaData = getFileMetaData();
        if (fileMetaData == null || !fileMetaData.containsKey("width")) {
            return 0;
        }
        return parseIntValue(fileMetaData.get("width"));
    }

    @Override // cn.leancloud.im.v2.messages.LCIMFileMessage
    public void parseAdditionalMetaData(Map<String, Object> map, JSONObject jSONObject) {
        if (map == null || jSONObject == null) {
            return;
        }
        if (jSONObject.containsKey(LCIMFileMessage.FORMAT)) {
            map.put(LCIMFileMessage.FORMAT, jSONObject.getString(LCIMFileMessage.FORMAT));
        }
        if (jSONObject.containsKey("height")) {
            map.put("height", jSONObject.getInteger("height"));
        }
        if (jSONObject.containsKey("width")) {
            map.put("width", jSONObject.getInteger("width"));
        }
    }

    public LCIMImageMessage(String str) throws IOException {
        super(str);
        setHasAdditionalMetaAttr(true);
    }

    public LCIMImageMessage(File file) throws IOException {
        super(file);
        setHasAdditionalMetaAttr(true);
    }

    public LCIMImageMessage(LCFile lCFile) {
        super(lCFile);
        setHasAdditionalMetaAttr(true);
    }
}
