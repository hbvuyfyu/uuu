package a;

import android.window.BackEvent;

/* JADX INFO: renamed from: a.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0225a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0225a f1431a = new C0225a();

    public final BackEvent a(float f2, float f3, float f4, int i) {
        return new BackEvent(f2, f3, f4, i);
    }

    public final float b(BackEvent backEvent) {
        q1.d.e(backEvent, "backEvent");
        return backEvent.getProgress();
    }

    public final int c(BackEvent backEvent) {
        q1.d.e(backEvent, "backEvent");
        return backEvent.getSwipeEdge();
    }

    public final float d(BackEvent backEvent) {
        q1.d.e(backEvent, "backEvent");
        return backEvent.getTouchX();
    }

    public final float e(BackEvent backEvent) {
        q1.d.e(backEvent, "backEvent");
        return backEvent.getTouchY();
    }
}
