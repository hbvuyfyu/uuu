package g;

import android.content.DialogInterface;
import android.view.View;
import android.widget.AdapterView;

/* JADX INFO: renamed from: g.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0304a implements AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C0308e f2690a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0305b f2691b;

    public C0304a(C0305b c0305b, C0308e c0308e) {
        this.f2691b = c0305b;
        this.f2690a = c0308e;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j2) {
        C0305b c0305b = this.f2691b;
        DialogInterface.OnClickListener onClickListener = c0305b.h;
        C0308e c0308e = this.f2690a;
        onClickListener.onClick(c0308e.f2701b, i);
        if (c0305b.i) {
            return;
        }
        c0308e.f2701b.dismiss();
    }
}
