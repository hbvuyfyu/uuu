package j1;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends q1.e implements p1.l {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f2929b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b f2930c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(b bVar, int i) {
        super(1);
        this.f2929b = i;
        this.f2930c = bVar;
    }

    @Override // p1.l
    public final Object c(Object obj) {
        switch (this.f2929b) {
            case 0:
                return obj == this.f2930c ? "(this Collection)" : String.valueOf(obj);
            default:
                return ((x1.b) this.f2930c).b(((Number) obj).intValue());
        }
    }
}
