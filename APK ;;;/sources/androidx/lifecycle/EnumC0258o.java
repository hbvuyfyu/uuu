package androidx.lifecycle;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: androidx.lifecycle.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC0258o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final EnumC0258o f1780a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final EnumC0258o f1781b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final EnumC0258o f1782c;
    public static final EnumC0258o d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final EnumC0258o f1783e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ EnumC0258o[] f1784f;

    static {
        EnumC0258o enumC0258o = new EnumC0258o("DESTROYED", 0);
        f1780a = enumC0258o;
        EnumC0258o enumC0258o2 = new EnumC0258o("INITIALIZED", 1);
        f1781b = enumC0258o2;
        EnumC0258o enumC0258o3 = new EnumC0258o("CREATED", 2);
        f1782c = enumC0258o3;
        EnumC0258o enumC0258o4 = new EnumC0258o("STARTED", 3);
        d = enumC0258o4;
        EnumC0258o enumC0258o5 = new EnumC0258o("RESUMED", 4);
        f1783e = enumC0258o5;
        f1784f = new EnumC0258o[]{enumC0258o, enumC0258o2, enumC0258o3, enumC0258o4, enumC0258o5};
    }

    public static EnumC0258o valueOf(String str) {
        return (EnumC0258o) Enum.valueOf(EnumC0258o.class, str);
    }

    public static EnumC0258o[] values() {
        return (EnumC0258o[]) f1784f.clone();
    }
}
