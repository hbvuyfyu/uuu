package q;

import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: q.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0476a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C0476a f3704b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C0476a f3705c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CancellationException f3706a;

    static {
        if (g.d) {
            f3705c = null;
            f3704b = null;
        } else {
            f3705c = new C0476a(false, null);
            f3704b = new C0476a(true, null);
        }
    }

    public C0476a(boolean z2, CancellationException cancellationException) {
        this.f3706a = cancellationException;
    }
}
