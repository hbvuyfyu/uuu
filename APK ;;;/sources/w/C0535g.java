package w;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.Log;
import android.util.Xml;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: renamed from: w.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0535g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f4219a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f4220b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f4221c;
    public final float d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f4222e;

    public C0535g(Context context, XmlResourceParser xmlResourceParser) {
        this.f4219a = Float.NaN;
        this.f4220b = Float.NaN;
        this.f4221c = Float.NaN;
        this.d = Float.NaN;
        this.f4222e = -1;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), r.f4333j);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i);
            if (index == 0) {
                int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, this.f4222e);
                this.f4222e = resourceId;
                String resourceTypeName = context.getResources().getResourceTypeName(resourceId);
                context.getResources().getResourceName(resourceId);
                if ("layout".equals(resourceTypeName)) {
                    new n().b((ConstraintLayout) LayoutInflater.from(context).inflate(resourceId, (ViewGroup) null));
                }
            } else if (index == 1) {
                this.d = typedArrayObtainStyledAttributes.getDimension(index, this.d);
            } else if (index == 2) {
                this.f4220b = typedArrayObtainStyledAttributes.getDimension(index, this.f4220b);
            } else if (index == 3) {
                this.f4221c = typedArrayObtainStyledAttributes.getDimension(index, this.f4221c);
            } else if (index == 4) {
                this.f4219a = typedArrayObtainStyledAttributes.getDimension(index, this.f4219a);
            } else {
                Log.v("ConstraintLayoutStates", "Unknown tag");
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }
}
