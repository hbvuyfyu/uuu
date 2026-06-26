package androidx.emoji2.text;

import U.i;
import U.j;
import U.m;
import U.s;
import android.content.Context;
import androidx.lifecycle.C0264v;
import androidx.lifecycle.InterfaceC0262t;
import androidx.lifecycle.ProcessLifecycleInitializer;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import q0.C0479a;
import q0.InterfaceC0480b;

/* JADX INFO: loaded from: classes2.dex */
public class EmojiCompatInitializer implements InterfaceC0480b {
    @Override // q0.InterfaceC0480b
    public final List a() {
        return Collections.singletonList(ProcessLifecycleInitializer.class);
    }

    @Override // q0.InterfaceC0480b
    public final Object b(Context context) {
        Object objB;
        s sVar = new s(new m(context, 0));
        sVar.f937a = 1;
        if (i.f941k == null) {
            synchronized (i.f940j) {
                try {
                    if (i.f941k == null) {
                        i.f941k = new i(sVar);
                    }
                } finally {
                }
            }
        }
        C0479a c0479aC = C0479a.c(context);
        c0479aC.getClass();
        synchronized (C0479a.f3722e) {
            try {
                objB = c0479aC.f3723a.get(ProcessLifecycleInitializer.class);
                if (objB == null) {
                    objB = c0479aC.b(ProcessLifecycleInitializer.class, new HashSet());
                }
            } finally {
            }
        }
        C0264v c0264vD = ((InterfaceC0262t) objB).d();
        c0264vD.a(new j(this, c0264vD));
        return Boolean.TRUE;
    }
}
