package a;

import android.window.BackEvent;

/* JADX INFO: renamed from: a.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0226b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f1432a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f1433b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f1434c;
    public final int d;

    public C0226b(BackEvent backEvent) {
        C0225a c0225a = C0225a.f1431a;
        float fD = c0225a.d(backEvent);
        float fE = c0225a.e(backEvent);
        float fB = c0225a.b(backEvent);
        int iC = c0225a.c(backEvent);
        this.f1432a = fD;
        this.f1433b = fE;
        this.f1434c = fB;
        this.d = iC;
    }

    public final String toString() {
        return "BackEventCompat{touchX=" + this.f1432a + ", touchY=" + this.f1433b + ", progress=" + this.f1434c + ", swipeEdge=" + this.d + '}';
    }
}
