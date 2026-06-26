package Z0;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.TextView;
import com.xiaomi.vlive.App;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements a1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public View f1402a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public TextView f1403b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1404c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f1405e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final e f1406f;

    public b(Activity activity) {
        e eVar = new e(activity, this);
        eVar.f1413e = false;
        j jVar = new j();
        jVar.f1428a = activity;
        eVar.f1411b = jVar;
        this.f1406f = eVar;
    }

    @Override // a1.a
    public final void cancel() {
        switch (this.f1405e) {
            case 0:
                this.f1406f.b();
                break;
            default:
                this.f1406f.b();
                break;
        }
    }

    @Override // a1.a
    public final void setDuration(int i) {
        this.d = i;
    }

    @Override // a1.a
    public final void setGravity(int i, int i2, int i3) {
        this.f1404c = 17;
    }

    @Override // a1.a
    public final void setMargin(float f2, float f3) {
    }

    @Override // a1.a
    public final void setText(CharSequence charSequence) {
        TextView textView = this.f1403b;
        if (textView == null) {
            return;
        }
        textView.setText(charSequence);
    }

    @Override // a1.a
    public final void setView(View view) {
        this.f1402a = view;
        if (view == null) {
            this.f1403b = null;
        } else {
            this.f1403b = a1.a.a(view);
        }
    }

    @Override // a1.a
    public final void show() {
        switch (this.f1405e) {
            case 0:
                e eVar = this.f1406f;
                if (!eVar.d) {
                    boolean z2 = Looper.myLooper() == Looper.getMainLooper();
                    d dVar = eVar.f1414f;
                    if (!z2) {
                        Handler handler = e.h;
                        handler.removeCallbacks(dVar);
                        handler.post(dVar);
                    } else {
                        dVar.run();
                    }
                    break;
                }
                break;
            default:
                e eVar2 = this.f1406f;
                if (!eVar2.d) {
                    boolean z3 = Looper.myLooper() == Looper.getMainLooper();
                    d dVar2 = eVar2.f1414f;
                    if (!z3) {
                        Handler handler2 = e.h;
                        handler2.removeCallbacks(dVar2);
                        handler2.post(dVar2);
                    } else {
                        dVar2.run();
                    }
                    break;
                }
                break;
        }
    }

    public b(App app) {
        e eVar = new e(app, this);
        eVar.f1413e = true;
        j jVar = new j();
        jVar.f1429b = app;
        eVar.f1411b = jVar;
        this.f1406f = eVar;
    }
}
