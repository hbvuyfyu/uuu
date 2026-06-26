package x1;

import L.C0182l;
import java.io.Serializable;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
public final class c implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Pattern f4391a;

    public c(String str) {
        q1.d.e(str, "pattern");
        Pattern patternCompile = Pattern.compile(str);
        q1.d.d(patternCompile, "compile(...)");
        this.f4391a = patternCompile;
    }

    public static C0182l a(c cVar, String str) {
        cVar.getClass();
        q1.d.e(str, "input");
        Matcher matcher = cVar.f4391a.matcher(str);
        q1.d.d(matcher, "matcher(...)");
        if (matcher.find(0)) {
            return new C0182l(matcher, str);
        }
        return null;
    }

    public final C0182l b(String str) {
        q1.d.e(str, "input");
        Matcher matcher = this.f4391a.matcher(str);
        q1.d.d(matcher, "matcher(...)");
        if (matcher.matches()) {
            return new C0182l(matcher, str);
        }
        return null;
    }

    public final boolean c(CharSequence charSequence) {
        q1.d.e(charSequence, "input");
        return this.f4391a.matcher(charSequence).matches();
    }

    public final String toString() {
        String string = this.f4391a.toString();
        q1.d.d(string, "toString(...)");
        return string;
    }

    public c(String str, int i) {
        q1.d.e(str, "pattern");
        Pattern patternCompile = Pattern.compile(str, 66);
        q1.d.d(patternCompile, "compile(...)");
        this.f4391a = patternCompile;
    }
}
