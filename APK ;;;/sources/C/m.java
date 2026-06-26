package C;

import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;

/* JADX INFO: loaded from: classes2.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ColorStateList f243a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Configuration f244b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f245c;

    public m(ColorStateList colorStateList, Configuration configuration, Resources.Theme theme) {
        this.f243a = colorStateList;
        this.f244b = configuration;
        this.f245c = theme == null ? 0 : theme.hashCode();
    }
}
