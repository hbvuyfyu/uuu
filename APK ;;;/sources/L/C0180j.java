package L;

import android.view.DisplayCutout;
import java.util.Objects;

/* JADX INFO: renamed from: L.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0180j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DisplayCutout f536a;

    public C0180j(DisplayCutout displayCutout) {
        this.f536a = displayCutout;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0180j.class != obj.getClass()) {
            return false;
        }
        return Objects.equals(this.f536a, ((C0180j) obj).f536a);
    }

    public final int hashCode() {
        DisplayCutout displayCutout = this.f536a;
        if (displayCutout == null) {
            return 0;
        }
        return displayCutout.hashCode();
    }

    public final String toString() {
        return "DisplayCutoutCompat{" + this.f536a + "}";
    }
}
