package android.support.v4.database;

import android.database.CursorWindow;
import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
public final class CursorWindowCompat {
    private CursorWindowCompat() {
    }

    public static CursorWindow create(String str, long j2) {
        if (Build.VERSION.SDK_INT >= 28) {
            return new CursorWindow(str, j2);
        }
        return new CursorWindow(str);
    }
}
