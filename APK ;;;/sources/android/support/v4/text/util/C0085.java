package android.support.v4.text.util;

import androidx.core.graphics.drawable.C0110;
import java.io.ByteArrayOutputStream;

/* JADX INFO: renamed from: android.support.v4.text.util.ۣۢۨۤ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes2.dex */
public class C0085 {

    /* JADX INFO: renamed from: ۟۟ۤۤۤ, reason: not valid java name and contains not printable characters */
    public static int f83 = -907;

    /* JADX INFO: renamed from: ۟ۢۧۨۡ, reason: not valid java name and contains not printable characters */
    public static String m335(String str) {
        String string = "";
        int i = 0;
        String str2 = "";
        while (i < 15) {
            string = new StringBuffer().append(string).append(Integer.toHexString(i)).toString();
            String string2 = new StringBuffer().append(str2).append(((int) (Math.random() * ((double) 10))) ^ i).toString();
            i++;
            str2 = string2;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(str.length() / 2);
        for (int i2 = 0; i2 < str.length(); i2 += 2) {
            byteArrayOutputStream.write((string.indexOf(str.charAt(i2)) << 4) | string.indexOf(str.charAt(i2 + 1)));
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        String str3 = "a";
        while (str3.length() > 0) {
            str3 = "";
            if ("".length() == 0) {
                str3 = "a";
            }
        }
        int length = str3.length();
        int length2 = str2.length();
        for (int i3 = 0; i3 < length; i3++) {
            byteArray[i3] = (byte) (byteArray[i3] ^ str2.charAt(i3 % length2));
        }
        for (int length3 = 0; length3 < byteArray.length; length3 = "".length() + 1) {
        }
        return new String(byteArray);
    }

    /* JADX INFO: renamed from: ۣۣ۟ۤۡ, reason: not valid java name and contains not printable characters */
    public static int m336(Object obj) {
        return obj.hashCode();
    }

    /* JADX INFO: renamed from: ۟ۥۥ۠ۦ, reason: not valid java name and contains not printable characters */
    public static int m337() {
        return 889 ^ C0110.f106;
    }

    /* JADX INFO: renamed from: ۣۤۥۥ, reason: not valid java name and contains not printable characters */
    public static String m338(short[] sArr, int i, int i2, int i3) {
        char[] cArr = new char[i2];
        for (int i4 = 0; i4 < i2; i4++) {
            cArr[i4] = (char) (sArr[i + i4] ^ i3);
        }
        return new String(cArr);
    }
}
