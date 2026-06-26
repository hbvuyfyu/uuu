package u;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: u.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0515f implements InterfaceC0513d {
    public final AbstractC0524o d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f4097f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f4098g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public AbstractC0524o f4093a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f4094b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f4095c = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f4096e = 1;
    public int h = 1;
    public C0516g i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f4099j = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ArrayList f4100k = new ArrayList();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ArrayList f4101l = new ArrayList();

    public C0515f(AbstractC0524o abstractC0524o) {
        this.d = abstractC0524o;
    }

    @Override // u.InterfaceC0513d
    public final void a(InterfaceC0513d interfaceC0513d) {
        ArrayList<C0515f> arrayList = this.f4101l;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (!((C0515f) it.next()).f4099j) {
                return;
            }
        }
        this.f4095c = true;
        AbstractC0524o abstractC0524o = this.f4093a;
        if (abstractC0524o != null) {
            abstractC0524o.a(this);
        }
        if (this.f4094b) {
            this.d.a(this);
            return;
        }
        C0515f c0515f = null;
        int i = 0;
        for (C0515f c0515f2 : arrayList) {
            if (!(c0515f2 instanceof C0516g)) {
                i++;
                c0515f = c0515f2;
            }
        }
        if (c0515f != null && i == 1 && c0515f.f4099j) {
            C0516g c0516g = this.i;
            if (c0516g != null) {
                if (!c0516g.f4099j) {
                    return;
                } else {
                    this.f4097f = this.h * c0516g.f4098g;
                }
            }
            d(c0515f.f4098g + this.f4097f);
        }
        AbstractC0524o abstractC0524o2 = this.f4093a;
        if (abstractC0524o2 != null) {
            abstractC0524o2.a(this);
        }
    }

    public final void b(AbstractC0524o abstractC0524o) {
        this.f4100k.add(abstractC0524o);
        if (this.f4099j) {
            abstractC0524o.a(abstractC0524o);
        }
    }

    public final void c() {
        this.f4101l.clear();
        this.f4100k.clear();
        this.f4099j = false;
        this.f4098g = 0;
        this.f4095c = false;
        this.f4094b = false;
    }

    public void d(int i) {
        if (this.f4099j) {
            return;
        }
        this.f4099j = true;
        this.f4098g = i;
        for (InterfaceC0513d interfaceC0513d : this.f4100k) {
            interfaceC0513d.a(interfaceC0513d);
        }
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(this.d.f4115b.f3916h0);
        sb.append(":");
        switch (this.f4096e) {
            case 1:
                str = "UNKNOWN";
                break;
            case 2:
                str = "HORIZONTAL_DIMENSION";
                break;
            case 3:
                str = "VERTICAL_DIMENSION";
                break;
            case 4:
                str = "LEFT";
                break;
            case 5:
                str = "RIGHT";
                break;
            case 6:
                str = "TOP";
                break;
            case 7:
                str = "BOTTOM";
                break;
            case 8:
                str = "BASELINE";
                break;
            default:
                str = "null";
                break;
        }
        sb.append(str);
        sb.append("(");
        sb.append(this.f4099j ? Integer.valueOf(this.f4098g) : "unresolved");
        sb.append(") <t=");
        sb.append(this.f4101l.size());
        sb.append(":d=");
        sb.append(this.f4100k.size());
        sb.append(">");
        return sb.toString();
    }
}
