package com.cofbro.hymvvmutils.base;

import android.content.Context;
import defpackage.rt0;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;

/* loaded from: classes.dex */
public final class UtilsKt {
    public static final String SP_EMAIL = "email";
    public static final String SP_PASSWORD = "password";
    public static final String SP_USER_ID = "userId";
    public static final String SP_USER_NAME = "username";

    public static final <T> Class<T> findActualGenericsClass(Object obj, Class<?> cls) {
        rt0.f(obj, "<this>");
        rt0.f(cls, "cls");
        Type genericSuperclass = obj.getClass().getGenericSuperclass();
        if (!(genericSuperclass instanceof ParameterizedType)) {
            return null;
        }
        Type[] actualTypeArguments = ((ParameterizedType) genericSuperclass).getActualTypeArguments();
        rt0.e(actualTypeArguments, "actualTypeArguments");
        for (Type type : actualTypeArguments) {
            if (type instanceof Class) {
                Class<T> cls2 = (Class) type;
                if (cls.isAssignableFrom(cls2)) {
                    return cls2;
                }
            }
            if (type instanceof ParameterizedType) {
                Type rawType = ((ParameterizedType) type).getRawType();
                if (rawType instanceof Class) {
                    Class<T> cls3 = (Class) rawType;
                    if (cls.isAssignableFrom(cls3)) {
                        return cls3;
                    }
                } else {
                    continue;
                }
            }
        }
        return null;
    }

    public static final String getBySp(Context context, String str) {
        rt0.f(context, "<this>");
        rt0.f(str, "key");
        return context.getSharedPreferences("sp_data", 0).getString(str, "");
    }

    public static final void saveUsedSp(Context context, String str, String str2) {
        rt0.f(context, "<this>");
        rt0.f(str, "key");
        rt0.f(str2, "value");
        context.getSharedPreferences("sp_data", 0).edit().putString(str, str2).apply();
    }
}
