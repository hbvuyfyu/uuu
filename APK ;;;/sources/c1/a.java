package c1;

import android.graphics.PointF;
import android.graphics.Rect;
import android.util.Property;
import android.view.View;
import s0.u;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends Property {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1935a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(Class cls, String str, int i) {
        super(cls, str);
        this.f1935a = i;
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        switch (this.f1935a) {
            case 0:
                return Float.valueOf(((c) obj).f1944g);
            case 1:
                return Float.valueOf(((c) obj).h);
            case 2:
                return null;
            case 3:
                return null;
            case 4:
                return null;
            case 5:
                return null;
            case 6:
                return null;
            case 7:
                return Float.valueOf(((View) obj).getTransitionAlpha());
            default:
                return ((View) obj).getClipBounds();
        }
    }

    @Override // android.util.Property
    public final void set(Object obj, Object obj2) {
        switch (this.f1935a) {
            case 0:
                c cVar = (c) obj;
                cVar.f1944g = ((Float) obj2).floatValue();
                cVar.invalidateSelf();
                break;
            case 1:
                c cVar2 = (c) obj;
                cVar2.h = ((Float) obj2).floatValue();
                cVar2.invalidateSelf();
                break;
            case 2:
                s0.d dVar = (s0.d) obj;
                PointF pointF = (PointF) obj2;
                dVar.getClass();
                dVar.f3779a = Math.round(pointF.x);
                int iRound = Math.round(pointF.y);
                dVar.f3780b = iRound;
                int i = dVar.f3783f + 1;
                dVar.f3783f = i;
                if (i == dVar.f3784g) {
                    int i2 = dVar.f3779a;
                    int i3 = dVar.f3781c;
                    int i4 = dVar.d;
                    a aVar = u.f3839a;
                    dVar.f3782e.setLeftTopRightBottom(i2, iRound, i3, i4);
                    dVar.f3783f = 0;
                    dVar.f3784g = 0;
                }
                break;
            case 3:
                s0.d dVar2 = (s0.d) obj;
                PointF pointF2 = (PointF) obj2;
                dVar2.getClass();
                dVar2.f3781c = Math.round(pointF2.x);
                int iRound2 = Math.round(pointF2.y);
                dVar2.d = iRound2;
                int i5 = dVar2.f3784g + 1;
                dVar2.f3784g = i5;
                if (dVar2.f3783f == i5) {
                    int i6 = dVar2.f3779a;
                    int i7 = dVar2.f3780b;
                    int i8 = dVar2.f3781c;
                    a aVar2 = u.f3839a;
                    dVar2.f3782e.setLeftTopRightBottom(i6, i7, i8, iRound2);
                    dVar2.f3783f = 0;
                    dVar2.f3784g = 0;
                }
                break;
            case 4:
                View view = (View) obj;
                PointF pointF3 = (PointF) obj2;
                int left = view.getLeft();
                int top = view.getTop();
                int iRound3 = Math.round(pointF3.x);
                int iRound4 = Math.round(pointF3.y);
                a aVar3 = u.f3839a;
                view.setLeftTopRightBottom(left, top, iRound3, iRound4);
                break;
            case 5:
                View view2 = (View) obj;
                PointF pointF4 = (PointF) obj2;
                int iRound5 = Math.round(pointF4.x);
                int iRound6 = Math.round(pointF4.y);
                int right = view2.getRight();
                int bottom = view2.getBottom();
                a aVar4 = u.f3839a;
                view2.setLeftTopRightBottom(iRound5, iRound6, right, bottom);
                break;
            case 6:
                View view3 = (View) obj;
                PointF pointF5 = (PointF) obj2;
                int iRound7 = Math.round(pointF5.x);
                int iRound8 = Math.round(pointF5.y);
                int width = view3.getWidth() + iRound7;
                int height = view3.getHeight() + iRound8;
                a aVar5 = u.f3839a;
                view3.setLeftTopRightBottom(iRound7, iRound8, width, height);
                break;
            case 7:
                ((View) obj).setTransitionAlpha(((Float) obj2).floatValue());
                break;
            default:
                ((View) obj).setClipBounds((Rect) obj2);
                break;
        }
    }
}
