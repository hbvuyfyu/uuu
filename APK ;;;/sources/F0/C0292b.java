package f0;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.res.TypedArray;
import android.net.Uri;
import android.util.AttributeSet;

/* JADX INFO: renamed from: f0.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0292b extends v {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Intent f2485g;
    public String h;

    public static String f(Context context, String str) {
        if (str == null) {
            return null;
        }
        String packageName = context.getPackageName();
        q1.d.d(packageName, "getPackageName(...)");
        return x1.k.A(str, "${applicationId}", packageName);
    }

    @Override // f0.v
    public final void e(Context context, AttributeSet attributeSet) {
        super.e(context, attributeSet);
        TypedArray typedArrayObtainAttributes = context.getResources().obtainAttributes(attributeSet, M.f2481a);
        q1.d.d(typedArrayObtainAttributes, "obtainAttributes(...)");
        String strF = f(context, typedArrayObtainAttributes.getString(4));
        if (this.f2485g == null) {
            this.f2485g = new Intent();
        }
        Intent intent = this.f2485g;
        q1.d.b(intent);
        intent.setPackage(strF);
        String string = typedArrayObtainAttributes.getString(0);
        if (string != null) {
            if (string.charAt(0) == '.') {
                string = context.getPackageName() + string;
            }
            ComponentName componentName = new ComponentName(context, string);
            if (this.f2485g == null) {
                this.f2485g = new Intent();
            }
            Intent intent2 = this.f2485g;
            q1.d.b(intent2);
            intent2.setComponent(componentName);
        }
        String string2 = typedArrayObtainAttributes.getString(1);
        if (this.f2485g == null) {
            this.f2485g = new Intent();
        }
        Intent intent3 = this.f2485g;
        q1.d.b(intent3);
        intent3.setAction(string2);
        String strF2 = f(context, typedArrayObtainAttributes.getString(2));
        if (strF2 != null) {
            Uri uri = Uri.parse(strF2);
            if (this.f2485g == null) {
                this.f2485g = new Intent();
            }
            Intent intent4 = this.f2485g;
            q1.d.b(intent4);
            intent4.setData(uri);
        }
        this.h = f(context, typedArrayObtainAttributes.getString(3));
        typedArrayObtainAttributes.recycle();
    }

    @Override // f0.v
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof C0292b) && super.equals(obj)) {
            Intent intent = this.f2485g;
            if ((intent != null ? intent.filterEquals(((C0292b) obj).f2485g) : ((C0292b) obj).f2485g == null) && q1.d.a(this.h, ((C0292b) obj).h)) {
                return true;
            }
        }
        return false;
    }

    @Override // f0.v
    public final int hashCode() {
        int iHashCode = super.hashCode() * 31;
        Intent intent = this.f2485g;
        int iFilterHashCode = (iHashCode + (intent != null ? intent.filterHashCode() : 0)) * 31;
        String str = this.h;
        return iFilterHashCode + (str != null ? str.hashCode() : 0);
    }

    @Override // f0.v
    public final String toString() {
        Intent intent = this.f2485g;
        ComponentName component = intent != null ? intent.getComponent() : null;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        if (component != null) {
            sb.append(" class=");
            sb.append(component.getClassName());
        } else {
            Intent intent2 = this.f2485g;
            String action = intent2 != null ? intent2.getAction() : null;
            if (action != null) {
                sb.append(" action=");
                sb.append(action);
            }
        }
        String string = sb.toString();
        q1.d.d(string, "toString(...)");
        return string;
    }
}
