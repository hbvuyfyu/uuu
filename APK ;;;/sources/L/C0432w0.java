package l;

import android.view.View;
import android.widget.AdapterView;

/* JADX INFO: renamed from: l.w0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0432w0 implements AdapterView.OnItemSelectedListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C0346D0 f3365a;

    public C0432w0(C0346D0 c0346d0) {
        this.f3365a = c0346d0;
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onItemSelected(AdapterView adapterView, View view, int i, long j2) {
        C0420q0 c0420q0;
        if (i == -1 || (c0420q0 = this.f3365a.f3130c) == null) {
            return;
        }
        c0420q0.setListSelectionHidden(false);
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onNothingSelected(AdapterView adapterView) {
    }
}
