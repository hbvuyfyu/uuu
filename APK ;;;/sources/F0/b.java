package F0;

import C.p;
import D.h;
import D0.j;
import I.i;
import U.r;
import U.t;
import U.v;
import W0.k;
import Y.AbstractComponentCallbacksC0222x;
import a.DialogC0235k;
import a.ExecutorC0233i;
import android.content.Context;
import android.graphics.Typeface;
import android.os.Handler;
import android.os.Looper;
import android.os.RemoteException;
import android.os.Trace;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.lifecycle.C0264v;
import androidx.lifecycle.E;
import androidx.lifecycle.EnumC0257n;
import com.google.android.material.carousel.CarouselLayoutManager;
import com.google.android.material.sidesheet.SideSheetBehavior;
import com.google.android.material.textfield.TextInputLayout;
import com.xiaomi.vlive.App;
import com.xiaomi.vlive.ui.controller.ControllerFragment;
import g.AbstractActivityC0312i;
import java.nio.MappedByteBuffer;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f329a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f330b;

    public /* synthetic */ b(int i, Object obj) {
        this.f329a = i;
        this.f330b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f329a) {
            case 0:
                ((CarouselLayoutManager) this.f330b).l0();
                return;
            case 1:
                View view = (View) this.f330b;
                ((InputMethodManager) B.b.b(view.getContext(), InputMethodManager.class)).showSoftInput(view, 1);
                return;
            case 2:
                r rVar = (r) this.f330b;
                synchronized (rVar.d) {
                    try {
                        if (rVar.h == null) {
                            return;
                        }
                        try {
                            i iVarC = rVar.c();
                            int i = iVarC.f458e;
                            if (i == 2) {
                                synchronized (rVar.d) {
                                }
                            }
                            if (i != 0) {
                                throw new RuntimeException("fetchFonts result is not OK. (" + i + ")");
                            }
                            try {
                                Trace.beginSection("EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface");
                                Z0.f fVar = rVar.f963c;
                                Context context = rVar.f961a;
                                fVar.getClass();
                                Typeface typefaceA = h.a(context, new i[]{iVarC}, 0);
                                MappedByteBuffer mappedByteBufferP = Z0.i.P(rVar.f961a, iVarC.f455a);
                                if (mappedByteBufferP == null || typefaceA == null) {
                                    throw new RuntimeException("Unable to open file.");
                                }
                                try {
                                    Trace.beginSection("EmojiCompat.MetadataRepo.create");
                                    v vVar = new v(typefaceA, t.U(mappedByteBufferP));
                                    Trace.endSection();
                                    synchronized (rVar.d) {
                                        try {
                                            Z0.i iVar = rVar.h;
                                            if (iVar != null) {
                                                iVar.T(vVar);
                                            }
                                        } finally {
                                        }
                                        break;
                                    }
                                    rVar.b();
                                    return;
                                } finally {
                                    Trace.endSection();
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                            break;
                        } catch (Throwable th2) {
                            synchronized (rVar.d) {
                                try {
                                    Z0.i iVar2 = rVar.h;
                                    if (iVar2 != null) {
                                        iVar2.Q(th2);
                                    }
                                    rVar.b();
                                    return;
                                } finally {
                                }
                            }
                        }
                    } finally {
                    }
                }
            case 3:
                j jVar = (j) this.f330b;
                jVar.f302c = false;
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) jVar.f303e;
                T.e eVar = sideSheetBehavior.i;
                if (eVar != null && eVar.f()) {
                    jVar.a(jVar.f301b);
                    return;
                } else {
                    if (sideSheetBehavior.h == 2) {
                        sideSheetBehavior.r(jVar.f301b);
                        return;
                    }
                    return;
                }
            case 4:
                ((W0.e) this.f330b).t(true);
                return;
            case 5:
                k kVar = (k) this.f330b;
                boolean zIsPopupShowing = kVar.h.isPopupShowing();
                kVar.t(zIsPopupShowing);
                kVar.f1047m = zIsPopupShowing;
                return;
            case 6:
                ((TextInputLayout) this.f330b).d.requestLayout();
                return;
            case 7:
                AbstractComponentCallbacksC0222x abstractComponentCallbacksC0222x = (AbstractComponentCallbacksC0222x) this.f330b;
                abstractComponentCallbacksC0222x.f1357O.f1262e.F(abstractComponentCallbacksC0222x.d);
                abstractComponentCallbacksC0222x.d = null;
                return;
            case 8:
                ((Z0.d) this.f330b).f1409b.b();
                return;
            case 9:
                ((AbstractActivityC0312i) this.f330b).invalidateOptionsMenu();
                return;
            case 10:
                ExecutorC0233i executorC0233i = (ExecutorC0233i) this.f330b;
                Runnable runnable = executorC0233i.f1447b;
                if (runnable != null) {
                    runnable.run();
                    executorC0233i.f1447b = null;
                    return;
                }
                return;
            case 11:
                DialogC0235k.a((DialogC0235k) this.f330b);
                return;
            case 12:
                E e2 = (E) this.f330b;
                int i2 = e2.f1737b;
                C0264v c0264v = e2.f1740f;
                if (i2 == 0) {
                    e2.f1738c = true;
                    c0264v.d(EnumC0257n.ON_PAUSE);
                }
                if (e2.f1736a == 0 && e2.f1738c) {
                    c0264v.d(EnumC0257n.ON_STOP);
                    e2.d = true;
                    return;
                }
                return;
            case 13:
                ((com.google.android.material.timepicker.e) this.f330b).m();
                return;
            default:
                ControllerFragment controllerFragment = (ControllerFragment) this.f330b;
                int iJ = 0;
                try {
                    d1.h hVarE = t.E();
                    App app = App.f2309k;
                    iJ = ((d1.f) hVarE).j(app.f2311a.getInt("PlayFileType", 1) == 1 ? app.f2311a.getString("PlayFileMp4", "") : app.f2311a.getString("PlayRtmpUrl", "rtmp://ns8.indexforce.com/home/mystream"), App.f2309k.f2311a.getBoolean("PlayAutoRotate", false), App.f2309k.c());
                    break;
                } catch (RemoteException | Exception unused) {
                }
                new Handler(Looper.getMainLooper()).post(new p(controllerFragment, iJ, 2));
                return;
        }
    }
}
