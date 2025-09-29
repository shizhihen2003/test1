package cn.leancloud.im.v2.messages;

import cn.leancloud.LCFile;
import cn.leancloud.im.v2.annotation.LCIMMessageType;
import cn.leancloud.json.JSONObject;
import cn.leancloud.utils.LCUtils;
import com.hyphenate.chat.MessageEncoder;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

@LCIMMessageType(type = LCIMMessageType.VIDEO_MESSAGE_TYPE)
/* loaded from: classes.dex */
public class LCIMVideoMessage extends LCIMFileMessage {
    public LCIMVideoMessage() {
        setHasAdditionalMetaAttr(true);
    }

    public double getDuration() {
        Map<String, Object> fileMetaData = getFileMetaData();
        if (fileMetaData == null || !fileMetaData.containsKey(LCIMFileMessage.DURATION)) {
            return 0.0d;
        }
        return ((Number) fileMetaData.get(LCIMFileMessage.DURATION)).doubleValue();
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
            Map<String, Object> mapMediaInfo = LCIMFileMessageAccessor.mediaInfo(file);
            mapMediaInfo.put(MessageEncoder.ATTR_SIZE, Long.valueOf(this.localFile.length()));
            this.file.put("metaData", mapMediaInfo);
            return mapMediaInfo;
        }
        LCFile lCFile = this.actualFile;
        if (lCFile == null) {
            return null;
        }
        Map<String, Object> metaData = lCFile.getMetaData();
        this.file.put("metaData", metaData);
        return metaData;
    }

    @Override // cn.leancloud.im.v2.messages.LCIMFileMessage
    public String getQueryName() {
        return "?avinfo";
    }

    @Override // cn.leancloud.im.v2.messages.LCIMFileMessage
    public void parseAdditionalMetaData(Map<String, Object> map, JSONObject jSONObject) {
        JSONObject jSONObject2;
        if (map == null || jSONObject == null || (jSONObject2 = jSONObject.getJSONObject(LCIMFileMessage.FORMAT)) == null) {
            return;
        }
        if (jSONObject2.containsKey("format_name")) {
            map.put(LCIMFileMessage.FORMAT, jSONObject2.getString("format_name"));
        }
        if (jSONObject2.containsKey(LCIMFileMessage.DURATION)) {
            map.put(LCIMFileMessage.DURATION, Double.valueOf(LCUtils.normalize2Double(2, jSONObject2.getDouble(LCIMFileMessage.DURATION))));
        }
        if (jSONObject2.containsKey(MessageEncoder.ATTR_SIZE)) {
            map.put(MessageEncoder.ATTR_SIZE, Long.valueOf(jSONObject2.getLong(MessageEncoder.ATTR_SIZE).longValue()));
        }
    }

    public LCIMVideoMessage(String str) throws IOException {
        super(str);
        setHasAdditionalMetaAttr(true);
    }

    public LCIMVideoMessage(File file) throws IOException {
        super(file);
        setHasAdditionalMetaAttr(true);
    }

    public LCIMVideoMessage(LCFile lCFile) {
        super(lCFile);
        setHasAdditionalMetaAttr(true);
    }
}
