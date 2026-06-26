package l;

import androidx.appcompat.widget.ActionBarOverlayLayout;

/* JADX INFO: renamed from: l.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class RunnableC0391c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3257a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ActionBarOverlayLayout f3258b;

    public /* synthetic */ RunnableC0391c(ActionBarOverlayLayout actionBarOverlayLayout, int i) {
        this.f3257a = i;
        this.f3258b = actionBarOverlayLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f3257a) {
            case 0:
                ActionBarOverlayLayout actionBarOverlayLayout = this.f3258b;
                actionBarOverlayLayout.h();
                actionBarOverlayLayout.f1581w = actionBarOverlayLayout.d.animate().translationY(0.0f).setListener(actionBarOverlayLayout.f1582x);
                break;
            default:
                ActionBarOverlayLayout actionBarOverlayLayout2 = this.f3258b;
                actionBarOverlayLayout2.h();
                actionBarOverlayLayout2.f1581w = actionBarOverlayLayout2.d.animate().translationY(-actionBarOverlayLayout2.d.getHeight()).setListener(actionBarOverlayLayout2.f1582x);
                break;
        }
    }
}
