package a;

import Y.G;
import Y.S;
import android.content.Context;
import android.os.Bundle;
import androidx.lifecycle.C0264v;
import androidx.lifecycle.InterfaceC0262t;
import androidx.lifecycle.L;
import androidx.lifecycle.V;
import androidx.lifecycle.W;
import androidx.navigation.fragment.NavHostFragment;
import com.camera.com.R;
import f0.C0300j;
import f0.y;
import f0.z;
import g.AbstractActivityC0312i;
import h0.C0320d;
import h0.C0321e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import l.AbstractC0437z;
import o0.C0470a;
import o0.InterfaceC0473d;

/* JADX INFO: renamed from: a.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0228d implements p1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1435a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1436b;

    public /* synthetic */ C0228d(int i, Object obj) {
        this.f1435a = i;
        this.f1436b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // p1.a
    public final Object a() throws Throwable {
        Throwable th;
        int i;
        Bundle bundle;
        C0264v c0264vD;
        switch (this.f1435a) {
            case 0:
                ((AbstractActivityC0312i) this.f1436b).reportFullyDrawn();
                return null;
            case 1:
                return L.e((W) this.f1436b);
            case 2:
                NavHostFragment navHostFragment = (NavHostFragment) this.f1436b;
                Context contextH = navHostFragment.h();
                if (contextH == null) {
                    throw new IllegalStateException("NavController cannot be created before the fragment is attached");
                }
                y yVar = new y(contextH);
                i0.j jVar = yVar.f2555b;
                jVar.getClass();
                if (!navHostFragment.equals(jVar.f2835m)) {
                    InterfaceC0262t interfaceC0262t = jVar.f2835m;
                    C0321e c0321e = jVar.f2839q;
                    if (interfaceC0262t != null && (c0264vD = interfaceC0262t.d()) != null) {
                        c0264vD.f(c0321e);
                    }
                    jVar.f2835m = navHostFragment;
                    navHostFragment.f1356N.a(c0321e);
                }
                V vC = navHostFragment.c();
                if (!q1.d.a(jVar.f2836n, U.t.y(vC))) {
                    if (!jVar.f2830f.isEmpty()) {
                        throw new IllegalStateException("ViewModelStore should be set before setGraph call");
                    }
                    jVar.f2836n = U.t.y(vC);
                }
                Context contextH2 = navHostFragment.H();
                S sG = navHostFragment.g();
                q1.d.d(sG, "getChildFragmentManager(...)");
                C0320d c0320d = new C0320d(contextH2, sG);
                f0.L l2 = jVar.f2840r;
                l2.a(c0320d);
                Context contextH3 = navHostFragment.H();
                S sG2 = navHostFragment.g();
                q1.d.d(sG2, "getChildFragmentManager(...)");
                int i2 = navHostFragment.f1383w;
                if (i2 == 0 || i2 == -1) {
                    i2 = R.id.nav_host_fragment_container;
                }
                l2.a(new h0.j(contextH3, sG2, i2));
                Bundle bundleB = ((C.j) navHostFragment.f1360R.f242c).b("android-support-nav:fragment:navControllerState");
                Throwable th2 = null;
                if (bundleB != null) {
                    bundleB.setClassLoader(contextH.getClassLoader());
                    if (bundleB.containsKey("android-support-nav:controller:navigatorState")) {
                        bundle = bundleB.getBundle("android-support-nav:controller:navigatorState");
                        if (bundle == null) {
                            AbstractC0437z.p("android-support-nav:controller:navigatorState");
                            throw null;
                        }
                    } else {
                        bundle = null;
                    }
                    jVar.d = bundle;
                    jVar.f2829e = bundleB.containsKey("android-support-nav:controller:backStack") ? (Bundle[]) AbstractC0437z.m(bundleB, "android-support-nav:controller:backStack").toArray(new Bundle[0]) : null;
                    LinkedHashMap linkedHashMap = jVar.f2834l;
                    linkedHashMap.clear();
                    if (bundleB.containsKey("android-support-nav:controller:backStackDestIds") && bundleB.containsKey("android-support-nav:controller:backStackIds")) {
                        int[] intArray = bundleB.getIntArray("android-support-nav:controller:backStackDestIds");
                        if (intArray == null) {
                            AbstractC0437z.p("android-support-nav:controller:backStackDestIds");
                            throw null;
                        }
                        ArrayList<String> stringArrayList = bundleB.getStringArrayList("android-support-nav:controller:backStackIds");
                        if (stringArrayList == null) {
                            AbstractC0437z.p("android-support-nav:controller:backStackIds");
                            throw null;
                        }
                        int length = intArray.length;
                        int i3 = 0;
                        int i4 = 0;
                        while (i3 < length) {
                            int i5 = i4 + 1;
                            Throwable th3 = th2;
                            jVar.f2833k.put(Integer.valueOf(intArray[i3]), !q1.d.a(stringArrayList.get(i4), "") ? (String) stringArrayList.get(i4) : th3);
                            i3++;
                            th2 = th3;
                            i4 = i5;
                        }
                    }
                    th = th2;
                    if (bundleB.containsKey("android-support-nav:controller:backStackStates")) {
                        ArrayList<String> stringArrayList2 = bundleB.getStringArrayList("android-support-nav:controller:backStackStates");
                        if (stringArrayList2 == null) {
                            AbstractC0437z.p("android-support-nav:controller:backStackStates");
                            throw th;
                        }
                        for (String str : stringArrayList2) {
                            String str2 = "android-support-nav:controller:backStackStates:" + str;
                            q1.d.e(str2, "key");
                            if (bundleB.containsKey(str2)) {
                                ArrayList arrayListM = AbstractC0437z.m(bundleB, "android-support-nav:controller:backStackStates:" + str);
                                j1.h hVar = new j1.h(arrayListM.size());
                                Iterator it = arrayListM.iterator();
                                while (it.hasNext()) {
                                    hVar.addLast(new C0300j((Bundle) it.next()));
                                }
                                linkedHashMap.put(str, hVar);
                            }
                        }
                    }
                    i = 0;
                    boolean z2 = bundleB.getBoolean("android-support-nav:controller:deepLinkHandled", false);
                    Boolean boolValueOf = (z2 || !bundleB.getBoolean("android-support-nav:controller:deepLinkHandled", true)) ? Boolean.valueOf(z2) : th;
                    yVar.f2557e = boolValueOf != 0 ? boolValueOf.booleanValue() : false;
                } else {
                    th = null;
                    i = 0;
                }
                ((C.j) navHostFragment.f1360R.f242c).I("android-support-nav:fragment:navControllerState", new G(2, yVar));
                Bundle bundleB2 = ((C.j) navHostFragment.f1360R.f242c).b("android-support-nav:fragment:graphId");
                if (bundleB2 != null) {
                    navHostFragment.f1803Y = bundleB2.getInt("android-support-nav:fragment:graphId");
                }
                ((C.j) navHostFragment.f1360R.f242c).I("android-support-nav:fragment:graphId", new G(3, navHostFragment));
                int i6 = navHostFragment.f1803Y;
                i1.f fVar = yVar.h;
                if (i6 != 0) {
                    jVar.p(((z) fVar.getValue()).b(i6), th);
                } else {
                    Throwable th4 = th;
                    Bundle bundle2 = navHostFragment.f1368f;
                    int i7 = bundle2 != null ? bundle2.getInt("android-support-nav:fragment:graphId") : i;
                    Bundle bundle3 = bundle2 != null ? bundle2.getBundle("android-support-nav:fragment:startDestinationArgs") : th4;
                    if (i7 != 0) {
                        jVar.p(((z) fVar.getValue()).b(i7), bundle3);
                    }
                }
                return yVar;
            case 3:
                String str3 = (String) this.f1436b;
                q1.d.e(str3, "uriPattern");
                return new f0.t(str3, null, null);
            default:
                InterfaceC0473d interfaceC0473d = (InterfaceC0473d) this.f1436b;
                interfaceC0473d.d().a(new C0470a(0, interfaceC0473d));
                return i1.g.f2869c;
        }
    }
}
