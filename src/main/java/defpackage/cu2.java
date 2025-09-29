package defpackage;

import android.text.TextUtils;
import cn.leancloud.im.v2.Conversation;
import com.amap.api.services.core.LatLonPoint;
import com.amap.api.services.core.PoiItemV2;
import com.amap.api.services.help.Tip;
import com.amap.api.services.poisearch.Business;
import com.amap.api.services.poisearch.IndoorDataV2;
import com.amap.api.services.poisearch.Photo;
import com.amap.api.services.poisearch.PoiNavi;
import com.amap.api.services.poisearch.SubPoiItemV2;
import com.hyphenate.chat.MessageEncoder;
import java.util.ArrayList;
import java.util.List;
import okhttp3.HttpUrl;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public abstract class cu2 {
    public static String[] a = {"010", "021", "022", "023", "1852", "1853"};

    public static List a(JSONObject jSONObject) {
        ArrayList arrayList = new ArrayList();
        if (jSONObject == null || !jSONObject.has("photos")) {
            return arrayList;
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("photos");
        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
            Photo photo = new Photo();
            photo.b(b(jSONObjectOptJSONObject, "title"));
            photo.c(b(jSONObjectOptJSONObject, MessageEncoder.ATTR_URL));
            arrayList.add(photo);
        }
        return arrayList;
    }

    public static String b(JSONObject jSONObject, String str) {
        return (jSONObject == null || !jSONObject.has(str) || jSONObject.optString(str).equals(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI)) ? "" : jSONObject.optString(str).trim();
    }

    public static void c(PoiItemV2 poiItemV2, JSONObject jSONObject) {
        poiItemV2.k(a(jSONObject));
    }

    public static LatLonPoint d(JSONObject jSONObject, String str) {
        if (jSONObject != null && jSONObject.has(str)) {
            return m(jSONObject.optString(str));
        }
        return null;
    }

    public static ArrayList e(JSONObject jSONObject) {
        ArrayList arrayList = new ArrayList();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("pois");
        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() != 0) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null) {
                    arrayList.add(f(jSONObjectOptJSONObject));
                }
            }
        }
        return arrayList;
    }

    public static PoiItemV2 f(JSONObject jSONObject) {
        PoiItemV2 poiItemV2 = new PoiItemV2(b(jSONObject, "id"), d(jSONObject, "location"), b(jSONObject, Conversation.NAME), b(jSONObject, "address"));
        poiItemV2.q(b(jSONObject, "type"));
        poiItemV2.p(b(jSONObject, "typecode"));
        poiItemV2.n(b(jSONObject, "pname"));
        poiItemV2.i(b(jSONObject, "cityname"));
        poiItemV2.f(b(jSONObject, "adname"));
        poiItemV2.m(b(jSONObject, "pcode"));
        poiItemV2.e(b(jSONObject, "adcode"));
        poiItemV2.h(b(jSONObject, "citycode"));
        ArrayList arrayList = new ArrayList();
        if (jSONObject.has("children")) {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("children");
            if (jSONArrayOptJSONArray != null) {
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                    if (jSONObjectOptJSONObject != null) {
                        arrayList.add(l(jSONObjectOptJSONObject));
                    }
                }
            }
            poiItemV2.o(arrayList);
        }
        poiItemV2.g(h(jSONObject, "business"));
        poiItemV2.j(g(jSONObject, "indoor"));
        poiItemV2.l(i(jSONObject, "navi"));
        c(poiItemV2, jSONObject);
        return poiItemV2;
    }

    public static IndoorDataV2 g(JSONObject jSONObject, String str) {
        String strB;
        String strB2;
        int iN;
        JSONObject jSONObjectOptJSONObject;
        if (!jSONObject.has(str) || (jSONObjectOptJSONObject = jSONObject.optJSONObject(str)) == null) {
            strB = "";
            strB2 = "";
            iN = 0;
        } else {
            z = n(b(jSONObjectOptJSONObject, "indoor_map")) == 1;
            strB = b(jSONObjectOptJSONObject, "cpid");
            iN = n(b(jSONObjectOptJSONObject, "floor"));
            strB2 = b(jSONObjectOptJSONObject, "truefloor");
        }
        return new IndoorDataV2(z, strB, iN, strB2);
    }

    public static Business h(JSONObject jSONObject, String str) {
        String strB;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        JSONObject jSONObjectOptJSONObject;
        if (!jSONObject.has(str) || (jSONObjectOptJSONObject = jSONObject.optJSONObject(str)) == null) {
            strB = "";
            str2 = strB;
            str3 = str2;
            str4 = str3;
            str5 = str4;
            str6 = str5;
            str7 = str6;
            str8 = str7;
            str9 = str8;
            str10 = str9;
        } else {
            String strB2 = b(jSONObjectOptJSONObject, "business_area");
            String strB3 = b(jSONObjectOptJSONObject, "opentime_today");
            String strB4 = b(jSONObjectOptJSONObject, "opentime_week");
            String strB5 = b(jSONObjectOptJSONObject, "tel");
            String strB6 = b(jSONObjectOptJSONObject, "tag");
            String strB7 = b(jSONObjectOptJSONObject, "rating");
            String strB8 = b(jSONObjectOptJSONObject, "cost");
            String strB9 = b(jSONObjectOptJSONObject, "parking_type");
            String strB10 = b(jSONObjectOptJSONObject, "alias");
            strB = b(jSONObjectOptJSONObject, "cpid");
            str9 = strB9;
            str10 = strB10;
            str7 = strB7;
            str8 = strB8;
            str5 = strB5;
            str6 = strB6;
            str3 = strB3;
            str4 = strB4;
            str2 = strB2;
        }
        Business business = new Business(str2, str3, str4, str5, str6, str7, str8, str9, str10);
        business.b(strB);
        return business;
    }

    public static PoiNavi i(JSONObject jSONObject, String str) {
        String strB;
        LatLonPoint latLonPointD;
        String strB2;
        LatLonPoint latLonPointD2;
        JSONObject jSONObjectOptJSONObject;
        if (!jSONObject.has(str) || (jSONObjectOptJSONObject = jSONObject.optJSONObject(str)) == null) {
            strB = "";
            latLonPointD = null;
            strB2 = "";
            latLonPointD2 = null;
        } else {
            strB = b(jSONObjectOptJSONObject, "navi_poiid");
            latLonPointD = d(jSONObjectOptJSONObject, "entr_location");
            latLonPointD2 = d(jSONObjectOptJSONObject, "exit_location");
            strB2 = b(jSONObjectOptJSONObject, "gridcode");
        }
        return new PoiNavi(strB, latLonPointD, latLonPointD2, strB2);
    }

    public static boolean j(String str) {
        return str == null || str.equals("");
    }

    public static ArrayList k(JSONObject jSONObject) {
        ArrayList arrayList = new ArrayList();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("tips");
        if (jSONArrayOptJSONArray == null) {
            return arrayList;
        }
        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
            Tip tip = new Tip();
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
            if (jSONObjectOptJSONObject != null) {
                tip.k(b(jSONObjectOptJSONObject, Conversation.NAME));
                tip.i(b(jSONObjectOptJSONObject, "district"));
                tip.g(b(jSONObjectOptJSONObject, "adcode"));
                tip.j(b(jSONObjectOptJSONObject, "id"));
                tip.h(b(jSONObjectOptJSONObject, "address"));
                tip.m(b(jSONObjectOptJSONObject, "typecode"));
                String strB = b(jSONObjectOptJSONObject, "location");
                if (!TextUtils.isEmpty(strB)) {
                    String[] strArrSplit = strB.split(",");
                    if (strArrSplit.length == 2) {
                        tip.l(new LatLonPoint(Double.parseDouble(strArrSplit[1]), Double.parseDouble(strArrSplit[0])));
                    }
                }
                arrayList.add(tip);
            }
        }
        return arrayList;
    }

    public static SubPoiItemV2 l(JSONObject jSONObject) {
        SubPoiItemV2 subPoiItemV2 = new SubPoiItemV2(b(jSONObject, "id"), d(jSONObject, "location"), b(jSONObject, Conversation.NAME), b(jSONObject, "address"));
        subPoiItemV2.b(b(jSONObject, "subtype"));
        subPoiItemV2.c(b(jSONObject, "typecode"));
        return subPoiItemV2;
    }

    public static LatLonPoint m(String str) throws NumberFormatException {
        if (str == null || str.equals("") || str.equals(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI)) {
            return null;
        }
        String[] strArrSplit = str.split(",| ");
        if (strArrSplit.length != 2) {
            return null;
        }
        return new LatLonPoint(Double.parseDouble(strArrSplit[1]), Double.parseDouble(strArrSplit[0]));
    }

    public static int n(String str) {
        if (str == null || str.equals("") || str.equals(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI)) {
            return 0;
        }
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException e) {
            au2.d(e, "JSONHelper", "str2int");
            return 0;
        }
    }
}
