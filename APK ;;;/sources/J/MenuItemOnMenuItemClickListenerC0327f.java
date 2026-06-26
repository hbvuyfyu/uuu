package j;

import android.view.MenuItem;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: j.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class MenuItemOnMenuItemClickListenerC0327f implements MenuItem.OnMenuItemClickListener {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Class[] f2886c = {MenuItem.class};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f2887a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Method f2888b;

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem menuItem) {
        Method method = this.f2888b;
        try {
            Class<?> returnType = method.getReturnType();
            Class<?> cls = Boolean.TYPE;
            Object obj = this.f2887a;
            if (returnType == cls) {
                return ((Boolean) method.invoke(obj, menuItem)).booleanValue();
            }
            method.invoke(obj, menuItem);
            return true;
        } catch (Exception e2) {
            throw new RuntimeException(e2);
        }
    }
}
