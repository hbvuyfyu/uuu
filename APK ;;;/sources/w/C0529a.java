package w;

import t.C0489a;
import t.C0492d;

/* JADX INFO: renamed from: w.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0529a extends AbstractC0531c {
    public int h;
    public int i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public C0489a f4136j;

    public boolean getAllowsGoneWidget() {
        return this.f4136j.f3857t0;
    }

    public int getMargin() {
        return this.f4136j.f3858u0;
    }

    public int getType() {
        return this.h;
    }

    @Override // w.AbstractC0531c
    public final void h(C0492d c0492d, boolean z2) {
        int i = this.h;
        this.i = i;
        if (z2) {
            if (i == 5) {
                this.i = 1;
            } else if (i == 6) {
                this.i = 0;
            }
        } else if (i == 5) {
            this.i = 0;
        } else if (i == 6) {
            this.i = 1;
        }
        if (c0492d instanceof C0489a) {
            ((C0489a) c0492d).f3856s0 = this.i;
        }
    }

    public void setAllowsGoneWidget(boolean z2) {
        this.f4136j.f3857t0 = z2;
    }

    public void setDpMargin(int i) {
        this.f4136j.f3858u0 = (int) ((i * getResources().getDisplayMetrics().density) + 0.5f);
    }

    public void setMargin(int i) {
        this.f4136j.f3858u0 = i;
    }

    public void setType(int i) {
        this.h = i;
    }
}
