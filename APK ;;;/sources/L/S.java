package L;

import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import com.camera.com.R;
import java.util.ArrayList;
import java.util.WeakHashMap;
import l.C0433x;

/* JADX INFO: loaded from: classes2.dex */
public abstract class S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static WeakHashMap f493a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int[] f494b = {R.id.accessibility_custom_action_0, R.id.accessibility_custom_action_1, R.id.accessibility_custom_action_2, R.id.accessibility_custom_action_3, R.id.accessibility_custom_action_4, R.id.accessibility_custom_action_5, R.id.accessibility_custom_action_6, R.id.accessibility_custom_action_7, R.id.accessibility_custom_action_8, R.id.accessibility_custom_action_9, R.id.accessibility_custom_action_10, R.id.accessibility_custom_action_11, R.id.accessibility_custom_action_12, R.id.accessibility_custom_action_13, R.id.accessibility_custom_action_14, R.id.accessibility_custom_action_15, R.id.accessibility_custom_action_16, R.id.accessibility_custom_action_17, R.id.accessibility_custom_action_18, R.id.accessibility_custom_action_19, R.id.accessibility_custom_action_20, R.id.accessibility_custom_action_21, R.id.accessibility_custom_action_22, R.id.accessibility_custom_action_23, R.id.accessibility_custom_action_24, R.id.accessibility_custom_action_25, R.id.accessibility_custom_action_26, R.id.accessibility_custom_action_27, R.id.accessibility_custom_action_28, R.id.accessibility_custom_action_29, R.id.accessibility_custom_action_30, R.id.accessibility_custom_action_31};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final A f495c = new A();
    public static final C d = new C();

    public static Y a(View view) {
        if (f493a == null) {
            f493a = new WeakHashMap();
        }
        Y y2 = (Y) f493a.get(view);
        if (y2 != null) {
            return y2;
        }
        Y y3 = new Y(view);
        f493a.put(view, y3);
        return y3;
    }

    public static ArrayList b(View view) {
        ArrayList arrayList = (ArrayList) view.getTag(R.id.tag_accessibility_actions);
        if (arrayList != null) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        view.setTag(R.id.tag_accessibility_actions, arrayList2);
        return arrayList2;
    }

    public static String[] c(C0433x c0433x) {
        return Build.VERSION.SDK_INT >= 31 ? O.a(c0433x) : (String[]) c0433x.getTag(R.id.tag_on_receive_content_mime_types);
    }

    public static void d(View view, int i) {
        AccessibilityManager accessibilityManager = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        if (accessibilityManager.isEnabled()) {
            boolean z2 = L.b(view) != null && view.isShown() && view.getWindowVisibility() == 0;
            if (view.getAccessibilityLiveRegion() != 0 || z2) {
                AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
                accessibilityEventObtain.setEventType(z2 ? 32 : 2048);
                accessibilityEventObtain.setContentChangeTypes(i);
                if (z2) {
                    accessibilityEventObtain.getText().add(L.b(view));
                    if (view.getImportantForAccessibility() == 0) {
                        view.setImportantForAccessibility(1);
                    }
                }
                view.sendAccessibilityEventUnchecked(accessibilityEventObtain);
                return;
            }
            if (i != 32) {
                if (view.getParent() != null) {
                    try {
                        view.getParent().notifySubtreeAccessibilityStateChanged(view, view, i);
                        return;
                    } catch (AbstractMethodError e2) {
                        Log.e("ViewCompat", view.getParent().getClass().getSimpleName().concat(" does not fully implement ViewParent"), e2);
                        return;
                    }
                }
                return;
            }
            AccessibilityEvent accessibilityEventObtain2 = AccessibilityEvent.obtain();
            view.onInitializeAccessibilityEvent(accessibilityEventObtain2);
            accessibilityEventObtain2.setEventType(32);
            accessibilityEventObtain2.setContentChangeTypes(i);
            accessibilityEventObtain2.setSource(view);
            view.onPopulateAccessibilityEvent(accessibilityEventObtain2);
            accessibilityEventObtain2.getText().add(L.b(view));
            accessibilityManager.sendAccessibilityEvent(accessibilityEventObtain2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static C0176f e(View view, C0176f c0176f) {
        if (Log.isLoggable("ViewCompat", 3)) {
            Log.d("ViewCompat", "performReceiveContent: " + c0176f + ", view=" + view.getClass().getSimpleName() + "[" + view.getId() + "]");
        }
        if (Build.VERSION.SDK_INT >= 31) {
            return O.b(view, c0176f);
        }
        InterfaceC0188s interfaceC0188s = (InterfaceC0188s) view.getTag(R.id.tag_on_receive_content_listener);
        InterfaceC0189t interfaceC0189t = f495c;
        if (interfaceC0188s == null) {
            if (view instanceof InterfaceC0189t) {
                interfaceC0189t = (InterfaceC0189t) view;
            }
            return interfaceC0189t.a(c0176f);
        }
        C0176f c0176fA = ((R.p) interfaceC0188s).a(view, c0176f);
        if (c0176fA == null) {
            return null;
        }
        if (view instanceof InterfaceC0189t) {
            interfaceC0189t = (InterfaceC0189t) view;
        }
        return interfaceC0189t.a(c0176fA);
    }

    public static void f(View view, int i) {
        ArrayList arrayListB = b(view);
        for (int i2 = 0; i2 < arrayListB.size(); i2++) {
            if (((M.f) arrayListB.get(i2)).a() == i) {
                arrayListB.remove(i2);
                return;
            }
        }
    }

    public static void g(View view, M.f fVar, M.t tVar) {
        M.f fVar2 = new M.f(null, fVar.f596b, null, tVar, fVar.f597c);
        View.AccessibilityDelegate accessibilityDelegateA = M.a(view);
        C0172b c0172b = accessibilityDelegateA == null ? null : accessibilityDelegateA instanceof C0171a ? ((C0171a) accessibilityDelegateA).f499a : new C0172b(accessibilityDelegateA);
        if (c0172b == null) {
            c0172b = new C0172b();
        }
        h(view, c0172b);
        f(view, fVar2.a());
        b(view).add(fVar2);
        d(view, 0);
    }

    public static void h(View view, C0172b c0172b) {
        if (c0172b == null && (M.a(view) instanceof C0171a)) {
            c0172b = new C0172b();
        }
        if (view.getImportantForAccessibility() == 0) {
            view.setImportantForAccessibility(1);
        }
        view.setAccessibilityDelegate(c0172b == null ? null : c0172b.f502b);
    }

    public static void i(View view, CharSequence charSequence) {
        new B(R.id.tag_accessibility_pane_title, CharSequence.class, 8, 28, 0).f(view, charSequence);
        C c2 = d;
        if (charSequence == null) {
            c2.f485a.remove(view);
            view.removeOnAttachStateChangeListener(c2);
            view.getViewTreeObserver().removeOnGlobalLayoutListener(c2);
        } else {
            c2.f485a.put(view, Boolean.valueOf(view.isShown() && view.getWindowVisibility() == 0));
            view.addOnAttachStateChangeListener(c2);
            if (view.isAttachedToWindow()) {
                view.getViewTreeObserver().addOnGlobalLayoutListener(c2);
            }
        }
    }
}
