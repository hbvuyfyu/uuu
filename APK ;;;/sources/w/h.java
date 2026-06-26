package W;

import android.widget.EditText;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes2.dex */
public final class h extends U.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference f1014a;

    public h(EditText editText) {
        this.f1014a = new WeakReference(editText);
    }

    @Override // U.g
    public final void a() {
        i.a((EditText) this.f1014a.get(), 1);
    }
}
