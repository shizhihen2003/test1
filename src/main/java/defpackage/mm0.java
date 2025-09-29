package defpackage;

import com.hyphenate.util.HanziToPinyin;
import java.util.ArrayList;
import java.util.List;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

/* loaded from: classes.dex */
public final class mm0 {
    public static final mm0 a = new mm0();

    public final String a(String str) {
        rt0.f(str, n72.a("m9AlyA==\n", "86RIpOiQnAA=\n"));
        Element elementById = Jsoup.parse(str).getElementById(n72.a("66TYnUx4Bw==\n", "nMuq9gkWZAI=\n"));
        String strVal = elementById != null ? elementById.val() : null;
        return strVal == null ? "" : strVal;
    }

    public final String b(String str) {
        rt0.f(str, n72.a("hEM62w==\n", "7DdXt8T+new=\n"));
        Element elementFirst = Jsoup.parse(str).getElementsByClass(n72.a("nnEEKGa+rA==\n", "/AVqbAnJwi0=\n")).first();
        String strAttr = elementFirst != null ? elementFirst.attr(n72.a("EsEWMw==\n", "erNzVVqQwuE=\n")) : null;
        return strAttr == null ? "" : strAttr;
    }

    public final List c(String str) {
        rt0.f(str, n72.a("eM2Knw==\n", "ELnn8wi2J7c=\n"));
        ArrayList arrayList = new ArrayList();
        try {
            Elements elementsByClass = Jsoup.parse(str).getElementsByClass(n72.a("RT0V1Zwo4G5UJg==\n", "J1JhofNFrAc=\n"));
            rt0.e(elementsByClass, n72.a("9bZP27U6Fy38p0jcoBwWKeGgE7D3cVM=\n", "ktM7ntlfekg=\n"));
            Element element = (Element) vt.D(elementsByClass, 0);
            Element elementChild = element != null ? element.child(0) : null;
            Elements elementsChildren = elementChild != null ? elementChild.children() : null;
            if (elementsChildren != null) {
                for (Element element2 : elementsChildren) {
                    su0 su0Var = new su0();
                    su0Var.put(n72.a("FPtf\n", "YYkz32W0q/8=\n"), element2.attr(n72.a("cO0aIQ==\n", "FIxuQLO7Pu4=\n")));
                    String strText = element2.text();
                    rt0.e(strText, n72.a("YNGC+EGDab09\n", "FLT6jGmtR5M=\n"));
                    List listO0 = a82.o0(strText, new String[]{HanziToPinyin.Token.SEPARATOR}, false, 0, 6, null);
                    String strA = n72.a("rXzQ8/Q=\n", "2RWkn5E24Sc=\n");
                    String str2 = (String) vt.D(listO0, 0);
                    String str3 = "";
                    if (str2 == null) {
                        str2 = "";
                    }
                    su0Var.put(strA, str2);
                    String strA2 = n72.a("h4CUT0Tz\n", "9PT1OzGAyng=\n");
                    String str4 = (String) vt.D(listO0, 1);
                    if (str4 == null) {
                        str4 = "";
                    }
                    su0Var.put(strA2, str4);
                    String strA3 = n72.a("gh3YMVLO9Go=\n", "5ni5VT6nmg8=\n");
                    String str5 = (String) vt.D(listO0, 3);
                    if (str5 != null) {
                        str3 = str5;
                    }
                    su0Var.put(strA3, str3);
                    arrayList.add(su0Var);
                }
            }
        } catch (Exception unused) {
        }
        return arrayList;
    }

    public final su0 d(String str) {
        rt0.f(str, n72.a("ZAJp+Q==\n", "DHYElVxQ4sw=\n"));
        su0 su0Var = new su0();
        Document document = Jsoup.parse(str);
        String strA = n72.a("HOq5CWw5Hw==\n", "dYftZgdccf4=\n");
        Element elementById = document.getElementById(n72.a("iiMnKbTgXg==\n", "51pzRt+FMLQ=\n"));
        String strText = elementById != null ? elementById.text() : null;
        if (strText == null) {
            strText = "";
        }
        su0Var.put(strA, strText);
        String strA2 = n72.a("rA+C\n", "2GbmnDuMADU=\n");
        Element elementById2 = document.getElementById(n72.a("+sO5Y9oP\n", "l7rtFrNrKNw=\n"));
        String strText2 = elementById2 != null ? elementById2.text() : null;
        su0Var.put(strA2, strText2 != null ? strText2 : "");
        return su0Var;
    }

    public final su0 e(String str) {
        Element element;
        Element element2;
        Element element3;
        Element elementFirst;
        rt0.f(str, n72.a("dZZt7w==\n", "HeIAgwJhDqw=\n"));
        su0 su0Var = new su0();
        Document document = Jsoup.parse(str);
        Element elementById = document.getElementById(n72.a("fUcp6JcubxJ8Xw==\n", "DjJLhf5aKX0=\n"));
        String strAttr = elementById != null ? elementById.attr(n72.a("5ipX0iqd\n", "h0kju0XzY6I=\n")) : null;
        if (strAttr == null) {
            strAttr = "";
        }
        Element elementById2 = document.getElementById(n72.a("0v0U\n", "sY19x+qcpCI=\n"));
        String strVal = elementById2 != null ? elementById2.val() : null;
        if (strVal == null) {
            strVal = "";
        }
        Element elementById3 = document.getElementById(n72.a("/aQA3v0rwO0=\n", "nst1rI5OiYk=\n"));
        String strVal2 = elementById3 != null ? elementById3.val() : null;
        if (strVal2 == null) {
            strVal2 = "";
        }
        Element elementById4 = document.getElementById(n72.a("ItiQgIZZqw==\n", "QbTx8/UQz84=\n"));
        String strVal3 = elementById4 != null ? elementById4.val() : null;
        if (strVal3 == null) {
            strVal3 = "";
        }
        Element elementById5 = document.getElementById(n72.a("HGCoGhaK\n", "aw/acV/uSJM=\n"));
        String strVal4 = elementById5 != null ? elementById5.val() : null;
        if (strVal4 == null) {
            strVal4 = "";
        }
        Element elementById6 = document.getElementById(n72.a("YXq3d75n3D0=\n", "ABTEANsVlVk=\n"));
        String strVal5 = elementById6 != null ? elementById6.val() : null;
        if (strVal5 == null) {
            strVal5 = "";
        }
        Element elementById7 = document.getElementById(n72.a("map7imU4+q2vsHk=\n", "6t4a5AFZiMk=\n"));
        String strVal6 = elementById7 != null ? elementById7.val() : null;
        if (strVal6 == null) {
            strVal6 = "";
        }
        Element elementById8 = document.getElementById(n72.a("QfXiEwJj8IM=\n", "JJuBTHUMgug=\n"));
        String strVal7 = elementById8 != null ? elementById8.val() : null;
        if (strVal7 == null) {
            strVal7 = "";
        }
        String strVal8 = document.getElementById(n72.a("WDd/\n", "PVkcgKDJ6Eo=\n")).val();
        if (strVal8 == null) {
            strVal8 = "";
        }
        String strVal9 = document.getElementById(n72.a("xO/lcCeB\n", "sZyAAm7lB+w=\n")).val();
        if (strVal9 == null) {
            strVal9 = "";
        }
        Elements elementsSelect = document.select(n72.a("PIE0a2q3ebg=\n", "SORMHwvFHNk=\n"));
        String strText = (elementsSelect == null || (elementFirst = elementsSelect.first()) == null) ? null : elementFirst.text();
        if (strText == null) {
            strText = "";
        }
        String str2 = strVal9;
        String strF0 = a82.F0(a82.x0(strText, n72.a("mr+vnzz2VC7I/w==\n", "9d3F+l+CPUo=\n"), null, 2, null), n72.a("0A==\n", "8lgmF+J0DN0=\n"), null, 2, null);
        String strF02 = a82.F0(a82.x0(strText, n72.a("md6YPw7ggPjClQ==\n", "/7f0WmCB7Z0=\n"), null, 2, null), n72.a("HQ==\n", "P+3b6BSfVK8=\n"), null, 2, null);
        String strVal10 = document.getElementById(n72.a("b+3uRqFqxgt5\n", "Gp2CKcAOg2U=\n")).val();
        if (strVal10 == null) {
            strVal10 = "";
        }
        String strVal11 = document.getElementById(n72.a("x/ToAPfX6fbf4dcb997N\n", "soSEb5azvZ8=\n")).val();
        if (strVal11 == null) {
            strVal11 = "";
        }
        Element elementById9 = document.getElementById(n72.a("FPtOyNklOAkT4FPG2zo4AQ==\n", "YJQ6qbV0TWw=\n"));
        String strVal12 = elementById9 != null ? elementById9.val() : null;
        if (strVal12 == null) {
            strVal12 = "";
        }
        Elements elementsByClass = document.getElementsByClass(n72.a("3XXtwrp8FKY=\n", "qQydp+UIfdI=\n"));
        String strText2 = (elementsByClass == null || (element3 = (Element) vt.D(elementsByClass, 0)) == null) ? null : element3.text();
        if (strText2 == null) {
            strText2 = "";
        }
        String str3 = strVal11;
        Elements elementsByClass2 = document.getElementsByClass(n72.a("D9+JaqP5vKAHnphukPiviQfbiyGa+LO5Lt+ZZJA=\n", "Yr77AfyX3c0=\n"));
        String strText3 = (elementsByClass2 == null || (element2 = (Element) vt.D(elementsByClass2, 0)) == null) ? null : element2.text();
        if (strText3 == null) {
            strText3 = "";
        }
        String str4 = strVal10;
        Elements elementsByClass3 = document.getElementsByClass(n72.a("zdsbpU6ANY2dywqCUplp0tP2FsdHgm7J8dsdgk3Nc9TT3ROCcJhlzvTe\n", "vbp/5yHtAL0=\n"));
        String strAttr2 = (elementsByClass3 == null || (element = (Element) vt.D(elementsByClass3, 0)) == null) ? null : element.attr(n72.a("PRwdHA==\n", "WX1pfdBHoGc=\n"));
        String str5 = strAttr2 == null ? "" : strAttr2;
        su0Var.put(n72.a("mnX0c3zUCXA=\n", "7RqGGCiteRU=\n"), strText2);
        su0Var.put(n72.a("fox1abbLX3tzhmg=\n", "GukGCsSiLw8=\n"), strText3);
        su0Var.put(n72.a("CJKv\n", "feDDLXGhOCA=\n"), n72.a("AQuYX+RG+RwEEINMplK1WwgQlEb5G/hQBhI=\n", "aX/sL5d81jM=\n") + strAttr);
        su0Var.put(n72.a("ljvfphbZSSOVPe+yEw==\n", "5km6wH+hGUw=\n"), n72.a("daiBhG7vQGQr\n", "Fsf09h2KCQA=\n") + strVal2 + n72.a("nUaFdyfIBbOG\n", "uyXpFlS7TNc=\n") + strVal3 + n72.a("/ikrm7rvMFq/JyyQ8LNzXagreA==\n", "2EJF9M2DVT4=\n") + strVal + n72.a("CikPo9o5/4dNKgm+3yL+1g==\n", "LF5g0bFrmus=\n") + strVal4 + n72.a("zufG4F10cJmf9dvbUgg=\n", "6JCpkjY1Huo=\n") + strVal5 + n72.a("lQQJ3y68tVPAGgfTI7n6EfYABYA=\n", "s25mvUfYiHU=\n") + strVal6 + n72.a("bg6F8ai+T20jVg==\n", "SGvrkvfJIB8=\n") + strVal7 + n72.a("hJPf/vEsxlbHlMTj/y7ZVs/a\n", "ouewipBAlyM=\n") + strVal12 + n72.a("oq2RvBiIMdW3+4mUB54zmvOsipMQ1A==\n", "hN3o+nTpVug=\n") + str5 + n72.a("1riTjskSCe3Bt+GO1hwI6pznn9jQFAnggLe2ycgOA6iS5KPfwQ8S94Pv\n", "84rQqKR9Zo4=\n") + str5 + n72.a("8nA8g7J0JPi9\n", "z0Qa4twHU50=\n") + str5 + '=');
        String strA = n72.a("HLp+HsRN\n", "b88YeK01hQA=\n");
        StringBuilder sb = new StringBuilder();
        sb.append(n72.a("LXvMHIUdVMFz\n", "ThS5bvZ4HaU=\n"));
        sb.append(strVal2);
        sb.append(n72.a("Q3YYRNvsG41Y\n", "ZRV0JaifUuk=\n"));
        sb.append(strVal3);
        sb.append(n72.a("AJiRcIw=\n", "JvvhGbH6DiI=\n"));
        sb.append(strVal);
        sb.append(n72.a("UsLn0576qCk=\n", "dLWIofWzzBQ=\n"));
        sb.append(strVal4);
        sb.append(n72.a("cAyLz1BRCCgyUA==\n", "Vm3lvCc0emE=\n"));
        sb.append(strVal5);
        sb.append(n72.a("KAEPyPAexHBqNxXKow==\n", "DnJ7qZ56pQI=\n"));
        sb.append(strVal6);
        sb.append(n72.a("v/i/xr4=\n", "mZ3RpYMwiSU=\n"));
        sb.append(strVal8);
        su0Var.put(strA, sb.toString());
        su0Var.put(n72.a("mj96fmmBDUqdLWdn\n", "+0sOHwrpXj8=\n"), n72.a("lDAH2wJW8JORKxzIXBmv0JMlF4YQAqySnywSxAkFsdvSJxzGXhm62JUwHNkEHLPTnSBcygUYvt+U\nKRbFBVOs04k2EM5MXfnZkidBlg==\n", "/ERzq3Fs37w=\n") + str4 + n72.a("Ks0P\n", "DLkykuSl6bw=\n") + str3 + n72.a("X0cZ6+SyiEYAQgy65byeXxheT/Lit9E=\n", "eTJph4vT7DI=\n") + str2);
        su0Var.put(n72.a("PsiKidDVeCE=\n", "Uarg7LOhEUU=\n"), strF0);
        su0Var.put(n72.a("hchwx6D3UFs=\n", "46Ecou6WPT4=\n"), strF02);
        return su0Var;
    }

    public final en1 f(String str) {
        String str2;
        Elements elementsSelect;
        rt0.f(str, n72.a("9P4=\n", "nYp1Glo7Akc=\n"));
        Document document = Jsoup.parse(str);
        Element elementById = document.getElementById(n72.a("PadZF5oZ9uEFrUIC\n", "Ucg6du5wmY8=\n"));
        String strVal = elementById != null ? elementById.val() : null;
        Element elementById2 = document.getElementById(n72.a("DikZR8E0nykuJw5PwSiUIg==\n", "YkZ6JrVd8Ec=\n"));
        String strVal2 = elementById2 != null ? elementById2.val() : null;
        Elements elementsSelect2 = document.select(n72.a("om3LXaYRbiCoW84aqAcnL/Qn3Be4EGI0tQ==\n", "xgS9c9xiB0c=\n"));
        Element elementFirst = elementsSelect2 != null ? elementsSelect2.first() : null;
        if (elementFirst != null) {
            String strText = elementFirst.text();
            rt0.e(strText, n72.a("guVvICDY1BDf\n", "9oAXVAj2+j4=\n"));
            str2 = strText;
        } else {
            str2 = "";
        }
        Element elementById3 = document.getElementById(n72.a("5XhyltrI2dzFeH+Qx9XD1uw=\n", "iRcR966htrI=\n"));
        String strVal3 = elementById3 != null ? elementById3.val() : null;
        Elements elementsByClass = document.getElementsByClass(n72.a("7qPkm9phu/T3s+iPxx6y8v2346PcUafq\n", "lNCN/LQ+yIE=\n"));
        String strText2 = (elementsByClass == null || (elementsSelect = elementsByClass.select(n72.a("0jHb\n", "7FnqycXUOGc=\n"))) == null) ? null : elementsSelect.text();
        String str3 = strText2 == null ? "" : strText2;
        Element elementById4 = document.getElementById(n72.a("DCCpbkOzZhU=\n", "YEHdBzfGAnA=\n"));
        String strVal4 = elementById4 != null ? elementById4.val() : null;
        Element elementById5 = document.getElementById(n72.a("XjYy6+FA+2BX\n", "MllcjIg0jgQ=\n"));
        String strVal5 = elementById5 != null ? elementById5.val() : null;
        rt0.c(document);
        return new en1(document, strVal, strVal2, strVal3, str3, str2, strVal4, strVal5);
    }

    public final String g(String str) {
        rt0.f(str, n72.a("9i/2Jg==\n", "nlubSkaMKOA=\n"));
        Element elementById = Jsoup.parse(str).getElementById(n72.a("U4/uWskdmGE=\n", "IOaJNIpy/AQ=\n"));
        String strVal = elementById != null ? elementById.val() : null;
        return strVal == null ? "" : strVal;
    }

    public final String h(String str) {
        rt0.f(str, n72.a("dZ2Eew==\n", "HenpFzUUdUQ=\n"));
        Elements elementsByClass = Jsoup.parse(str).getElementsByClass(n72.a("1YdIMeGSLws=\n", "oPQtQ8zxQGU=\n"));
        String strText = elementsByClass != null ? elementsByClass.text() : null;
        return strText == null ? n72.a("+Dw8AcWNY1O8RR5Xv48YGY4t\n", "HqCW51ooi/w=\n") : strText;
    }
}
