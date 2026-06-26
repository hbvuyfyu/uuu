package w;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseIntArray;

/* JADX INFO: loaded from: classes2.dex */
public final class m {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final SparseIntArray f4310n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f4311a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f4312b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f4313c;
    public float d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f4314e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f4315f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f4316g;
    public int h;
    public float i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f4317j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f4318k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f4319l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f4320m;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f4310n = sparseIntArray;
        sparseIntArray.append(6, 1);
        sparseIntArray.append(7, 2);
        sparseIntArray.append(8, 3);
        sparseIntArray.append(4, 4);
        sparseIntArray.append(5, 5);
        sparseIntArray.append(0, 6);
        sparseIntArray.append(1, 7);
        sparseIntArray.append(2, 8);
        sparseIntArray.append(3, 9);
        sparseIntArray.append(9, 10);
        sparseIntArray.append(10, 11);
        sparseIntArray.append(11, 12);
    }

    public final void a(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, r.i);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i);
            switch (f4310n.get(index)) {
                case 1:
                    this.f4311a = typedArrayObtainStyledAttributes.getFloat(index, this.f4311a);
                    break;
                case 2:
                    this.f4312b = typedArrayObtainStyledAttributes.getFloat(index, this.f4312b);
                    break;
                case 3:
                    this.f4313c = typedArrayObtainStyledAttributes.getFloat(index, this.f4313c);
                    break;
                case 4:
                    this.d = typedArrayObtainStyledAttributes.getFloat(index, this.d);
                    break;
                case 5:
                    this.f4314e = typedArrayObtainStyledAttributes.getFloat(index, this.f4314e);
                    break;
                case 6:
                    this.f4315f = typedArrayObtainStyledAttributes.getDimension(index, this.f4315f);
                    break;
                case 7:
                    this.f4316g = typedArrayObtainStyledAttributes.getDimension(index, this.f4316g);
                    break;
                case 8:
                    this.i = typedArrayObtainStyledAttributes.getDimension(index, this.i);
                    break;
                case 9:
                    this.f4317j = typedArrayObtainStyledAttributes.getDimension(index, this.f4317j);
                    break;
                case 10:
                    this.f4318k = typedArrayObtainStyledAttributes.getDimension(index, this.f4318k);
                    break;
                case 11:
                    this.f4319l = true;
                    this.f4320m = typedArrayObtainStyledAttributes.getDimension(index, this.f4320m);
                    break;
                case 12:
                    this.h = n.f(typedArrayObtainStyledAttributes, index, this.h);
                    break;
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }
}
