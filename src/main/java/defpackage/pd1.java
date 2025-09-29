package defpackage;

import com.cofbro.hymvvmutils.base.BaseResponse;
import com.cofbro.hymvvmutils.base.DataState;
import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;
import kotlin.jvm.functions.Function1;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;

/* loaded from: classes.dex */
public final class pd1 {
    public static final pd1 a = new pd1();
    public static final OkHttpClient b;
    public static final OkHttpClient c;

    public static final class a implements Callback {
        public final /* synthetic */ Function1 a;
        public final /* synthetic */ Function1 b;

        public a(Function1 function1, Function1 function12) {
            this.a = function1;
            this.b = function12;
        }

        @Override // okhttp3.Callback
        public void onFailure(Call call, IOException iOException) {
            rt0.f(call, n72.a("lFiYww==\n", "9zn0r0WZis4=\n"));
            rt0.f(iOException, n72.a("eg==\n", "HwAcWPxGTkQ=\n"));
            this.a.invoke(String.valueOf(iOException.getMessage()));
        }

        @Override // okhttp3.Callback
        public void onResponse(Call call, Response response) {
            rt0.f(call, n72.a("wGuJyA==\n", "owrlpKLWaQ0=\n"));
            rt0.f(response, n72.a("5FqzGX3FxiQ=\n", "lj/AaRKrtUE=\n"));
            this.b.invoke(response);
        }
    }

    static {
        OkHttpClient.Builder builderNewBuilder = new OkHttpClient().newBuilder();
        builderNewBuilder.addNetworkInterceptor(new o70());
        b = builderNewBuilder.build();
        c = new OkHttpClient().newBuilder().build();
    }

    public static /* synthetic */ Request b(pd1 pd1Var, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0 && (str2 = (String) hh.a.d().get(n72.a("h2hqo02Xkw==\n", "5AcFyCTy4Gc=\n"))) == null) {
            str2 = "";
        }
        return pd1Var.a(str, str2);
    }

    public final Request a(String str, String str2) {
        rt0.f(str, n72.a("yVO2\n", "vCHa3qW15Wo=\n"));
        rt0.f(str2, n72.a("RNMA3/Lekw==\n", "J7xvtJu74Cw=\n"));
        return new Request.Builder().url(str).addHeader(n72.a("Y2v6eQlWvdRDZv5pGEX1\n", "IgiZHHkikJg=\n"), n72.a("9HRs58l+HDrNUnrelSFDN/R0bOfJfhs6zVJ63pUgQS4=\n", "jhxBr6gQbxc=\n")).addHeader(n72.a("TY78wJtA\n", "LuGTq/Il4Fs=\n"), str2).addHeader(n72.a("WtfWl8bxEBJ119qW3+ta\n", "G7S18raFPVc=\n"), n72.a("kDrJuQkpvNE=\n", "+V6s131AyKg=\n")).addHeader(n72.a("RNbKOwVAjYp/0Q==\n", "EaWvSSgB6u8=\n"), n72.a("IY+v0dRkx8lZzuWYkGH2jgOOsIOYS/azTImF0Ndmw8Yjs/WJjFeUuV3AudHTbYarDYP19+so/s9M\noaXI1G3xgw6rvMyXPpbTQtH7iY0ojq0ktJj0lCjKjweF9f/da82JRcCY19phyoND0eD9iTyexg+P\nuJbLe9SDDYSwypZLzocDuLzW31vSkwiZ+vvQacm+BY6y68x9wp8z04qMljD5jwOTisjQZ8iDM9Ll\niog5lNZZ0ueKiFeT0EzIlfPZZM+LCI+nkec5lNFU1+SAjj2S3ljV5I2PP5TSVA==\n", "bODVuLgIpuY=\n")).build();
    }

    public final Request c(String str) {
        rt0.f(str, n72.a("/9DB\n", "iqKt2f9L6iE=\n"));
        String str2 = (String) hh.a.d().get(n72.a("2NZt9vkyCQ==\n", "u7kCnZBXem0=\n"));
        if (str2 == null) {
            str2 = "";
        }
        return new Request.Builder().url(str).addHeader(n72.a("NzrfBghB\n", "VFWwbWEkLak=\n"), str2).addHeader(n72.a("QGjpPgSQcCVvaOU/HYo6\n", "AQuKW3TkXWA=\n"), n72.a("RyXtOFi05Pw=\n", "LkGIVizdkIU=\n")).addHeader(n72.a("v0slKA==\n", "1yRWXN3v+fE=\n"), n72.a("tSkv6hmOxUuiN2LjFoDTQ79+L+gYgg==\n", "0RkBi3fvqyo=\n")).addHeader(n72.a("/GgM0HkW6A==\n", "jg1qtQtzmr8=\n"), n72.a("CvRQN7GqYPgP70sk874svwPvXC6s92G0De0LKq3/LPoD7ldor/8gtFCvUyiw+2CzDfdLNamvLLgX\n8lcii/Ry5VC4HHbwqXbiRONIJrHjBrNfthd+96h84lGmRzerrX7uVbYdcfKkevEV71Ysi/Ry5Fa1\nHX/1o3/xA+5XMKfiBrNftRZ+9aZ+5FumVzOj/iu2EORhKaGtLeRQs0Im96R85lTiRnH19Sy1B7EW\nJqSmeLIEt0d18aJpsgzjGXb7pHeyUuRGdvGgfrVT4UAk9qd/71PhFnb69SrjWrQS\n", "YoAkR8KQT9c=\n")).addHeader(n72.a("lkAfQ2ArmnKE\n", "5SV8bgNDtwc=\n"), n72.a("gZy2xN/SfsHO/eXAjZ0mhpH98paS8XjAi57k9MLeedCB5KiLko0jlo///PvZ3GXb0LC4wpD6c9PG\n/eXAjZ0mhpH9\n", "o9/etrC/F7Q=\n")).addHeader(n72.a("u1Kc+w+rW2ygGoy/Has=\n", "yDf/1mnOLw8=\n"), n72.a("VhqtCezHmEBCEq4=\n", "JXvAbMGo6ik=\n")).addHeader(n72.a("BNGNBq4qljEfmYNErCo=\n", "d7TuK8hP4lI=\n"), n72.a("DeLv/yi2xjQ=\n", "Y4OZlk/XslE=\n")).addHeader(n72.a("XKGZkNmgLgNH6Y/O2rc=\n", "L8T6vb/FWmA=\n"), n72.a("m8Q=\n", "pPUUX+Rp4LE=\n")).addHeader(n72.a("PRT63922xH4mXP2XyKc=\n", "TnGZ8rvTsB0=\n"), n72.a("LrKaTCkCw64=\n", "St35OURnrdo=\n")).addHeader(n72.a("Nk0W/zRCHcY=\n", "UiJ1ilknc7I=\n"), n72.a("lE9bjIkyC5fVVkv/6Sc=\n", "7id2z8cecf8=\n")).addHeader(n72.a("6af1mgpahvD+seuL\n", "qsib7m808t0=\n"), n72.a("2NeKnwwHJlHQyJTcCgczQM2KiYcXASZI\n", "uaf682VkRyU=\n")).addHeader(n72.a("scxP1umM8z682V7R4A==\n", "0q0svoyhkFE=\n"), n72.a("1EEXGlk4S7+J\n", "uSBvNzhfLoI=\n")).addHeader(n72.a("TFvugQylCw==\n", "Pj6I5H7AeUI=\n"), n72.a("33MSVWVN6SzaaAlGJ1mla9ZoHkx4EOhg2GpJSHkYpS7WaRUKYxKiasNoFFBmG6li0ygUQHcT+WzV\nbQNGYj6iPtIyA0B1EvY20zNVFC4W9TuDY1UVd0LzNo9lBUR3T/E3kWEPSXM4tGr5ZgtAK0b0MJlj\nCUZu\n", "twdmJRZ3xgM=\n")).addHeader(n72.a("BvTtWeBQ\n", "aYaEPok+OAw=\n"), n72.a("xuCWYSdOTU7D+41yZVoBCc/7mng6E0wCwfk=\n", "rpTiEVR0YmE=\n")).addHeader(n72.a("OreZNnLE\n", "W9T6UwKw7PM=\n"), n72.a("dhyVFM0/teluVYwQkjuo52MNhA+MeLnsdhSBS5o6rahjCZ0MizSg8GsWg0+aOq2/c0TdTtt7qOlj\nHohPgyGo4i4QgAGFMu7zZxudTIs6oONnVowQjDDtri1T1hHfZ++8LhidEI4+ouV2EIIOzSSo42wc\niU2HL6LsYxeKBdkh/OYxQpxd0nn2\n", "AnntYOJXwYQ=\n")).addHeader(n72.a("skAqew==\n", "+i9ZD5N14eA=\n"), n72.a("HCX3i9gHGEUQJeCBh05VTh4n\n", "cUqY6Okpey0=\n")).addHeader(n72.a("VKQ/uhOrnC1vow==\n", "AddayD7q+0g=\n"), n72.a("Y60AYy+KmcUb7Eoqa7GRhEqtDXljqKzKH/JUOnjGr4NA9E4xY57O3gfiO3ozip29S6AxYzfJzdkZ\n7Ek8Y86zonqPNiZjipGBS+I9byCNl8MOgRJ4LIudxR/zTSRzyMjEHuIpayWHioMB90k9bdXOymum\nHSVy18/EHuxIOnfT1twe\n", "LsJ6CkPm+Oo=\n")).build();
    }

    public final Request d(String str) {
        rt0.f(str, n72.a("St1V\n", "P685AzkNfWg=\n"));
        return new Request.Builder().url(str).addHeader(n72.a("0wsGouZSgpLzBgKy90HK\n", "kmhlx5Ymr94=\n"), n72.a("StAf0/qn0MBz9gnqpviPzUrQH9P6p9fAc/YJ6qb5jdQ=\n", "MLgym5vJo+0=\n")).addHeader(n72.a("3ExPOZbGVQ==\n", "jikpXOSjJ1c=\n"), n72.a("1yZWRgQTfMzSPU1VRgRhzdw6Q1kPQD2EkTFNW1hfOpDWJg1fGV02kd4xVl8YR2yQgjMXD0YaNoaK\nYBMDQB5ngoxiEVdHHDba3GsRA09PZdOM\n", "v1IiNncpU+M=\n")).addHeader(n72.a("jnZRcfGnly68Pn8z0KbWHg==\n", "3RMyXLLPuns=\n"), n72.a("Ff4=\n", "Ks7oDDY9fqA=\n")).addHeader(n72.a("RrJT8ZOMoQ90+g==\n", "Fdcw3NDkjFo=\n"), n72.a("AwT2xVMYwA==\n", "VG2YoTxvs9g=\n")).addHeader(n72.a("Xvoi0TQy6qFlshKVBjI=\n", "DZ9B/HJXnsI=\n"), n72.a("GFRr5FNHfn0MXGg=\n", "azUGgX4oDBQ=\n")).addHeader(n72.a("xm2Q1vuRCh0=\n", "qAzmv5zwfng=\n"), n72.a("1SgCAiMkZKHuYCxAASQ=\n", "hk1hL2VBEMI=\n")).addHeader(n72.a("IPDR27SEYSAbuOeFl5M=\n", "c5Wy9vLhFUM=\n"), n72.a("SXg=\n", "dknJihXsp7I=\n")).addHeader(n72.a("X0dkOVlYngBt\n", "DCIHFBows1U=\n"), n72.a("KiKz2KANW1IFP7PSqUpAZ1Bv7Y77SlcxTwOzy/cpRlMfLLLb7lMNLE91/pPsSjh5HyKx1rkFWSob\ncP6O/V8=\n", "bU3cv8xoexE=\n")).addHeader(n72.a("kQFNWMw+\n", "0GIuPbxK0Yg=\n"), n72.a("sjjNY3e+KD2qcdRnKLo1M6cp3Hg2+SQ4sjDZPCC7MHynLcV7MbU9JK8y2zgguzBrt2CFOWH6NT2n\nOtA4OaA1Nuo02HY/s3Mnoz/FOzG7PTejctRnNrFweul3jmZl5nJo6jzFZzS/PzGyNNp5d6U1N6g4\n0To9rj84pzPScmOgYTL1ZsQqaPhr\n", "xl21F1jWXFA=\n")).addHeader(n72.a("f7p6uUFiwytEvQ==\n", "Kskfy2wjpE4=\n"), n72.a("5oFZs4gybPOewBP6zAlkss+BVKnEEFn8mt4N6t9+WrXF2BfhxCY76ILOYqqUMmiLzoxos5BxOO+c\nwBDsxHZGlP+jb/bEMmS3zs5kv4c1YvWLrUuoizNo85rfFPTUcD3ym85wu4I/f7WE2xDtym07/O6K\nRPXVbzrym8AR6tBrI+qb\n", "q+4j2uReDdw=\n")).build();
    }

    public final Request e(String str) {
        rt0.f(str, n72.a("4wXj\n", "lnePyhhvXIk=\n"));
        Request.Builder builderAddHeader = new Request.Builder().url(str).addHeader(n72.a("61BalazRuJPLXV6FvcLw\n", "qjM58Nylld8=\n"), n72.a("1iG63/VVp8bvB6zmqQr4y9Yhut/1VaDG7wes5qkL+tI=\n", "rEmXl5Q71Os=\n"));
        String strA = n72.a("SPUQj9JC\n", "K5p/5LsntZQ=\n");
        String str2 = (String) hh.a.d().get(n72.a("er2a88VNgQ==\n", "GdL1mKwo8mQ=\n"));
        if (str2 == null) {
            str2 = "";
        }
        return builderAddHeader.addHeader(strA, str2).addHeader(n72.a("Yyk4Y97MR/tRYRYh/80Gyw==\n", "MExbTp2kaq4=\n"), n72.a("0Bc=\n", "7yeFXdojftY=\n")).addHeader(n72.a("6/uTfV37ghjZsw==\n", "uJ7wUB6Tr00=\n"), n72.a("Khl79KR1kA==\n", "fXAVkMsC4xY=\n")).addHeader(n72.a("XatAg3mLLztm43DHS4s=\n", "Ds4jrj/uW1g=\n"), n72.a("Ceyivdok4n0d5KE=\n", "eo3P2PdLkBQ=\n")).addHeader(n72.a("BWzo0ftcO2o=\n", "aw2euJw9Tw8=\n"), n72.a("sR/tmsfJLHWKV8PY5ck=\n", "4nqOt4GsWBY=\n")).addHeader(n72.a("lIES061kYPSvySSNjnM=\n", "x+Rx/usBFJc=\n"), n72.a("kqM=\n", "rZKmFJ7BE/o=\n")).addHeader(n72.a("WpkYsrvc5m91mRSzosas\n", "G/p718uoyyo=\n"), n72.a("YgMlx5gLiZw=\n", "C2dAqexi/eU=\n")).addHeader(n72.a("UXVz3wXdF1lj\n", "AhAQ8ka1Ogw=\n"), n72.a("Kg59TXnTWrcFE31HcJRBglBDIxsilFbUTy99Xi73R7YfAHxON40MyU9ZMAY1lDmcHw5/Q2DbWM8b\nXDAbJIE=\n", "bWESKhW2evQ=\n")).addHeader(n72.a("tvhRTRlj\n", "95syKGkXy4c=\n"), n72.a("vOtvExgsLB+konYXRygxEan6fghZayAavON7TE8pNF6p/mcLXic5BqHheUhPKTRJubMnSQ5oMR+p\n6XJIVjIxFOTnegZQIXcFrexnS14pORWtoXYXWSN0WOekLBYKdHZK5O9nF1stOxO853gJGDcxFabr\nc0pSPDsaqeBwAgwyZRD7tWZaB2pv\n", "yI4XZzdEWHI=\n")).addHeader(n72.a("D7pLwXHCqyk0vQ==\n", "Wskus1yDzEw=\n"), n72.a("W3avv7kd1j8jN+X2/SbefnJ2oqX1P+MwJyn75u5R4Hl4L+Ht9QmBJD85lKalHdJHc3uev6FegiMh\nN+bg9Vn8WEJUmfr1Hd57czmSs7Ya2Dk2Wr2kuhzSPyco4vjlX4c+JjmGt7MQxXk5LObh+0KBMFN9\nsvnkQIA+Jjfn5uFEmSYm\n", "FhnV1tVxtxA=\n")).build();
    }

    public final BaseResponse f(String str, File file) {
        rt0.f(str, n72.a("t2Nb\n", "whE3LNAWvmQ=\n"));
        rt0.f(file, n72.a("efCAwQ==\n", "H5nspMUzmXc=\n"));
        hh hhVar = hh.a;
        String str2 = (String) hhVar.d().get(n72.a("D/le4GAW4g==\n", "bJYxiwlzkWM=\n"));
        if (str2 == null) {
            str2 = "";
        }
        String str3 = (String) hhVar.d().get(n72.a("BZD2\n", "cPmScoiXej8=\n"));
        Call callNewCall = b.newCall(new Request.Builder().url(str).addHeader(n72.a("jemfADEFsw2i6ZMBKB/5\n", "zIr8ZUFxnkg=\n"), n72.a("tlziuLHX0hE=\n", "3ziH1sW+pmg=\n")).addHeader(n72.a("qEcl0sDHcAaISiHC0dQ4\n", "6SRGt7CzXUo=\n"), n72.a("FqCrms5GItMvhr2jkhl93hagq5rORiXTL4a9o5IYf8c=\n", "bMiG0q8oUf4=\n")).addHeader(n72.a("LkXN1mV+\n", "TSqivQwbueM=\n"), str2).addHeader(n72.a("dQbVw29ggCdOAQ==\n", "IHWwsUIh50I=\n"), n72.a("IWvgUMxI+d9ZKqoZiE3ImANq/wKAZ8ilTG3KUc9K/dAjV7oIlHuqr10k9lDLQbi9DWe6dvMEwNlM\nRepJzEHPlQ5P802PEqjFQjW0CJUEsLskUNd1jAT0mQdhun7FR/OfRSTXVsJN9JVDNa98kRCg0A9r\n9xfTV+qVDWD/S45n8JEDXPNXx3fshQh9tXrIRfeoBWr9atRR/IkzN8UNjhzHmQN3xUnIS/aVMzaq\nC5AVqsBZNqgLkHutxkws2nLBSPGdCGvoEP8VqsdUM6sBlhGsyFgxqwyXE6rEVA==\n", "bASaOaAkmPA=\n")).post(new MultipartBody.Builder(null, 1, null).setType(MultipartBody.FORM).addFormDataPart(n72.a("ySXluw==\n", "r0yJ3hWckIg=\n"), file.getName(), RequestBody.Companion.create(MediaType.Companion.parse(n72.a("UJWhqnSQM8BJz6uxb41/1lyUrA==\n", "PeDN3h3gUrI=\n")), file)).addFormDataPart(n72.a("LskzWw==\n", "XrxaP6hqY8o=\n"), str3 != null ? str3 : "").build()).build());
        BaseResponse baseResponse = new BaseResponse(0, null, null, null, null, 31, null);
        baseResponse.setDataState(DataState.STATE_INITIALIZE);
        baseResponse.setData(callNewCall.execute());
        return baseResponse;
    }

    public final BaseResponse g(String str, String str2) {
        rt0.f(str, n72.a("kyL1\n", "5lCZlXlzF1E=\n"));
        rt0.f(str2, n72.a("5w5quA==\n", "k2sSzLrycs0=\n"));
        String str3 = (String) hh.a.d().get(n72.a("urEK7+/uug==\n", "2d5lhIaLya8=\n"));
        if (str3 == null) {
            str3 = "";
        }
        Charset charsetDefaultCharset = Charset.defaultCharset();
        rt0.e(charsetDefaultCharset, n72.a("t4v1i9pKWP27j+GZylIEkP3Aug==\n", "0+6T6q8mLL4=\n"));
        byte[] bytes = str2.getBytes(charsetDefaultCharset);
        rt0.e(bytes, n72.a("2K+GoTEOgMmX5NzNYQ==\n", "v8ry40h65bo=\n"));
        String strValueOf = String.valueOf(bytes.length);
        Call callNewCall = b.newCall(new Request.Builder().url(str).addHeader(n72.a("/7FR/awP\n", "nN4+lsVq5Xc=\n"), str3).addHeader(n72.a("I7hc25encU4MuFDajr07\n", "Yts/vufTXAs=\n"), n72.a("TRYRS9pEt94=\n", "JHJ0Ja4tw6c=\n")).addHeader(n72.a("Bfw8vnyYMmAS6iKv\n", "RpNSyhn2Rk0=\n"), n72.a("E4tD5gbjPmkblF2lF60oagXWVeUd7XJoAJdW5AzvO3gW\n", "cvszim+AXx0=\n")).addHeader(n72.a("pAMZ18XhCsyrCRnE1Oc=\n", "52x3o6CPfuE=\n"), strValueOf).addHeader(n72.a("oH+Zbg==\n", "6BDqGiueMls=\n"), n72.a("ES3fXmgPkvgdLchUN0bf8xMv\n", "fEKwPVkh8ZA=\n")).addHeader(n72.a("aD8/x6RIJddTOA==\n", "PUxatYkJQrI=\n"), n72.a("WBjgpSNS4VcgWarsZ2npFnEY7b9vcNRYJEe0/HQe1xF7Qa73b0a2TDxX27w/UuUvcBXRpTsRtUsi\nWan6bxbLMEE61uBvUukTcFfdqSxV71E1NPK+IFPlVyRGreJ/ELBWJVfJrSlf8hE6Qqn7YQ22WFAT\n/eN+D7dWJVmo/HsLrk4l\n", "FXeazE8+gHg=\n")).post(RequestBody.Companion.create(MediaType.Companion.parse(n72.a("SELUGK36FI1IUMZXsOwIihcb\n", "OiOjI42ZfOw=\n")), str2)).build());
        BaseResponse baseResponse = new BaseResponse(0, null, null, null, null, 31, null);
        baseResponse.setDataState(DataState.STATE_INITIALIZE);
        baseResponse.setData(callNewCall.execute());
        return baseResponse;
    }

    public final BaseResponse h(String str, File file) {
        rt0.f(str, n72.a("Zh5p\n", "E2wFX+P1AnI=\n"));
        rt0.f(file, n72.a("xiDzWg==\n", "oEmfP2RQ3e4=\n"));
        hh hhVar = hh.a;
        String str2 = (String) hhVar.d().get(n72.a("jc0QrmswCQ==\n", "7qJ/xQJVevg=\n"));
        if (str2 == null) {
            str2 = "";
        }
        MultipartBody.Builder builderAddFormDataPart = new MultipartBody.Builder(null, 1, null).setType(MultipartBody.FORM).addFormDataPart(n72.a("j4c=\n", "5uOKf+9/aOo=\n"), n72.a("fksFtx4cBJoZ\n", "KR5a8VdQQcU=\n"));
        String strA = n72.a("owmw2Q==\n", "zWjdvKN8iOM=\n");
        String name = file.getName();
        rt0.e(name, n72.a("OnM3o4ITE7xzOG3E\n", "XRZD7eN+dpQ=\n"));
        Call callNewCall = b.newCall(new Request.Builder().url(str).addHeader(n72.a("gd20OIAc\n", "4rLbU+l5AeI=\n"), str2).addHeader(n72.a("P025RXfGfO4QTbVEbtw2\n", "fi7aIAeyUas=\n"), n72.a("eWldWES0YBs=\n", "EA04NjDdFGI=\n")).addHeader(n72.a("21l7/g==\n", "kzYIioiKRBM=\n"), n72.a("GL3QsbE/TaAas9v//SRO4ha63r3kI1OrW7HQvw==\n", "ddK/0pxKPcw=\n")).addHeader(n72.a("nnUqGh7vMk6lcg==\n", "ywZPaDOuVSs=\n"), n72.a("DSU5hoKpn3t1ZHPPxpKXOiQlNJzOi6p0cXpt39XlqT0ufHfUzr3IYGlqAp+eqZsDJSgIhprqy2d3\nZHDZzu21HBQHD8POqZc/JWoEio2ukX1gCSudgaibe3F7dMHe6856cGoQjoikjD1vf3DYwPbIdAUu\nJMDf9Ml6cGRx39rw0GJw\n", "QEpD7+7F/lQ=\n")).post(builderAddFormDataPart.addFormDataPart(strA, name).addFormDataPart(n72.a("W0in3w==\n", "KCHdune35VQ=\n"), String.valueOf(ie0.a(file).length)).addFormDataPart(n72.a("Efhfknfgh7Ub8EmCfu6XuQ==\n", "fZks5jqP49w=\n"), n72.a("xhDd\n", "lUWTNKc7n5M=\n")).addFormDataPart(n72.a("N7j+RZQc\n", "QsiYLPh5fOM=\n"), file.getName(), RequestBody.Companion.create(MediaType.Companion.parse(n72.a("ggzRcpAKPeiF\n", "5GOjH71uXJw=\n")), file)).build()).build());
        BaseResponse baseResponse = new BaseResponse(0, null, null, null, null, 31, null);
        baseResponse.setDataState(DataState.STATE_INITIALIZE);
        baseResponse.setData(callNewCall.execute());
        return baseResponse;
    }

    public final BaseResponse i(String str, String str2) {
        rt0.f(str, n72.a("nlvDJPghW4KSUw==\n", "/DSnXatVKes=\n"));
        rt0.f(str2, n72.a("PC1Z\n", "SV81eUjZG6o=\n"));
        Call callNewCall = b.newCall(new Request.Builder().url(str2).post(RequestBody.Companion.create(MediaType.Companion.parse(n72.a("yJwfstJWDpfAgwHxwxgYlN7BCbHJWEKW24AKsNhaC4bN10+901QdkMyYUqvPU0Lb\n", "qexv3rs1b+M=\n")), str)).build());
        BaseResponse baseResponse = new BaseResponse(0, null, null, null, null, 31, null);
        baseResponse.setDataState(DataState.STATE_INITIALIZE);
        baseResponse.setData(callNewCall.execute());
        return baseResponse;
    }

    public final BaseResponse j(Request request) {
        rt0.f(request, n72.a("1nk5ZTv5FVrEYDVzIQ==\n", "tRVQAFWNRz8=\n"));
        Call callNewCall = b.newCall(request);
        BaseResponse baseResponse = new BaseResponse(0, null, null, null, null, 31, null);
        baseResponse.setDataState(DataState.STATE_INITIALIZE);
        baseResponse.setData(callNewCall.execute());
        return baseResponse;
    }

    public final void k(Request request, Function1 function1, Function1 function12) {
        rt0.f(request, n72.a("8Lm7VZqhRNPioLdDgA==\n", "k9XSMPTVFrY=\n"));
        rt0.f(function1, n72.a("lQWPCDaj/XOJ\n", "+mvcfVXAmAA=\n"));
        rt0.f(function12, n72.a("AHUNwAFZZeoK\n", "bxtLoWg1EJg=\n"));
        b.newCall(request).enqueue(new a(function12, function1));
    }

    public final BaseResponse l(Request request) {
        rt0.f(request, n72.a("iFraYiUSIPKaQ9Z0Pw==\n", "6zazB0tmcpc=\n"));
        Call callNewCall = c.newCall(request);
        BaseResponse baseResponse = new BaseResponse(0, null, null, null, null, 31, null);
        baseResponse.setDataState(DataState.STATE_INITIALIZE);
        baseResponse.setData(callNewCall.execute());
        return baseResponse;
    }
}
