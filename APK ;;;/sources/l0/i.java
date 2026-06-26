package l0;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3400a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3401b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f3402c;
    public final long d;

    public i(int i, int i2, long j2, long j3) {
        this.f3400a = i;
        this.f3401b = i2;
        this.f3402c = j2;
        this.d = j3;
    }

    public static i a(File file) throws IOException {
        DataInputStream dataInputStream = new DataInputStream(new FileInputStream(file));
        try {
            i iVar = new i(dataInputStream.readInt(), dataInputStream.readInt(), dataInputStream.readLong(), dataInputStream.readLong());
            dataInputStream.close();
            return iVar;
        } finally {
        }
    }

    public final void b(File file) throws IOException {
        file.delete();
        DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(file));
        try {
            dataOutputStream.writeInt(this.f3400a);
            dataOutputStream.writeInt(this.f3401b);
            dataOutputStream.writeLong(this.f3402c);
            dataOutputStream.writeLong(this.d);
            dataOutputStream.close();
        } catch (Throwable th) {
            try {
                dataOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof i)) {
            i iVar = (i) obj;
            if (this.f3401b == iVar.f3401b && this.f3402c == iVar.f3402c && this.f3400a == iVar.f3400a && this.d == iVar.d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.f3401b), Long.valueOf(this.f3402c), Integer.valueOf(this.f3400a), Long.valueOf(this.d));
    }
}
