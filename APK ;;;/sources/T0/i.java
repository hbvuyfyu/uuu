package T0;

/* JADX INFO: loaded from: classes2.dex */
public final class i extends Z0.i {
    @Override // Z0.i
    public final void z(t tVar, float f2, float f3) {
        tVar.d(f3 * f2, 180.0f, 90.0f);
        float f4 = f3 * 2.0f * f2;
        p pVar = new p(0.0f, 0.0f, f4, f4);
        pVar.f917f = 180.0f;
        pVar.f918g = 90.0f;
        tVar.f926f.add(pVar);
        n nVar = new n(pVar);
        tVar.a(180.0f);
        tVar.f927g.add(nVar);
        tVar.d = 270.0f;
        float f5 = (0.0f + f4) * 0.5f;
        float f6 = (f4 - 0.0f) / 2.0f;
        double d = 270.0f;
        tVar.f923b = (((float) Math.cos(Math.toRadians(d))) * f6) + f5;
        tVar.f924c = (f6 * ((float) Math.sin(Math.toRadians(d)))) + f5;
    }
}
