package cn.leancloud.core;

import cn.leancloud.network.DNSDetoxicant;
import cn.leancloud.service.APIService;
import cn.leancloud.service.PushService;
import io.reactivex.functions.Consumer;
import java.util.concurrent.TimeUnit;
import okhttp3.OkHttpClient;
import retrofit2.Retrofit;
import retrofit2.adapter.rxjava2.RxJava2CallAdapterFactory;

/* loaded from: classes.dex */
public class PaasClient {
    private static APIService apiService;
    private static OkHttpClient globalHttpClient;
    private static PushClient pushClient;
    private static PushService pushService;
    private static StorageClient storageClient;

    public static OkHttpClient getGlobalOkHttpClient() {
        if (globalHttpClient == null) {
            OkHttpClient.Builder builder = new OkHttpClient.Builder();
            TimeUnit timeUnit = TimeUnit.SECONDS;
            globalHttpClient = builder.connectTimeout(15L, timeUnit).readTimeout(10L, timeUnit).writeTimeout(10L, timeUnit).addInterceptor(new RequestPaddingInterceptor()).addInterceptor(new LoggingInterceptor()).dns(new DNSDetoxicant()).build();
        }
        return globalHttpClient;
    }

    public static PushClient getPushClient() {
        if (pushService == null) {
            PushService pushService2 = (PushService) new Retrofit.Builder().baseUrl(AppRouter.getInstance().getEndpoint(LeanCloud.getApplicationId(), LeanService.PUSH).blockingFirst()).addConverterFactory(AppConfiguration.getRetrofitConverterFactory()).addCallAdapterFactory(RxJava2CallAdapterFactory.create()).client(getGlobalOkHttpClient()).build().create(PushService.class);
            pushService = pushService2;
            pushClient = new PushClient(pushService2, AppConfiguration.isAsynchronized(), AppConfiguration.getDefaultScheduler());
        }
        return pushClient;
    }

    public static StorageClient getStorageClient() {
        if (apiService == null) {
            apiService = (APIService) new Retrofit.Builder().baseUrl(AppRouter.getInstance().getEndpoint(LeanCloud.getApplicationId(), LeanService.API).blockingFirst()).addConverterFactory(AppConfiguration.getRetrofitConverterFactory()).addCallAdapterFactory(RxJava2CallAdapterFactory.create()).client(getGlobalOkHttpClient()).build().create(APIService.class);
            storageClient = new StorageClient(apiService, AppConfiguration.isAsynchronized(), AppConfiguration.getDefaultScheduler());
        }
        return storageClient;
    }

    public static void initializeGlobalClient() {
        if (apiService == null) {
            AppRouter.getInstance().getEndpoint(LeanCloud.getApplicationId(), LeanService.API).subscribe(new Consumer<String>() { // from class: cn.leancloud.core.PaasClient.1
                @Override // io.reactivex.functions.Consumer
                public void accept(String str) throws Exception {
                    APIService unused = PaasClient.apiService = (APIService) new Retrofit.Builder().baseUrl(str).addConverterFactory(AppConfiguration.getRetrofitConverterFactory()).addCallAdapterFactory(RxJava2CallAdapterFactory.create()).client(PaasClient.getGlobalOkHttpClient()).build().create(APIService.class);
                    StorageClient unused2 = PaasClient.storageClient = new StorageClient(PaasClient.apiService, AppConfiguration.isAsynchronized(), AppConfiguration.getDefaultScheduler());
                }
            });
        }
    }
}
