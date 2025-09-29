package com.cofbro.hymvvmutils.base;

import defpackage.rt0;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import okhttp3.OkHttpClient;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

/* loaded from: classes.dex */
public final class RetrofitCreator {
    public static final RetrofitCreator INSTANCE = new RetrofitCreator();
    private static final OkHttpClient mOkClient;

    public static final class Config {
        public static final Companion Companion = new Companion(null);
        public static final long DEFAULT_TIMEOUT = 10000;

        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }
    }

    static {
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        mOkClient = builder.callTimeout(Config.DEFAULT_TIMEOUT, timeUnit).connectTimeout(Config.DEFAULT_TIMEOUT, timeUnit).readTimeout(Config.DEFAULT_TIMEOUT, timeUnit).writeTimeout(Config.DEFAULT_TIMEOUT, timeUnit).retryOnConnectionFailure(true).followRedirects(false).build();
    }

    private RetrofitCreator() {
    }

    private final Retrofit.Builder getRetrofitBuilder(String str) {
        Retrofit.Builder builderAddConverterFactory = new Retrofit.Builder().baseUrl(str).client(mOkClient).addConverterFactory(GsonConverterFactory.create());
        rt0.e(builderAddConverterFactory, "Builder()\n            .b…onverterFactory.create())");
        return builderAddConverterFactory;
    }

    public final <T> T getApiService(Class<T> cls, String str) {
        rt0.f(cls, "cls");
        rt0.f(str, "baseUrl");
        return (T) getRetrofitBuilder(str).build().create(cls);
    }
}
