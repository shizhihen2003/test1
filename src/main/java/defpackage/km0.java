package defpackage;

import java.util.regex.Pattern;

/* loaded from: classes2.dex */
public class km0 extends l {
    public static final Pattern[][] e = {new Pattern[]{null, null}, new Pattern[]{Pattern.compile("^<(?:script|pre|style)(?:\\s|>|$)", 2), Pattern.compile("</(?:script|pre|style)>", 2)}, new Pattern[]{Pattern.compile("^<!--"), Pattern.compile("-->")}, new Pattern[]{Pattern.compile("^<[?]"), Pattern.compile("\\?>")}, new Pattern[]{Pattern.compile("^<![A-Z]"), Pattern.compile(">")}, new Pattern[]{Pattern.compile("^<!\\[CDATA\\["), Pattern.compile("\\]\\]>")}, new Pattern[]{Pattern.compile("^</?(?:address|article|aside|base|basefont|blockquote|body|caption|center|col|colgroup|dd|details|dialog|dir|div|dl|dt|fieldset|figcaption|figure|footer|form|frame|frameset|h1|h2|h3|h4|h5|h6|head|header|hr|html|iframe|legend|li|link|main|menu|menuitem|nav|noframes|ol|optgroup|option|p|param|section|source|summary|table|tbody|td|tfoot|th|thead|title|tr|track|ul)(?:\\s|[/]?[>]|$)", 2), null}, new Pattern[]{Pattern.compile("^(?:<[A-Za-z][A-Za-z0-9-]*(?:\\s+[a-zA-Z_:][a-zA-Z0-9:._-]*(?:\\s*=\\s*(?:[^\"'=<>`\\x00-\\x20]+|'[^']*'|\"[^\"]*\"))?)*\\s*/?>|</[A-Za-z][A-Za-z0-9-]*\\s*[>])\\s*$", 2), null}};
    public final jm0 a;
    public final Pattern b;
    public boolean c;
    public qe d;

    public static class b extends m {
        @Override // defpackage.ve
        public af a(xj1 xj1Var, i91 i91Var) {
            int iD = xj1Var.d();
            CharSequence line = xj1Var.getLine();
            if (xj1Var.c() < 4 && line.charAt(iD) == '<') {
                for (int i = 1; i <= 7; i++) {
                    if (i != 7 || !(i91Var.a().g() instanceof oj1)) {
                        Pattern pattern = km0.e[i][0];
                        Pattern pattern2 = km0.e[i][1];
                        if (pattern.matcher(line.subSequence(iD, line.length())).find()) {
                            return af.d(new km0(pattern2)).b(xj1Var.a());
                        }
                    }
                }
            }
            return af.c();
        }
    }

    @Override // defpackage.ue
    public re b(xj1 xj1Var) {
        return this.c ? re.d() : (xj1Var.b() && this.b == null) ? re.d() : re.b(xj1Var.a());
    }

    @Override // defpackage.l, defpackage.ue
    public void c() {
        this.a.n(this.d.b());
        this.d = null;
    }

    @Override // defpackage.ue
    public pe g() {
        return this.a;
    }

    @Override // defpackage.l, defpackage.ue
    public void h(CharSequence charSequence) {
        this.d.a(charSequence);
        Pattern pattern = this.b;
        if (pattern == null || !pattern.matcher(charSequence).find()) {
            return;
        }
        this.c = true;
    }

    public km0(Pattern pattern) {
        this.a = new jm0();
        this.c = false;
        this.d = new qe();
        this.b = pattern;
    }
}
