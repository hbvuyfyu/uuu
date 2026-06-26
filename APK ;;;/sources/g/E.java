package g;

import android.R;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import java.lang.reflect.Constructor;
import l.C0349F;
import l.C0390b0;
import l.C0417p;
import l.C0419q;
import l.C0421r;

/* JADX INFO: loaded from: classes2.dex */
public class E {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Class[] f2650b = {Context.class, AttributeSet.class};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int[] f2651c = {R.attr.onClick};
    public static final String[] d = {"android.widget.", "android.view.", "android.webkit."};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final o.j f2652e = new o.j(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object[] f2653a = new Object[2];

    public C0417p a(Context context, AttributeSet attributeSet) {
        return new C0417p(context, attributeSet);
    }

    public C0419q b(Context context, AttributeSet attributeSet) {
        return new C0419q(context, attributeSet);
    }

    public C0421r c(Context context, AttributeSet attributeSet) {
        return new C0421r(context, attributeSet, com.camera.com.R.attr.checkboxStyle);
    }

    public C0349F d(Context context, AttributeSet attributeSet) {
        return new C0349F(context, attributeSet);
    }

    public C0390b0 e(Context context, AttributeSet attributeSet) {
        return new C0390b0(context, attributeSet);
    }

    public final View f(Context context, String str, String str2) {
        String strConcat;
        o.j jVar = f2652e;
        Constructor constructor = (Constructor) jVar.get(str);
        if (constructor == null) {
            if (str2 != null) {
                try {
                    strConcat = str2.concat(str);
                } catch (Exception unused) {
                    return null;
                }
            } else {
                strConcat = str;
            }
            constructor = Class.forName(strConcat, false, context.getClassLoader()).asSubclass(View.class).getConstructor(f2650b);
            jVar.put(str, constructor);
        }
        constructor.setAccessible(true);
        return (View) constructor.newInstance(this.f2653a);
    }
}
