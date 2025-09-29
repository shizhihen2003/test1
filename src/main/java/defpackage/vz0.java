package defpackage;

import android.content.Context;
import android.util.Xml;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.a;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes.dex */
public class vz0 {
    public static HashMap b;
    public HashMap a = new HashMap();

    static {
        HashMap map = new HashMap();
        b = map;
        try {
            map.put("KeyAttribute", qz0.class.getConstructor(new Class[0]));
            b.put("KeyPosition", zz0.class.getConstructor(new Class[0]));
            b.put("KeyCycle", sz0.class.getConstructor(new Class[0]));
            b.put("KeyTimeCycle", b01.class.getConstructor(new Class[0]));
            b.put("KeyTrigger", c01.class.getConstructor(new Class[0]));
        } catch (NoSuchMethodException unused) {
        }
    }

    public vz0() {
    }

    public void a(ac1 ac1Var) {
        ArrayList arrayList = (ArrayList) this.a.get(-1);
        if (arrayList != null) {
            ac1Var.b(arrayList);
        }
    }

    public void b(ac1 ac1Var) {
        ArrayList arrayList = (ArrayList) this.a.get(Integer.valueOf(ac1Var.c));
        if (arrayList != null) {
            ac1Var.b(arrayList);
        }
        ArrayList arrayList2 = (ArrayList) this.a.get(-1);
        if (arrayList2 != null) {
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                pz0 pz0Var = (pz0) it.next();
                if (pz0Var.f(((ConstraintLayout.b) ac1Var.b.getLayoutParams()).c0)) {
                    ac1Var.a(pz0Var);
                }
            }
        }
    }

    public void c(pz0 pz0Var) {
        if (!this.a.containsKey(Integer.valueOf(pz0Var.b))) {
            this.a.put(Integer.valueOf(pz0Var.b), new ArrayList());
        }
        ArrayList arrayList = (ArrayList) this.a.get(Integer.valueOf(pz0Var.b));
        if (arrayList != null) {
            arrayList.add(pz0Var);
        }
    }

    public ArrayList d(int i) {
        return (ArrayList) this.a.get(Integer.valueOf(i));
    }

    public vz0(Context context, XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        HashMap map;
        HashMap map2;
        try {
            int eventType = xmlPullParser.getEventType();
            pz0 pz0Var = null;
            while (eventType != 1) {
                if (eventType != 2) {
                    if (eventType == 3 && "KeyFrameSet".equals(xmlPullParser.getName())) {
                        return;
                    }
                } else {
                    String name = xmlPullParser.getName();
                    if (b.containsKey(name)) {
                        try {
                            Constructor constructor = (Constructor) b.get(name);
                            if (constructor != null) {
                                pz0 pz0Var2 = (pz0) constructor.newInstance(new Object[0]);
                                try {
                                    pz0Var2.e(context, Xml.asAttributeSet(xmlPullParser));
                                    c(pz0Var2);
                                } catch (Exception unused) {
                                }
                                pz0Var = pz0Var2;
                            } else {
                                throw new NullPointerException("Keymaker for " + name + " not found");
                            }
                        } catch (Exception unused2) {
                        }
                    } else if (name.equalsIgnoreCase("CustomAttribute")) {
                        if (pz0Var != null && (map2 = pz0Var.e) != null) {
                            a.h(context, xmlPullParser, map2);
                        }
                    } else if (name.equalsIgnoreCase("CustomMethod") && pz0Var != null && (map = pz0Var.e) != null) {
                        a.h(context, xmlPullParser, map);
                    }
                }
                eventType = xmlPullParser.next();
            }
        } catch (IOException e) {
            e.printStackTrace();
        } catch (XmlPullParserException e2) {
            e2.printStackTrace();
        }
    }
}
