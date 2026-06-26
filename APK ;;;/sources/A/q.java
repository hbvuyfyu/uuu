package A;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class q implements Iterable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f205a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f206b;

    public q(Context context) {
        this.f206b = context;
    }

    public final void a(ComponentName componentName) {
        Context context = this.f206b;
        ArrayList arrayList = this.f205a;
        int size = arrayList.size();
        try {
            for (Intent intentA = c.a(context, componentName); intentA != null; intentA = c.a(context, intentA.getComponent())) {
                arrayList.add(size, intentA);
            }
        } catch (PackageManager.NameNotFoundException e2) {
            Log.e("TaskStackBuilder", "Bad ComponentName while traversing activity parent metadata");
            throw new IllegalArgumentException(e2);
        }
    }

    public final void b() {
        ArrayList arrayList = this.f205a;
        if (arrayList.isEmpty()) {
            throw new IllegalStateException("No intents added to TaskStackBuilder; cannot startActivities");
        }
        Intent[] intentArr = (Intent[]) arrayList.toArray(new Intent[0]);
        intentArr[0] = new Intent(intentArr[0]).addFlags(268484608);
        this.f206b.startActivities(intentArr, null);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return this.f205a.iterator();
    }
}
