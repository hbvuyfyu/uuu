package C;

import U.t;
import android.graphics.Typeface;
import android.os.Handler;
import android.os.Looper;
import com.xiaomi.vlive.ui.controller.ControllerFragment;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class o implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f248a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f249b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f250c;

    public /* synthetic */ o(Object obj, int i, Object obj2) {
        this.f248a = i;
        this.f249b = obj;
        this.f250c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f248a) {
            case 0:
                ((b) this.f249b).h((Typeface) this.f250c);
                return;
            case 1:
                final ControllerFragment controllerFragment = (ControllerFragment) this.f249b;
                final boolean zBooleanValue = t.a0((String) this.f250c, 2).booleanValue();
                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: f1.f
                    @Override // java.lang.Runnable
                    public final void run() {
                        ControllerFragment controllerFragment2 = controllerFragment;
                        controllerFragment2.getClass();
                        if (zBooleanValue) {
                            t.g("保存成功");
                        } else {
                            t.g("切换视频源失败");
                        }
                        controllerFragment2.f2325W.f2397r.c();
                        controllerFragment2.f2325W.f2397r.setEnabled(true);
                    }
                });
                return;
            default:
                Runnable runnable = (Runnable) this.f250c;
                g.n nVar = (g.n) this.f249b;
                nVar.getClass();
                try {
                    runnable.run();
                    return;
                } finally {
                    nVar.a();
                }
        }
    }
}
