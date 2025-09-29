package defpackage;

import android.content.Context;
import cn.leancloud.ops.BaseOperation;
import com.chaquo.python.PyObject;
import com.chaquo.python.Python;
import com.chaquo.python.android.AndroidPlatform;
import java.io.File;
import java.io.IOException;
import kotlin.jvm.functions.Function2;

/* loaded from: classes2.dex */
public final class gj1 {
    public static final gj1 a = new gj1();

    public final void a(String str, String str2, String str3, String str4, Function2 function2, Context context, String str5, String str6) throws IOException {
        File file;
        rt0.f(str, "module");
        rt0.f(str2, BaseOperation.KEY_HTTP_METHOD);
        rt0.f(str3, "key");
        rt0.f(str4, "text");
        rt0.f(function2, "callback");
        rt0.f(context, "context");
        rt0.f(str5, "tts");
        rt0.f(str6, "mediaPath");
        if (str6.length() > 0) {
            file = new File(str6);
            String parent = file.getParent();
            File file2 = parent != null ? new File(parent) : null;
            Boolean boolValueOf = file2 != null ? Boolean.valueOf(file2.exists()) : null;
            rt0.c(boolValueOf);
            if (!boolValueOf.booleanValue()) {
                file2.mkdirs();
            }
            if (!file.exists()) {
                file.createNewFile();
            }
        } else {
            file = new File(context.getCacheDir(), "audios.wav");
            if (!file.exists()) {
                file.createNewFile();
            }
        }
        if (!Python.isStarted()) {
            Python.start(new AndroidPlatform(context));
        }
        Python python = Python.getInstance();
        rt0.e(python, "getInstance(...)");
        PyObject module = python.getModule(str);
        rt0.e(module, "getModule(...)");
        PyObject pyObjectCallAttr = module.callAttr(str2, str3, str4, str5, file.getAbsoluteFile().toString());
        rt0.c(pyObjectCallAttr);
        String absolutePath = file.getAbsolutePath();
        rt0.e(absolutePath, "getAbsolutePath(...)");
        function2.invoke(pyObjectCallAttr, absolutePath);
    }
}
