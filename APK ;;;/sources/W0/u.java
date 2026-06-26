package W0;

import android.view.View;
import android.widget.AdapterView;
import l.C0346D0;
import l.C0369P;
import l.C0376T;

/* JADX INFO: loaded from: classes2.dex */
public final class u implements AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1112a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1113b;

    public /* synthetic */ u(int i, Object obj) {
        this.f1112a = i;
        this.f1113b = obj;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j2) {
        Object item;
        switch (this.f1112a) {
            case 0:
                w wVar = (w) this.f1113b;
                if (i < 0) {
                    C0346D0 c0346d0 = wVar.f1117e;
                    item = !c0346d0.f3150z.isShowing() ? null : c0346d0.f3130c.getSelectedItem();
                } else {
                    item = wVar.getAdapter().getItem(i);
                }
                w.a(wVar, item);
                AdapterView.OnItemClickListener onItemClickListener = wVar.getOnItemClickListener();
                C0346D0 c0346d02 = wVar.f1117e;
                if (onItemClickListener != null) {
                    if (view == null || i < 0) {
                        view = c0346d02.f3150z.isShowing() ? c0346d02.f3130c.getSelectedView() : null;
                        i = !c0346d02.f3150z.isShowing() ? -1 : c0346d02.f3130c.getSelectedItemPosition();
                        j2 = !c0346d02.f3150z.isShowing() ? Long.MIN_VALUE : c0346d02.f3130c.getSelectedItemId();
                    }
                    onItemClickListener.onItemClick(c0346d02.f3130c, view, i, j2);
                }
                c0346d02.dismiss();
                break;
            default:
                C0369P c0369p = (C0369P) this.f1113b;
                c0369p.f3193E.setSelection(i);
                C0376T c0376t = c0369p.f3193E;
                if (c0376t.getOnItemClickListener() != null) {
                    c0376t.performItemClick(view, i, c0369p.f3190B.getItemId(i));
                }
                c0369p.dismiss();
                break;
        }
    }
}
