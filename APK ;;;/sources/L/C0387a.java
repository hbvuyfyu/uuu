package l;

import androidx.appcompat.widget.ActionBarContextView;

/* JADX INFO: renamed from: l.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0387a implements L.Z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f3233a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3234b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ActionBarContextView f3235c;

    public C0387a(ActionBarContextView actionBarContextView) {
        this.f3235c = actionBarContextView;
    }

    @Override // L.Z
    public final void a() {
        if (this.f3233a) {
            return;
        }
        ActionBarContextView actionBarContextView = this.f3235c;
        actionBarContextView.f1544f = null;
        super/*android.view.View*/.setVisibility(this.f3234b);
    }

    @Override // L.Z
    public final void b() {
        this.f3233a = true;
    }

    @Override // L.Z
    public final void c() {
        super/*android.view.View*/.setVisibility(0);
        this.f3233a = false;
    }
}
