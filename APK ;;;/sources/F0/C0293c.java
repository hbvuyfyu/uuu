package f0;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import java.util.Iterator;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: f0.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@J("activity")
public class C0293c extends K {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f2486c;
    public final Activity d;

    public C0293c(Context context) {
        Object next;
        this.f2486c = context;
        Iterator it = w1.f.y(context, new C0291a(0)).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (((Context) next) instanceof Activity) {
                    break;
                }
            }
        }
        this.d = (Activity) next;
    }

    @Override // f0.K
    public final v a() {
        return new C0292b(this);
    }

    @Override // f0.K
    public final v c(v vVar, Bundle bundle, C0284A c0284a) {
        Intent intent;
        int intExtra;
        C0292b c0292b = (C0292b) vVar;
        Intent intent2 = c0292b.f2485g;
        i0.l lVar = c0292b.f2549b;
        if (intent2 == null) {
            throw new IllegalStateException(("Destination " + lVar.f2850a + " does not have an Intent set.").toString());
        }
        Intent intent3 = new Intent(c0292b.f2485g);
        if (bundle != null) {
            intent3.putExtras(bundle);
            String str = c0292b.h;
            if (str != null && str.length() != 0) {
                StringBuffer stringBuffer = new StringBuffer();
                Matcher matcher = Pattern.compile("\\{(.+?)\\}").matcher(str);
                while (matcher.find()) {
                    String strGroup = matcher.group(1);
                    q1.d.b(strGroup);
                    if (!bundle.containsKey(strGroup)) {
                        throw new IllegalArgumentException(("Could not find " + strGroup + " in " + bundle + " to fill data pattern " + str).toString());
                    }
                    matcher.appendReplacement(stringBuffer, "");
                    C0298h c0298h = (C0298h) c0292b.c().get(strGroup);
                    H h = c0298h != null ? c0298h.f2492a : null;
                    stringBuffer.append(h != null ? h.f(h.a(bundle, strGroup)) : Uri.encode(String.valueOf(bundle.get(strGroup))));
                }
                matcher.appendTail(stringBuffer);
                intent3.setData(Uri.parse(stringBuffer.toString()));
            }
        }
        Activity activity = this.d;
        if (activity == null) {
            intent3.addFlags(268435456);
        }
        if (c0284a != null && c0284a.f2448a) {
            intent3.addFlags(536870912);
        }
        if (activity != null && (intent = activity.getIntent()) != null && (intExtra = intent.getIntExtra("android-support-navigation:ActivityNavigator:current", 0)) != 0) {
            intent3.putExtra("android-support-navigation:ActivityNavigator:source", intExtra);
        }
        intent3.putExtra("android-support-navigation:ActivityNavigator:current", lVar.f2850a);
        Context context = this.f2486c;
        Resources resources = context.getResources();
        if (c0284a != null) {
            int i = c0284a.h;
            int i2 = c0284a.i;
            if ((i <= 0 || !q1.d.a(resources.getResourceTypeName(i), "animator")) && (i2 <= 0 || !q1.d.a(resources.getResourceTypeName(i2), "animator"))) {
                intent3.putExtra("android-support-navigation:ActivityNavigator:popEnterAnim", i);
                q1.d.b(intent3.putExtra("android-support-navigation:ActivityNavigator:popExitAnim", i2));
            } else {
                Log.w("ActivityNavigator", "Activity destinations do not support Animator resource. Ignoring popEnter resource " + resources.getResourceName(i) + " and popExit resource " + resources.getResourceName(i2) + " when launching " + c0292b);
            }
        }
        context.startActivity(intent3);
        if (c0284a != null && activity != null) {
            int i3 = c0284a.f2452f;
            int i4 = c0284a.f2453g;
            if ((i3 > 0 && q1.d.a(resources.getResourceTypeName(i3), "animator")) || (i4 > 0 && q1.d.a(resources.getResourceTypeName(i4), "animator"))) {
                Log.w("ActivityNavigator", "Activity destinations do not support Animator resource. Ignoring enter resource " + resources.getResourceName(i3) + " and exit resource " + resources.getResourceName(i4) + "when launching " + c0292b);
                return null;
            }
            if (i3 >= 0 || i4 >= 0) {
                if (i3 < 0) {
                    i3 = 0;
                }
                activity.overridePendingTransition(i3, i4 >= 0 ? i4 : 0);
            }
        }
        return null;
    }

    @Override // f0.K
    public final boolean j() {
        Activity activity = this.d;
        if (activity == null) {
            return false;
        }
        activity.finish();
        return true;
    }
}
