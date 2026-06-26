package W;

import U.x;
import android.text.Editable;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends Editable.Factory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f999a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile a f1000b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static Class f1001c;

    @Override // android.text.Editable.Factory
    public final Editable newEditable(CharSequence charSequence) {
        Class cls = f1001c;
        return cls != null ? new x(cls, charSequence) : super.newEditable(charSequence);
    }
}
