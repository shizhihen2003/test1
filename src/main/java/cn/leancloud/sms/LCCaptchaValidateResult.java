package cn.leancloud.sms;

import cn.leancloud.annotation.JsonField;

/* loaded from: classes.dex */
public class LCCaptchaValidateResult {

    @JsonField("validate_token")
    private String validateToken;

    public String getToken() {
        return getValidateToken();
    }

    public String getValidateToken() {
        return this.validateToken;
    }

    public void setToken(String str) {
        setValidateToken(str);
    }

    public void setValidateToken(String str) {
        this.validateToken = str;
    }
}
