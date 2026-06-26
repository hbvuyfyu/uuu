package t0;

/* JADX INFO: renamed from: t0.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0505l extends AbstractC0504k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public D.g[] f4046a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f4047b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f4048c;

    public AbstractC0505l() {
        this.f4046a = null;
        this.f4048c = 0;
    }

    public D.g[] getPathData() {
        return this.f4046a;
    }

    public String getPathName() {
        return this.f4047b;
    }

    public void setPathData(D.g[] gVarArr) {
        D.g[] gVarArr2 = this.f4046a;
        boolean z2 = false;
        if (gVarArr2 != null && gVarArr != null && gVarArr2.length == gVarArr.length) {
            int i = 0;
            while (true) {
                if (i >= gVarArr2.length) {
                    z2 = true;
                    break;
                }
                D.g gVar = gVarArr2[i];
                char c2 = gVar.f278a;
                D.g gVar2 = gVarArr[i];
                if (c2 != gVar2.f278a || gVar.f279b.length != gVar2.f279b.length) {
                    break;
                } else {
                    i++;
                }
            }
        }
        if (!z2) {
            this.f4046a = Z0.i.s(gVarArr);
            return;
        }
        D.g[] gVarArr3 = this.f4046a;
        for (int i2 = 0; i2 < gVarArr.length; i2++) {
            gVarArr3[i2].f278a = gVarArr[i2].f278a;
            int i3 = 0;
            while (true) {
                float[] fArr = gVarArr[i2].f279b;
                if (i3 < fArr.length) {
                    gVarArr3[i2].f279b[i3] = fArr[i3];
                    i3++;
                }
            }
        }
    }

    public AbstractC0505l(AbstractC0505l abstractC0505l) {
        this.f4046a = null;
        this.f4048c = 0;
        this.f4047b = abstractC0505l.f4047b;
        this.f4046a = Z0.i.s(abstractC0505l.f4046a);
    }
}
