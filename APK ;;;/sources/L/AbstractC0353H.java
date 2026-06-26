package l;

import L.C0174d;
import L.InterfaceC0173c;
import android.app.Activity;
import android.content.ClipData;
import android.os.Build;
import android.text.Selection;
import android.text.Spannable;
import android.view.DragEvent;
import android.view.View;
import android.widget.TextView;

/* JADX INFO: renamed from: l.H, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0353H {
    public static boolean a(DragEvent dragEvent, TextView textView, Activity activity) {
        InterfaceC0173c cVar;
        activity.requestDragAndDropPermissions(dragEvent);
        int offsetForPosition = textView.getOffsetForPosition(dragEvent.getX(), dragEvent.getY());
        textView.beginBatchEdit();
        try {
            Selection.setSelection((Spannable) textView.getText(), offsetForPosition);
            ClipData clipData = dragEvent.getClipData();
            if (Build.VERSION.SDK_INT >= 31) {
                cVar = new A0.c(clipData, 3);
            } else {
                C0174d c0174d = new C0174d();
                c0174d.f511b = clipData;
                c0174d.f512c = 3;
                cVar = c0174d;
            }
            L.S.e(textView, cVar.k());
            textView.endBatchEdit();
            return true;
        } catch (Throwable th) {
            textView.endBatchEdit();
            throw th;
        }
    }

    public static boolean b(DragEvent dragEvent, View view, Activity activity) {
        InterfaceC0173c cVar;
        activity.requestDragAndDropPermissions(dragEvent);
        ClipData clipData = dragEvent.getClipData();
        if (Build.VERSION.SDK_INT >= 31) {
            cVar = new A0.c(clipData, 3);
        } else {
            C0174d c0174d = new C0174d();
            c0174d.f511b = clipData;
            c0174d.f512c = 3;
            cVar = c0174d;
        }
        L.S.e(view, cVar.k());
        return true;
    }
}
