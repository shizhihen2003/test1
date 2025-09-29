package org.apache.commons.codec.language;

import cn.leancloud.im.v2.Conversation;
import com.alibaba.idst.nui.Constants;
import com.facebook.common.callercontext.ContextChain;
import java.util.Locale;

/* JADX WARN: Classes with same name are omitted:
  classes2.dex
 */
/* loaded from: target20240506160345.apk.1:lib/commons-codec-1.8.jar:org/apache/commons/codec/language/Caverphone2.class */
public class Caverphone2 extends AbstractCaverphone {
    private static final String TEN_1 = "1111111111";

    @Override // org.apache.commons.codec.StringEncoder
    public String encode(String source) {
        if (source == null || source.length() == 0) {
            return TEN_1;
        }
        String txt = source.toLowerCase(Locale.ENGLISH);
        return (txt.replaceAll("[^a-z]", "").replaceAll("e$", "").replaceAll("^cough", "cou2f").replaceAll("^rough", "rou2f").replaceAll("^tough", "tou2f").replaceAll("^enough", "enou2f").replaceAll("^trough", "trou2f").replaceAll("^gn", "2n").replaceAll("mb$", "m2").replaceAll("cq", "2q").replaceAll("ci", "si").replaceAll("ce", "se").replaceAll("cy", "sy").replaceAll("tch", "2ch").replaceAll(Conversation.CREATOR, "k").replaceAll("q", "k").replaceAll("x", "k").replaceAll("v", "f").replaceAll("dg", "2g").replaceAll("tio", "sio").replaceAll("tia", "sia").replaceAll("d", "t").replaceAll("ph", "fh").replaceAll("b", ContextChain.TAG_PRODUCT).replaceAll("sh", "s2").replaceAll("z", "s").replaceAll("^[aeiou]", "A").replaceAll("[aeiou]", Constants.ModeAsrMix).replaceAll("j", "y").replaceAll("^y3", "Y3").replaceAll("^y", "A").replaceAll("y", Constants.ModeAsrMix).replaceAll("3gh3", "3kh3").replaceAll("gh", "22").replaceAll("g", "k").replaceAll("s+", "S").replaceAll("t+", "T").replaceAll("p+", "P").replaceAll("k+", "K").replaceAll("f+", "F").replaceAll("m+", "M").replaceAll("n+", "N").replaceAll("w3", "W3").replaceAll("wh3", "Wh3").replaceAll("w$", Constants.ModeAsrMix).replaceAll("w", Constants.ModeFullLocal).replaceAll("^h", "A").replaceAll("h", Constants.ModeFullLocal).replaceAll("r3", "R3").replaceAll("r$", Constants.ModeAsrMix).replaceAll("r", Constants.ModeFullLocal).replaceAll("l3", "L3").replaceAll("l$", Constants.ModeAsrMix).replaceAll("l", Constants.ModeFullLocal).replaceAll(Constants.ModeFullLocal, "").replaceAll("3$", "A").replaceAll(Constants.ModeAsrMix, "") + TEN_1).substring(0, TEN_1.length());
    }
}
