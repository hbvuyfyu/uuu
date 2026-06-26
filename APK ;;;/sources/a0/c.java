package A0;

import C.j;
import L.C0176f;
import L.InterfaceC0173c;
import L.InterfaceC0175e;
import L.S;
import L.r;
import L.s0;
import L.u0;
import M.l;
import M.t;
import U.p;
import U.y;
import Y.B;
import Y.J;
import android.content.ClipData;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.view.ContentInfo;
import android.view.MenuItem;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.widget.ActionMenuView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.lifecycle.Q;
import androidx.lifecycle.T;
import androidx.profileinstaller.ProfileInstallReceiver;
import com.google.android.material.behavior.SwipeDismissBehavior;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Objects;
import java.util.WeakHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import k.E;
import k.RunnableC0337e;
import k.f;
import k.g;
import k.k;
import k.m;
import k.o;
import k.x;
import l.C0379U0;
import l.C0409l;
import l.InterfaceC0348E0;
import l.InterfaceC0415o;
import l0.e;
import q1.i;
import y.C0545d;

/* JADX INFO: loaded from: classes2.dex */
public class c implements t, E0.a, InterfaceC0173c, InterfaceC0175e, p, T, InterfaceC0348E0, x, k, e, r {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static c f211c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f212a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f213b;

    public /* synthetic */ c(int i, Object obj) {
        this.f212a = i;
        this.f213b = obj;
    }

    public boolean A(int i, int i2, Bundle bundle) {
        return false;
    }

    @Override // L.InterfaceC0173c
    public void a(Bundle bundle) {
        ((ContentInfo.Builder) this.f213b).setExtras(bundle);
    }

    @Override // k.x
    public void b(m mVar, boolean z2) {
        if (mVar instanceof E) {
            ((E) mVar).f2969z.k().c(false);
        }
        x xVar = ((C0409l) this.f213b).f3280e;
        if (xVar != null) {
            xVar.b(mVar, z2);
        }
    }

    @Override // L.InterfaceC0173c
    public void c(Uri uri) {
        ((ContentInfo.Builder) this.f213b).setLinkUri(uri);
    }

    @Override // L.InterfaceC0175e
    public int d() {
        return ((ContentInfo) this.f213b).getSource();
    }

    @Override // l.InterfaceC0348E0
    public void f(m mVar, o oVar) {
        g gVar = (g) this.f213b;
        gVar.f2996f.removeCallbacksAndMessages(null);
        ArrayList arrayList = gVar.h;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            } else if (mVar == ((f) arrayList.get(i)).f2991b) {
                break;
            } else {
                i++;
            }
        }
        if (i == -1) {
            return;
        }
        int i2 = i + 1;
        gVar.f2996f.postAtTime(new RunnableC0337e(this, i2 < arrayList.size() ? (f) arrayList.get(i2) : null, oVar, mVar), mVar, SystemClock.uptimeMillis() + 200);
    }

    @Override // k.x
    public boolean g(m mVar) {
        C0409l c0409l = (C0409l) this.f213b;
        if (mVar == c0409l.f3279c) {
            return false;
        }
        c0409l.f3298y = ((E) mVar).f2968A.f3055a;
        x xVar = c0409l.f3280e;
        if (xVar != null) {
            return xVar.g(mVar);
        }
        return false;
    }

    @Override // U.p
    public Object h() {
        return this;
    }

    @Override // L.InterfaceC0175e
    public ClipData i() {
        return ((ContentInfo) this.f213b).getClip();
    }

    @Override // M.t
    public boolean j(View view) {
        SwipeDismissBehavior swipeDismissBehavior = (SwipeDismissBehavior) this.f213b;
        if (!swipeDismissBehavior.r(view)) {
            return false;
        }
        WeakHashMap weakHashMap = S.f493a;
        boolean z2 = view.getLayoutDirection() == 1;
        int i = swipeDismissBehavior.d;
        view.offsetLeftAndRight((!(i == 0 && z2) && (i != 1 || z2)) ? view.getWidth() : -view.getWidth());
        view.setAlpha(0.0f);
        return true;
    }

    @Override // L.InterfaceC0173c
    public C0176f k() {
        return new C0176f(new c(((ContentInfo.Builder) this.f213b).build()));
    }

    @Override // l0.e
    public void l(int i, Serializable serializable) {
        String str;
        switch (i) {
            case 1:
                str = "RESULT_INSTALL_SUCCESS";
                break;
            case 2:
                str = "RESULT_ALREADY_INSTALLED";
                break;
            case 3:
                str = "RESULT_UNSUPPORTED_ART_VERSION";
                break;
            case 4:
                str = "RESULT_NOT_WRITABLE";
                break;
            case 5:
                str = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                break;
            case 6:
                str = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                break;
            case 7:
                str = "RESULT_IO_EXCEPTION";
                break;
            case 8:
                str = "RESULT_PARSE_EXCEPTION";
                break;
            case 9:
            default:
                str = "";
                break;
            case 10:
                str = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
                break;
            case 11:
                str = "RESULT_DELETE_SKIP_FILE_SUCCESS";
                break;
        }
        if (i == 6 || i == 7 || i == 8) {
            Log.e("ProfileInstaller", str, (Throwable) serializable);
        } else {
            Log.d("ProfileInstaller", str);
        }
        ((ProfileInstallReceiver) this.f213b).setResultCode(i);
    }

    @Override // L.InterfaceC0175e
    public int n() {
        return ((ContentInfo) this.f213b).getFlags();
    }

    @Override // l0.e
    public void o() {
        Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
    }

    @Override // k.k
    public void p(m mVar) {
        C0379U0 c0379u0 = ((ActionMenuView) this.f213b).f1590u;
        if (c0379u0 != null) {
            c0379u0.p(mVar);
        }
    }

    @Override // k.k
    public boolean q(m mVar, MenuItem menuItem) {
        InterfaceC0415o interfaceC0415o = ((ActionMenuView) this.f213b).f1595z;
        if (interfaceC0415o == null) {
            return false;
        }
        Iterator it = ((CopyOnWriteArrayList) ((C0379U0) interfaceC0415o).f3216a.G.f544c).iterator();
        while (it.hasNext()) {
            if (((J) it.next()).f1160a.o()) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.lifecycle.T
    public Q r(Class cls, c0.e eVar) {
        c0.f fVar;
        q1.b bVarA = i.a(cls);
        c0.f[] fVarArr = (c0.f[]) this.f213b;
        c0.f[] fVarArr2 = (c0.f[]) Arrays.copyOf(fVarArr, fVarArr.length);
        q1.d.e(fVarArr2, "initializers");
        int length = fVarArr2.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                fVar = null;
                break;
            }
            fVar = fVarArr2[i];
            if (fVar.f1933a.equals(bVarA)) {
                break;
            }
            i++;
        }
        Q q2 = fVar != null ? (Q) fVar.f1934b.c(eVar) : null;
        if (q2 != null) {
            return q2;
        }
        throw new IllegalArgumentException(("No initializer set for given class " + U.t.s(bVarA)).toString());
    }

    @Override // U.p
    public boolean s(CharSequence charSequence, int i, int i2, y yVar) {
        if (!TextUtils.equals(charSequence.subSequence(i, i2), (String) this.f213b)) {
            return true;
        }
        yVar.f981c = (yVar.f981c & 3) | 4;
        return false;
    }

    @Override // L.InterfaceC0175e
    public ContentInfo t() {
        return (ContentInfo) this.f213b;
    }

    public String toString() {
        switch (this.f212a) {
            case 4:
                return "ContentInfoCompat{" + ((ContentInfo) this.f213b) + "}";
            default:
                return super.toString();
        }
    }

    @Override // l.InterfaceC0348E0
    public void u(m mVar, o oVar) {
        ((g) this.f213b).f2996f.removeCallbacksAndMessages(mVar);
    }

    @Override // L.r
    public u0 v(View view, u0 u0Var) {
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) this.f213b;
        if (!Objects.equals(coordinatorLayout.f1680n, u0Var)) {
            coordinatorLayout.f1680n = u0Var;
            boolean z2 = u0Var.d() > 0;
            coordinatorLayout.f1681o = z2;
            coordinatorLayout.setWillNotDraw(!z2 && coordinatorLayout.getBackground() == null);
            s0 s0Var = u0Var.f571a;
            if (!s0Var.m()) {
                int childCount = coordinatorLayout.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = coordinatorLayout.getChildAt(i);
                    WeakHashMap weakHashMap = S.f493a;
                    if (childAt.getFitsSystemWindows() && ((C0545d) childAt.getLayoutParams()).f4394a != null && s0Var.m()) {
                        break;
                    }
                }
            }
            coordinatorLayout.requestLayout();
        }
        return u0Var;
    }

    @Override // L.InterfaceC0173c
    public void w(int i) {
        ((ContentInfo.Builder) this.f213b).setFlags(i);
    }

    public M.k x(int i) {
        return null;
    }

    public M.k y(int i) {
        return null;
    }

    public void z() {
        ((B) this.f213b).h.O();
    }

    public c(c0.f[] fVarArr) {
        this.f212a = 17;
        q1.d.e(fVarArr, "initializers");
        this.f213b = fVarArr;
    }

    public c(int i) {
        this.f212a = i;
        switch (i) {
            case 5:
                this.f213b = new l(this);
                break;
            case 12:
                this.f213b = new Object();
                new Handler(Looper.getMainLooper(), new V0.e(this));
                break;
        }
    }

    public c(TextView textView) {
        this.f212a = 14;
        this.f213b = new W.g(textView);
    }

    public c(EditText editText) {
        this.f212a = 13;
        this.f213b = new j(editText);
    }

    public c(ContentInfo contentInfo) {
        this.f212a = 4;
        contentInfo.getClass();
        this.f213b = D0.a.g(contentInfo);
    }

    public c(ClipData clipData, int i) {
        this.f212a = 3;
        this.f213b = D0.a.e(clipData, i);
    }
}
