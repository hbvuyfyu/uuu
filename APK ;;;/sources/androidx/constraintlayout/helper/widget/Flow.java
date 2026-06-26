package androidx.constraintlayout.helper.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import java.util.ArrayList;
import java.util.HashMap;
import t.C0492d;
import t.g;
import u.C0511b;
import w.r;
import w.t;

/* JADX INFO: loaded from: classes2.dex */
public class Flow extends t {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final g f1651j;

    public Flow(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f4143a = new int[32];
        this.f4148g = new HashMap();
        this.f4145c = context;
        super.g(attributeSet);
        g gVar = new g();
        gVar.f4001s0 = 0;
        gVar.f4002t0 = 0;
        gVar.f4003u0 = 0;
        gVar.v0 = 0;
        gVar.f4004w0 = 0;
        gVar.f4005x0 = 0;
        gVar.f4006y0 = false;
        gVar.f4007z0 = 0;
        gVar.f3976A0 = 0;
        gVar.f3977B0 = new C0511b();
        gVar.f3978C0 = null;
        gVar.f3979D0 = -1;
        gVar.f3980E0 = -1;
        gVar.f3981F0 = -1;
        gVar.f3982G0 = -1;
        gVar.f3983H0 = -1;
        gVar.I0 = -1;
        gVar.f3984J0 = 0.5f;
        gVar.f3985K0 = 0.5f;
        gVar.f3986L0 = 0.5f;
        gVar.f3987M0 = 0.5f;
        gVar.N0 = 0.5f;
        gVar.f3988O0 = 0.5f;
        gVar.f3989P0 = 0;
        gVar.f3990Q0 = 0;
        gVar.f3991R0 = 2;
        gVar.f3992S0 = 2;
        gVar.f3993T0 = 0;
        gVar.f3994U0 = -1;
        gVar.f3995V0 = 0;
        gVar.f3996W0 = new ArrayList();
        gVar.f3997X0 = null;
        gVar.f3998Y0 = null;
        gVar.f3999Z0 = null;
        gVar.b1 = 0;
        this.f1651j = gVar;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, r.f4328b);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                if (index == 0) {
                    this.f1651j.f3995V0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 1) {
                    g gVar2 = this.f1651j;
                    int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                    gVar2.f4001s0 = dimensionPixelSize;
                    gVar2.f4002t0 = dimensionPixelSize;
                    gVar2.f4003u0 = dimensionPixelSize;
                    gVar2.v0 = dimensionPixelSize;
                } else if (index == 18) {
                    g gVar3 = this.f1651j;
                    int dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                    gVar3.f4003u0 = dimensionPixelSize2;
                    gVar3.f4004w0 = dimensionPixelSize2;
                    gVar3.f4005x0 = dimensionPixelSize2;
                } else if (index == 19) {
                    this.f1651j.v0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 2) {
                    this.f1651j.f4004w0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 3) {
                    this.f1651j.f4001s0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 4) {
                    this.f1651j.f4005x0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 5) {
                    this.f1651j.f4002t0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 54) {
                    this.f1651j.f3993T0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 44) {
                    this.f1651j.f3979D0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 53) {
                    this.f1651j.f3980E0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 38) {
                    this.f1651j.f3981F0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 46) {
                    this.f1651j.f3983H0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 40) {
                    this.f1651j.f3982G0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 48) {
                    this.f1651j.I0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 42) {
                    this.f1651j.f3984J0 = typedArrayObtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 37) {
                    this.f1651j.f3986L0 = typedArrayObtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 45) {
                    this.f1651j.N0 = typedArrayObtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 39) {
                    this.f1651j.f3987M0 = typedArrayObtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 47) {
                    this.f1651j.f3988O0 = typedArrayObtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 51) {
                    this.f1651j.f3985K0 = typedArrayObtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 41) {
                    this.f1651j.f3991R0 = typedArrayObtainStyledAttributes.getInt(index, 2);
                } else if (index == 50) {
                    this.f1651j.f3992S0 = typedArrayObtainStyledAttributes.getInt(index, 2);
                } else if (index == 43) {
                    this.f1651j.f3989P0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 52) {
                    this.f1651j.f3990Q0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 49) {
                    this.f1651j.f3994U0 = typedArrayObtainStyledAttributes.getInt(index, -1);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        this.d = this.f1651j;
        i();
    }

    @Override // w.AbstractC0531c
    public final void h(C0492d c0492d, boolean z2) {
        g gVar = this.f1651j;
        int i = gVar.f4003u0;
        if (i > 0 || gVar.v0 > 0) {
            if (z2) {
                gVar.f4004w0 = gVar.v0;
                gVar.f4005x0 = i;
            } else {
                gVar.f4004w0 = i;
                gVar.f4005x0 = gVar.v0;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:386:0x064f  */
    /* JADX WARN: Removed duplicated region for block: B:400:0x06e6  */
    /* JADX WARN: Removed duplicated region for block: B:406:0x06f4  */
    /* JADX WARN: Removed duplicated region for block: B:407:0x06f7  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:414:0x0713  */
    /* JADX WARN: Removed duplicated region for block: B:415:0x0716  */
    /* JADX WARN: Removed duplicated region for block: B:426:0x00ce A[EDGE_INSN: B:426:0x00ce->B:59:0x00ce BREAK  A[LOOP:1: B:53:0x00ba->B:58:0x00ca], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0123  */
    @Override // w.t
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void j(t.g r38, int r39, int r40) {
        /*
            Method dump skipped, instruction units count: 1834
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.helper.widget.Flow.j(t.g, int, int):void");
    }

    @Override // w.AbstractC0531c, android.view.View
    public final void onMeasure(int i, int i2) {
        j(this.f1651j, i, i2);
    }

    public void setFirstHorizontalBias(float f2) {
        this.f1651j.f3986L0 = f2;
        requestLayout();
    }

    public void setFirstHorizontalStyle(int i) {
        this.f1651j.f3981F0 = i;
        requestLayout();
    }

    public void setFirstVerticalBias(float f2) {
        this.f1651j.f3987M0 = f2;
        requestLayout();
    }

    public void setFirstVerticalStyle(int i) {
        this.f1651j.f3982G0 = i;
        requestLayout();
    }

    public void setHorizontalAlign(int i) {
        this.f1651j.f3991R0 = i;
        requestLayout();
    }

    public void setHorizontalBias(float f2) {
        this.f1651j.f3984J0 = f2;
        requestLayout();
    }

    public void setHorizontalGap(int i) {
        this.f1651j.f3989P0 = i;
        requestLayout();
    }

    public void setHorizontalStyle(int i) {
        this.f1651j.f3979D0 = i;
        requestLayout();
    }

    public void setLastHorizontalBias(float f2) {
        this.f1651j.N0 = f2;
        requestLayout();
    }

    public void setLastHorizontalStyle(int i) {
        this.f1651j.f3983H0 = i;
        requestLayout();
    }

    public void setLastVerticalBias(float f2) {
        this.f1651j.f3988O0 = f2;
        requestLayout();
    }

    public void setLastVerticalStyle(int i) {
        this.f1651j.I0 = i;
        requestLayout();
    }

    public void setMaxElementsWrap(int i) {
        this.f1651j.f3994U0 = i;
        requestLayout();
    }

    public void setOrientation(int i) {
        this.f1651j.f3995V0 = i;
        requestLayout();
    }

    public void setPadding(int i) {
        g gVar = this.f1651j;
        gVar.f4001s0 = i;
        gVar.f4002t0 = i;
        gVar.f4003u0 = i;
        gVar.v0 = i;
        requestLayout();
    }

    public void setPaddingBottom(int i) {
        this.f1651j.f4002t0 = i;
        requestLayout();
    }

    public void setPaddingLeft(int i) {
        this.f1651j.f4004w0 = i;
        requestLayout();
    }

    public void setPaddingRight(int i) {
        this.f1651j.f4005x0 = i;
        requestLayout();
    }

    public void setPaddingTop(int i) {
        this.f1651j.f4001s0 = i;
        requestLayout();
    }

    public void setVerticalAlign(int i) {
        this.f1651j.f3992S0 = i;
        requestLayout();
    }

    public void setVerticalBias(float f2) {
        this.f1651j.f3985K0 = f2;
        requestLayout();
    }

    public void setVerticalGap(int i) {
        this.f1651j.f3990Q0 = i;
        requestLayout();
    }

    public void setVerticalStyle(int i) {
        this.f1651j.f3980E0 = i;
        requestLayout();
    }

    public void setWrapMode(int i) {
        this.f1651j.f3993T0 = i;
        requestLayout();
    }
}
