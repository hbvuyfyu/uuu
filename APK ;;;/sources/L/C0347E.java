package l;

import L.C0182l;
import android.R;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Shader;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.AbsSeekBar;
import android.widget.EditText;
import f.AbstractC0283a;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: renamed from: l.E, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0347E implements InterfaceC0386Z {
    public static final int[] d = {R.attr.indeterminateDrawable, R.attr.progressDrawable};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3151a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final View f3152b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f3153c;

    public C0347E(AbsSeekBar absSeekBar) {
        this.f3151a = 0;
        this.f3152b = absSeekBar;
    }

    @Override // l.InterfaceC0386Z
    public void a(int i) {
        super/*android.widget.TextView*/.setFirstBaselineToTopHeight(i);
    }

    @Override // l.InterfaceC0386Z
    public void b(int i, float f2) {
    }

    @Override // l.InterfaceC0386Z
    public void c(int i) {
        super/*android.widget.TextView*/.setLastBaselineToBottomHeight(i);
    }

    public KeyListener d(KeyListener keyListener) {
        if (keyListener instanceof NumberKeyListener) {
            return keyListener;
        }
        ((C.j) ((A0.c) this.f3153c).f213b).getClass();
        if (keyListener instanceof W.e) {
            return keyListener;
        }
        if (keyListener == null) {
            return null;
        }
        return keyListener instanceof NumberKeyListener ? keyListener : new W.e(keyListener);
    }

    public void e(AttributeSet attributeSet, int i) {
        switch (this.f3151a) {
            case 0:
                AbsSeekBar absSeekBar = (AbsSeekBar) this.f3152b;
                C0182l c0182lS = C0182l.s(absSeekBar.getContext(), attributeSet, d, i);
                Drawable drawableI = c0182lS.i(0);
                if (drawableI != null) {
                    if (drawableI instanceof AnimationDrawable) {
                        AnimationDrawable animationDrawable = (AnimationDrawable) drawableI;
                        int numberOfFrames = animationDrawable.getNumberOfFrames();
                        AnimationDrawable animationDrawable2 = new AnimationDrawable();
                        animationDrawable2.setOneShot(animationDrawable.isOneShot());
                        for (int i2 = 0; i2 < numberOfFrames; i2++) {
                            Drawable drawableH = h(animationDrawable.getFrame(i2), true);
                            drawableH.setLevel(10000);
                            animationDrawable2.addFrame(drawableH, animationDrawable.getDuration(i2));
                        }
                        animationDrawable2.setLevel(10000);
                        drawableI = animationDrawable2;
                    }
                    absSeekBar.setIndeterminateDrawable(drawableI);
                }
                Drawable drawableI2 = c0182lS.i(1);
                if (drawableI2 != null) {
                    absSeekBar.setProgressDrawable(h(drawableI2, false));
                }
                c0182lS.u();
                return;
            default:
                TypedArray typedArrayObtainStyledAttributes = ((EditText) this.f3152b).getContext().obtainStyledAttributes(attributeSet, AbstractC0283a.i, i, 0);
                try {
                    boolean z2 = true;
                    if (typedArrayObtainStyledAttributes.hasValue(14)) {
                        z2 = typedArrayObtainStyledAttributes.getBoolean(14, true);
                        break;
                    }
                    typedArrayObtainStyledAttributes.recycle();
                    g(z2);
                    return;
                } catch (Throwable th) {
                    typedArrayObtainStyledAttributes.recycle();
                    throw th;
                }
        }
    }

    public W.b f(InputConnection inputConnection, EditorInfo editorInfo) {
        A0.c cVar = (A0.c) this.f3153c;
        if (inputConnection == null) {
            cVar.getClass();
            inputConnection = null;
        } else {
            C.j jVar = (C.j) cVar.f213b;
            jVar.getClass();
            if (!(inputConnection instanceof W.b)) {
                inputConnection = new W.b((EditText) jVar.f241b, inputConnection, editorInfo);
            }
        }
        return (W.b) inputConnection;
    }

    public void g(boolean z2) {
        W.i iVar = (W.i) ((C.j) ((A0.c) this.f3153c).f213b).f242c;
        if (iVar.f1017c != z2) {
            if (iVar.f1016b != null) {
                U.i iVarA = U.i.a();
                W.h hVar = iVar.f1016b;
                iVarA.getClass();
                Z0.i.i(hVar, "initCallback cannot be null");
                ReentrantReadWriteLock reentrantReadWriteLock = iVarA.f942a;
                reentrantReadWriteLock.writeLock().lock();
                try {
                    iVarA.f943b.remove(hVar);
                } finally {
                    reentrantReadWriteLock.writeLock().unlock();
                }
            }
            iVar.f1017c = z2;
            if (z2) {
                W.i.a(iVar.f1015a, U.i.a().b());
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Drawable h(Drawable drawable, boolean z2) {
        if (drawable instanceof E.d) {
            ((E.e) ((E.d) drawable)).getClass();
        } else {
            if (drawable instanceof LayerDrawable) {
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                int numberOfLayers = layerDrawable.getNumberOfLayers();
                Drawable[] drawableArr = new Drawable[numberOfLayers];
                for (int i = 0; i < numberOfLayers; i++) {
                    int id = layerDrawable.getId(i);
                    drawableArr[i] = h(layerDrawable.getDrawable(i), id == 16908301 || id == 16908303);
                }
                LayerDrawable layerDrawable2 = new LayerDrawable(drawableArr);
                for (int i2 = 0; i2 < numberOfLayers; i2++) {
                    layerDrawable2.setId(i2, layerDrawable.getId(i2));
                    layerDrawable2.setLayerGravity(i2, layerDrawable.getLayerGravity(i2));
                    layerDrawable2.setLayerWidth(i2, layerDrawable.getLayerWidth(i2));
                    layerDrawable2.setLayerHeight(i2, layerDrawable.getLayerHeight(i2));
                    layerDrawable2.setLayerInsetLeft(i2, layerDrawable.getLayerInsetLeft(i2));
                    layerDrawable2.setLayerInsetRight(i2, layerDrawable.getLayerInsetRight(i2));
                    layerDrawable2.setLayerInsetTop(i2, layerDrawable.getLayerInsetTop(i2));
                    layerDrawable2.setLayerInsetBottom(i2, layerDrawable.getLayerInsetBottom(i2));
                    layerDrawable2.setLayerInsetStart(i2, layerDrawable.getLayerInsetStart(i2));
                    layerDrawable2.setLayerInsetEnd(i2, layerDrawable.getLayerInsetEnd(i2));
                }
                return layerDrawable2;
            }
            if (drawable instanceof BitmapDrawable) {
                BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
                Bitmap bitmap = bitmapDrawable.getBitmap();
                if (((Bitmap) this.f3153c) == null) {
                    this.f3153c = bitmap;
                }
                ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f}, null, null));
                shapeDrawable.getPaint().setShader(new BitmapShader(bitmap, Shader.TileMode.REPEAT, Shader.TileMode.CLAMP));
                shapeDrawable.getPaint().setColorFilter(bitmapDrawable.getPaint().getColorFilter());
                return z2 ? new ClipDrawable(shapeDrawable, 3, 1) : shapeDrawable;
            }
        }
        return drawable;
    }

    public C0347E(EditText editText) {
        this.f3151a = 1;
        this.f3152b = editText;
        this.f3153c = new A0.c(editText);
    }

    public C0347E(C0390b0 c0390b0) {
        this.f3151a = 2;
        this.f3153c = c0390b0;
        this.f3151a = 2;
        this.f3152b = c0390b0;
    }
}
