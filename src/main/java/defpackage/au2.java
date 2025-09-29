package defpackage;

import android.text.TextUtils;
import com.alibaba.idst.nui.Constants;
import com.facebook.imagepipeline.producers.HttpUrlConnectionNetworkFetcher;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public abstract class au2 {
    public static double a(double d) {
        return Double.parseDouble(new DecimalFormat("0.000000", new DecimalFormatSymbols(Locale.US)).format(d));
    }

    public static String b(Date date) {
        return date != null ? new SimpleDateFormat("HH:mm").format(date) : "";
    }

    public static void c(int i, String str) throws b {
        if (i != 0) {
            if (i == 22000) {
                throw new b("tableID格式不正确不存在", 2, str);
            }
            if (i == 32200) {
                throw new b("找不到对应的userid信息,请检查您提供的userid是否存在", 2, str);
            }
            if (i == 32201) {
                throw new b("App key未开通“附近”功能,请注册附近KEY", 2, str);
            }
            switch (i) {
                case 10000:
                    return;
                case 10001:
                    throw new b("用户key不正确或过期", 2, str);
                case 10002:
                    throw new b("请求服务不存在", 2, str);
                case 10003:
                    throw new b("访问已超出日访问量", 2, str);
                case 10004:
                    throw new b("用户访问过于频繁", 2, str);
                case 10005:
                    throw new b("用户IP无效", 2, str);
                case 10006:
                    throw new b("用户域名无效", 2, str);
                case 10007:
                    throw new b("用户签名未通过", 2, str);
                case 10008:
                    throw new b("用户MD5安全码未通过", 2, str);
                case 10009:
                    throw new b("请求key与绑定平台不符", 2, str);
                case 10010:
                    throw new b("IP访问超限", 2, str);
                case 10011:
                    throw new b("服务不支持https请求", 2, str);
                case 10012:
                    throw new b("权限不足，服务请求被拒绝", 2, str);
                case 10013:
                    throw new b("开发者删除了key，key被删除后无法正常使用", 2, str);
                default:
                    switch (i) {
                        case 20000:
                            throw new b("请求参数非法", 2, str);
                        case 20001:
                            throw new b("缺少必填参数", 2, str);
                        case 20002:
                            throw new b("请求协议非法", 2, str);
                        case 20003:
                            throw new b("其他未知错误", 2, str);
                        default:
                            switch (i) {
                                case 20800:
                                    throw new b("规划点（包括起点、终点、途经点）不在中国陆地范围内", 2, str);
                                case 20801:
                                    throw new b("规划点（起点、终点、途经点）附近搜不到路", 2, str);
                                case 20802:
                                    throw new b("路线计算失败，通常是由于道路连通关系导致", 2, str);
                                case 20803:
                                    throw new b("起点终点距离过长", 2, str);
                                default:
                                    switch (i) {
                                        case HttpUrlConnectionNetworkFetcher.HTTP_DEFAULT_TIMEOUT /* 30000 */:
                                            throw new b("请求服务响应错误", 2, str);
                                        case 30001:
                                            throw new b("引擎返回数据异常", 2, str);
                                        case 30002:
                                            throw new b("服务端请求链接超时", 2, str);
                                        case 30003:
                                            throw new b("读取服务结果超时", 2, str);
                                        default:
                                            switch (i) {
                                                case 32000:
                                                    throw new b("key对应的tableID不存在", 2, str);
                                                case 32001:
                                                    throw new b("ID不存在", 2, str);
                                                case 32002:
                                                    throw new b("服务器维护中", 2, str);
                                                default:
                                                    if (!TextUtils.isEmpty(str) && i > 0) {
                                                        throw new b(str, 2, str, i);
                                                    }
                                                    throw new b(str, 2, str);
                                            }
                                    }
                            }
                    }
            }
        }
    }

    public static void d(Throwable th, String str, String str2) {
        try {
            mw2 mw2VarP = mw2.p();
            if (mw2VarP != null) {
                mw2VarP.m(th, str, str2);
            }
            th.printStackTrace();
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    public static boolean e(String str) {
        return str == null || str.trim().length() == 0;
    }

    public static void f(String str) throws b, JSONException {
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("errcode")) {
                c(jSONObject.getInt("errcode"), jSONObject.getString("errmsg"));
                return;
            }
            if (jSONObject.has("status")) {
                String string = jSONObject.getString("status");
                if (string.equals(Constants.ModeFullCloud)) {
                    return;
                }
                if (string.equals(Constants.ModeFullMix) && !jSONObject.has("infocode")) {
                    throw new b("未知错误");
                }
                int i = jSONObject.getInt("infocode");
                if (string.equals(Constants.ModeFullMix)) {
                    c(i, jSONObject.getString("info"));
                }
            }
        } catch (JSONException e) {
            d(e, "CoreUtil", "paseAuthFailurJson");
            throw new b("协议解析错误 - ProtocolException");
        }
    }

    public static Date g(String str) {
        if (str == null || str.trim().equals("")) {
            return null;
        }
        try {
            return new SimpleDateFormat("HH:mm").parse(str);
        } catch (ParseException e) {
            d(e, "CoreUtil", "parseTime");
            return null;
        }
    }
}
