package L;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class F implements View.OnApplyWindowInsetsListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public u0 f489a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f490b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ r f491c;

    public F(View view, r rVar) {
        this.f490b = view;
        this.f491c = rVar;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        u0 u0VarF = u0.f(view, windowInsets);
        int i = Build.VERSION.SDK_INT;
        r rVar = this.f491c;
        if (i < 30) {
            G.a(windowInsets, this.f490b);
            if (u0VarF.equals(this.f489a)) {
                return rVar.v(view, u0VarF).e();
            }
        }
        this.f489a = u0VarF;
        u0 u0VarV = rVar.v(view, u0VarF);
        if (i >= 30) {
            return u0VarV.e();
        }
        WeakHashMap weakHashMap = S.f493a;
        E.c(view);
        return u0VarV.e();
    }
}
