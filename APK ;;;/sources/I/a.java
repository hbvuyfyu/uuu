package I;

import android.util.Log;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
import n0.H;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f435a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f436b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f437c;

    public /* synthetic */ a(Object obj, int i, int i2) {
        this.f435a = i2;
        this.f437c = obj;
        this.f436b = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f435a) {
            case 0:
                C.b bVar = (C.b) ((A0.c) this.f437c).f213b;
                if (bVar != null) {
                    bVar.g(this.f436b);
                }
                break;
            case 1:
                ((O0.c) this.f437c).j(this.f436b);
                break;
            case 2:
                ArrayList arrayList = (ArrayList) this.f437c;
                int size = arrayList.size();
                int i = 0;
                if (this.f436b == 1) {
                    while (i < size) {
                        ((U.g) arrayList.get(i)).a();
                        i++;
                    }
                } else {
                    while (i < size) {
                        ((U.g) arrayList.get(i)).getClass();
                        i++;
                    }
                }
                break;
            default:
                RecyclerView recyclerView = ((com.google.android.material.datepicker.j) this.f437c).f2093d0;
                if (!recyclerView.f1885u) {
                    H h = recyclerView.f1870l;
                    if (h != null) {
                        h.x0(recyclerView, this.f436b);
                    } else {
                        Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
                    }
                    break;
                }
                break;
        }
    }

    public a(List list, int i, Throwable th) {
        this.f435a = 2;
        Z0.i.i(list, "initCallbacks cannot be null");
        this.f437c = new ArrayList(list);
        this.f436b = i;
    }
}
