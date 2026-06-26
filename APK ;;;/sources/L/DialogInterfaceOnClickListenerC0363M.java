package l;

import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.widget.ListAdapter;
import androidx.appcompat.app.AlertController$RecycleListView;
import g.C0305b;
import g.DialogInterfaceC0309f;

/* JADX INFO: renamed from: l.M, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class DialogInterfaceOnClickListenerC0363M implements InterfaceC0374S, DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public DialogInterfaceC0309f f3176a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public C0365N f3177b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public CharSequence f3178c;
    public final /* synthetic */ C0376T d;

    public DialogInterfaceOnClickListenerC0363M(C0376T c0376t) {
        this.d = c0376t;
    }

    @Override // l.InterfaceC0374S
    public final boolean a() {
        DialogInterfaceC0309f dialogInterfaceC0309f = this.f3176a;
        if (dialogInterfaceC0309f != null) {
            return dialogInterfaceC0309f.isShowing();
        }
        return false;
    }

    @Override // l.InterfaceC0374S
    public final CharSequence b() {
        return this.f3178c;
    }

    @Override // l.InterfaceC0374S
    public final void c(int i) {
        Log.e("AppCompatSpinner", "Cannot set horizontal offset for MODE_DIALOG, ignoring");
    }

    @Override // l.InterfaceC0374S
    public final int d() {
        return 0;
    }

    @Override // l.InterfaceC0374S
    public final void dismiss() {
        DialogInterfaceC0309f dialogInterfaceC0309f = this.f3176a;
        if (dialogInterfaceC0309f != null) {
            dialogInterfaceC0309f.dismiss();
            this.f3176a = null;
        }
    }

    @Override // l.InterfaceC0374S
    public final void g(int i, int i2) {
        if (this.f3177b == null) {
            return;
        }
        C0376T c0376t = this.d;
        D0.f fVar = new D0.f(c0376t.getPopupContext());
        CharSequence charSequence = this.f3178c;
        C0305b c0305b = (C0305b) fVar.f292b;
        if (charSequence != null) {
            c0305b.d = charSequence;
        }
        C0365N c0365n = this.f3177b;
        int selectedItemPosition = c0376t.getSelectedItemPosition();
        c0305b.f2697g = c0365n;
        c0305b.h = this;
        c0305b.f2698j = selectedItemPosition;
        c0305b.i = true;
        DialogInterfaceC0309f dialogInterfaceC0309fA = fVar.a();
        this.f3176a = dialogInterfaceC0309fA;
        AlertController$RecycleListView alertController$RecycleListView = dialogInterfaceC0309fA.f2721f.f2703e;
        alertController$RecycleListView.setTextDirection(i);
        alertController$RecycleListView.setTextAlignment(i2);
        this.f3176a.show();
    }

    @Override // l.InterfaceC0374S
    public final void h(CharSequence charSequence) {
        this.f3178c = charSequence;
    }

    @Override // l.InterfaceC0374S
    public final int i() {
        return 0;
    }

    @Override // l.InterfaceC0374S
    public final void j(Drawable drawable) {
        Log.e("AppCompatSpinner", "Cannot set popup background for MODE_DIALOG, ignoring");
    }

    @Override // l.InterfaceC0374S
    public final void k(int i) {
        Log.e("AppCompatSpinner", "Cannot set vertical offset for MODE_DIALOG, ignoring");
    }

    @Override // l.InterfaceC0374S
    public final Drawable l() {
        return null;
    }

    @Override // l.InterfaceC0374S
    public final void m(ListAdapter listAdapter) {
        this.f3177b = (C0365N) listAdapter;
    }

    @Override // l.InterfaceC0374S
    public final void n(int i) {
        Log.e("AppCompatSpinner", "Cannot set horizontal (original) offset for MODE_DIALOG, ignoring");
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        C0376T c0376t = this.d;
        c0376t.setSelection(i);
        if (c0376t.getOnItemClickListener() != null) {
            c0376t.performItemClick(null, i, this.f3177b.getItemId(i));
        }
        dismiss();
    }
}
