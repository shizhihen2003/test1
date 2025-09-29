package defpackage;

import cn.leancloud.LCException;
import java.io.File;
import java.io.StringWriter;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;
import java.net.UnknownHostException;
import java.nio.charset.Charset;
import java.text.SimpleDateFormat;
import java.util.Currency;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.UUID;
import java.util.regex.Pattern;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import org.w3c.dom.Node;

/* loaded from: classes.dex */
public class mb1 implements zf1, vf1 {
    public static Method c;
    public static final mb1 b = new mb1();
    public static boolean d = false;
    public static boolean a = "true".equals(pn0.g("fastjson.deserializer.fileRelativePathSupport"));

    public static String e(Node node) throws TransformerException {
        try {
            Transformer transformerNewTransformer = TransformerFactory.newInstance().newTransformer();
            DOMSource dOMSource = new DOMSource(node);
            StringWriter stringWriter = new StringWriter();
            transformerNewTransformer.transform(dOMSource, new StreamResult(stringWriter));
            return stringWriter.toString();
        } catch (TransformerException e) {
            throw new ou0("xml node to string error", e);
        }
    }

    @Override // defpackage.zf1
    public void a(ev0 ev0Var, Object obj, Object obj2, Type type, int i) throws TransformerException {
        String strE;
        c22 c22Var = ev0Var.k;
        if (obj == null) {
            c22Var.D();
            return;
        }
        Class<?> cls = obj.getClass();
        if (cls == SimpleDateFormat.class) {
            strE = ((SimpleDateFormat) obj).toPattern();
            if (c22Var.i(d22.WriteClassName) && obj.getClass() != type) {
                c22Var.write(123);
                c22Var.o(ju0.c);
                ev0Var.y(obj.getClass().getName());
                c22Var.t(',', "val", strE);
                c22Var.write(LCException.INVALID_EMAIL_ADDRESS);
                return;
            }
        } else if (cls == Class.class) {
            strE = ((Class) obj).getName();
        } else {
            if (cls == InetSocketAddress.class) {
                InetSocketAddress inetSocketAddress = (InetSocketAddress) obj;
                InetAddress address = inetSocketAddress.getAddress();
                c22Var.write(123);
                if (address != null) {
                    c22Var.o("address");
                    ev0Var.x(address);
                    c22Var.write(44);
                }
                c22Var.o("port");
                c22Var.A(inetSocketAddress.getPort());
                c22Var.write(LCException.INVALID_EMAIL_ADDRESS);
                return;
            }
            if (obj instanceof File) {
                strE = ((File) obj).getPath();
            } else if (obj instanceof InetAddress) {
                strE = ((InetAddress) obj).getHostAddress();
            } else if (obj instanceof TimeZone) {
                strE = ((TimeZone) obj).getID();
            } else if (obj instanceof Currency) {
                strE = ((Currency) obj).getCurrencyCode();
            } else {
                if (obj instanceof fv0) {
                    ((fv0) obj).d(c22Var);
                    return;
                }
                if (obj instanceof Iterator) {
                    f(ev0Var, c22Var, (Iterator) obj);
                    return;
                }
                if (obj instanceof Iterable) {
                    f(ev0Var, c22Var, ((Iterable) obj).iterator());
                    return;
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    Object key = entry.getKey();
                    Object value = entry.getValue();
                    if (key instanceof String) {
                        String str = (String) key;
                        if (value instanceof String) {
                            c22Var.v('{', str, (String) value);
                        } else {
                            c22Var.write(123);
                            c22Var.o(str);
                            ev0Var.x(value);
                        }
                    } else {
                        c22Var.write(123);
                        ev0Var.x(key);
                        c22Var.write(58);
                        ev0Var.x(value);
                    }
                    c22Var.write(LCException.INVALID_EMAIL_ADDRESS);
                    return;
                }
                if (obj.getClass().getName().equals("net.sf.json.JSONNull")) {
                    c22Var.D();
                    return;
                } else {
                    if (!(obj instanceof Node)) {
                        throw new ou0("not support class : " + cls);
                    }
                    strE = e((Node) obj);
                }
            }
        }
        c22Var.G(strE);
    }

    @Override // defpackage.vf1
    public Object b(r00 r00Var, Type type, Object obj) {
        Object objU;
        String str;
        qu0 qu0Var = r00Var.f;
        InetAddress inetAddress = null;
        int i = 0;
        if (type != InetSocketAddress.class) {
            if (r00Var.n == 2) {
                r00Var.n = 0;
                r00Var.a(16);
                if (qu0Var.A() != 4) {
                    throw new ou0("syntax error");
                }
                if (!"val".equals(qu0Var.t())) {
                    throw new ou0("syntax error");
                }
                qu0Var.i();
                r00Var.a(17);
                objU = r00Var.u();
                r00Var.a(13);
            } else {
                objU = r00Var.u();
            }
            if (objU == null) {
                str = null;
            } else {
                if (!(objU instanceof String)) {
                    if (!(objU instanceof su0)) {
                        throw new ou0("expect string");
                    }
                    su0 su0Var = (su0) objU;
                    if (type == Currency.class) {
                        String strD = su0Var.D("currency");
                        if (strD != null) {
                            return Currency.getInstance(strD);
                        }
                        String strD2 = su0Var.D("currencyCode");
                        if (strD2 != null) {
                            return Currency.getInstance(strD2);
                        }
                    }
                    return type == Map.Entry.class ? su0Var.entrySet().iterator().next() : su0Var.w(type);
                }
                str = (String) objU;
            }
            if (str == null || str.length() == 0) {
                return null;
            }
            if (type == UUID.class) {
                return UUID.fromString(str);
            }
            if (type == URI.class) {
                return URI.create(str);
            }
            if (type == URL.class) {
                try {
                    return new URL(str);
                } catch (MalformedURLException e) {
                    throw new ou0("create url error", e);
                }
            }
            if (type == Pattern.class) {
                return Pattern.compile(str);
            }
            if (type == Locale.class) {
                return bh2.N0(str);
            }
            if (type == SimpleDateFormat.class) {
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat(str, qu0Var.getLocale());
                simpleDateFormat.setTimeZone(qu0Var.u());
                return simpleDateFormat;
            }
            if (type == InetAddress.class || type == Inet4Address.class || type == Inet6Address.class) {
                try {
                    return InetAddress.getByName(str);
                } catch (UnknownHostException e2) {
                    throw new ou0("deserialize inet adress error", e2);
                }
            }
            if (type == File.class) {
                if (str.indexOf("..") < 0 || a) {
                    return new File(str);
                }
                throw new ou0("file relative path not support.");
            }
            if (type == TimeZone.class) {
                return TimeZone.getTimeZone(str);
            }
            if (type instanceof ParameterizedType) {
                type = ((ParameterizedType) type).getRawType();
            }
            if (type == Class.class) {
                return bh2.B0(str, r00Var.h().m(), false);
            }
            if (type == Charset.class) {
                return Charset.forName(str);
            }
            if (type == Currency.class) {
                return Currency.getInstance(str);
            }
            if (type == xu0.class) {
                return new xu0(str);
            }
            if (!(type instanceof Class)) {
                throw new ou0("MiscCodec not support " + type.toString());
            }
            String name = ((Class) type).getName();
            if (name.equals("java.nio.file.Path")) {
                try {
                    if (c == null && !d) {
                        c = bh2.z0("java.nio.file.Paths").getMethod("get", String.class, String[].class);
                    }
                    Method method = c;
                    if (method != null) {
                        return method.invoke(null, str, new String[0]);
                    }
                    throw new ou0("Path deserialize erorr");
                } catch (IllegalAccessException e3) {
                    throw new ou0("Path deserialize erorr", e3);
                } catch (NoSuchMethodException unused) {
                    d = true;
                } catch (InvocationTargetException e4) {
                    throw new ou0("Path deserialize erorr", e4);
                }
            }
            throw new ou0("MiscCodec not support " + name);
        }
        if (qu0Var.A() == 8) {
            qu0Var.i();
            return null;
        }
        r00Var.a(12);
        while (true) {
            String strT = qu0Var.t();
            qu0Var.o(17);
            if (strT.equals("address")) {
                r00Var.a(17);
                inetAddress = (InetAddress) r00Var.F(InetAddress.class);
            } else if (strT.equals("port")) {
                r00Var.a(17);
                if (qu0Var.A() != 2) {
                    throw new ou0("port is not int");
                }
                int iL = qu0Var.l();
                qu0Var.i();
                i = iL;
            } else {
                r00Var.a(17);
                r00Var.u();
            }
            if (qu0Var.A() != 16) {
                r00Var.a(13);
                return new InetSocketAddress(inetAddress, i);
            }
            qu0Var.i();
        }
    }

    @Override // defpackage.vf1
    public int c() {
        return 4;
    }

    public void f(ev0 ev0Var, c22 c22Var, Iterator it) {
        c22Var.write(91);
        int i = 0;
        while (it.hasNext()) {
            if (i != 0) {
                c22Var.write(44);
            }
            ev0Var.x(it.next());
            i++;
        }
        c22Var.write(93);
    }
}
