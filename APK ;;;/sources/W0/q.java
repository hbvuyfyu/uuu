package W0;

import android.content.Context;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.widget.EditText;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;

/* JADX INFO: loaded from: classes2.dex */
public abstract class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextInputLayout f1079a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p f1080b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f1081c;
    public final CheckableImageButton d;

    public q(p pVar) {
        this.f1079a = pVar.f1060a;
        this.f1080b = pVar;
        this.f1081c = pVar.getContext();
        this.d = pVar.f1065g;
    }

    public void a() {
    }

    public void b() {
    }

    public int c() {
        return 0;
    }

    public int d() {
        return 0;
    }

    public View.OnFocusChangeListener e() {
        return null;
    }

    public View.OnClickListener f() {
        return null;
    }

    public View.OnFocusChangeListener g() {
        return null;
    }

    public Q.b h() {
        return null;
    }

    public boolean i(int i) {
        return true;
    }

    public boolean j() {
        return false;
    }

    public boolean k() {
        return this instanceof k;
    }

    public boolean l() {
        return false;
    }

    public void m(EditText editText) {
    }

    public void n(M.k kVar) {
    }

    public void o(AccessibilityEvent accessibilityEvent) {
    }

    public void p(boolean z2) {
    }

    public final void q() {
        this.f1080b.f(false);
    }

    public void r() {
    }

    public void s() {
    }
}
