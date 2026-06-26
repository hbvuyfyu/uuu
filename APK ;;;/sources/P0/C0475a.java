package p0;

import T0.e;
import a.C0228d;
import android.os.Bundle;
import androidx.lifecycle.EnumC0258o;
import h0.C0321e;
import java.util.LinkedHashMap;
import o0.InterfaceC0473d;

/* JADX INFO: renamed from: p0.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0475a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC0473d f3698a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0228d f3699b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f3701e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Bundle f3702f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f3703g;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e f3700c = new e(18);
    public final LinkedHashMap d = new LinkedHashMap();
    public boolean h = true;

    public C0475a(InterfaceC0473d interfaceC0473d, C0228d c0228d) {
        this.f3698a = interfaceC0473d;
        this.f3699b = c0228d;
    }

    public final void a() {
        InterfaceC0473d interfaceC0473d = this.f3698a;
        if (interfaceC0473d.d().f1790c != EnumC0258o.f1781b) {
            throw new IllegalStateException("Restarter must be created only during owner's initialization stage");
        }
        if (this.f3701e) {
            throw new IllegalStateException("SavedStateRegistry was already attached.");
        }
        this.f3699b.a();
        interfaceC0473d.d().a(new C0321e(2, this));
        this.f3701e = true;
    }
}
