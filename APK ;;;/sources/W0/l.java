package W0;

import android.text.Editable;

/* JADX INFO: loaded from: classes2.dex */
public final class l extends M0.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p f1053a;

    public l(p pVar) {
        this.f1053a = pVar;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        this.f1053a.b().a();
    }

    @Override // M0.l, android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        this.f1053a.b().b();
    }
}
