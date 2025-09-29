package cn.leancloud.json;

import retrofit2.Converter;

/* loaded from: classes.dex */
public interface ConverterFactory {
    JSONParser createJSONParser();

    Converter.Factory generateRetrofitConverterFactory();
}
