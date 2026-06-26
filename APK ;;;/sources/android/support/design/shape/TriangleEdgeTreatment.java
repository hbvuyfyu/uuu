package android.support.design.shape;

/* JADX INFO: loaded from: classes.dex */
public class TriangleEdgeTreatment extends EdgeTreatment {
    private final boolean inside;
    private final float size;

    public TriangleEdgeTreatment(float f2, boolean z2) {
        this.size = f2;
        this.inside = z2;
    }

    @Override // android.support.design.shape.EdgeTreatment
    public void getEdgePath(float f2, float f3, ShapePath shapePath) {
        float f4 = f2 / 2.0f;
        shapePath.lineTo(f4 - (this.size * f3), 0.0f);
        shapePath.lineTo(f4, (this.inside ? this.size : -this.size) * f3);
        shapePath.lineTo(f4 + (this.size * f3), 0.0f);
        shapePath.lineTo(f2, 0.0f);
    }
}
