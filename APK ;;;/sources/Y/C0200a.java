package Y;

import android.util.Log;
import java.io.PrintWriter;
import java.lang.reflect.Modifier;
import java.util.ArrayList;

/* JADX INFO: renamed from: Y.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0200a implements O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f1242a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1243b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1244c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1245e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f1246f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f1247g;
    public boolean h;
    public String i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f1248j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public CharSequence f1249k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f1250l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public CharSequence f1251m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public ArrayList f1252n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public ArrayList f1253o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f1254p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final S f1255q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f1256r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f1257s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f1258t;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0200a(S s2) {
        this();
        s2.E();
        B b2 = s2.f1203u;
        if (b2 != null) {
            b2.f1141f.getClassLoader();
        }
        this.f1257s = -1;
        this.f1258t = false;
        this.f1255q = s2;
    }

    @Override // Y.O
    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        if (S.H(2)) {
            Log.v("FragmentManager", "Run: " + this);
        }
        arrayList.add(this);
        arrayList2.add(Boolean.FALSE);
        if (!this.f1247g) {
            return true;
        }
        S s2 = this.f1255q;
        if (s2.d == null) {
            s2.d = new ArrayList();
        }
        s2.d.add(this);
        return true;
    }

    public final void b(Z z2) {
        this.f1242a.add(z2);
        z2.d = this.f1243b;
        z2.f1239e = this.f1244c;
        z2.f1240f = this.d;
        z2.f1241g = this.f1245e;
    }

    public final void c(int i) {
        if (this.f1247g) {
            if (S.H(2)) {
                Log.v("FragmentManager", "Bump nesting in " + this + " by " + i);
            }
            ArrayList arrayList = this.f1242a;
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                Z z2 = (Z) arrayList.get(i2);
                AbstractComponentCallbacksC0222x abstractComponentCallbacksC0222x = z2.f1237b;
                if (abstractComponentCallbacksC0222x != null) {
                    abstractComponentCallbacksC0222x.f1378r += i;
                    if (S.H(2)) {
                        Log.v("FragmentManager", "Bump nesting of " + z2.f1237b + " to " + z2.f1237b.f1378r);
                    }
                }
            }
        }
    }

    public final int d(boolean z2) {
        if (this.f1256r) {
            throw new IllegalStateException("commit already called");
        }
        if (S.H(2)) {
            Log.v("FragmentManager", "Commit: " + this);
            PrintWriter printWriter = new PrintWriter(new b0());
            f("  ", printWriter, true);
            printWriter.close();
        }
        this.f1256r = true;
        boolean z3 = this.f1247g;
        S s2 = this.f1255q;
        if (z3) {
            this.f1257s = s2.i.getAndIncrement();
        } else {
            this.f1257s = -1;
        }
        s2.w(this, z2);
        return this.f1257s;
    }

    public final void e(int i, AbstractComponentCallbacksC0222x abstractComponentCallbacksC0222x, String str, int i2) {
        String str2 = abstractComponentCallbacksC0222x.f1354L;
        if (str2 != null) {
            Z.d.c(abstractComponentCallbacksC0222x, str2);
        }
        Class<?> cls = abstractComponentCallbacksC0222x.getClass();
        int modifiers = cls.getModifiers();
        if (cls.isAnonymousClass() || !Modifier.isPublic(modifiers) || (cls.isMemberClass() && !Modifier.isStatic(modifiers))) {
            throw new IllegalStateException("Fragment " + cls.getCanonicalName() + " must be a public static class to be  properly recreated from instance state.");
        }
        if (str != null) {
            String str3 = abstractComponentCallbacksC0222x.f1385y;
            if (str3 != null && !str.equals(str3)) {
                throw new IllegalStateException("Can't change tag of fragment " + abstractComponentCallbacksC0222x + ": was " + abstractComponentCallbacksC0222x.f1385y + " now " + str);
            }
            abstractComponentCallbacksC0222x.f1385y = str;
        }
        if (i != 0) {
            if (i == -1) {
                throw new IllegalArgumentException("Can't add fragment " + abstractComponentCallbacksC0222x + " with tag " + str + " to container view with no id");
            }
            int i3 = abstractComponentCallbacksC0222x.f1383w;
            if (i3 != 0 && i3 != i) {
                throw new IllegalStateException("Can't change container ID of fragment " + abstractComponentCallbacksC0222x + ": was " + abstractComponentCallbacksC0222x.f1383w + " now " + i);
            }
            abstractComponentCallbacksC0222x.f1383w = i;
            abstractComponentCallbacksC0222x.f1384x = i;
        }
        b(new Z(i2, abstractComponentCallbacksC0222x));
        abstractComponentCallbacksC0222x.f1379s = this.f1255q;
    }

    public final void f(String str, PrintWriter printWriter, boolean z2) {
        String str2;
        if (z2) {
            printWriter.print(str);
            printWriter.print("mName=");
            printWriter.print(this.i);
            printWriter.print(" mIndex=");
            printWriter.print(this.f1257s);
            printWriter.print(" mCommitted=");
            printWriter.println(this.f1256r);
            if (this.f1246f != 0) {
                printWriter.print(str);
                printWriter.print("mTransition=#");
                printWriter.print(Integer.toHexString(this.f1246f));
            }
            if (this.f1243b != 0 || this.f1244c != 0) {
                printWriter.print(str);
                printWriter.print("mEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f1243b));
                printWriter.print(" mExitAnim=#");
                printWriter.println(Integer.toHexString(this.f1244c));
            }
            if (this.d != 0 || this.f1245e != 0) {
                printWriter.print(str);
                printWriter.print("mPopEnterAnim=#");
                printWriter.print(Integer.toHexString(this.d));
                printWriter.print(" mPopExitAnim=#");
                printWriter.println(Integer.toHexString(this.f1245e));
            }
            if (this.f1248j != 0 || this.f1249k != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbTitleRes=#");
                printWriter.print(Integer.toHexString(this.f1248j));
                printWriter.print(" mBreadCrumbTitleText=");
                printWriter.println(this.f1249k);
            }
            if (this.f1250l != 0 || this.f1251m != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbShortTitleRes=#");
                printWriter.print(Integer.toHexString(this.f1250l));
                printWriter.print(" mBreadCrumbShortTitleText=");
                printWriter.println(this.f1251m);
            }
        }
        ArrayList arrayList = this.f1242a;
        if (arrayList.isEmpty()) {
            return;
        }
        printWriter.print(str);
        printWriter.println("Operations:");
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            Z z3 = (Z) arrayList.get(i);
            switch (z3.f1236a) {
                case 0:
                    str2 = "NULL";
                    break;
                case 1:
                    str2 = "ADD";
                    break;
                case 2:
                    str2 = "REPLACE";
                    break;
                case 3:
                    str2 = "REMOVE";
                    break;
                case 4:
                    str2 = "HIDE";
                    break;
                case 5:
                    str2 = "SHOW";
                    break;
                case 6:
                    str2 = "DETACH";
                    break;
                case 7:
                    str2 = "ATTACH";
                    break;
                case 8:
                    str2 = "SET_PRIMARY_NAV";
                    break;
                case 9:
                    str2 = "UNSET_PRIMARY_NAV";
                    break;
                case 10:
                    str2 = "OP_SET_MAX_LIFECYCLE";
                    break;
                default:
                    str2 = "cmd=" + z3.f1236a;
                    break;
            }
            printWriter.print(str);
            printWriter.print("  Op #");
            printWriter.print(i);
            printWriter.print(": ");
            printWriter.print(str2);
            printWriter.print(" ");
            printWriter.println(z3.f1237b);
            if (z2) {
                if (z3.d != 0 || z3.f1239e != 0) {
                    printWriter.print(str);
                    printWriter.print("enterAnim=#");
                    printWriter.print(Integer.toHexString(z3.d));
                    printWriter.print(" exitAnim=#");
                    printWriter.println(Integer.toHexString(z3.f1239e));
                }
                if (z3.f1240f != 0 || z3.f1241g != 0) {
                    printWriter.print(str);
                    printWriter.print("popEnterAnim=#");
                    printWriter.print(Integer.toHexString(z3.f1240f));
                    printWriter.print(" popExitAnim=#");
                    printWriter.println(Integer.toHexString(z3.f1241g));
                }
            }
        }
    }

    public final void g(AbstractComponentCallbacksC0222x abstractComponentCallbacksC0222x) {
        S s2 = abstractComponentCallbacksC0222x.f1379s;
        if (s2 == null || s2 == this.f1255q) {
            b(new Z(8, abstractComponentCallbacksC0222x));
            return;
        }
        throw new IllegalStateException("Cannot setPrimaryNavigation for Fragment attached to a different FragmentManager. Fragment " + abstractComponentCallbacksC0222x.toString() + " is already attached to a FragmentManager.");
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("BackStackEntry{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        if (this.f1257s >= 0) {
            sb.append(" #");
            sb.append(this.f1257s);
        }
        if (this.i != null) {
            sb.append(" ");
            sb.append(this.i);
        }
        sb.append("}");
        return sb.toString();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0200a(C0200a c0200a) {
        this();
        c0200a.f1255q.E();
        B b2 = c0200a.f1255q.f1203u;
        if (b2 != null) {
            b2.f1141f.getClassLoader();
        }
        for (Z z2 : c0200a.f1242a) {
            ArrayList arrayList = this.f1242a;
            Z z3 = new Z();
            z3.f1236a = z2.f1236a;
            z3.f1237b = z2.f1237b;
            z3.f1238c = z2.f1238c;
            z3.d = z2.d;
            z3.f1239e = z2.f1239e;
            z3.f1240f = z2.f1240f;
            z3.f1241g = z2.f1241g;
            z3.h = z2.h;
            z3.i = z2.i;
            arrayList.add(z3);
        }
        this.f1243b = c0200a.f1243b;
        this.f1244c = c0200a.f1244c;
        this.d = c0200a.d;
        this.f1245e = c0200a.f1245e;
        this.f1246f = c0200a.f1246f;
        this.f1247g = c0200a.f1247g;
        this.h = c0200a.h;
        this.i = c0200a.i;
        this.f1250l = c0200a.f1250l;
        this.f1251m = c0200a.f1251m;
        this.f1248j = c0200a.f1248j;
        this.f1249k = c0200a.f1249k;
        if (c0200a.f1252n != null) {
            ArrayList arrayList2 = new ArrayList();
            this.f1252n = arrayList2;
            arrayList2.addAll(c0200a.f1252n);
        }
        if (c0200a.f1253o != null) {
            ArrayList arrayList3 = new ArrayList();
            this.f1253o = arrayList3;
            arrayList3.addAll(c0200a.f1253o);
        }
        this.f1254p = c0200a.f1254p;
        this.f1257s = -1;
        this.f1258t = false;
        this.f1255q = c0200a.f1255q;
        this.f1256r = c0200a.f1256r;
        this.f1257s = c0200a.f1257s;
        this.f1258t = c0200a.f1258t;
    }

    public C0200a() {
        this.f1242a = new ArrayList();
        this.h = true;
        this.f1254p = false;
    }
}
