package n0;

import android.database.Observable;

/* JADX INFO: loaded from: classes2.dex */
public final class A extends Observable {
    public final boolean a() {
        return !((Observable) this).mObservers.isEmpty();
    }
}
