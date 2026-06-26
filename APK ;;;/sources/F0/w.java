package f0;

import L.C0182l;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import g0.AbstractC0316a;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class w extends v implements Iterable, r1.a {
    public static final /* synthetic */ int h = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final i0.e f2552g;

    public w(x xVar) {
        super(xVar);
        this.f2552g = new i0.e(this);
    }

    @Override // f0.v
    public final u d(C0182l c0182l) {
        u uVarD = super.d(c0182l);
        i0.e eVar = this.f2552g;
        eVar.getClass();
        return eVar.b(uVarD, c0182l, false, (w) eVar.f2812c);
    }

    @Override // f0.v
    public final void e(Context context, AttributeSet attributeSet) {
        String strValueOf;
        super.e(context, attributeSet);
        TypedArray typedArrayObtainAttributes = context.getResources().obtainAttributes(attributeSet, AbstractC0316a.d);
        q1.d.d(typedArrayObtainAttributes, "obtainAttributes(...)");
        int resourceId = typedArrayObtainAttributes.getResourceId(0, 0);
        i0.e eVar = this.f2552g;
        w wVar = (w) eVar.f2812c;
        if (resourceId == wVar.f2549b.f2850a) {
            throw new IllegalArgumentException(("Start destination " + resourceId + " cannot use the same id as the graph " + wVar).toString());
        }
        eVar.f2810a = resourceId;
        eVar.f2811b = null;
        if (resourceId <= 16777215) {
            strValueOf = String.valueOf(resourceId);
        } else {
            try {
                strValueOf = context.getResources().getResourceName(resourceId);
                q1.d.b(strValueOf);
            } catch (Resources.NotFoundException unused) {
                strValueOf = String.valueOf(resourceId);
            }
        }
        eVar.f2811b = strValueOf;
        typedArrayObtainAttributes.recycle();
    }

    @Override // f0.v
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof w) || !super.equals(obj)) {
            return false;
        }
        i0.e eVar = this.f2552g;
        int iE = ((o.k) eVar.d).e();
        i0.e eVar2 = ((w) obj).f2552g;
        if (iE != ((o.k) eVar2.d).e() || eVar.f2810a != eVar2.f2810a) {
            return false;
        }
        o.k kVar = (o.k) eVar.d;
        q1.d.e(kVar, "<this>");
        for (v vVar : w1.f.x(new j1.c(1, kVar))) {
            if (!vVar.equals(((o.k) eVar2.d).b(vVar.f2549b.f2850a))) {
                return false;
            }
        }
        return true;
    }

    public final void f(v vVar) {
        q1.d.e(vVar, "node");
        i0.e eVar = this.f2552g;
        eVar.getClass();
        i0.l lVar = vVar.f2549b;
        int i = lVar.f2850a;
        String str = (String) lVar.d;
        if (i == 0 && str == null) {
            throw new IllegalArgumentException("Destinations must have an id or route. Call setId(), setRoute(), or include an android:id or app:route in your navigation XML.");
        }
        w wVar = (w) eVar.f2812c;
        String str2 = (String) wVar.f2549b.d;
        if (str2 != null && q1.d.a(str, str2)) {
            throw new IllegalArgumentException(("Destination " + vVar + " cannot have the same route as graph " + wVar).toString());
        }
        if (i == wVar.f2549b.f2850a) {
            throw new IllegalArgumentException(("Destination " + vVar + " cannot have the same id as graph " + wVar).toString());
        }
        o.k kVar = (o.k) eVar.d;
        v vVar2 = (v) kVar.b(i);
        if (vVar2 == vVar) {
            return;
        }
        if (vVar.f2550c != null) {
            throw new IllegalStateException("Destination already has a parent set. Call NavGraph.remove() to remove the previous parent.");
        }
        if (vVar2 != null) {
            vVar2.f2550c = null;
        }
        vVar.f2550c = wVar;
        kVar.d(lVar.f2850a, vVar);
    }

    public final v g(int i) {
        i0.e eVar = this.f2552g;
        return eVar.a(i, (w) eVar.f2812c, null, false);
    }

    public final u h(C0182l c0182l, v vVar) {
        q1.d.e(vVar, "lastVisited");
        return this.f2552g.b(super.d(c0182l), c0182l, true, vVar);
    }

    @Override // f0.v
    public final int hashCode() {
        i0.e eVar = this.f2552g;
        int iC = eVar.f2810a;
        o.k kVar = (o.k) eVar.d;
        int iE = kVar.e();
        for (int i = 0; i < iE; i++) {
            iC = (((iC * 31) + kVar.c(i)) * 31) + ((v) kVar.f(i)).hashCode();
        }
        return iC;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        i0.e eVar = this.f2552g;
        eVar.getClass();
        return new i0.m(eVar);
    }

    @Override // f0.v
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        i0.e eVar = this.f2552g;
        eVar.getClass();
        eVar.getClass();
        v vVarG = g(eVar.f2810a);
        sb.append(" startDestination=");
        if (vVarG == null) {
            String str = eVar.f2811b;
            if (str != null) {
                sb.append(str);
            } else {
                sb.append("0x" + Integer.toHexString(eVar.f2810a));
            }
        } else {
            sb.append("{");
            sb.append(vVarG.toString());
            sb.append("}");
        }
        String string = sb.toString();
        q1.d.d(string, "toString(...)");
        return string;
    }
}
