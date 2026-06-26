package androidx.lifecycle;

import Y.C0220v;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: androidx.lifecycle.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC0257n {
    private static final /* synthetic */ m1.a $ENTRIES;
    private static final /* synthetic */ EnumC0257n[] $VALUES;
    public static final C0255l Companion;
    public static final EnumC0257n ON_ANY;
    public static final EnumC0257n ON_CREATE;
    public static final EnumC0257n ON_DESTROY;
    public static final EnumC0257n ON_PAUSE;
    public static final EnumC0257n ON_RESUME;
    public static final EnumC0257n ON_START;
    public static final EnumC0257n ON_STOP;

    static {
        EnumC0257n enumC0257n = new EnumC0257n("ON_CREATE", 0);
        ON_CREATE = enumC0257n;
        EnumC0257n enumC0257n2 = new EnumC0257n("ON_START", 1);
        ON_START = enumC0257n2;
        EnumC0257n enumC0257n3 = new EnumC0257n("ON_RESUME", 2);
        ON_RESUME = enumC0257n3;
        EnumC0257n enumC0257n4 = new EnumC0257n("ON_PAUSE", 3);
        ON_PAUSE = enumC0257n4;
        EnumC0257n enumC0257n5 = new EnumC0257n("ON_STOP", 4);
        ON_STOP = enumC0257n5;
        EnumC0257n enumC0257n6 = new EnumC0257n("ON_DESTROY", 5);
        ON_DESTROY = enumC0257n6;
        EnumC0257n enumC0257n7 = new EnumC0257n("ON_ANY", 6);
        ON_ANY = enumC0257n7;
        EnumC0257n[] enumC0257nArr = {enumC0257n, enumC0257n2, enumC0257n3, enumC0257n4, enumC0257n5, enumC0257n6, enumC0257n7};
        $VALUES = enumC0257nArr;
        $ENTRIES = new m1.b(enumC0257nArr);
        Companion = new C0255l();
    }

    public static EnumC0257n valueOf(String str) {
        return (EnumC0257n) Enum.valueOf(EnumC0257n.class, str);
    }

    public static EnumC0257n[] values() {
        return (EnumC0257n[]) $VALUES.clone();
    }

    public final EnumC0258o a() {
        switch (AbstractC0256m.f1779a[ordinal()]) {
            case 1:
            case 2:
                return EnumC0258o.f1782c;
            case 3:
            case 4:
                return EnumC0258o.d;
            case 5:
                return EnumC0258o.f1783e;
            case 6:
                return EnumC0258o.f1780a;
            case 7:
                throw new IllegalArgumentException(this + " has no target state");
            default:
                throw new C0220v();
        }
    }
}
