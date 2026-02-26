package ru;

import java.io.ByteArrayOutputStream;

/* renamed from: ru.a */
/* loaded from: classes4.dex */
public class C20873a {

    /* renamed from: a */
    public static final char[] f61829a = {'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '+', '/'};

    /* renamed from: b */
    public static final int[] f61830b = new int[128];

    /* renamed from: c */
    public static String f61831c;

    static {
        for (int i11 = 0; i11 < 64; i11++) {
            f61830b[f61829a[i11]] = i11;
        }
        f61831c = "This is a test";
    }

    /* renamed from: a */
    public static final byte[] m66768a(String str) throws Throwable {
        byte b11;
        ByteArrayOutputStream byteArrayOutputStream = null;
        if (str == null || str.length() == 0) {
            return null;
        }
        byte[] bytes = str.getBytes();
        try {
            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream((int) (bytes.length * 0.67d));
            int i11 = 0;
            int i12 = 0;
            for (int i13 = 0; i13 < bytes.length && (b11 = bytes[i13]) != 61; i13++) {
                try {
                    int i14 = f61830b[b11];
                    int i15 = i11 % 4;
                    if (i15 == 0) {
                        i12 = i14 & 63;
                    } else if (i15 == 1) {
                        byteArrayOutputStream2.write((i12 << 2) + ((i14 >> 4) & 3));
                        i12 = i14 & 15;
                    } else if (i15 == 2) {
                        byteArrayOutputStream2.write((i12 << 4) + ((i14 >> 2) & 15));
                        i12 = i14 & 3;
                    } else if (i15 == 3) {
                        byteArrayOutputStream2.write((i12 << 6) + (i14 & 63));
                        i12 = 0;
                    }
                    i11++;
                } catch (Throwable th2) {
                    th = th2;
                    byteArrayOutputStream = byteArrayOutputStream2;
                    if (byteArrayOutputStream != null) {
                        try {
                            byteArrayOutputStream.close();
                        } catch (Throwable th3) {
                            th3.printStackTrace();
                        }
                    }
                    throw th;
                }
            }
            byte[] byteArray = byteArrayOutputStream2.toByteArray();
            try {
                byteArrayOutputStream2.close();
                return byteArray;
            } catch (Throwable th4) {
                th4.printStackTrace();
                return byteArray;
            }
        } catch (Throwable th5) {
            th = th5;
        }
    }

    /* renamed from: b */
    public static final String m66769b(byte[] bArr) throws Throwable {
        int i11;
        ByteArrayOutputStream byteArrayOutputStream = null;
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        try {
            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream((int) (bArr.length * 1.37d));
            int i12 = 0;
            int i13 = 0;
            for (byte b11 : bArr) {
                try {
                    int i14 = i12 % 3;
                    if (i14 == 0) {
                        i11 = b11 & 3;
                        byteArrayOutputStream2.write(f61829a[(b11 >> 2) & 63]);
                    } else if (i14 == 1) {
                        i11 = b11 & 15;
                        byteArrayOutputStream2.write(f61829a[(i13 << 4) | ((b11 >> 4) & 15)]);
                    } else {
                        if (i14 == 2) {
                            char[] cArr = f61829a;
                            byteArrayOutputStream2.write(cArr[(i13 << 2) | ((b11 >> 6) & 3)]);
                            byteArrayOutputStream2.write(cArr[b11 & 63]);
                            i13 = 0;
                        }
                        i12++;
                    }
                    i13 = i11;
                    i12++;
                } catch (Throwable th2) {
                    th = th2;
                    byteArrayOutputStream = byteArrayOutputStream2;
                    if (byteArrayOutputStream != null) {
                        try {
                            byteArrayOutputStream.close();
                        } catch (Throwable th3) {
                            th3.printStackTrace();
                        }
                    }
                    throw th;
                }
            }
            if (i12 % 3 == 1) {
                byteArrayOutputStream2.write(f61829a[(i13 << 4) & 240]);
                byteArrayOutputStream2.write(61);
                byteArrayOutputStream2.write(61);
            } else if (i12 % 3 == 2) {
                byteArrayOutputStream2.write(f61829a[(i13 << 2) & 60]);
                byteArrayOutputStream2.write(61);
            }
            String string = byteArrayOutputStream2.toString();
            try {
                byteArrayOutputStream2.close();
                return string;
            } catch (Throwable th4) {
                th4.printStackTrace();
                return string;
            }
        } catch (Throwable th5) {
            th = th5;
        }
    }
}
