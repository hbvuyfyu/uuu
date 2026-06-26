package M;

import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends ClickableSpan {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f585a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final k f586b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f587c;

    public a(int i, k kVar, int i2) {
        this.f585a = i;
        this.f586b = kVar;
        this.f587c = i2;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        Bundle bundle = new Bundle();
        bundle.putInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", this.f585a);
        this.f586b.f599a.performAction(this.f587c, bundle);
    }
}
