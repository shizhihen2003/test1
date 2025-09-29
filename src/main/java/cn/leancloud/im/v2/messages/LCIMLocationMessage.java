package cn.leancloud.im.v2.messages;

import cn.leancloud.im.v2.LCIMTypedMessage;
import cn.leancloud.im.v2.annotation.LCIMMessageField;
import cn.leancloud.im.v2.annotation.LCIMMessageType;
import cn.leancloud.types.LCGeoPoint;
import java.util.Map;

@LCIMMessageType(type = LCIMMessageType.LOCATION_MESSAGE_TYPE)
/* loaded from: classes.dex */
public class LCIMLocationMessage extends LCIMTypedMessage {

    @LCIMMessageField(name = "_lcattrs")
    Map<String, Object> attrs;

    @LCIMMessageField(name = "_lcloc")
    LCGeoPoint location;

    @LCIMMessageField(name = "_lctext")
    String text;

    public Map<String, Object> getAttrs() {
        return this.attrs;
    }

    public LCGeoPoint getLocation() {
        return this.location;
    }

    public String getText() {
        return this.text;
    }

    public void setAttrs(Map<String, Object> map) {
        this.attrs = map;
    }

    public void setLocation(LCGeoPoint lCGeoPoint) {
        this.location = lCGeoPoint;
    }

    public void setText(String str) {
        this.text = str;
    }
}
