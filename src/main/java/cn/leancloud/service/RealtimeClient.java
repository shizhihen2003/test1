package cn.leancloud.service;

import cn.leancloud.command.ConversationControlPacket;
import cn.leancloud.core.AppConfiguration;
import cn.leancloud.core.AppRouter;
import cn.leancloud.core.LeanCloud;
import cn.leancloud.core.LeanService;
import cn.leancloud.core.PaasClient;
import cn.leancloud.im.Signature;
import cn.leancloud.im.v2.conversation.LCIMConversationMemberInfo;
import cn.leancloud.json.JSONObject;
import cn.leancloud.utils.ErrorUtils;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import okhttp3.OkHttpClient;
import retrofit2.Retrofit;
import retrofit2.adapter.rxjava2.RxJava2CallAdapterFactory;
import retrofit2.converter.gson.GsonConverterFactory;

/* loaded from: classes.dex */
public class RealtimeClient {
    private static RealtimeClient instance;
    private boolean asynchronized;
    private AppConfiguration.SchedulerCreator defaultCreator;
    private RealtimeService service = null;

    private RealtimeClient() {
        this.asynchronized = false;
        this.defaultCreator = null;
        this.asynchronized = AppConfiguration.isAsynchronized();
        this.defaultCreator = AppConfiguration.getDefaultScheduler();
        final OkHttpClient globalOkHttpClient = PaasClient.getGlobalOkHttpClient();
        AppRouter.getInstance().getEndpoint(LeanCloud.getApplicationId(), LeanService.API).subscribe(new Consumer<String>() { // from class: cn.leancloud.service.RealtimeClient.1
            @Override // io.reactivex.functions.Consumer
            public void accept(String str) throws Exception {
                Retrofit retrofitBuild = new Retrofit.Builder().baseUrl(str).addConverterFactory(GsonConverterFactory.create()).addCallAdapterFactory(RxJava2CallAdapterFactory.create()).client(globalOkHttpClient).build();
                RealtimeClient.this.service = (RealtimeService) retrofitBuild.create(RealtimeService.class);
            }
        });
    }

    public static RealtimeClient getInstance() {
        if (instance == null) {
            synchronized (RealtimeClient.class) {
                try {
                    if (instance == null) {
                        instance = new RealtimeClient();
                    }
                } finally {
                }
            }
        }
        return instance;
    }

    private Observable wrapObservable(Observable observable) {
        if (observable == null) {
            return null;
        }
        if (this.asynchronized) {
            observable = observable.subscribeOn(Schedulers.io());
        }
        AppConfiguration.SchedulerCreator schedulerCreator = this.defaultCreator;
        if (schedulerCreator != null) {
            observable = observable.observeOn(schedulerCreator.create());
        }
        return observable.onErrorResumeNext(new Function<Throwable, ObservableSource>() { // from class: cn.leancloud.service.RealtimeClient.2
            @Override // io.reactivex.functions.Function
            public ObservableSource apply(Throwable th) throws Exception {
                return Observable.error(ErrorUtils.propagateException(th));
            }
        });
    }

    public Observable<Signature> createSignature(Map<String, Object> map) {
        return wrapObservable(this.service.createSignature(JSONObject.Builder.create(map)));
    }

    public Observable<List<LCIMConversationMemberInfo>> queryMemberInfo(Map<String, String> map, String str) {
        return wrapObservable(this.service.queryMemberInfo(str, map)).map(new Function<Map<String, List<Map<String, Object>>>, List<LCIMConversationMemberInfo>>() { // from class: cn.leancloud.service.RealtimeClient.3
            @Override // io.reactivex.functions.Function
            public List<LCIMConversationMemberInfo> apply(Map<String, List<Map<String, Object>>> map2) throws Exception {
                List<Map<String, Object>> list = map2.get(ConversationControlPacket.ConversationControlOp.QUERY_RESULT);
                LinkedList linkedList = new LinkedList();
                Iterator<Map<String, Object>> it = list.iterator();
                while (it.hasNext()) {
                    linkedList.add(LCIMConversationMemberInfo.createInstance(it.next()));
                }
                return linkedList;
            }
        });
    }

    public Observable<JSONObject> subscribeLiveQuery(Map<String, Object> map) {
        return wrapObservable(this.service.subscribe(JSONObject.Builder.create(map))).map(new Function<Map<String, Object>, JSONObject>() { // from class: cn.leancloud.service.RealtimeClient.4
            @Override // io.reactivex.functions.Function
            public JSONObject apply(Map<String, Object> map2) throws Exception {
                return AppConfiguration.getJsonParser().toJSONObject(map2);
            }
        });
    }

    public Observable<JSONObject> unsubscribeLiveQuery(Map<String, Object> map) {
        return wrapObservable(this.service.unsubscribe(JSONObject.Builder.create(map))).map(new Function<Map<String, Object>, JSONObject>() { // from class: cn.leancloud.service.RealtimeClient.5
            @Override // io.reactivex.functions.Function
            public JSONObject apply(Map<String, Object> map2) throws Exception {
                return AppConfiguration.getJsonParser().toJSONObject(map2);
            }
        });
    }
}
