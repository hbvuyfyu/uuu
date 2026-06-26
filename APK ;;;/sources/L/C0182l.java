package L;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.location.LocationManager;
import android.net.Uri;
import android.text.Editable;
import android.text.Selection;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.regex.Matcher;
import l.AbstractC0437z;
import l.C0378U;
import l.C0429v;
import n0.C0445b;
import n0.C0467y;
import t.C0492d;
import t.C0493e;
import u.C0511b;
import w.C0534f;

/* JADX INFO: renamed from: L.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0182l {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static C0182l f541e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f542a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f543b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f544c;
    public Object d;

    public /* synthetic */ C0182l() {
        this.f542a = 6;
    }

    public static boolean c(Editable editable, KeyEvent keyEvent, boolean z2) {
        U.z[] zVarArr;
        if (KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState())) {
            int selectionStart = Selection.getSelectionStart(editable);
            int selectionEnd = Selection.getSelectionEnd(editable);
            if (selectionStart != -1 && selectionEnd != -1 && selectionStart == selectionEnd && (zVarArr = (U.z[]) editable.getSpans(selectionStart, selectionEnd, U.z.class)) != null && zVarArr.length > 0) {
                for (U.z zVar : zVarArr) {
                    int spanStart = editable.getSpanStart(zVar);
                    int spanEnd = editable.getSpanEnd(zVar);
                    if ((z2 && spanStart == selectionStart) || ((!z2 && spanEnd == selectionStart) || (selectionStart > spanStart && selectionStart < spanEnd))) {
                        editable.delete(spanStart, spanEnd);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static C0182l s(Context context, AttributeSet attributeSet, int[] iArr, int i) {
        return new C0182l(context, context.obtainStyledAttributes(attributeSet, iArr, i, 0));
    }

    public void a(View view, int i, boolean z2) {
        RecyclerView recyclerView = ((C0467y) this.f543b).f3662a;
        int childCount = i < 0 ? recyclerView.getChildCount() : k(i);
        ((C0445b) this.f544c).e(childCount, z2);
        if (z2) {
            p(view);
        }
        recyclerView.addView(view, childCount);
        RecyclerView.I(view);
    }

    public void b(View view, int i, ViewGroup.LayoutParams layoutParams, boolean z2) {
        RecyclerView recyclerView = ((C0467y) this.f543b).f3662a;
        int childCount = i < 0 ? recyclerView.getChildCount() : k(i);
        ((C0445b) this.f544c).e(childCount, z2);
        if (z2) {
            p(view);
        }
        n0.W wI = RecyclerView.I(view);
        if (wI != null) {
            if (!wI.j() && !wI.o()) {
                throw new IllegalArgumentException("Called attach on a child which is not detached: " + wI + recyclerView.y());
            }
            wI.f3493j &= -257;
        }
        recyclerView.attachViewToParent(view, childCount, layoutParams);
    }

    public void d(int i) {
        n0.W wI;
        int iK = k(i);
        ((C0445b) this.f544c).f(iK);
        RecyclerView recyclerView = ((C0467y) this.f543b).f3662a;
        View childAt = recyclerView.getChildAt(iK);
        if (childAt != null && (wI = RecyclerView.I(childAt)) != null) {
            if (wI.j() && !wI.o()) {
                throw new IllegalArgumentException("called detach on an already detached child " + wI + recyclerView.y());
            }
            wI.a(256);
        }
        recyclerView.detachViewFromParent(iK);
    }

    public View e(int i) {
        return ((C0467y) this.f543b).f3662a.getChildAt(k(i));
    }

    public int f() {
        return ((C0467y) this.f543b).f3662a.getChildCount() - ((ArrayList) this.d).size();
    }

    public ColorStateList g(int i) {
        int resourceId;
        ColorStateList colorStateListV;
        TypedArray typedArray = (TypedArray) this.f544c;
        return (!typedArray.hasValue(i) || (resourceId = typedArray.getResourceId(i, 0)) == 0 || (colorStateListV = Z0.i.v((Context) this.f543b, resourceId)) == null) ? typedArray.getColorStateList(i) : colorStateListV;
    }

    public Drawable h(int i) {
        int resourceId;
        TypedArray typedArray = (TypedArray) this.f544c;
        return (!typedArray.hasValue(i) || (resourceId = typedArray.getResourceId(i, 0)) == 0) ? typedArray.getDrawable(i) : U.t.u((Context) this.f543b, resourceId);
    }

    public Drawable i(int i) {
        int resourceId;
        Drawable drawableD;
        if (!((TypedArray) this.f544c).hasValue(i) || (resourceId = ((TypedArray) this.f544c).getResourceId(i, 0)) == 0) {
            return null;
        }
        C0429v c0429vA = C0429v.a();
        Context context = (Context) this.f543b;
        synchronized (c0429vA) {
            drawableD = c0429vA.f3351a.d(context, resourceId, true);
        }
        return drawableD;
    }

    public Typeface j(int i, int i2, C0378U c0378u) {
        int resourceId = ((TypedArray) this.f544c).getResourceId(i, 0);
        if (resourceId == 0) {
            return null;
        }
        if (((TypedValue) this.d) == null) {
            this.d = new TypedValue();
        }
        TypedValue typedValue = (TypedValue) this.d;
        ThreadLocal threadLocal = C.r.f254a;
        Context context = (Context) this.f543b;
        if (context.isRestricted()) {
            return null;
        }
        return C.r.b(context, resourceId, typedValue, i2, c0378u, true, false);
    }

    public int k(int i) {
        if (i < 0) {
            return -1;
        }
        int childCount = ((C0467y) this.f543b).f3662a.getChildCount();
        int i2 = i;
        while (i2 < childCount) {
            C0445b c0445b = (C0445b) this.f544c;
            int iB = i - (i2 - c0445b.b(i2));
            if (iB == 0) {
                while (c0445b.d(i2)) {
                    i2++;
                }
                return i2;
            }
            i2 += iB;
        }
        return -1;
    }

    public u1.c l() {
        Matcher matcher = (Matcher) this.f543b;
        return AbstractC0437z.w(matcher.start(), matcher.end());
    }

    public View m(int i) {
        return ((C0467y) this.f543b).f3662a.getChildAt(i);
    }

    public int n() {
        return ((C0467y) this.f543b).f3662a.getChildCount();
    }

    public boolean o(CharSequence charSequence, int i, int i2, U.y yVar) {
        if ((yVar.f981c & 3) == 0) {
            U.c cVar = (U.c) this.d;
            V.a aVarB = yVar.b();
            int iA = aVarB.a(8);
            if (iA != 0) {
                ((ByteBuffer) aVarB.d).getShort(iA + aVarB.f486a);
            }
            cVar.getClass();
            ThreadLocal threadLocal = U.c.f931b;
            if (threadLocal.get() == null) {
                threadLocal.set(new StringBuilder());
            }
            StringBuilder sb = (StringBuilder) threadLocal.get();
            sb.setLength(0);
            while (i < i2) {
                sb.append(charSequence.charAt(i));
                i++;
            }
            TextPaint textPaint = cVar.f932a;
            String string = sb.toString();
            int i3 = D.e.f277a;
            boolean zA = D.d.a(textPaint, string);
            int i4 = yVar.f981c & 4;
            yVar.f981c = zA ? i4 | 2 : i4 | 1;
        }
        return (yVar.f981c & 3) == 2;
    }

    public void p(View view) {
        ((ArrayList) this.d).add(view);
        C0467y c0467y = (C0467y) this.f543b;
        n0.W wI = RecyclerView.I(view);
        if (wI != null) {
            int i = wI.f3500q;
            View view2 = wI.f3487a;
            if (i != -1) {
                wI.f3499p = i;
            } else {
                WeakHashMap weakHashMap = S.f493a;
                wI.f3499p = view2.getImportantForAccessibility();
            }
            RecyclerView recyclerView = c0467y.f3662a;
            if (recyclerView.L()) {
                wI.f3500q = 4;
                recyclerView.f1879p0.add(wI);
            } else {
                WeakHashMap weakHashMap2 = S.f493a;
                view2.setImportantForAccessibility(4);
            }
        }
    }

    public boolean q(int i, C0492d c0492d, C0534f c0534f) {
        int[] iArr = c0492d.f3931p0;
        int i2 = iArr[0];
        C0511b c0511b = (C0511b) this.f544c;
        c0511b.f4078a = i2;
        c0511b.f4079b = iArr[1];
        c0511b.f4080c = c0492d.q();
        c0511b.d = c0492d.k();
        c0511b.i = false;
        c0511b.f4084j = i;
        boolean z2 = c0511b.f4078a == 3;
        boolean z3 = c0511b.f4079b == 3;
        boolean z4 = z2 && c0492d.f3900W > 0.0f;
        boolean z5 = z3 && c0492d.f3900W > 0.0f;
        int[] iArr2 = c0492d.f3935t;
        if (z4 && iArr2[0] == 4) {
            c0511b.f4078a = 1;
        }
        if (z5 && iArr2[1] == 4) {
            c0511b.f4079b = 1;
        }
        c0534f.b(c0492d, c0511b);
        c0492d.O(c0511b.f4081e);
        c0492d.L(c0511b.f4082f);
        c0492d.f3883E = c0511b.h;
        c0492d.I(c0511b.f4083g);
        c0511b.f4084j = 0;
        return c0511b.i;
    }

    public C0182l r() {
        Matcher matcher = (Matcher) this.f543b;
        int iEnd = matcher.end() + (matcher.end() == matcher.start() ? 1 : 0);
        String str = (String) this.f544c;
        if (iEnd > str.length()) {
            return null;
        }
        Matcher matcher2 = matcher.pattern().matcher(str);
        q1.d.d(matcher2, "matcher(...)");
        if (matcher2.find(iEnd)) {
            return new C0182l(matcher2, str);
        }
        return null;
    }

    public Object t(CharSequence charSequence, int i, int i2, int i3, boolean z2, U.p pVar) {
        int i4;
        char c2;
        U.q qVar = new U.q((U.u) ((U.v) this.f544c).f974c);
        int iCodePointAt = Character.codePointAt(charSequence, i);
        boolean zS = true;
        int i5 = 0;
        int iCharCount = i;
        loop0: while (true) {
            i4 = iCharCount;
            while (iCharCount < i2 && i5 < i3 && zS) {
                SparseArray sparseArray = qVar.f958c.f970a;
                U.u uVar = sparseArray == null ? null : (U.u) sparseArray.get(iCodePointAt);
                if (qVar.f956a == 2) {
                    if (uVar != null) {
                        qVar.f958c = uVar;
                        qVar.f960f++;
                    } else {
                        if (iCodePointAt == 65038) {
                            qVar.a();
                        } else if (iCodePointAt != 65039) {
                            U.u uVar2 = qVar.f958c;
                            if (uVar2.f971b != null) {
                                if (qVar.f960f != 1) {
                                    qVar.d = uVar2;
                                    qVar.a();
                                } else if (qVar.b()) {
                                    qVar.d = qVar.f958c;
                                    qVar.a();
                                } else {
                                    qVar.a();
                                }
                                c2 = 3;
                            } else {
                                qVar.a();
                            }
                        }
                        c2 = 1;
                    }
                    c2 = 2;
                } else if (uVar == null) {
                    qVar.a();
                    c2 = 1;
                } else {
                    qVar.f956a = 2;
                    qVar.f958c = uVar;
                    qVar.f960f = 1;
                    c2 = 2;
                }
                qVar.f959e = iCodePointAt;
                if (c2 == 1) {
                    iCharCount = Character.charCount(Character.codePointAt(charSequence, i4)) + i4;
                    if (iCharCount < i2) {
                        iCodePointAt = Character.codePointAt(charSequence, iCharCount);
                    }
                } else if (c2 == 2) {
                    int iCharCount2 = Character.charCount(iCodePointAt) + iCharCount;
                    if (iCharCount2 < i2) {
                        iCodePointAt = Character.codePointAt(charSequence, iCharCount2);
                    }
                    iCharCount = iCharCount2;
                } else if (c2 == 3) {
                    if (z2 || !o(charSequence, i4, iCharCount, qVar.d.f971b)) {
                        zS = pVar.s(charSequence, i4, iCharCount, qVar.d.f971b);
                        i5++;
                    }
                }
            }
            break loop0;
        }
        if (qVar.f956a == 2 && qVar.f958c.f971b != null && ((qVar.f960f > 1 || qVar.b()) && i5 < i3 && zS && (z2 || !o(charSequence, i4, iCharCount, qVar.f958c.f971b)))) {
            pVar.s(charSequence, i4, iCharCount, qVar.f958c.f971b);
        }
        return pVar.h();
    }

    public String toString() {
        switch (this.f542a) {
            case 2:
                StringBuilder sb = new StringBuilder("NavDeepLinkRequest{");
                Uri uri = (Uri) this.f543b;
                if (uri != null) {
                    sb.append(" uri=");
                    sb.append(String.valueOf(uri));
                }
                String str = (String) this.f544c;
                if (str != null) {
                    sb.append(" action=");
                    sb.append(str);
                }
                String str2 = (String) this.d;
                if (str2 != null) {
                    sb.append(" mimetype=");
                    sb.append(str2);
                }
                sb.append(" }");
                String string = sb.toString();
                q1.d.d(string, "toString(...)");
                return string;
            case 5:
                return ((C0445b) this.f544c).toString() + ", hidden list:" + ((ArrayList) this.d).size();
            default:
                return super.toString();
        }
    }

    public void u() {
        ((TypedArray) this.f544c).recycle();
    }

    public void v(C0493e c0493e, int i, int i2, int i3) {
        c0493e.getClass();
        int i4 = c0493e.b0;
        int i5 = c0493e.f3908c0;
        c0493e.b0 = 0;
        c0493e.f3908c0 = 0;
        c0493e.O(i2);
        c0493e.L(i3);
        if (i4 < 0) {
            c0493e.b0 = 0;
        } else {
            c0493e.b0 = i4;
        }
        if (i5 < 0) {
            c0493e.f3908c0 = 0;
        } else {
            c0493e.f3908c0 = i5;
        }
        C0493e c0493e2 = (C0493e) this.d;
        c0493e2.f3955t0 = i;
        c0493e2.U();
    }

    public void w(View view) {
        if (((ArrayList) this.d).remove(view)) {
            C0467y c0467y = (C0467y) this.f543b;
            n0.W wI = RecyclerView.I(view);
            if (wI != null) {
                int i = wI.f3499p;
                RecyclerView recyclerView = c0467y.f3662a;
                if (recyclerView.L()) {
                    wI.f3500q = i;
                    recyclerView.f1879p0.add(wI);
                } else {
                    WeakHashMap weakHashMap = S.f493a;
                    wI.f3487a.setImportantForAccessibility(i);
                }
                wI.f3499p = 0;
            }
        }
    }

    public void x(C0493e c0493e) {
        ArrayList arrayList = (ArrayList) this.f543b;
        arrayList.clear();
        int size = c0493e.f3953q0.size();
        for (int i = 0; i < size; i++) {
            C0492d c0492d = (C0492d) c0493e.f3953q0.get(i);
            int[] iArr = c0492d.f3931p0;
            if (iArr[0] == 3 || iArr[1] == 3) {
                arrayList.add(c0492d);
            }
        }
        c0493e.f3954s0.f4088b = true;
    }

    public C0182l(Uri uri, String str, String str2) {
        this.f542a = 2;
        this.f543b = uri;
        this.f544c = str;
        this.d = str2;
    }

    public C0182l(C0467y c0467y) {
        this.f542a = 5;
        this.f543b = c0467y;
        this.f544c = new C0445b();
        this.d = new ArrayList();
    }

    public C0182l(Runnable runnable) {
        this.f542a = 0;
        this.f544c = new CopyOnWriteArrayList();
        this.d = new HashMap();
        this.f543b = runnable;
    }

    public C0182l(Context context, TypedArray typedArray) {
        this.f542a = 4;
        this.f543b = context;
        this.f544c = typedArray;
    }

    public C0182l(Context context, LocationManager locationManager) {
        this.f542a = 3;
        this.d = new g.I();
        this.f543b = context;
        this.f544c = locationManager;
    }

    public C0182l(C0493e c0493e) {
        this.f542a = 7;
        this.f543b = new ArrayList();
        this.f544c = new C0511b();
        this.d = c0493e;
    }

    public C0182l(U.v vVar, T0.e eVar, U.c cVar, Set set) {
        this.f542a = 1;
        this.f543b = eVar;
        this.f544c = vVar;
        this.d = cVar;
        if (set.isEmpty()) {
            return;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            int[] iArr = (int[]) it.next();
            String str = new String(iArr, 0, iArr.length);
            t(str, 0, str.length(), 1, true, new A0.c(11, str));
        }
    }

    public C0182l(Matcher matcher, String str) {
        this.f542a = 8;
        q1.d.e(str, "input");
        this.f543b = matcher;
        this.f544c = str;
        this.d = new x1.b(this);
    }
}
