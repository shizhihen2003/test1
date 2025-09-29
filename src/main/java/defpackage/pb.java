package defpackage;

import cn.leancloud.LCException;
import cn.leancloud.im.v2.Conversation;
import com.hyphenate.chat.MessageEncoder;
import defpackage.r00;
import java.awt.Color;
import java.awt.Font;
import java.awt.Point;
import java.awt.Rectangle;
import java.lang.reflect.Type;

/* loaded from: classes.dex */
public class pb implements zf1, vf1 {
    public static final pb a = new pb();

    public static boolean j(Class cls) {
        return cls == Point.class || cls == Rectangle.class || cls == Font.class || cls == Color.class;
    }

    @Override // defpackage.zf1
    public void a(ev0 ev0Var, Object obj, Object obj2, Type type, int i) {
        c22 c22Var = ev0Var.k;
        if (obj == null) {
            c22Var.D();
            return;
        }
        if (obj instanceof Point) {
            Point point = (Point) obj;
            c22Var.r(k(c22Var, Point.class, '{'), "x", point.x);
            c22Var.r(',', "y", point.y);
        } else if (obj instanceof Font) {
            Font font = (Font) obj;
            c22Var.t(k(c22Var, Font.class, '{'), Conversation.NAME, font.getName());
            c22Var.r(',', "style", font.getStyle());
            c22Var.r(',', MessageEncoder.ATTR_SIZE, font.getSize());
        } else if (obj instanceof Rectangle) {
            Rectangle rectangle = (Rectangle) obj;
            c22Var.r(k(c22Var, Rectangle.class, '{'), "x", rectangle.x);
            c22Var.r(',', "y", rectangle.y);
            c22Var.r(',', "width", rectangle.width);
            c22Var.r(',', "height", rectangle.height);
        } else {
            if (!(obj instanceof Color)) {
                throw new ou0("not support awt class : " + obj.getClass().getName());
            }
            Color color = (Color) obj;
            c22Var.r(k(c22Var, Color.class, '{'), "r", color.getRed());
            c22Var.r(',', "g", color.getGreen());
            c22Var.r(',', "b", color.getBlue());
            if (color.getAlpha() > 0) {
                c22Var.r(',', "alpha", color.getAlpha());
            }
        }
        c22Var.write(LCException.INVALID_EMAIL_ADDRESS);
    }

    @Override // defpackage.vf1
    public Object b(r00 r00Var, Type type, Object obj) {
        Point pointF;
        qu0 qu0Var = r00Var.f;
        if (qu0Var.A() == 8) {
            qu0Var.o(16);
            return null;
        }
        if (qu0Var.A() != 12 && qu0Var.A() != 16) {
            throw new ou0("syntax error");
        }
        qu0Var.i();
        if (type == Point.class) {
            pointF = g(r00Var, obj);
        } else if (type == Rectangle.class) {
            pointF = h(r00Var);
        } else if (type == Color.class) {
            pointF = e(r00Var);
        } else {
            if (type != Font.class) {
                throw new ou0("not support awt class : " + type);
            }
            pointF = f(r00Var);
        }
        tj1 tj1VarI = r00Var.i();
        r00Var.P(pointF, obj);
        r00Var.Q(tj1VarI);
        return pointF;
    }

    @Override // defpackage.vf1
    public int c() {
        return 12;
    }

    public Color e(r00 r00Var) {
        qu0 qu0Var = r00Var.f;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (qu0Var.A() != 13) {
            if (qu0Var.A() != 4) {
                throw new ou0("syntax error");
            }
            String strT = qu0Var.t();
            qu0Var.s(2);
            if (qu0Var.A() != 2) {
                throw new ou0("syntax error");
            }
            int iL = qu0Var.l();
            qu0Var.i();
            if (strT.equalsIgnoreCase("r")) {
                i = iL;
            } else if (strT.equalsIgnoreCase("g")) {
                i2 = iL;
            } else if (strT.equalsIgnoreCase("b")) {
                i3 = iL;
            } else {
                if (!strT.equalsIgnoreCase("alpha")) {
                    throw new ou0("syntax error, " + strT);
                }
                i4 = iL;
            }
            if (qu0Var.A() == 16) {
                qu0Var.o(4);
            }
        }
        qu0Var.i();
        return new Color(i, i2, i3, i4);
    }

    public Font f(r00 r00Var) {
        qu0 qu0Var = r00Var.f;
        int iL = 0;
        String strT = null;
        int iL2 = 0;
        while (qu0Var.A() != 13) {
            if (qu0Var.A() != 4) {
                throw new ou0("syntax error");
            }
            String strT2 = qu0Var.t();
            qu0Var.s(2);
            if (strT2.equalsIgnoreCase(Conversation.NAME)) {
                if (qu0Var.A() != 4) {
                    throw new ou0("syntax error");
                }
                strT = qu0Var.t();
                qu0Var.i();
            } else if (strT2.equalsIgnoreCase("style")) {
                if (qu0Var.A() != 2) {
                    throw new ou0("syntax error");
                }
                iL = qu0Var.l();
                qu0Var.i();
            } else {
                if (!strT2.equalsIgnoreCase(MessageEncoder.ATTR_SIZE)) {
                    throw new ou0("syntax error, " + strT2);
                }
                if (qu0Var.A() != 2) {
                    throw new ou0("syntax error");
                }
                iL2 = qu0Var.l();
                qu0Var.i();
            }
            if (qu0Var.A() == 16) {
                qu0Var.o(4);
            }
        }
        qu0Var.i();
        return new Font(strT, iL, iL2);
    }

    public Point g(r00 r00Var, Object obj) {
        int iZ;
        qu0 qu0Var = r00Var.f;
        int i = 0;
        int i2 = 0;
        while (qu0Var.A() != 13) {
            if (qu0Var.A() != 4) {
                throw new ou0("syntax error");
            }
            String strT = qu0Var.t();
            if (ju0.c.equals(strT)) {
                r00Var.b("java.awt.Point");
            } else {
                if ("$ref".equals(strT)) {
                    return (Point) i(r00Var, obj);
                }
                qu0Var.s(2);
                int iA = qu0Var.A();
                if (iA == 2) {
                    iZ = qu0Var.l();
                    qu0Var.i();
                } else {
                    if (iA != 3) {
                        throw new ou0("syntax error : " + qu0Var.O());
                    }
                    iZ = (int) qu0Var.z();
                    qu0Var.i();
                }
                if (strT.equalsIgnoreCase("x")) {
                    i = iZ;
                } else {
                    if (!strT.equalsIgnoreCase("y")) {
                        throw new ou0("syntax error, " + strT);
                    }
                    i2 = iZ;
                }
                if (qu0Var.A() == 16) {
                    qu0Var.o(4);
                }
            }
        }
        qu0Var.i();
        return new Point(i, i2);
    }

    public Rectangle h(r00 r00Var) {
        int iZ;
        qu0 qu0Var = r00Var.f;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (qu0Var.A() != 13) {
            if (qu0Var.A() != 4) {
                throw new ou0("syntax error");
            }
            String strT = qu0Var.t();
            qu0Var.s(2);
            int iA = qu0Var.A();
            if (iA == 2) {
                iZ = qu0Var.l();
                qu0Var.i();
            } else {
                if (iA != 3) {
                    throw new ou0("syntax error");
                }
                iZ = (int) qu0Var.z();
                qu0Var.i();
            }
            if (strT.equalsIgnoreCase("x")) {
                i = iZ;
            } else if (strT.equalsIgnoreCase("y")) {
                i2 = iZ;
            } else if (strT.equalsIgnoreCase("width")) {
                i3 = iZ;
            } else {
                if (!strT.equalsIgnoreCase("height")) {
                    throw new ou0("syntax error, " + strT);
                }
                i4 = iZ;
            }
            if (qu0Var.A() == 16) {
                qu0Var.o(4);
            }
        }
        qu0Var.i();
        return new Rectangle(i, i2, i3, i4);
    }

    public final Object i(r00 r00Var, Object obj) {
        qu0 qu0VarO = r00Var.o();
        qu0VarO.s(4);
        String strT = qu0VarO.t();
        r00Var.P(r00Var.i(), obj);
        r00Var.e(new r00.a(r00Var.i(), strT));
        r00Var.M();
        r00Var.T(1);
        qu0VarO.o(13);
        r00Var.a(13);
        return null;
    }

    public char k(c22 c22Var, Class cls, char c) {
        if (!c22Var.i(d22.WriteClassName)) {
            return c;
        }
        c22Var.write(123);
        c22Var.o(ju0.c);
        c22Var.G(cls.getName());
        return ',';
    }
}
