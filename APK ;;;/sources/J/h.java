package j;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.support.v4.internal.view.SupportMenu;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.SubMenu;
import f.AbstractC0283a;
import java.io.IOException;
import k.p;
import l.AbstractC0408k0;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes2.dex */
public final class h extends MenuInflater {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Class[] f2917e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Class[] f2918f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object[] f2919a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object[] f2920b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f2921c;
    public Object d;

    static {
        Class[] clsArr = {Context.class};
        f2917e = clsArr;
        f2918f = clsArr;
    }

    public h(Context context) {
        super(context);
        this.f2921c = context;
        Object[] objArr = {context};
        this.f2919a = objArr;
        this.f2920b = objArr;
    }

    public static Object a(Object obj) {
        return (!(obj instanceof Activity) && (obj instanceof ContextWrapper)) ? a(((ContextWrapper) obj).getBaseContext()) : obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v0, types: [j.h] */
    /* JADX WARN: Type inference failed for: r3v15, types: [android.content.res.TypedArray] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v60 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    public final void b(XmlResourceParser xmlResourceParser, AttributeSet attributeSet, Menu menu) throws XmlPullParserException, IOException {
        ?? r4;
        int i;
        XmlResourceParser xmlResourceParser2;
        ?? r8;
        ColorStateList colorStateList;
        int resourceId;
        C0328g c0328g = new C0328g(this, menu);
        int eventType = xmlResourceParser.getEventType();
        while (true) {
            r4 = 1;
            i = 2;
            if (eventType == 2) {
                String name = xmlResourceParser.getName();
                if (!name.equals("menu")) {
                    throw new RuntimeException("Expecting menu, got ".concat(name));
                }
                eventType = xmlResourceParser.next();
            } else {
                eventType = xmlResourceParser.next();
                if (eventType == 1) {
                    break;
                }
            }
        }
        boolean z2 = false;
        boolean z3 = false;
        String str = null;
        while (!z2) {
            if (eventType == r4) {
                throw new RuntimeException("Unexpected end of document");
            }
            if (eventType != i) {
                if (eventType != 3) {
                    xmlResourceParser2 = xmlResourceParser;
                    r8 = r4;
                    z2 = z2;
                } else {
                    String name2 = xmlResourceParser.getName();
                    if (z3 && name2.equals(str)) {
                        xmlResourceParser2 = xmlResourceParser;
                        r8 = r4;
                        z3 = false;
                        str = null;
                    } else {
                        if (name2.equals("group")) {
                            c0328g.f2895b = 0;
                            c0328g.f2896c = 0;
                            c0328g.d = 0;
                            c0328g.f2897e = 0;
                            c0328g.f2898f = r4;
                            c0328g.f2899g = r4;
                        } else if (name2.equals("item")) {
                            if (!c0328g.h) {
                                p pVar = c0328g.f2916z;
                                if (pVar == null || !pVar.f3079b.hasSubMenu()) {
                                    c0328g.h = r4;
                                    c0328g.b(c0328g.f2894a.add(c0328g.f2895b, c0328g.i, c0328g.f2900j, c0328g.f2901k));
                                } else {
                                    c0328g.h = r4;
                                    c0328g.b(c0328g.f2894a.addSubMenu(c0328g.f2895b, c0328g.i, c0328g.f2900j, c0328g.f2901k).getItem());
                                }
                            }
                        } else if (name2.equals("menu")) {
                            xmlResourceParser2 = xmlResourceParser;
                            ?? r82 = r4;
                            z2 = r82 == true ? 1 : 0;
                            r8 = r82;
                        }
                        xmlResourceParser2 = xmlResourceParser;
                        r8 = r4;
                        z2 = z2;
                    }
                }
                eventType = xmlResourceParser2.next();
                r4 = r8;
                i = 2;
                z2 = z2;
                z3 = z3;
            } else {
                if (!z3) {
                    String name3 = xmlResourceParser.getName();
                    boolean zEquals = name3.equals("group");
                    h hVar = c0328g.f2893E;
                    if (zEquals) {
                        ?? ObtainStyledAttributes = hVar.f2921c.obtainStyledAttributes(attributeSet, AbstractC0283a.f2437p);
                        c0328g.f2895b = ObtainStyledAttributes.getResourceId(r4, 0);
                        c0328g.f2896c = ObtainStyledAttributes.getInt(3, 0);
                        c0328g.d = ObtainStyledAttributes.getInt(4, 0);
                        c0328g.f2897e = ObtainStyledAttributes.getInt(5, 0);
                        c0328g.f2898f = ObtainStyledAttributes.getBoolean(2, r4);
                        c0328g.f2899g = ObtainStyledAttributes.getBoolean(0, r4);
                        ObtainStyledAttributes.recycle();
                    } else {
                        if (name3.equals("item")) {
                            Context context = hVar.f2921c;
                            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC0283a.f2438q);
                            c0328g.i = typedArrayObtainStyledAttributes.getResourceId(2, 0);
                            c0328g.f2900j = (typedArrayObtainStyledAttributes.getInt(5, c0328g.f2896c) & SupportMenu.CATEGORY_MASK) | (typedArrayObtainStyledAttributes.getInt(6, c0328g.d) & SupportMenu.USER_MASK);
                            c0328g.f2901k = typedArrayObtainStyledAttributes.getText(7);
                            c0328g.f2902l = typedArrayObtainStyledAttributes.getText(8);
                            c0328g.f2903m = typedArrayObtainStyledAttributes.getResourceId(0, 0);
                            String string = typedArrayObtainStyledAttributes.getString(9);
                            c0328g.f2904n = string == null ? (char) 0 : string.charAt(0);
                            c0328g.f2905o = typedArrayObtainStyledAttributes.getInt(16, 4096);
                            String string2 = typedArrayObtainStyledAttributes.getString(10);
                            c0328g.f2906p = string2 == null ? (char) 0 : string2.charAt(0);
                            c0328g.f2907q = typedArrayObtainStyledAttributes.getInt(20, 4096);
                            if (typedArrayObtainStyledAttributes.hasValue(11)) {
                                c0328g.f2908r = typedArrayObtainStyledAttributes.getBoolean(11, false) ? 1 : 0;
                            } else {
                                c0328g.f2908r = c0328g.f2897e;
                            }
                            c0328g.f2909s = typedArrayObtainStyledAttributes.getBoolean(3, false);
                            c0328g.f2910t = typedArrayObtainStyledAttributes.getBoolean(4, c0328g.f2898f);
                            c0328g.f2911u = typedArrayObtainStyledAttributes.getBoolean(1, c0328g.f2899g);
                            c0328g.f2912v = typedArrayObtainStyledAttributes.getInt(21, -1);
                            c0328g.f2915y = typedArrayObtainStyledAttributes.getString(12);
                            c0328g.f2913w = typedArrayObtainStyledAttributes.getResourceId(13, 0);
                            c0328g.f2914x = typedArrayObtainStyledAttributes.getString(15);
                            String string3 = typedArrayObtainStyledAttributes.getString(14);
                            boolean z4 = string3 != null;
                            if (z4 && c0328g.f2913w == 0 && c0328g.f2914x == null) {
                                c0328g.f2916z = (p) c0328g.a(string3, f2918f, hVar.f2920b);
                            } else {
                                if (z4) {
                                    Log.w("SupportMenuInflater", "Ignoring attribute 'actionProviderClass'. Action view already specified.");
                                }
                                c0328g.f2916z = null;
                            }
                            c0328g.f2889A = typedArrayObtainStyledAttributes.getText(17);
                            c0328g.f2890B = typedArrayObtainStyledAttributes.getText(22);
                            if (typedArrayObtainStyledAttributes.hasValue(19)) {
                                c0328g.f2892D = AbstractC0408k0.b(typedArrayObtainStyledAttributes.getInt(19, -1), c0328g.f2892D);
                            } else {
                                c0328g.f2892D = null;
                            }
                            if (typedArrayObtainStyledAttributes.hasValue(18)) {
                                if (!typedArrayObtainStyledAttributes.hasValue(18) || (resourceId = typedArrayObtainStyledAttributes.getResourceId(18, 0)) == 0 || (colorStateList = Z0.i.v(context, resourceId)) == null) {
                                    colorStateList = typedArrayObtainStyledAttributes.getColorStateList(18);
                                }
                                c0328g.f2891C = colorStateList;
                            } else {
                                c0328g.f2891C = null;
                            }
                            typedArrayObtainStyledAttributes.recycle();
                            c0328g.h = false;
                            xmlResourceParser2 = xmlResourceParser;
                            r8 = 1;
                        } else if (name3.equals("menu")) {
                            r8 = 1;
                            c0328g.h = true;
                            SubMenu subMenuAddSubMenu = c0328g.f2894a.addSubMenu(c0328g.f2895b, c0328g.i, c0328g.f2900j, c0328g.f2901k);
                            c0328g.b(subMenuAddSubMenu.getItem());
                            xmlResourceParser2 = xmlResourceParser;
                            b(xmlResourceParser2, attributeSet, subMenuAddSubMenu);
                        } else {
                            xmlResourceParser2 = xmlResourceParser;
                            r8 = 1;
                            str = name3;
                            z3 = true;
                        }
                        eventType = xmlResourceParser2.next();
                        r4 = r8;
                        i = 2;
                        z2 = z2;
                        z3 = z3;
                    }
                }
                xmlResourceParser2 = xmlResourceParser;
                r8 = r4;
                z2 = z2;
            }
            eventType = xmlResourceParser2.next();
            r4 = r8;
            i = 2;
            z2 = z2;
            z3 = z3;
        }
    }

    @Override // android.view.MenuInflater
    public final void inflate(int i, Menu menu) {
        if (!(menu instanceof k.m)) {
            super.inflate(i, menu);
            return;
        }
        XmlResourceParser layout = null;
        boolean z2 = false;
        try {
            try {
                layout = this.f2921c.getResources().getLayout(i);
                AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(layout);
                if (menu instanceof k.m) {
                    k.m mVar = (k.m) menu;
                    if (!mVar.f3040p) {
                        mVar.w();
                        z2 = true;
                    }
                }
                b(layout, attributeSetAsAttributeSet, menu);
                if (z2) {
                    ((k.m) menu).v();
                }
                layout.close();
            } catch (IOException e2) {
                throw new InflateException("Error inflating menu XML", e2);
            } catch (XmlPullParserException e3) {
                throw new InflateException("Error inflating menu XML", e3);
            }
        } catch (Throwable th) {
            if (z2) {
                ((k.m) menu).v();
            }
            if (layout != null) {
                layout.close();
            }
            throw th;
        }
    }
}
