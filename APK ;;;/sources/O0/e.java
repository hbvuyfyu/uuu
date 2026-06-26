package O0;

import android.view.View;
import android.widget.Button;
import androidx.appcompat.widget.Toolbar;
import g.C0308e;
import j.AbstractC0322a;
import k.o;
import l.C0383W0;

/* JADX INFO: loaded from: classes2.dex */
public final class e implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f720a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f721b;

    public /* synthetic */ e(int i, Object obj) {
        this.f720a = i;
        this.f721b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f720a) {
            case 0:
                o itemData = ((c) view).getItemData();
                C0.b bVar = (C0.b) this.f721b;
                if (!bVar.f727E.q(itemData, bVar.f726D, 0)) {
                    itemData.setChecked(true);
                }
                break;
            case 1:
                com.google.android.material.datepicker.j jVar = (com.google.android.material.datepicker.j) this.f721b;
                int i = jVar.f2091a0;
                if (i == 2) {
                    jVar.M(1);
                } else if (i == 1) {
                    jVar.M(2);
                }
                break;
            case 2:
                C0308e c0308e = (C0308e) this.f721b;
                Button button = c0308e.f2704f;
                c0308e.f2718v.obtainMessage(1, c0308e.f2701b).sendToTarget();
                break;
            case 3:
                ((AbstractC0322a) this.f721b).a();
                break;
            default:
                C0383W0 c0383w0 = ((Toolbar) this.f721b).f1619L;
                o oVar = c0383w0 == null ? null : c0383w0.f3218b;
                if (oVar != null) {
                    oVar.collapseActionView();
                }
                break;
        }
    }
}
