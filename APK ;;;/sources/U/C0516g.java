package u;

/* JADX INFO: renamed from: u.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0516g extends C0515f {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f4102m;

    public C0516g(AbstractC0524o abstractC0524o) {
        super(abstractC0524o);
        if (abstractC0524o instanceof C0520k) {
            this.f4096e = 2;
        } else {
            this.f4096e = 3;
        }
    }

    @Override // u.C0515f
    public final void d(int i) {
        if (this.f4099j) {
            return;
        }
        this.f4099j = true;
        this.f4098g = i;
        for (InterfaceC0513d interfaceC0513d : this.f4100k) {
            interfaceC0513d.a(interfaceC0513d);
        }
    }
}
