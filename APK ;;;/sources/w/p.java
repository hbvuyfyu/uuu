package w;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
public final class p extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f4326a;

    public p(Context context) {
        super(context);
        this.f4326a = true;
        super.setVisibility(8);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(0, 0);
    }

    public void setFilterRedundantCalls(boolean z2) {
        this.f4326a = z2;
    }

    public void setGuidelineBegin(int i) {
        C0533e c0533e = (C0533e) getLayoutParams();
        if (this.f4326a && c0533e.f4175a == i) {
            return;
        }
        c0533e.f4175a = i;
        setLayoutParams(c0533e);
    }

    public void setGuidelineEnd(int i) {
        C0533e c0533e = (C0533e) getLayoutParams();
        if (this.f4326a && c0533e.f4177b == i) {
            return;
        }
        c0533e.f4177b = i;
        setLayoutParams(c0533e);
    }

    public void setGuidelinePercent(float f2) {
        C0533e c0533e = (C0533e) getLayoutParams();
        if (this.f4326a && c0533e.f4178c == f2) {
            return;
        }
        c0533e.f4178c = f2;
        setLayoutParams(c0533e);
    }

    @Override // android.view.View
    public void setVisibility(int i) {
    }
}
