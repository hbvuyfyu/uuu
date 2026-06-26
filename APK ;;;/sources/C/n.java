package C;

import android.content.res.Resources;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Resources f246a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Resources.Theme f247b;

    public n(Resources resources, Resources.Theme theme) {
        this.f246a = resources;
        this.f247b = theme;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && n.class == obj.getClass()) {
            n nVar = (n) obj;
            if (this.f246a.equals(nVar.f246a) && Objects.equals(this.f247b, nVar.f247b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f246a, this.f247b);
    }
}
