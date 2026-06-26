package A;

import android.app.NotificationManager;
import android.content.Context;
import java.util.HashSet;

/* JADX INFO: loaded from: classes2.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final NotificationManager f203a;

    static {
        new HashSet();
    }

    public o(Context context) {
        this.f203a = (NotificationManager) context.getSystemService("notification");
    }
}
