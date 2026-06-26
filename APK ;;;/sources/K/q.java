package k;

import android.view.CollapsibleActionView;
import android.view.View;
import android.widget.FrameLayout;
import j.InterfaceC0323b;

/* JADX INFO: loaded from: classes2.dex */
public final class q extends FrameLayout implements InterfaceC0323b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CollapsibleActionView f3081a;

    /* JADX WARN: Multi-variable type inference failed */
    public q(View view) {
        super(view.getContext());
        this.f3081a = (CollapsibleActionView) view;
        addView(view);
    }
}
