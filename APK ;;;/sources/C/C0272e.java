package c;

import U.t;
import a.C0229e;
import java.util.HashMap;

/* JADX INFO: renamed from: c.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0272e extends AbstractC0270c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1920a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f1921b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ t f1922c;
    public final /* synthetic */ C0229e d;

    public /* synthetic */ C0272e(C0229e c0229e, String str, t tVar, int i) {
        this.f1920a = i;
        this.d = c0229e;
        this.f1921b = str;
        this.f1922c = tVar;
    }

    @Override // c.AbstractC0270c
    public final void a(Object obj) throws Exception {
        switch (this.f1920a) {
            case 0:
                C0229e c0229e = this.d;
                HashMap map = c0229e.f1438b;
                String str = this.f1921b;
                Integer num = (Integer) map.get(str);
                t tVar = this.f1922c;
                if (num != null) {
                    c0229e.d.add(str);
                    try {
                        c0229e.b(num.intValue(), tVar, obj);
                        return;
                    } catch (Exception e2) {
                        c0229e.d.remove(str);
                        throw e2;
                    }
                }
                throw new IllegalStateException("Attempting to launch an unregistered ActivityResultLauncher with contract " + tVar + " and input " + obj + ". You must ensure the ActivityResultLauncher is registered before calling launch().");
            default:
                C0229e c0229e2 = this.d;
                HashMap map2 = c0229e2.f1438b;
                String str2 = this.f1921b;
                Integer num2 = (Integer) map2.get(str2);
                t tVar2 = this.f1922c;
                if (num2 != null) {
                    c0229e2.d.add(str2);
                    try {
                        c0229e2.b(num2.intValue(), tVar2, obj);
                        return;
                    } catch (Exception e3) {
                        c0229e2.d.remove(str2);
                        throw e3;
                    }
                }
                throw new IllegalStateException("Attempting to launch an unregistered ActivityResultLauncher with contract " + tVar2 + " and input " + obj + ". You must ensure the ActivityResultLauncher is registered before calling launch().");
        }
    }

    public void b() {
        this.d.e(this.f1921b);
    }
}
