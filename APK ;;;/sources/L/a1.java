package l;

import android.content.Context;
import android.view.View;
import android.view.Window;
import k.C0333a;

/* JADX INFO: loaded from: classes2.dex */
public final class a1 implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0333a f3237a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b1 f3238b;

    public a1(b1 b1Var) {
        this.f3238b = b1Var;
        Context context = b1Var.f3245a.getContext();
        CharSequence charSequence = b1Var.h;
        C0333a c0333a = new C0333a();
        c0333a.f2973e = 4096;
        c0333a.f2975g = 4096;
        c0333a.f2978l = null;
        c0333a.f2979m = null;
        c0333a.f2980n = false;
        c0333a.f2981o = false;
        c0333a.f2982p = 16;
        c0333a.i = context;
        c0333a.f2970a = charSequence;
        this.f3237a = c0333a;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        b1 b1Var = this.f3238b;
        Window.Callback callback = b1Var.f3252k;
        if (callback == null || !b1Var.f3253l) {
            return;
        }
        callback.onMenuItemSelected(0, this.f3237a);
    }
}
