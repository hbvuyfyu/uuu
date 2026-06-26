package H0;

import M0.j;
import Z0.i;
import android.graphics.Typeface;
import com.google.android.material.chip.Chip;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends i {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f373f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f374g;

    public /* synthetic */ a(int i, Object obj) {
        this.f373f = i;
        this.f374g = obj;
    }

    private final void m0(int i) {
    }

    @Override // Z0.i
    public final void R(int i) {
        switch (this.f373f) {
            case 0:
                break;
            default:
                j jVar = (j) this.f374g;
                jVar.f675e = true;
                M0.i iVar = (M0.i) jVar.f676f.get();
                if (iVar != null) {
                    iVar.a();
                }
                break;
        }
    }

    @Override // Z0.i
    public final void S(Typeface typeface, boolean z2) {
        switch (this.f373f) {
            case 0:
                Chip chip = (Chip) this.f374g;
                e eVar = chip.f2048e;
                chip.setText(eVar.f380A0 ? eVar.f383C : chip.getText());
                chip.requestLayout();
                chip.invalidate();
                break;
            default:
                if (!z2) {
                    j jVar = (j) this.f374g;
                    jVar.f675e = true;
                    M0.i iVar = (M0.i) jVar.f676f.get();
                    if (iVar != null) {
                        iVar.a();
                    }
                    break;
                }
                break;
        }
    }
}
