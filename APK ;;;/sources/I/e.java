package I;

import android.content.Context;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes2.dex */
public final class e implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f444a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f445b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Context f446c;
    public final /* synthetic */ d d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f447e;

    public /* synthetic */ e(String str, Context context, d dVar, int i, int i2) {
        this.f444a = i2;
        this.f445b = str;
        this.f446c = context;
        this.d = dVar;
        this.f447e = i;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.f444a) {
            case 0:
                return h.a(this.f445b, this.f446c, this.d, this.f447e);
            default:
                try {
                    return h.a(this.f445b, this.f446c, this.d, this.f447e);
                } catch (Throwable unused) {
                    return new g(-3);
                }
        }
    }
}
