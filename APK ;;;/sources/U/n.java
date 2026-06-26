package U;

import android.os.Trace;

/* JADX INFO: loaded from: classes2.dex */
public final class n implements Runnable {
    @Override // java.lang.Runnable
    public final void run() {
        try {
            Trace.beginSection("EmojiCompat.EmojiCompatInitializer.run");
            if (i.f941k != null) {
                i.a().c();
            }
        } finally {
            Trace.endSection();
        }
    }
}
