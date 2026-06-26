package J;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final byte[] f463e = new byte[1792];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CharSequence f464a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f465b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f466c;
    public char d;

    static {
        for (int i = 0; i < 1792; i++) {
            f463e[i] = Character.getDirectionality(i);
        }
    }

    public a(CharSequence charSequence) {
        this.f464a = charSequence;
        this.f465b = charSequence.length();
    }

    public final byte a() {
        int i = this.f466c - 1;
        CharSequence charSequence = this.f464a;
        char cCharAt = charSequence.charAt(i);
        this.d = cCharAt;
        if (Character.isLowSurrogate(cCharAt)) {
            int iCodePointBefore = Character.codePointBefore(charSequence, this.f466c);
            this.f466c -= Character.charCount(iCodePointBefore);
            return Character.getDirectionality(iCodePointBefore);
        }
        this.f466c--;
        char c2 = this.d;
        return c2 < 1792 ? f463e[c2] : Character.getDirectionality(c2);
    }
}
