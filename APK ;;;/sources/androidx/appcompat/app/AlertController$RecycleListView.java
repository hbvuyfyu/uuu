package androidx.appcompat.app;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.ListView;
import f.AbstractC0283a;

/* JADX INFO: loaded from: classes2.dex */
public class AlertController$RecycleListView extends ListView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1507a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f1508b;

    public AlertController$RecycleListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC0283a.f2441t);
        this.f1508b = typedArrayObtainStyledAttributes.getDimensionPixelOffset(0, -1);
        this.f1507a = typedArrayObtainStyledAttributes.getDimensionPixelOffset(1, -1);
    }
}
