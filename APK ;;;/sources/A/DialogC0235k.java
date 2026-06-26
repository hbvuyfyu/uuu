package a;

import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.window.OnBackInvokedDispatcher;
import androidx.lifecycle.C0264v;
import androidx.lifecycle.EnumC0257n;
import androidx.lifecycle.InterfaceC0262t;
import com.camera.com.R;
import o0.InterfaceC0473d;
import p0.C0475a;

/* JADX INFO: renamed from: a.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class DialogC0235k extends Dialog implements InterfaceC0262t, InterfaceC0473d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C0264v f1463a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C.j f1464b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final v f1465c;

    public DialogC0235k(Context context, int i) {
        super(context, i);
        this.f1464b = new C.j(new C0475a(this, new C0228d(4, this)), 15);
        this.f1465c = new v(new F0.b(11, this));
    }

    public static void a(DialogC0235k dialogC0235k) {
        q1.d.e(dialogC0235k, "this$0");
        super.onBackPressed();
    }

    @Override // android.app.Dialog
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        q1.d.e(view, "view");
        c();
        super.addContentView(view, layoutParams);
    }

    @Override // o0.InterfaceC0473d
    public final C.j b() {
        return (C.j) this.f1464b.f242c;
    }

    public final void c() {
        Window window = getWindow();
        q1.d.b(window);
        View decorView = window.getDecorView();
        q1.d.d(decorView, "window!!.decorView");
        decorView.setTag(R.id.view_tree_lifecycle_owner, this);
        Window window2 = getWindow();
        q1.d.b(window2);
        View decorView2 = window2.getDecorView();
        q1.d.d(decorView2, "window!!.decorView");
        decorView2.setTag(R.id.view_tree_on_back_pressed_dispatcher_owner, this);
        Window window3 = getWindow();
        q1.d.b(window3);
        View decorView3 = window3.getDecorView();
        q1.d.d(decorView3, "window!!.decorView");
        decorView3.setTag(R.id.view_tree_saved_state_registry_owner, this);
    }

    @Override // androidx.lifecycle.InterfaceC0262t
    public final C0264v d() {
        C0264v c0264v = this.f1463a;
        if (c0264v != null) {
            return c0264v;
        }
        C0264v c0264v2 = new C0264v(this);
        this.f1463a = c0264v2;
        return c0264v2;
    }

    @Override // android.app.Dialog
    public final void onBackPressed() {
        this.f1465c.a();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT >= 33) {
            OnBackInvokedDispatcher onBackInvokedDispatcher = getOnBackInvokedDispatcher();
            q1.d.d(onBackInvokedDispatcher, "onBackInvokedDispatcher");
            v vVar = this.f1465c;
            vVar.getClass();
            vVar.f1492e = onBackInvokedDispatcher;
            vVar.b(vVar.f1494g);
        }
        this.f1464b.F(bundle);
        C0264v c0264v = this.f1463a;
        if (c0264v == null) {
            c0264v = new C0264v(this);
            this.f1463a = c0264v;
        }
        c0264v.d(EnumC0257n.ON_CREATE);
    }

    @Override // android.app.Dialog
    public final Bundle onSaveInstanceState() {
        Bundle bundleOnSaveInstanceState = super.onSaveInstanceState();
        q1.d.d(bundleOnSaveInstanceState, "super.onSaveInstanceState()");
        this.f1464b.G(bundleOnSaveInstanceState);
        return bundleOnSaveInstanceState;
    }

    @Override // android.app.Dialog
    public final void onStart() {
        super.onStart();
        C0264v c0264v = this.f1463a;
        if (c0264v == null) {
            c0264v = new C0264v(this);
            this.f1463a = c0264v;
        }
        c0264v.d(EnumC0257n.ON_RESUME);
    }

    @Override // android.app.Dialog
    public void onStop() {
        C0264v c0264v = this.f1463a;
        if (c0264v == null) {
            c0264v = new C0264v(this);
            this.f1463a = c0264v;
        }
        c0264v.d(EnumC0257n.ON_DESTROY);
        this.f1463a = null;
        super.onStop();
    }

    @Override // android.app.Dialog
    public void setContentView(int i) {
        c();
        super.setContentView(i);
    }

    @Override // android.app.Dialog
    public void setContentView(View view) {
        q1.d.e(view, "view");
        c();
        super.setContentView(view);
    }

    @Override // android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        q1.d.e(view, "view");
        c();
        super.setContentView(view, layoutParams);
    }
}
