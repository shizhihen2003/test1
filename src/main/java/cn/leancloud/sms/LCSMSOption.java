package cn.leancloud.sms;

import cn.leancloud.im.v2.Conversation;
import cn.leancloud.sms.LCSMS;
import cn.leancloud.utils.StringUtil;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class LCSMSOption {
    private String applicationName;
    private String captchaValidateToken;
    private Map<String, Object> envMap;
    private String operation;
    private String signatureName;
    private String templateName;
    private LCSMS.TYPE type = LCSMS.TYPE.TEXT_SMS;
    private int ttl = 0;

    private static Map<String, Object> fillMap(String str, String str2, Map<String, Object> map) {
        if (!StringUtil.isEmpty(str2)) {
            map.put(str, str2);
        }
        return map;
    }

    public Map<String, Object> getOptionMap() {
        HashMap map = new HashMap();
        fillMap(Conversation.NAME, this.applicationName, map);
        fillMap("op", this.operation, map);
        fillMap("template", this.templateName, map);
        fillMap("sign", this.signatureName, map);
        fillMap(Conversation.TEMPORARYTTL, this.ttl, map);
        fillMap("validate_token", this.captchaValidateToken, map);
        LCSMS.TYPE type = this.type;
        if (type != null) {
            fillMap("smsType", type.toString(), map);
        }
        Map<String, Object> map2 = this.envMap;
        if (map2 != null && !map2.isEmpty()) {
            map.putAll(this.envMap);
        }
        return map;
    }

    public void setApplicationName(String str) {
        this.applicationName = str;
    }

    public void setCaptchaValidateToken(String str) {
        this.captchaValidateToken = str;
    }

    public void setEnvMap(Map<String, Object> map) {
        this.envMap = map;
    }

    public void setOperation(String str) {
        this.operation = str;
    }

    public void setSignatureName(String str) {
        this.signatureName = str;
    }

    public void setTemplateName(String str) {
        this.templateName = str;
    }

    public void setTtl(int i) {
        this.ttl = i;
    }

    public void setType(LCSMS.TYPE type) {
        this.type = type;
    }

    private static Map<String, Object> fillMap(String str, int i, Map<String, Object> map) {
        if (i > 0) {
            map.put(str, Integer.valueOf(i));
        }
        return map;
    }
}
