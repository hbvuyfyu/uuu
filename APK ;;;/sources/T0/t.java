package T0;

import android.graphics.Matrix;
import android.graphics.Path;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f922a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f923b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f924c;
    public float d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f925e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f926f = new ArrayList();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f927g = new ArrayList();

    public t() {
        d(0.0f, 270.0f, 0.0f);
    }

    public final void a(float f2) {
        float f3 = this.d;
        if (f3 == f2) {
            return;
        }
        float f4 = ((f2 - f3) + 360.0f) % 360.0f;
        if (f4 > 180.0f) {
            return;
        }
        float f5 = this.f923b;
        float f6 = this.f924c;
        p pVar = new p(f5, f6, f5, f6);
        pVar.f917f = this.d;
        pVar.f918g = f4;
        this.f927g.add(new n(pVar));
        this.d = f2;
    }

    public final void b(Matrix matrix, Path path) {
        ArrayList arrayList = this.f926f;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((r) arrayList.get(i)).a(matrix, path);
        }
    }

    public final void c(float f2, float f3) {
        q qVar = new q();
        qVar.f919b = f2;
        qVar.f920c = f3;
        this.f926f.add(qVar);
        o oVar = new o(qVar, this.f923b, this.f924c);
        float fA = oVar.a() + 270.0f;
        float fA2 = oVar.a() + 270.0f;
        a(fA);
        this.f927g.add(oVar);
        this.d = fA2;
        this.f923b = f2;
        this.f924c = f3;
    }

    public final void d(float f2, float f3, float f4) {
        this.f922a = f2;
        this.f923b = 0.0f;
        this.f924c = f2;
        this.d = f3;
        this.f925e = (f3 + f4) % 360.0f;
        this.f926f.clear();
        this.f927g.clear();
    }
}
