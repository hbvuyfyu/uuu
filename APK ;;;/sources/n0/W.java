package n0;

import android.util.Log;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes2.dex */
public abstract class W {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final List f3486s = Collections.EMPTY_LIST;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f3487a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public WeakReference f3488b;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f3493j;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public RecyclerView f3501r;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3489c = -1;
    public int d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f3490e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f3491f = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f3492g = -1;
    public W h = null;
    public W i = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ArrayList f3494k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final List f3495l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f3496m = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public N f3497n = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f3498o = false;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f3499p = 0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f3500q = -1;

    public W(View view) {
        if (view == null) {
            throw new IllegalArgumentException("itemView may not be null");
        }
        this.f3487a = view;
    }

    public final void a(int i) {
        this.f3493j = i | this.f3493j;
    }

    public final int b() {
        int i = this.f3492g;
        return i == -1 ? this.f3489c : i;
    }

    public final List c() {
        ArrayList arrayList;
        return ((this.f3493j & 1024) != 0 || (arrayList = this.f3494k) == null || arrayList.size() == 0) ? f3486s : this.f3495l;
    }

    public final boolean d() {
        View view = this.f3487a;
        return (view.getParent() == null || view.getParent() == this.f3501r) ? false : true;
    }

    public final boolean e() {
        return (this.f3493j & 1) != 0;
    }

    public final boolean f() {
        return (this.f3493j & 4) != 0;
    }

    public final boolean g() {
        if ((this.f3493j & 16) != 0) {
            return false;
        }
        WeakHashMap weakHashMap = L.S.f493a;
        return !this.f3487a.hasTransientState();
    }

    public final boolean h() {
        return (this.f3493j & 8) != 0;
    }

    public final boolean i() {
        return this.f3497n != null;
    }

    public final boolean j() {
        return (this.f3493j & 256) != 0;
    }

    public final boolean k() {
        return (this.f3493j & 2) != 0;
    }

    public final void l(int i, boolean z2) {
        if (this.d == -1) {
            this.d = this.f3489c;
        }
        if (this.f3492g == -1) {
            this.f3492g = this.f3489c;
        }
        if (z2) {
            this.f3492g += i;
        }
        this.f3489c += i;
        View view = this.f3487a;
        if (view.getLayoutParams() != null) {
            ((I) view.getLayoutParams()).f3450c = true;
        }
    }

    public final void m() {
        this.f3493j = 0;
        this.f3489c = -1;
        this.d = -1;
        this.f3490e = -1L;
        this.f3492g = -1;
        this.f3496m = 0;
        this.h = null;
        this.i = null;
        ArrayList arrayList = this.f3494k;
        if (arrayList != null) {
            arrayList.clear();
        }
        this.f3493j &= -1025;
        this.f3499p = 0;
        this.f3500q = -1;
        RecyclerView.j(this);
    }

    public final void n(boolean z2) {
        int i = this.f3496m;
        int i2 = z2 ? i - 1 : i + 1;
        this.f3496m = i2;
        if (i2 < 0) {
            this.f3496m = 0;
            Log.e("View", "isRecyclable decremented below 0: unmatched pair of setIsRecyable() calls for " + this);
            return;
        }
        if (!z2 && i2 == 1) {
            this.f3493j |= 16;
        } else if (z2 && i2 == 0) {
            this.f3493j &= -17;
        }
    }

    public final boolean o() {
        return (this.f3493j & 128) != 0;
    }

    public final boolean p() {
        return (this.f3493j & 32) != 0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder((getClass().isAnonymousClass() ? "ViewHolder" : getClass().getSimpleName()) + "{" + Integer.toHexString(hashCode()) + " position=" + this.f3489c + " id=" + this.f3490e + ", oldPos=" + this.d + ", pLpos:" + this.f3492g);
        if (i()) {
            sb.append(" scrap ");
            sb.append(this.f3498o ? "[changeScrap]" : "[attachedScrap]");
        }
        if (f()) {
            sb.append(" invalid");
        }
        if (!e()) {
            sb.append(" unbound");
        }
        if ((this.f3493j & 2) != 0) {
            sb.append(" update");
        }
        if (h()) {
            sb.append(" removed");
        }
        if (o()) {
            sb.append(" ignored");
        }
        if (j()) {
            sb.append(" tmpDetached");
        }
        if (!g()) {
            sb.append(" not recyclable(" + this.f3496m + ")");
        }
        if ((this.f3493j & 512) != 0 || f()) {
            sb.append(" undefined adapter position");
        }
        if (this.f3487a.getParent() == null) {
            sb.append(" no parent");
        }
        sb.append("}");
        return sb.toString();
    }
}
