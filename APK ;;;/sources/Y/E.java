package Y;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentContainerView;

/* JADX INFO: loaded from: classes2.dex */
public final class E implements LayoutInflater.Factory2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final S f1149a;

    public E(S s2) {
        this.f1149a = s2;
    }

    @Override // android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        boolean zIsAssignableFrom;
        Y yF;
        boolean zEquals = FragmentContainerView.class.getName().equals(str);
        S s2 = this.f1149a;
        if (zEquals) {
            return new FragmentContainerView(context, attributeSet, s2);
        }
        if ("fragment".equals(str)) {
            String attributeValue = attributeSet.getAttributeValue(null, "class");
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, X.a.f1136a);
            if (attributeValue == null) {
                attributeValue = typedArrayObtainStyledAttributes.getString(0);
            }
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(1, -1);
            String string = typedArrayObtainStyledAttributes.getString(2);
            typedArrayObtainStyledAttributes.recycle();
            if (attributeValue != null) {
                try {
                    zIsAssignableFrom = AbstractComponentCallbacksC0222x.class.isAssignableFrom(K.b(context.getClassLoader(), attributeValue));
                } catch (ClassNotFoundException unused) {
                    zIsAssignableFrom = false;
                }
                if (zIsAssignableFrom) {
                    int id = view != null ? view.getId() : 0;
                    if (id == -1 && resourceId == -1 && string == null) {
                        throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Must specify unique android:id, android:tag, or have a parent with an id for " + attributeValue);
                    }
                    AbstractComponentCallbacksC0222x abstractComponentCallbacksC0222xB = resourceId != -1 ? s2.B(resourceId) : null;
                    if (abstractComponentCallbacksC0222xB == null && string != null) {
                        abstractComponentCallbacksC0222xB = s2.C(string);
                    }
                    if (abstractComponentCallbacksC0222xB == null && id != -1) {
                        abstractComponentCallbacksC0222xB = s2.B(id);
                    }
                    if (abstractComponentCallbacksC0222xB == null) {
                        K kE = s2.E();
                        context.getClassLoader();
                        abstractComponentCallbacksC0222xB = kE.a(attributeValue);
                        abstractComponentCallbacksC0222xB.f1374n = true;
                        abstractComponentCallbacksC0222xB.f1383w = resourceId != 0 ? resourceId : id;
                        abstractComponentCallbacksC0222xB.f1384x = id;
                        abstractComponentCallbacksC0222xB.f1385y = string;
                        abstractComponentCallbacksC0222xB.f1375o = true;
                        abstractComponentCallbacksC0222xB.f1379s = s2;
                        B b2 = s2.f1203u;
                        abstractComponentCallbacksC0222xB.f1380t = b2;
                        abstractComponentCallbacksC0222xB.y(b2.f1141f, attributeSet, abstractComponentCallbacksC0222xB.f1365b);
                        yF = s2.a(abstractComponentCallbacksC0222xB);
                        if (S.H(2)) {
                            Log.v("FragmentManager", "Fragment " + abstractComponentCallbacksC0222xB + " has been inflated via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                        }
                    } else {
                        if (abstractComponentCallbacksC0222xB.f1375o) {
                            throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(id) + " with another fragment for " + attributeValue);
                        }
                        abstractComponentCallbacksC0222xB.f1375o = true;
                        abstractComponentCallbacksC0222xB.f1379s = s2;
                        B b3 = s2.f1203u;
                        abstractComponentCallbacksC0222xB.f1380t = b3;
                        abstractComponentCallbacksC0222xB.y(b3.f1141f, attributeSet, abstractComponentCallbacksC0222xB.f1365b);
                        yF = s2.f(abstractComponentCallbacksC0222xB);
                        if (S.H(2)) {
                            Log.v("FragmentManager", "Retained Fragment " + abstractComponentCallbacksC0222xB + " has been re-attached via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                        }
                    }
                    ViewGroup viewGroup = (ViewGroup) view;
                    Z.c cVar = Z.d.f1399a;
                    Z.d.b(new Z.a(abstractComponentCallbacksC0222xB, "Attempting to use <fragment> tag to add fragment " + abstractComponentCallbacksC0222xB + " to container " + viewGroup));
                    Z.d.a(abstractComponentCallbacksC0222xB).getClass();
                    abstractComponentCallbacksC0222xB.f1348E = viewGroup;
                    yF.k();
                    yF.j();
                    View view2 = abstractComponentCallbacksC0222xB.f1349F;
                    if (view2 == null) {
                        throw new IllegalStateException(D.f.d("Fragment ", attributeValue, " did not create a view."));
                    }
                    if (resourceId != 0) {
                        view2.setId(resourceId);
                    }
                    if (abstractComponentCallbacksC0222xB.f1349F.getTag() == null) {
                        abstractComponentCallbacksC0222xB.f1349F.setTag(string);
                    }
                    abstractComponentCallbacksC0222xB.f1349F.addOnAttachStateChangeListener(new D(this, yF));
                    return abstractComponentCallbacksC0222xB.f1349F;
                }
            }
        }
        return null;
    }
}
