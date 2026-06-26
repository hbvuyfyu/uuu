package D0;

import L.S;
import U.t;
import Y.AbstractComponentCallbacksC0222x;
import Y.DialogInterfaceOnCancelListenerC0215p;
import android.animation.ValueAnimator;
import android.os.RemoteException;
import android.os.SystemClock;
import android.support.v4.internal.view.SupportMenu;
import android.support.v4.view.InputDeviceCompat;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.animation.AnimationUtils;
import android.view.inputmethod.InputMethodManager;
import android.widget.ListView;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.SearchView$SearchAutoComplete;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;
import com.xiaomi.vlive.App;
import com.xiaomi.vlive.ui.controller.ControllerFragment;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;
import l.C0409l;
import l.C0420q0;
import n0.C0447d;
import n0.C0450g;
import n0.C0451h;
import n0.C0452i;
import n0.C0455l;
import n0.D;
import n0.RunnableC0446c;
import n0.W;

/* JADX INFO: loaded from: classes2.dex */
public final class i implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f298a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f299b;

    public /* synthetic */ i(int i, Object obj) {
        this.f298a = i;
        this.f299b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0409l c0409l;
        int i;
        int[] iArrC = null;
        Object obj = this.f299b;
        switch (this.f298a) {
            case 0:
                j jVar = (j) obj;
                jVar.f302c = false;
                BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) jVar.f303e;
                T.e eVar = bottomSheetBehavior.f1981M;
                if (eVar != null && eVar.f()) {
                    jVar.a(jVar.f301b);
                    return;
                } else {
                    if (bottomSheetBehavior.f1980L == 2) {
                        bottomSheetBehavior.C(jVar.f301b);
                        return;
                    }
                    return;
                }
            case 1:
                R.g gVar = (R.g) obj;
                if (gVar.f802o) {
                    boolean z2 = gVar.f800m;
                    R.a aVar = gVar.f791a;
                    if (z2) {
                        gVar.f800m = false;
                        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                        aVar.f787e = jCurrentAnimationTimeMillis;
                        aVar.f789g = -1L;
                        aVar.f788f = jCurrentAnimationTimeMillis;
                        aVar.h = 0.5f;
                    }
                    if ((aVar.f789g > 0 && AnimationUtils.currentAnimationTimeMillis() > aVar.f789g + ((long) aVar.i)) || !gVar.e()) {
                        gVar.f802o = false;
                        return;
                    }
                    boolean z3 = gVar.f801n;
                    ListView listView = gVar.f793c;
                    if (z3) {
                        gVar.f801n = false;
                        long jUptimeMillis = SystemClock.uptimeMillis();
                        MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                        listView.onTouchEvent(motionEventObtain);
                        motionEventObtain.recycle();
                    }
                    if (aVar.f788f == 0) {
                        throw new RuntimeException("Cannot compute scroll delta before calling start()");
                    }
                    long jCurrentAnimationTimeMillis2 = AnimationUtils.currentAnimationTimeMillis();
                    float fA = aVar.a(jCurrentAnimationTimeMillis2);
                    long j2 = jCurrentAnimationTimeMillis2 - aVar.f788f;
                    aVar.f788f = jCurrentAnimationTimeMillis2;
                    gVar.f804q.scrollListBy((int) (j2 * ((fA * 4.0f) + ((-4.0f) * fA * fA)) * aVar.d));
                    WeakHashMap weakHashMap = S.f493a;
                    listView.postOnAnimation(this);
                    return;
                }
                return;
            case 2:
                ((T.e) obj).n(0);
                return;
            case 3:
                CheckableImageButton checkableImageButton = ((TextInputLayout) obj).f2212c.f1065g;
                checkableImageButton.performClick();
                checkableImageButton.jumpDrawablesToCurrentState();
                return;
            case 4:
                DialogInterfaceOnCancelListenerC0215p dialogInterfaceOnCancelListenerC0215p = (DialogInterfaceOnCancelListenerC0215p) obj;
                dialogInterfaceOnCancelListenerC0215p.f1316Z.onDismiss(dialogInterfaceOnCancelListenerC0215p.f1323h0);
                return;
            case 5:
                AbstractComponentCallbacksC0222x abstractComponentCallbacksC0222x = (AbstractComponentCallbacksC0222x) obj;
                if (abstractComponentCallbacksC0222x.f1351I != null) {
                    abstractComponentCallbacksC0222x.f().getClass();
                    return;
                }
                return;
            case 6:
                ((Y.S) obj).y(true);
                return;
            case 7:
                WeakReference weakReference = ((Z0.h) obj).f1422b;
                a1.a aVar2 = weakReference != null ? (a1.a) weakReference.get() : null;
                if (aVar2 == null) {
                    return;
                }
                aVar2.cancel();
                return;
            case 8:
                try {
                    super/*android.app.Activity*/.onBackPressed();
                    return;
                } catch (IllegalStateException e2) {
                    if (!TextUtils.equals(e2.getMessage(), "Can not perform this action after onSaveInstanceState")) {
                        throw e2;
                    }
                    return;
                } catch (NullPointerException e3) {
                    if (!TextUtils.equals(e3.getMessage(), "Attempt to invoke virtual method 'android.os.Handler android.app.FragmentHostCallback.getHandler()' on a null object reference")) {
                        throw e3;
                    }
                    return;
                }
            case 9:
                try {
                    iArrC = ((d1.f) t.E()).c();
                    break;
                } catch (RemoteException | Exception unused) {
                }
                App app = (App) obj;
                if (iArrC != null) {
                    app.f2314e.post(new A0.d(this, iArrC, 4, false));
                }
                app.d.postDelayed(this, 1000L);
                return;
            case 10:
                int[] iArr = {SupportMenu.CATEGORY_MASK, -16711936, -23296, -16776961, InputDeviceCompat.SOURCE_ANY, -16711681, -1};
                ControllerFragment controllerFragment = (ControllerFragment) obj;
                int i2 = controllerFragment.f2347u0 + 1;
                controllerFragment.f2347u0 = i2;
                if (i2 > 6) {
                    controllerFragment.f2347u0 = 0;
                }
                controllerFragment.f2325W.f2391l.setBackgroundColor(iArr[controllerFragment.f2347u0]);
                controllerFragment.v0.postDelayed(this, 1000L);
                return;
            case 11:
                C0420q0 c0420q0 = (C0420q0) obj;
                c0420q0.f3324l = null;
                c0420q0.drawableStateChanged();
                return;
            case 12:
                SearchView$SearchAutoComplete searchView$SearchAutoComplete = (SearchView$SearchAutoComplete) obj;
                if (searchView$SearchAutoComplete.f1607f) {
                    ((InputMethodManager) searchView$SearchAutoComplete.getContext().getSystemService("input_method")).showSoftInput(searchView$SearchAutoComplete, 0);
                    searchView$SearchAutoComplete.f1607f = false;
                    return;
                }
                return;
            case 13:
                ActionMenuView actionMenuView = ((Toolbar) obj).f1625a;
                if (actionMenuView == null || (c0409l = actionMenuView.f1589t) == null) {
                    return;
                }
                c0409l.o();
                return;
            case 14:
                C0455l c0455l = (C0455l) obj;
                int i3 = c0455l.f3582A;
                ValueAnimator valueAnimator = c0455l.f3606z;
                if (i3 != 1) {
                    i = 2;
                    if (i3 != 2) {
                        return;
                    }
                } else {
                    i = 2;
                    valueAnimator.cancel();
                }
                c0455l.f3582A = 3;
                float[] fArr = new float[i];
                fArr[0] = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fArr[1] = 0.0f;
                valueAnimator.setFloatValues(fArr);
                valueAnimator.setDuration(500);
                valueAnimator.start();
                return;
            case 15:
                RecyclerView recyclerView = (RecyclerView) obj;
                D d = recyclerView.f1836H;
                if (d != null) {
                    C0452i c0452i = (C0452i) d;
                    ArrayList arrayList = c0452i.h;
                    boolean zIsEmpty = arrayList.isEmpty();
                    ArrayList arrayList2 = c0452i.f3568j;
                    boolean zIsEmpty2 = arrayList2.isEmpty();
                    ArrayList arrayList3 = c0452i.f3569k;
                    boolean zIsEmpty3 = arrayList3.isEmpty();
                    ArrayList arrayList4 = c0452i.i;
                    boolean zIsEmpty4 = arrayList4.isEmpty();
                    if (!zIsEmpty || !zIsEmpty2 || !zIsEmpty4 || !zIsEmpty3) {
                        Iterator it = arrayList.iterator();
                        while (true) {
                            boolean zHasNext = it.hasNext();
                            long j3 = c0452i.d;
                            if (zHasNext) {
                                W w2 = (W) it.next();
                                View view = w2.f3487a;
                                ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
                                c0452i.f3575q.add(w2);
                                viewPropertyAnimatorAnimate.setDuration(j3).alpha(0.0f).setListener(new C0447d(c0452i, w2, viewPropertyAnimatorAnimate, view)).start();
                            } else {
                                arrayList.clear();
                                if (!zIsEmpty2) {
                                    ArrayList arrayList5 = new ArrayList();
                                    arrayList5.addAll(arrayList2);
                                    c0452i.f3571m.add(arrayList5);
                                    arrayList2.clear();
                                    RunnableC0446c runnableC0446c = new RunnableC0446c(c0452i, arrayList5, 0);
                                    if (zIsEmpty) {
                                        runnableC0446c.run();
                                    } else {
                                        View view2 = ((C0451h) arrayList5.get(0)).f3562a.f3487a;
                                        WeakHashMap weakHashMap2 = S.f493a;
                                        view2.postOnAnimationDelayed(runnableC0446c, j3);
                                    }
                                }
                                if (!zIsEmpty3) {
                                    ArrayList arrayList6 = new ArrayList();
                                    arrayList6.addAll(arrayList3);
                                    c0452i.f3572n.add(arrayList6);
                                    arrayList3.clear();
                                    RunnableC0446c runnableC0446c2 = new RunnableC0446c(c0452i, arrayList6, 1);
                                    if (zIsEmpty) {
                                        runnableC0446c2.run();
                                    } else {
                                        View view3 = ((C0450g) arrayList6.get(0)).f3554a.f3487a;
                                        WeakHashMap weakHashMap3 = S.f493a;
                                        view3.postOnAnimationDelayed(runnableC0446c2, j3);
                                    }
                                }
                                if (!zIsEmpty4) {
                                    ArrayList arrayList7 = new ArrayList();
                                    arrayList7.addAll(arrayList4);
                                    c0452i.f3570l.add(arrayList7);
                                    arrayList4.clear();
                                    RunnableC0446c runnableC0446c3 = new RunnableC0446c(c0452i, arrayList7, 2);
                                    if (zIsEmpty && zIsEmpty2 && zIsEmpty3) {
                                        runnableC0446c3.run();
                                    } else {
                                        if (zIsEmpty) {
                                            j3 = 0;
                                        }
                                        long jMax = Math.max(!zIsEmpty2 ? c0452i.f3429e : 0L, !zIsEmpty3 ? c0452i.f3430f : 0L) + j3;
                                        View view4 = ((W) arrayList7.get(0)).f3487a;
                                        WeakHashMap weakHashMap4 = S.f493a;
                                        view4.postOnAnimationDelayed(runnableC0446c3, jMax);
                                    }
                                }
                            }
                        }
                    }
                }
                recyclerView.f1865i0 = false;
                return;
            default:
                ((StaggeredGridLayoutManager) obj).A0();
                return;
        }
    }
}
