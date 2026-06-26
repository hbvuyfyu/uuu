package Q0;

import Z0.i;
import android.content.Context;
import android.graphics.Typeface;
import android.text.TextPaint;

/* JADX INFO: loaded from: classes2.dex */
public final class c extends i {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Context f771f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ TextPaint f772g;
    public final /* synthetic */ i h;
    public final /* synthetic */ d i;

    public c(d dVar, Context context, TextPaint textPaint, i iVar) {
        this.i = dVar;
        this.f771f = context;
        this.f772g = textPaint;
        this.h = iVar;
    }

    @Override // Z0.i
    public final void R(int i) {
        this.h.R(i);
    }

    @Override // Z0.i
    public final void S(Typeface typeface, boolean z2) {
        this.i.g(this.f771f, this.f772g, typeface);
        this.h.S(typeface, z2);
    }
}
