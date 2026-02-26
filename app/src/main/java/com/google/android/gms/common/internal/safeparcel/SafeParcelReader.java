package com.google.android.gms.common.internal.safeparcel;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;

/* loaded from: classes.dex */
public abstract class SafeParcelReader {

    public static class ParseException extends RuntimeException {
        public ParseException(@NonNull String str, @NonNull Parcel parcel) {
            int iDataPosition = parcel.dataPosition();
            int iDataSize = parcel.dataSize();
            int length = String.valueOf(str).length();
            StringBuilder sb2 = new StringBuilder(length + 13 + String.valueOf(iDataPosition).length() + 6 + String.valueOf(iDataSize).length());
            sb2.append(str);
            sb2.append(" Parcel: pos=");
            sb2.append(iDataPosition);
            sb2.append(" size=");
            sb2.append(iDataSize);
            super(sb2.toString());
        }
    }

    /* renamed from: A */
    public static Double m34116A(Parcel parcel, int i11) {
        int iM34126K = m34126K(parcel, i11);
        if (iM34126K == 0) {
            return null;
        }
        m34130O(parcel, i11, iM34126K, 8);
        return Double.valueOf(parcel.readDouble());
    }

    /* renamed from: B */
    public static float m34117B(Parcel parcel, int i11) {
        m34129N(parcel, i11, 4);
        return parcel.readFloat();
    }

    /* renamed from: C */
    public static Float m34118C(Parcel parcel, int i11) {
        int iM34126K = m34126K(parcel, i11);
        if (iM34126K == 0) {
            return null;
        }
        m34130O(parcel, i11, iM34126K, 4);
        return Float.valueOf(parcel.readFloat());
    }

    /* renamed from: D */
    public static int m34119D(Parcel parcel) {
        return parcel.readInt();
    }

    /* renamed from: E */
    public static IBinder m34120E(Parcel parcel, int i11) {
        int iM34126K = m34126K(parcel, i11);
        int iDataPosition = parcel.dataPosition();
        if (iM34126K == 0) {
            return null;
        }
        IBinder strongBinder = parcel.readStrongBinder();
        parcel.setDataPosition(iDataPosition + iM34126K);
        return strongBinder;
    }

    /* renamed from: F */
    public static int m34121F(Parcel parcel, int i11) {
        m34129N(parcel, i11, 4);
        return parcel.readInt();
    }

    /* renamed from: G */
    public static Integer m34122G(Parcel parcel, int i11) {
        int iM34126K = m34126K(parcel, i11);
        if (iM34126K == 0) {
            return null;
        }
        m34130O(parcel, i11, iM34126K, 4);
        return Integer.valueOf(parcel.readInt());
    }

    /* renamed from: H */
    public static long m34123H(Parcel parcel, int i11) {
        m34129N(parcel, i11, 8);
        return parcel.readLong();
    }

    /* renamed from: I */
    public static Long m34124I(Parcel parcel, int i11) {
        int iM34126K = m34126K(parcel, i11);
        if (iM34126K == 0) {
            return null;
        }
        m34130O(parcel, i11, iM34126K, 8);
        return Long.valueOf(parcel.readLong());
    }

    /* renamed from: J */
    public static short m34125J(Parcel parcel, int i11) {
        m34129N(parcel, i11, 4);
        return (short) parcel.readInt();
    }

    /* renamed from: K */
    public static int m34126K(Parcel parcel, int i11) {
        return (i11 & (-65536)) != -65536 ? (char) (i11 >> 16) : parcel.readInt();
    }

    /* renamed from: L */
    public static void m34127L(Parcel parcel, int i11) {
        parcel.setDataPosition(parcel.dataPosition() + m34126K(parcel, i11));
    }

    /* renamed from: M */
    public static int m34128M(Parcel parcel) {
        int iM34119D = m34119D(parcel);
        int iM34126K = m34126K(parcel, iM34119D);
        int iM34153w = m34153w(iM34119D);
        int iDataPosition = parcel.dataPosition();
        if (iM34153w != 20293) {
            throw new ParseException("Expected object header. Got 0x".concat(String.valueOf(Integer.toHexString(iM34119D))), parcel);
        }
        int i11 = iM34126K + iDataPosition;
        if (i11 >= iDataPosition && i11 <= parcel.dataSize()) {
            return i11;
        }
        StringBuilder sb2 = new StringBuilder(String.valueOf(iDataPosition).length() + 32 + String.valueOf(i11).length());
        sb2.append("Size read is invalid start=");
        sb2.append(iDataPosition);
        sb2.append(" end=");
        sb2.append(i11);
        throw new ParseException(sb2.toString(), parcel);
    }

    /* renamed from: N */
    public static void m34129N(Parcel parcel, int i11, int i12) {
        int iM34126K = m34126K(parcel, i11);
        if (iM34126K == i12) {
            return;
        }
        String hexString = Integer.toHexString(iM34126K);
        int length = String.valueOf(i12).length();
        StringBuilder sb2 = new StringBuilder(length + 19 + String.valueOf(iM34126K).length() + 4 + String.valueOf(hexString).length() + 1);
        sb2.append("Expected size ");
        sb2.append(i12);
        sb2.append(" got ");
        sb2.append(iM34126K);
        sb2.append(" (0x");
        sb2.append(hexString);
        sb2.append(")");
        throw new ParseException(sb2.toString(), parcel);
    }

    /* renamed from: O */
    public static void m34130O(Parcel parcel, int i11, int i12, int i13) {
        if (i12 == i13) {
            return;
        }
        String hexString = Integer.toHexString(i12);
        int length = String.valueOf(i13).length();
        StringBuilder sb2 = new StringBuilder(length + 19 + String.valueOf(i12).length() + 4 + String.valueOf(hexString).length() + 1);
        sb2.append("Expected size ");
        sb2.append(i13);
        sb2.append(" got ");
        sb2.append(i12);
        sb2.append(" (0x");
        sb2.append(hexString);
        sb2.append(")");
        throw new ParseException(sb2.toString(), parcel);
    }

    /* renamed from: a */
    public static BigDecimal m34131a(Parcel parcel, int i11) {
        int iM34126K = m34126K(parcel, i11);
        int iDataPosition = parcel.dataPosition();
        if (iM34126K == 0) {
            return null;
        }
        byte[] bArrCreateByteArray = parcel.createByteArray();
        int i12 = parcel.readInt();
        parcel.setDataPosition(iDataPosition + iM34126K);
        return new BigDecimal(new BigInteger(bArrCreateByteArray), i12);
    }

    /* renamed from: b */
    public static BigDecimal[] m34132b(Parcel parcel, int i11) {
        int iM34126K = m34126K(parcel, i11);
        int iDataPosition = parcel.dataPosition();
        if (iM34126K == 0) {
            return null;
        }
        int i12 = parcel.readInt();
        BigDecimal[] bigDecimalArr = new BigDecimal[i12];
        for (int i13 = 0; i13 < i12; i13++) {
            byte[] bArrCreateByteArray = parcel.createByteArray();
            bigDecimalArr[i13] = new BigDecimal(new BigInteger(bArrCreateByteArray), parcel.readInt());
        }
        parcel.setDataPosition(iDataPosition + iM34126K);
        return bigDecimalArr;
    }

    /* renamed from: c */
    public static BigInteger m34133c(Parcel parcel, int i11) {
        int iM34126K = m34126K(parcel, i11);
        int iDataPosition = parcel.dataPosition();
        if (iM34126K == 0) {
            return null;
        }
        byte[] bArrCreateByteArray = parcel.createByteArray();
        parcel.setDataPosition(iDataPosition + iM34126K);
        return new BigInteger(bArrCreateByteArray);
    }

    /* renamed from: d */
    public static BigInteger[] m34134d(Parcel parcel, int i11) {
        int iM34126K = m34126K(parcel, i11);
        int iDataPosition = parcel.dataPosition();
        if (iM34126K == 0) {
            return null;
        }
        int i12 = parcel.readInt();
        BigInteger[] bigIntegerArr = new BigInteger[i12];
        for (int i13 = 0; i13 < i12; i13++) {
            bigIntegerArr[i13] = new BigInteger(parcel.createByteArray());
        }
        parcel.setDataPosition(iDataPosition + iM34126K);
        return bigIntegerArr;
    }

    /* renamed from: e */
    public static boolean[] m34135e(Parcel parcel, int i11) {
        int iM34126K = m34126K(parcel, i11);
        int iDataPosition = parcel.dataPosition();
        if (iM34126K == 0) {
            return null;
        }
        boolean[] zArrCreateBooleanArray = parcel.createBooleanArray();
        parcel.setDataPosition(iDataPosition + iM34126K);
        return zArrCreateBooleanArray;
    }

    /* renamed from: f */
    public static Bundle m34136f(Parcel parcel, int i11) {
        int iM34126K = m34126K(parcel, i11);
        int iDataPosition = parcel.dataPosition();
        if (iM34126K == 0) {
            return null;
        }
        Bundle bundle = parcel.readBundle();
        parcel.setDataPosition(iDataPosition + iM34126K);
        return bundle;
    }

    /* renamed from: g */
    public static byte[] m34137g(Parcel parcel, int i11) {
        int iM34126K = m34126K(parcel, i11);
        int iDataPosition = parcel.dataPosition();
        if (iM34126K == 0) {
            return null;
        }
        byte[] bArrCreateByteArray = parcel.createByteArray();
        parcel.setDataPosition(iDataPosition + iM34126K);
        return bArrCreateByteArray;
    }

    /* renamed from: h */
    public static byte[][] m34138h(Parcel parcel, int i11) {
        int iM34126K = m34126K(parcel, i11);
        int iDataPosition = parcel.dataPosition();
        if (iM34126K == 0) {
            return null;
        }
        int i12 = parcel.readInt();
        byte[][] bArr = new byte[i12][];
        for (int i13 = 0; i13 < i12; i13++) {
            bArr[i13] = parcel.createByteArray();
        }
        parcel.setDataPosition(iDataPosition + iM34126K);
        return bArr;
    }

    /* renamed from: i */
    public static double[] m34139i(Parcel parcel, int i11) {
        int iM34126K = m34126K(parcel, i11);
        int iDataPosition = parcel.dataPosition();
        if (iM34126K == 0) {
            return null;
        }
        double[] dArrCreateDoubleArray = parcel.createDoubleArray();
        parcel.setDataPosition(iDataPosition + iM34126K);
        return dArrCreateDoubleArray;
    }

    /* renamed from: j */
    public static float[] m34140j(Parcel parcel, int i11) {
        int iM34126K = m34126K(parcel, i11);
        int iDataPosition = parcel.dataPosition();
        if (iM34126K == 0) {
            return null;
        }
        float[] fArrCreateFloatArray = parcel.createFloatArray();
        parcel.setDataPosition(iDataPosition + iM34126K);
        return fArrCreateFloatArray;
    }

    /* renamed from: k */
    public static int[] m34141k(Parcel parcel, int i11) {
        int iM34126K = m34126K(parcel, i11);
        int iDataPosition = parcel.dataPosition();
        if (iM34126K == 0) {
            return null;
        }
        int[] iArrCreateIntArray = parcel.createIntArray();
        parcel.setDataPosition(iDataPosition + iM34126K);
        return iArrCreateIntArray;
    }

    /* renamed from: l */
    public static ArrayList m34142l(Parcel parcel, int i11) {
        int iM34126K = m34126K(parcel, i11);
        int iDataPosition = parcel.dataPosition();
        if (iM34126K == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int i12 = parcel.readInt();
        for (int i13 = 0; i13 < i12; i13++) {
            arrayList.add(Integer.valueOf(parcel.readInt()));
        }
        parcel.setDataPosition(iDataPosition + iM34126K);
        return arrayList;
    }

    /* renamed from: m */
    public static long[] m34143m(Parcel parcel, int i11) {
        int iM34126K = m34126K(parcel, i11);
        int iDataPosition = parcel.dataPosition();
        if (iM34126K == 0) {
            return null;
        }
        long[] jArrCreateLongArray = parcel.createLongArray();
        parcel.setDataPosition(iDataPosition + iM34126K);
        return jArrCreateLongArray;
    }

    /* renamed from: n */
    public static Parcel m34144n(Parcel parcel, int i11) {
        int iM34126K = m34126K(parcel, i11);
        int iDataPosition = parcel.dataPosition();
        if (iM34126K == 0) {
            return null;
        }
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.appendFrom(parcel, iDataPosition, iM34126K);
        parcel.setDataPosition(iDataPosition + iM34126K);
        return parcelObtain;
    }

    /* renamed from: o */
    public static Parcel[] m34145o(Parcel parcel, int i11) {
        int iM34126K = m34126K(parcel, i11);
        int iDataPosition = parcel.dataPosition();
        if (iM34126K == 0) {
            return null;
        }
        int i12 = parcel.readInt();
        Parcel[] parcelArr = new Parcel[i12];
        for (int i13 = 0; i13 < i12; i13++) {
            int i14 = parcel.readInt();
            if (i14 != 0) {
                int iDataPosition2 = parcel.dataPosition();
                Parcel parcelObtain = Parcel.obtain();
                parcelObtain.appendFrom(parcel, iDataPosition2, i14);
                parcelArr[i13] = parcelObtain;
                parcel.setDataPosition(iDataPosition2 + i14);
            } else {
                parcelArr[i13] = null;
            }
        }
        parcel.setDataPosition(iDataPosition + iM34126K);
        return parcelArr;
    }

    /* renamed from: p */
    public static Parcelable m34146p(Parcel parcel, int i11, Parcelable.Creator creator) {
        int iM34126K = m34126K(parcel, i11);
        int iDataPosition = parcel.dataPosition();
        if (iM34126K == 0) {
            return null;
        }
        Parcelable parcelable = (Parcelable) creator.createFromParcel(parcel);
        parcel.setDataPosition(iDataPosition + iM34126K);
        return parcelable;
    }

    /* renamed from: q */
    public static String m34147q(Parcel parcel, int i11) {
        int iM34126K = m34126K(parcel, i11);
        int iDataPosition = parcel.dataPosition();
        if (iM34126K == 0) {
            return null;
        }
        String string = parcel.readString();
        parcel.setDataPosition(iDataPosition + iM34126K);
        return string;
    }

    /* renamed from: r */
    public static String[] m34148r(Parcel parcel, int i11) {
        int iM34126K = m34126K(parcel, i11);
        int iDataPosition = parcel.dataPosition();
        if (iM34126K == 0) {
            return null;
        }
        String[] strArrCreateStringArray = parcel.createStringArray();
        parcel.setDataPosition(iDataPosition + iM34126K);
        return strArrCreateStringArray;
    }

    /* renamed from: s */
    public static ArrayList m34149s(Parcel parcel, int i11) {
        int iM34126K = m34126K(parcel, i11);
        int iDataPosition = parcel.dataPosition();
        if (iM34126K == 0) {
            return null;
        }
        ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
        parcel.setDataPosition(iDataPosition + iM34126K);
        return arrayListCreateStringArrayList;
    }

    /* renamed from: t */
    public static Object[] m34150t(Parcel parcel, int i11, Parcelable.Creator creator) {
        int iM34126K = m34126K(parcel, i11);
        int iDataPosition = parcel.dataPosition();
        if (iM34126K == 0) {
            return null;
        }
        Object[] objArrCreateTypedArray = parcel.createTypedArray(creator);
        parcel.setDataPosition(iDataPosition + iM34126K);
        return objArrCreateTypedArray;
    }

    /* renamed from: u */
    public static ArrayList m34151u(Parcel parcel, int i11, Parcelable.Creator creator) {
        int iM34126K = m34126K(parcel, i11);
        int iDataPosition = parcel.dataPosition();
        if (iM34126K == 0) {
            return null;
        }
        ArrayList arrayListCreateTypedArrayList = parcel.createTypedArrayList(creator);
        parcel.setDataPosition(iDataPosition + iM34126K);
        return arrayListCreateTypedArrayList;
    }

    /* renamed from: v */
    public static void m34152v(Parcel parcel, int i11) {
        if (parcel.dataPosition() == i11) {
            return;
        }
        StringBuilder sb2 = new StringBuilder(String.valueOf(i11).length() + 26);
        sb2.append("Overread allowed size end=");
        sb2.append(i11);
        throw new ParseException(sb2.toString(), parcel);
    }

    /* renamed from: w */
    public static int m34153w(int i11) {
        return (char) i11;
    }

    /* renamed from: x */
    public static boolean m34154x(Parcel parcel, int i11) {
        m34129N(parcel, i11, 4);
        return parcel.readInt() != 0;
    }

    /* renamed from: y */
    public static Boolean m34155y(Parcel parcel, int i11) {
        int iM34126K = m34126K(parcel, i11);
        if (iM34126K == 0) {
            return null;
        }
        m34130O(parcel, i11, iM34126K, 4);
        return Boolean.valueOf(parcel.readInt() != 0);
    }

    /* renamed from: z */
    public static double m34156z(Parcel parcel, int i11) {
        m34129N(parcel, i11, 8);
        return parcel.readDouble();
    }
}
