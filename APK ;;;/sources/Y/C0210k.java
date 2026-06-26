package Y;

import android.animation.Animator;
import android.content.Context;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import com.camera.com.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.ListIterator;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: Y.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0210k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ViewGroup f1304a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f1305b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f1306c;
    public boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f1307e;

    public C0210k(ViewGroup viewGroup) {
        q1.d.e(viewGroup, "container");
        this.f1304a = viewGroup;
        this.f1305b = new ArrayList();
        this.f1306c = new ArrayList();
    }

    public static final C0210k f(ViewGroup viewGroup, S s2) {
        q1.d.e(viewGroup, "container");
        q1.d.e(s2, "fragmentManager");
        q1.d.d(s2.F(), "fragmentManager.specialEffectsControllerFactory");
        Object tag = viewGroup.getTag(R.id.special_effects_controller_view_tag);
        if (tag instanceof C0210k) {
            return (C0210k) tag;
        }
        C0210k c0210k = new C0210k(viewGroup);
        viewGroup.setTag(R.id.special_effects_controller_view_tag, c0210k);
        return c0210k;
    }

    public final void a(int i, int i2, Y y2) {
        synchronized (this.f1305b) {
            H.d dVar = new H.d();
            AbstractComponentCallbacksC0222x abstractComponentCallbacksC0222x = y2.f1234c;
            q1.d.d(abstractComponentCallbacksC0222x, "fragmentStateManager.fragment");
            d0 d0VarD = d(abstractComponentCallbacksC0222x);
            if (d0VarD != null) {
                d0VarD.c(i, i2);
                return;
            }
            final d0 d0Var = new d0(i, i2, y2, dVar);
            this.f1305b.add(d0Var);
            final int i3 = 0;
            d0Var.d.add(new Runnable(this) { // from class: Y.c0

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ C0210k f1279b;

                {
                    this.f1279b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    switch (i3) {
                        case 0:
                            C0210k c0210k = this.f1279b;
                            q1.d.e(c0210k, "this$0");
                            d0 d0Var2 = d0Var;
                            if (c0210k.f1305b.contains(d0Var2)) {
                                int i4 = d0Var2.f1283a;
                                View view = d0Var2.f1285c.f1349F;
                                q1.d.d(view, "operation.fragment.mView");
                                D.f.a(view, i4);
                            }
                            break;
                        default:
                            C0210k c0210k2 = this.f1279b;
                            q1.d.e(c0210k2, "this$0");
                            d0 d0Var3 = d0Var;
                            c0210k2.f1305b.remove(d0Var3);
                            c0210k2.f1306c.remove(d0Var3);
                            break;
                    }
                }
            });
            final int i4 = 1;
            d0Var.d.add(new Runnable(this) { // from class: Y.c0

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ C0210k f1279b;

                {
                    this.f1279b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    switch (i4) {
                        case 0:
                            C0210k c0210k = this.f1279b;
                            q1.d.e(c0210k, "this$0");
                            d0 d0Var2 = d0Var;
                            if (c0210k.f1305b.contains(d0Var2)) {
                                int i42 = d0Var2.f1283a;
                                View view = d0Var2.f1285c.f1349F;
                                q1.d.d(view, "operation.fragment.mView");
                                D.f.a(view, i42);
                            }
                            break;
                        default:
                            C0210k c0210k2 = this.f1279b;
                            q1.d.e(c0210k2, "this$0");
                            d0 d0Var3 = d0Var;
                            c0210k2.f1305b.remove(d0Var3);
                            c0210k2.f1306c.remove(d0Var3);
                            break;
                    }
                }
            });
        }
    }

    public final void b(ArrayList arrayList, boolean z2) {
        int i;
        Object obj;
        Object next;
        int i2;
        Context context;
        ArrayList arrayList2;
        boolean z3;
        final C0210k c0210k = this;
        Iterator it = arrayList.iterator();
        while (true) {
            i = 2;
            obj = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            d0 d0Var = (d0) next;
            View view = d0Var.f1285c.f1349F;
            q1.d.d(view, "operation.fragment.mView");
            if (view.getAlpha() != 0.0f || view.getVisibility() != 0) {
                int visibility = view.getVisibility();
                if (visibility == 0) {
                    if (d0Var.f1283a != 2) {
                        break;
                    }
                } else {
                    if (visibility != 4 && visibility != 8) {
                        throw new IllegalArgumentException(D.f.b("Unknown visibility ", visibility));
                    }
                }
            }
        }
        d0 d0Var2 = (d0) next;
        ListIterator listIterator = arrayList.listIterator(arrayList.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                break;
            }
            Object objPrevious = listIterator.previous();
            d0 d0Var3 = (d0) objPrevious;
            View view2 = d0Var3.f1285c.f1349F;
            q1.d.d(view2, "operation.fragment.mView");
            if (view2.getAlpha() != 0.0f || view2.getVisibility() != 0) {
                int visibility2 = view2.getVisibility();
                if (visibility2 == 0) {
                    continue;
                } else if (visibility2 != 4 && visibility2 != 8) {
                    throw new IllegalArgumentException(D.f.b("Unknown visibility ", visibility2));
                }
            }
            if (d0Var3.f1283a == 2) {
                obj = objPrevious;
                break;
            }
        }
        d0 d0Var4 = (d0) obj;
        if (S.H(2)) {
            Log.v("FragmentManager", "Executing operations from " + d0Var2 + " to " + d0Var4);
        }
        ArrayList arrayList3 = new ArrayList();
        ArrayList<C0207h> arrayList4 = new ArrayList();
        ArrayList arrayListZ0 = j1.j.z0(arrayList);
        AbstractComponentCallbacksC0222x abstractComponentCallbacksC0222x = ((d0) j1.j.r0(arrayList)).f1285c;
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            C0219u c0219u = ((d0) it2.next()).f1285c.f1351I;
            C0219u c0219u2 = abstractComponentCallbacksC0222x.f1351I;
            c0219u.f1336b = c0219u2.f1336b;
            c0219u.f1337c = c0219u2.f1337c;
            c0219u.d = c0219u2.d;
            c0219u.f1338e = c0219u2.f1338e;
        }
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            d0 d0Var5 = (d0) it3.next();
            H.d dVar = new H.d();
            d0Var5.d();
            LinkedHashSet linkedHashSet = d0Var5.f1286e;
            linkedHashSet.add(dVar);
            arrayList3.add(new C0205f(d0Var5, dVar, z2));
            H.d dVar2 = new H.d();
            d0Var5.d();
            linkedHashSet.add(dVar2);
            boolean z4 = !z2 ? d0Var5 != d0Var4 : d0Var5 != d0Var2;
            C0207h c0207h = new C0207h(d0Var5, dVar2);
            int i3 = d0Var5.f1283a;
            AbstractComponentCallbacksC0222x abstractComponentCallbacksC0222x2 = d0Var5.f1285c;
            if (i3 == 2) {
                if (z2) {
                    C0219u c0219u3 = abstractComponentCallbacksC0222x2.f1351I;
                } else {
                    abstractComponentCallbacksC0222x2.getClass();
                }
            } else if (z2) {
                C0219u c0219u4 = abstractComponentCallbacksC0222x2.f1351I;
            } else {
                abstractComponentCallbacksC0222x2.getClass();
            }
            if (d0Var5.f1283a == 2) {
                if (z2) {
                    C0219u c0219u5 = abstractComponentCallbacksC0222x2.f1351I;
                } else {
                    C0219u c0219u6 = abstractComponentCallbacksC0222x2.f1351I;
                }
            }
            if (z4) {
                if (z2) {
                    C0219u c0219u7 = abstractComponentCallbacksC0222x2.f1351I;
                } else {
                    abstractComponentCallbacksC0222x2.getClass();
                }
            }
            arrayList4.add(c0207h);
            d0Var5.d.add(new U.k(arrayListZ0, d0Var5, c0210k, 1));
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ArrayList arrayList5 = new ArrayList();
        for (Object obj2 : arrayList4) {
            if (!((C0207h) obj2).h()) {
                arrayList5.add(obj2);
            }
        }
        ArrayList arrayList6 = new ArrayList();
        Iterator it4 = arrayList5.iterator();
        while (it4.hasNext()) {
            ((C0207h) it4.next()).getClass();
        }
        Iterator it5 = arrayList6.iterator();
        while (it5.hasNext()) {
            ((C0207h) it5.next()).getClass();
        }
        for (C0207h c0207h2 : arrayList4) {
            linkedHashMap.put((d0) c0207h2.f1295a, Boolean.FALSE);
            c0207h2.d();
        }
        boolean zContainsValue = linkedHashMap.containsValue(Boolean.TRUE);
        ViewGroup viewGroup = c0210k.f1304a;
        Context context2 = viewGroup.getContext();
        ArrayList arrayList7 = new ArrayList();
        Iterator it6 = arrayList3.iterator();
        boolean z5 = false;
        while (true) {
            i2 = i;
            if (!it6.hasNext()) {
                break;
            }
            C0205f c0205f = (C0205f) it6.next();
            if (c0205f.h()) {
                c0205f.d();
            } else {
                q1.d.d(context2, "context");
                C.j jVarK = c0205f.k(context2);
                if (jVarK == null) {
                    c0205f.d();
                } else {
                    final Animator animator = (Animator) jVarK.f242c;
                    if (animator == null) {
                        arrayList7.add(c0205f);
                    } else {
                        final d0 d0Var6 = (d0) c0205f.f1295a;
                        context = context2;
                        boolean zA = q1.d.a(linkedHashMap.get(d0Var6), Boolean.TRUE);
                        AbstractComponentCallbacksC0222x abstractComponentCallbacksC0222x3 = d0Var6.f1285c;
                        if (zA) {
                            if (S.H(i2)) {
                                Log.v("FragmentManager", "Ignoring Animator set on " + abstractComponentCallbacksC0222x3 + " as this Fragment was involved in a Transition.");
                            }
                            c0205f.d();
                            c0210k = this;
                            context2 = context;
                            i = i2;
                        } else {
                            if (d0Var6.f1283a == 3) {
                                arrayList2 = arrayList7;
                                z3 = true;
                            } else {
                                arrayList2 = arrayList7;
                                z3 = false;
                            }
                            if (z3) {
                                arrayListZ0.remove(d0Var6);
                            }
                            View view3 = abstractComponentCallbacksC0222x3.f1349F;
                            viewGroup.startViewTransition(view3);
                            ArrayList arrayList8 = arrayList2;
                            ArrayList arrayList9 = arrayListZ0;
                            c0210k = this;
                            animator.addListener(new C0208i(c0210k, view3, z3, d0Var6, c0205f));
                            animator.setTarget(view3);
                            animator.start();
                            if (S.H(i2)) {
                                Log.v("FragmentManager", "Animator from operation " + d0Var6 + " has started.");
                            }
                            ((H.d) c0205f.f1296b).a(new H.c() { // from class: Y.d
                                @Override // H.c
                                public final void a() {
                                    d0 d0Var7 = d0Var6;
                                    q1.d.e(d0Var7, "$operation");
                                    animator.end();
                                    if (S.H(2)) {
                                        Log.v("FragmentManager", "Animator from operation " + d0Var7 + " has been canceled.");
                                    }
                                }
                            });
                            context2 = context;
                            i = i2;
                            arrayList7 = arrayList8;
                            arrayListZ0 = arrayList9;
                            z5 = true;
                        }
                    }
                }
            }
            context = context2;
            c0210k = this;
            context2 = context;
            i = i2;
        }
        Context context3 = context2;
        ArrayList<d0> arrayList10 = arrayListZ0;
        Iterator it7 = arrayList7.iterator();
        while (it7.hasNext()) {
            final C0205f c0205f2 = (C0205f) it7.next();
            final d0 d0Var7 = (d0) c0205f2.f1295a;
            AbstractComponentCallbacksC0222x abstractComponentCallbacksC0222x4 = d0Var7.f1285c;
            if (zContainsValue) {
                if (S.H(i2)) {
                    Log.v("FragmentManager", "Ignoring Animation set on " + abstractComponentCallbacksC0222x4 + " as Animations cannot run alongside Transitions.");
                }
                c0205f2.d();
            } else if (z5) {
                if (S.H(i2)) {
                    Log.v("FragmentManager", "Ignoring Animation set on " + abstractComponentCallbacksC0222x4 + " as Animations cannot run alongside Animators.");
                }
                c0205f2.d();
            } else {
                final View view4 = abstractComponentCallbacksC0222x4.f1349F;
                q1.d.d(context3, "context");
                C.j jVarK2 = c0205f2.k(context3);
                Iterator it8 = it7;
                if (jVarK2 == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                Animation animation = (Animation) jVarK2.f241b;
                if (animation == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                boolean z6 = z5;
                if (d0Var7.f1283a != 1) {
                    view4.startAnimation(animation);
                    c0205f2.d();
                } else {
                    viewGroup.startViewTransition(view4);
                    C c2 = new C(animation, viewGroup, view4);
                    c2.setAnimationListener(new AnimationAnimationListenerC0209j(c0205f2, c0210k, d0Var7, view4));
                    view4.startAnimation(c2);
                    if (S.H(i2)) {
                        Log.v("FragmentManager", "Animation from operation " + d0Var7 + " has started.");
                    }
                }
                ((H.d) c0205f2.f1296b).a(new H.c() { // from class: Y.e
                    @Override // H.c
                    public final void a() {
                        C0210k c0210k2 = c0210k;
                        q1.d.e(c0210k2, "this$0");
                        C0205f c0205f3 = c0205f2;
                        q1.d.e(c0205f3, "$animationInfo");
                        d0 d0Var8 = d0Var7;
                        q1.d.e(d0Var8, "$operation");
                        View view5 = view4;
                        view5.clearAnimation();
                        c0210k2.f1304a.endViewTransition(view5);
                        c0205f3.d();
                        if (S.H(2)) {
                            Log.v("FragmentManager", "Animation from operation " + d0Var8 + " has been cancelled.");
                        }
                    }
                });
                it7 = it8;
                z5 = z6;
            }
        }
        for (d0 d0Var8 : arrayList10) {
            View view5 = d0Var8.f1285c.f1349F;
            int i4 = d0Var8.f1283a;
            q1.d.d(view5, "view");
            D.f.a(view5, i4);
        }
        arrayList10.clear();
        if (S.H(i2)) {
            Log.v("FragmentManager", "Completed executing operations from " + d0Var2 + " to " + d0Var4);
        }
    }

    public final void c() {
        if (this.f1307e) {
            return;
        }
        ViewGroup viewGroup = this.f1304a;
        WeakHashMap weakHashMap = L.S.f493a;
        if (!viewGroup.isAttachedToWindow()) {
            e();
            this.d = false;
            return;
        }
        synchronized (this.f1305b) {
            try {
                if (!this.f1305b.isEmpty()) {
                    ArrayList<d0> arrayListZ0 = j1.j.z0(this.f1306c);
                    this.f1306c.clear();
                    for (d0 d0Var : arrayListZ0) {
                        if (S.H(2)) {
                            Log.v("FragmentManager", "SpecialEffectsController: Cancelling operation " + d0Var);
                        }
                        d0Var.a();
                        if (!d0Var.f1288g) {
                            this.f1306c.add(d0Var);
                        }
                    }
                    g();
                    ArrayList arrayListZ02 = j1.j.z0(this.f1305b);
                    this.f1305b.clear();
                    this.f1306c.addAll(arrayListZ02);
                    if (S.H(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Executing pending operations");
                    }
                    Iterator it = arrayListZ02.iterator();
                    while (it.hasNext()) {
                        ((d0) it.next()).d();
                    }
                    b(arrayListZ02, this.d);
                    this.d = false;
                    if (S.H(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Finished executing pending operations");
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final d0 d(AbstractComponentCallbacksC0222x abstractComponentCallbacksC0222x) {
        Object next;
        Iterator it = this.f1305b.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            d0 d0Var = (d0) next;
            if (q1.d.a(d0Var.f1285c, abstractComponentCallbacksC0222x) && !d0Var.f1287f) {
                break;
            }
        }
        return (d0) next;
    }

    public final void e() {
        if (S.H(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Forcing all operations to complete");
        }
        ViewGroup viewGroup = this.f1304a;
        WeakHashMap weakHashMap = L.S.f493a;
        boolean zIsAttachedToWindow = viewGroup.isAttachedToWindow();
        synchronized (this.f1305b) {
            try {
                g();
                Iterator it = this.f1305b.iterator();
                while (it.hasNext()) {
                    ((d0) it.next()).d();
                }
                for (d0 d0Var : j1.j.z0(this.f1306c)) {
                    if (S.H(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: " + (zIsAttachedToWindow ? "" : "Container " + this.f1304a + " is not attached to window. ") + "Cancelling running operation " + d0Var);
                    }
                    d0Var.a();
                }
                for (d0 d0Var2 : j1.j.z0(this.f1305b)) {
                    if (S.H(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: " + (zIsAttachedToWindow ? "" : "Container " + this.f1304a + " is not attached to window. ") + "Cancelling pending operation " + d0Var2);
                    }
                    d0Var2.a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void g() {
        for (d0 d0Var : this.f1305b) {
            int i = 2;
            if (d0Var.f1284b == 2) {
                int visibility = d0Var.f1285c.I().getVisibility();
                if (visibility != 0) {
                    i = 4;
                    if (visibility != 4) {
                        if (visibility != 8) {
                            throw new IllegalArgumentException(D.f.b("Unknown visibility ", visibility));
                        }
                        i = 3;
                    }
                }
                d0Var.c(i, 1);
            }
        }
    }
}
