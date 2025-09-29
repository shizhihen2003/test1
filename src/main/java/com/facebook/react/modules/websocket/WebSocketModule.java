package com.facebook.react.modules.websocket;

import cn.leancloud.LCStatus;
import com.facebook.common.logging.FLog;
import com.facebook.fbreact.specs.NativeWebSocketModuleSpec;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.common.ReactConstants;
import com.facebook.react.module.annotations.ReactModule;
import com.facebook.react.modules.network.CustomClientBuilder;
import com.facebook.react.modules.network.ForwardingCookieHandler;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import okhttp3.OkHttpClient;
import okhttp3.WebSocket;
import okio.ByteString;

@ReactModule(name = NativeWebSocketModuleSpec.NAME)
/* loaded from: classes2.dex */
public final class WebSocketModule extends NativeWebSocketModuleSpec {
    private static CustomClientBuilder customClientBuilder;
    private final Map<Integer, ContentHandler> mContentHandlers;
    private ForwardingCookieHandler mCookieHandler;
    private final Map<Integer, WebSocket> mWebSocketConnections;

    public interface ContentHandler {
        void onMessage(String str, WritableMap writableMap);

        void onMessage(ByteString byteString, WritableMap writableMap);
    }

    public WebSocketModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        this.mWebSocketConnections = new ConcurrentHashMap();
        this.mContentHandlers = new ConcurrentHashMap();
        this.mCookieHandler = new ForwardingCookieHandler(reactApplicationContext);
    }

    private static void applyCustomBuilder(OkHttpClient.Builder builder) {
        CustomClientBuilder customClientBuilder2 = customClientBuilder;
        if (customClientBuilder2 != null) {
            customClientBuilder2.apply(builder);
        }
    }

    private String getCookie(String str) {
        try {
            List<String> list = this.mCookieHandler.get(new URI(getDefaultOrigin(str)), new HashMap()).get("Cookie");
            if (list != null && !list.isEmpty()) {
                return list.get(0);
            }
            return null;
        } catch (IOException | URISyntaxException unused) {
            throw new IllegalArgumentException("Unable to get cookie from " + str);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String getDefaultOrigin(java.lang.String r12) {
        /*
            java.lang.String r0 = ""
            java.net.URI r1 = new java.net.URI     // Catch: java.net.URISyntaxException -> Lbf
            r1.<init>(r12)     // Catch: java.net.URISyntaxException -> Lbf
            java.lang.String r2 = r1.getScheme()     // Catch: java.net.URISyntaxException -> Lbf
            int r3 = r2.hashCode()     // Catch: java.net.URISyntaxException -> Lbf
            r4 = 3804(0xedc, float:5.33E-42)
            java.lang.String r5 = "http"
            java.lang.String r6 = "https"
            r7 = -1
            r8 = 0
            r9 = 3
            r10 = 1
            r11 = 2
            if (r3 == r4) goto L46
            r4 = 118039(0x1cd17, float:1.65408E-40)
            if (r3 == r4) goto L3c
            r4 = 3213448(0x310888, float:4.503E-39)
            if (r3 == r4) goto L34
            r4 = 99617003(0x5f008eb, float:2.2572767E-35)
            if (r3 == r4) goto L2c
            goto L50
        L2c:
            boolean r2 = r2.equals(r6)     // Catch: java.net.URISyntaxException -> Lbf
            if (r2 == 0) goto L50
            r2 = r9
            goto L51
        L34:
            boolean r2 = r2.equals(r5)     // Catch: java.net.URISyntaxException -> Lbf
            if (r2 == 0) goto L50
            r2 = r11
            goto L51
        L3c:
            java.lang.String r3 = "wss"
            boolean r2 = r2.equals(r3)     // Catch: java.net.URISyntaxException -> Lbf
            if (r2 == 0) goto L50
            r2 = r8
            goto L51
        L46:
            java.lang.String r3 = "ws"
            boolean r2 = r2.equals(r3)     // Catch: java.net.URISyntaxException -> Lbf
            if (r2 == 0) goto L50
            r2 = r10
            goto L51
        L50:
            r2 = r7
        L51:
            if (r2 == 0) goto L7e
            if (r2 == r10) goto L6e
            if (r2 == r11) goto L5a
            if (r2 == r9) goto L5a
            goto L8d
        L5a:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.net.URISyntaxException -> Lbf
            r2.<init>()     // Catch: java.net.URISyntaxException -> Lbf
            r2.append(r0)     // Catch: java.net.URISyntaxException -> Lbf
            java.lang.String r0 = r1.getScheme()     // Catch: java.net.URISyntaxException -> Lbf
            r2.append(r0)     // Catch: java.net.URISyntaxException -> Lbf
            java.lang.String r0 = r2.toString()     // Catch: java.net.URISyntaxException -> Lbf
            goto L8d
        L6e:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.net.URISyntaxException -> Lbf
            r2.<init>()     // Catch: java.net.URISyntaxException -> Lbf
            r2.append(r0)     // Catch: java.net.URISyntaxException -> Lbf
            r2.append(r5)     // Catch: java.net.URISyntaxException -> Lbf
            java.lang.String r0 = r2.toString()     // Catch: java.net.URISyntaxException -> Lbf
            goto L8d
        L7e:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.net.URISyntaxException -> Lbf
            r2.<init>()     // Catch: java.net.URISyntaxException -> Lbf
            r2.append(r0)     // Catch: java.net.URISyntaxException -> Lbf
            r2.append(r6)     // Catch: java.net.URISyntaxException -> Lbf
            java.lang.String r0 = r2.toString()     // Catch: java.net.URISyntaxException -> Lbf
        L8d:
            int r2 = r1.getPort()     // Catch: java.net.URISyntaxException -> Lbf
            if (r2 == r7) goto Lae
            java.lang.String r2 = "%s://%s:%s"
            java.lang.Object[] r3 = new java.lang.Object[r9]     // Catch: java.net.URISyntaxException -> Lbf
            r3[r8] = r0     // Catch: java.net.URISyntaxException -> Lbf
            java.lang.String r0 = r1.getHost()     // Catch: java.net.URISyntaxException -> Lbf
            r3[r10] = r0     // Catch: java.net.URISyntaxException -> Lbf
            int r0 = r1.getPort()     // Catch: java.net.URISyntaxException -> Lbf
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch: java.net.URISyntaxException -> Lbf
            r3[r11] = r0     // Catch: java.net.URISyntaxException -> Lbf
            java.lang.String r12 = java.lang.String.format(r2, r3)     // Catch: java.net.URISyntaxException -> Lbf
            goto Lbe
        Lae:
            java.lang.String r2 = "%s://%s"
            java.lang.Object[] r3 = new java.lang.Object[r11]     // Catch: java.net.URISyntaxException -> Lbf
            r3[r8] = r0     // Catch: java.net.URISyntaxException -> Lbf
            java.lang.String r0 = r1.getHost()     // Catch: java.net.URISyntaxException -> Lbf
            r3[r10] = r0     // Catch: java.net.URISyntaxException -> Lbf
            java.lang.String r12 = java.lang.String.format(r2, r3)     // Catch: java.net.URISyntaxException -> Lbf
        Lbe:
            return r12
        Lbf:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Unable to set "
            r1.append(r2)
            r1.append(r12)
            java.lang.String r12 = " as default origin header"
            r1.append(r12)
            java.lang.String r12 = r1.toString()
            r0.<init>(r12)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.react.modules.websocket.WebSocketModule.getDefaultOrigin(java.lang.String):java.lang.String");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyWebSocketFailed(int i, String str) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putInt("id", i);
        writableMapCreateMap.putString(LCStatus.ATTR_MESSAGE, str);
        sendEvent("websocketFailed", writableMapCreateMap);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendEvent(String str, WritableMap writableMap) {
        ReactApplicationContext reactApplicationContext = getReactApplicationContext();
        if (reactApplicationContext.hasActiveReactInstance()) {
            reactApplicationContext.emitDeviceEvent(str, writableMap);
        }
    }

    public static void setCustomClientBuilder(CustomClientBuilder customClientBuilder2) {
        customClientBuilder = customClientBuilder2;
    }

    @Override // com.facebook.fbreact.specs.NativeWebSocketModuleSpec
    public void addListener(String str) {
    }

    @Override // com.facebook.fbreact.specs.NativeWebSocketModuleSpec
    public void close(double d, String str, double d2) {
        int i = (int) d2;
        WebSocket webSocket = this.mWebSocketConnections.get(Integer.valueOf(i));
        if (webSocket == null) {
            return;
        }
        try {
            webSocket.close((int) d, str);
            this.mWebSocketConnections.remove(Integer.valueOf(i));
            this.mContentHandlers.remove(Integer.valueOf(i));
        } catch (Exception e) {
            FLog.e(ReactConstants.TAG, "Could not close WebSocket connection for id " + i, e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00a3  */
    @Override // com.facebook.fbreact.specs.NativeWebSocketModuleSpec
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void connect(java.lang.String r10, com.facebook.react.bridge.ReadableArray r11, com.facebook.react.bridge.ReadableMap r12, double r13) {
        /*
            r9 = this;
            int r13 = (int) r13
            okhttp3.OkHttpClient$Builder r14 = new okhttp3.OkHttpClient$Builder
            r14.<init>()
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.SECONDS
            r1 = 10
            okhttp3.OkHttpClient$Builder r14 = r14.connectTimeout(r1, r0)
            okhttp3.OkHttpClient$Builder r14 = r14.writeTimeout(r1, r0)
            r0 = 0
            java.util.concurrent.TimeUnit r2 = java.util.concurrent.TimeUnit.MINUTES
            okhttp3.OkHttpClient$Builder r14 = r14.readTimeout(r0, r2)
            applyCustomBuilder(r14)
            okhttp3.OkHttpClient r14 = r14.build()
            okhttp3.Request$Builder r0 = new okhttp3.Request$Builder
            r0.<init>()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r13)
            okhttp3.Request$Builder r0 = r0.tag(r1)
            okhttp3.Request$Builder r0 = r0.url(r10)
            java.lang.String r1 = r9.getCookie(r10)
            if (r1 == 0) goto L3d
            java.lang.String r2 = "Cookie"
            r0.addHeader(r2, r1)
        L3d:
            java.lang.String r1 = "origin"
            r2 = 0
            r3 = 1
            if (r12 == 0) goto La3
            java.lang.String r4 = "headers"
            boolean r5 = r12.hasKey(r4)
            if (r5 == 0) goto La3
            com.facebook.react.bridge.ReadableType r5 = r12.getType(r4)
            com.facebook.react.bridge.ReadableType r6 = com.facebook.react.bridge.ReadableType.Map
            boolean r5 = r5.equals(r6)
            if (r5 == 0) goto La3
            com.facebook.react.bridge.ReadableMap r12 = r12.getMap(r4)
            com.facebook.react.bridge.ReadableMapKeySetIterator r4 = r12.keySetIterator()
            r5 = r2
        L60:
            boolean r6 = r4.hasNextKey()
            if (r6 == 0) goto La1
            java.lang.String r6 = r4.nextKey()
            com.facebook.react.bridge.ReadableType r7 = com.facebook.react.bridge.ReadableType.String
            com.facebook.react.bridge.ReadableType r8 = r12.getType(r6)
            boolean r7 = r7.equals(r8)
            if (r7 == 0) goto L85
            boolean r7 = r6.equalsIgnoreCase(r1)
            if (r7 == 0) goto L7d
            r5 = r3
        L7d:
            java.lang.String r7 = r12.getString(r6)
            r0.addHeader(r6, r7)
            goto L60
        L85:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            java.lang.String r8 = "Ignoring: requested "
            r7.append(r8)
            r7.append(r6)
            java.lang.String r6 = ", value not a string"
            r7.append(r6)
            java.lang.String r6 = r7.toString()
            java.lang.String r7 = "ReactNative"
            com.facebook.common.logging.FLog.w(r7, r6)
            goto L60
        La1:
            if (r5 != 0) goto Laa
        La3:
            java.lang.String r10 = getDefaultOrigin(r10)
            r0.addHeader(r1, r10)
        Laa:
            if (r11 == 0) goto Lf9
            int r10 = r11.size()
            if (r10 <= 0) goto Lf9
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r12 = ""
            r10.<init>(r12)
        Lb9:
            int r1 = r11.size()
            if (r2 >= r1) goto Lde
            java.lang.String r1 = r11.getString(r2)
            java.lang.String r1 = r1.trim()
            boolean r4 = r1.isEmpty()
            if (r4 != 0) goto Ldb
            java.lang.String r4 = ","
            boolean r5 = r1.contains(r4)
            if (r5 != 0) goto Ldb
            r10.append(r1)
            r10.append(r4)
        Ldb:
            int r2 = r2 + 1
            goto Lb9
        Lde:
            int r11 = r10.length()
            if (r11 <= 0) goto Lf9
            int r11 = r10.length()
            int r11 = r11 - r3
            int r1 = r10.length()
            r10.replace(r11, r1, r12)
            java.lang.String r11 = "Sec-WebSocket-Protocol"
            java.lang.String r10 = r10.toString()
            r0.addHeader(r11, r10)
        Lf9:
            okhttp3.Request r10 = r0.build()
            com.facebook.react.modules.websocket.WebSocketModule$1 r11 = new com.facebook.react.modules.websocket.WebSocketModule$1
            r11.<init>()
            r14.newWebSocket(r10, r11)
            okhttp3.Dispatcher r10 = r14.dispatcher()
            java.util.concurrent.ExecutorService r10 = r10.executorService()
            r10.shutdown()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.react.modules.websocket.WebSocketModule.connect(java.lang.String, com.facebook.react.bridge.ReadableArray, com.facebook.react.bridge.ReadableMap, double):void");
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule, com.facebook.react.turbomodule.core.interfaces.TurboModule
    public void invalidate() {
        Iterator<WebSocket> it = this.mWebSocketConnections.values().iterator();
        while (it.hasNext()) {
            it.next().close(1001, null);
        }
        this.mWebSocketConnections.clear();
        this.mContentHandlers.clear();
    }

    @Override // com.facebook.fbreact.specs.NativeWebSocketModuleSpec
    public void ping(double d) {
        int i = (int) d;
        WebSocket webSocket = this.mWebSocketConnections.get(Integer.valueOf(i));
        if (webSocket != null) {
            try {
                webSocket.send(ByteString.EMPTY);
                return;
            } catch (Exception e) {
                notifyWebSocketFailed(i, e.getMessage());
                return;
            }
        }
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putInt("id", i);
        writableMapCreateMap.putString(LCStatus.ATTR_MESSAGE, "client is null");
        sendEvent("websocketFailed", writableMapCreateMap);
        WritableMap writableMapCreateMap2 = Arguments.createMap();
        writableMapCreateMap2.putInt("id", i);
        writableMapCreateMap2.putInt("code", 0);
        writableMapCreateMap2.putString("reason", "client is null");
        sendEvent("websocketClosed", writableMapCreateMap2);
        this.mWebSocketConnections.remove(Integer.valueOf(i));
        this.mContentHandlers.remove(Integer.valueOf(i));
    }

    @Override // com.facebook.fbreact.specs.NativeWebSocketModuleSpec
    public void removeListeners(double d) {
    }

    @Override // com.facebook.fbreact.specs.NativeWebSocketModuleSpec
    public void send(String str, double d) {
        int i = (int) d;
        WebSocket webSocket = this.mWebSocketConnections.get(Integer.valueOf(i));
        if (webSocket != null) {
            try {
                webSocket.send(str);
                return;
            } catch (Exception e) {
                notifyWebSocketFailed(i, e.getMessage());
                return;
            }
        }
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putInt("id", i);
        writableMapCreateMap.putString(LCStatus.ATTR_MESSAGE, "client is null");
        sendEvent("websocketFailed", writableMapCreateMap);
        WritableMap writableMapCreateMap2 = Arguments.createMap();
        writableMapCreateMap2.putInt("id", i);
        writableMapCreateMap2.putInt("code", 0);
        writableMapCreateMap2.putString("reason", "client is null");
        sendEvent("websocketClosed", writableMapCreateMap2);
        this.mWebSocketConnections.remove(Integer.valueOf(i));
        this.mContentHandlers.remove(Integer.valueOf(i));
    }

    @Override // com.facebook.fbreact.specs.NativeWebSocketModuleSpec
    public void sendBinary(String str, double d) {
        int i = (int) d;
        WebSocket webSocket = this.mWebSocketConnections.get(Integer.valueOf(i));
        if (webSocket != null) {
            try {
                webSocket.send(ByteString.decodeBase64(str));
                return;
            } catch (Exception e) {
                notifyWebSocketFailed(i, e.getMessage());
                return;
            }
        }
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putInt("id", i);
        writableMapCreateMap.putString(LCStatus.ATTR_MESSAGE, "client is null");
        sendEvent("websocketFailed", writableMapCreateMap);
        WritableMap writableMapCreateMap2 = Arguments.createMap();
        writableMapCreateMap2.putInt("id", i);
        writableMapCreateMap2.putInt("code", 0);
        writableMapCreateMap2.putString("reason", "client is null");
        sendEvent("websocketClosed", writableMapCreateMap2);
        this.mWebSocketConnections.remove(Integer.valueOf(i));
        this.mContentHandlers.remove(Integer.valueOf(i));
    }

    public void setContentHandler(int i, ContentHandler contentHandler) {
        if (contentHandler != null) {
            this.mContentHandlers.put(Integer.valueOf(i), contentHandler);
        } else {
            this.mContentHandlers.remove(Integer.valueOf(i));
        }
    }

    public void sendBinary(ByteString byteString, int i) {
        WebSocket webSocket = this.mWebSocketConnections.get(Integer.valueOf(i));
        if (webSocket == null) {
            WritableMap writableMapCreateMap = Arguments.createMap();
            writableMapCreateMap.putInt("id", i);
            writableMapCreateMap.putString(LCStatus.ATTR_MESSAGE, "client is null");
            sendEvent("websocketFailed", writableMapCreateMap);
            WritableMap writableMapCreateMap2 = Arguments.createMap();
            writableMapCreateMap2.putInt("id", i);
            writableMapCreateMap2.putInt("code", 0);
            writableMapCreateMap2.putString("reason", "client is null");
            sendEvent("websocketClosed", writableMapCreateMap2);
            this.mWebSocketConnections.remove(Integer.valueOf(i));
            this.mContentHandlers.remove(Integer.valueOf(i));
            return;
        }
        try {
            webSocket.send(byteString);
        } catch (Exception e) {
            notifyWebSocketFailed(i, e.getMessage());
        }
    }
}
