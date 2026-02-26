package androidx.profileinstaller;

import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

/* renamed from: androidx.profileinstaller.k */
/* loaded from: classes3.dex */
public abstract class AbstractC2543k {

    /* renamed from: a */
    public static final byte[] f9001a = {112, 114, 111, 0};

    /* renamed from: b */
    public static final byte[] f9002b = {112, 114, 109, 0};

    /* renamed from: A */
    public static void m11625A(InputStream inputStream) {
        AbstractC2537e.m11614h(inputStream);
        int iM11616j = AbstractC2537e.m11616j(inputStream);
        if (iM11616j == 6 || iM11616j == 7) {
            return;
        }
        while (iM11616j > 0) {
            AbstractC2537e.m11616j(inputStream);
            for (int iM11616j2 = AbstractC2537e.m11616j(inputStream); iM11616j2 > 0; iM11616j2--) {
                AbstractC2537e.m11614h(inputStream);
            }
            iM11616j--;
        }
    }

    /* renamed from: B */
    public static boolean m11626B(OutputStream outputStream, byte[] bArr, C2536d[] c2536dArr) throws IOException {
        if (Arrays.equals(bArr, AbstractC2544l.f9003a)) {
            m11638N(outputStream, c2536dArr);
            return true;
        }
        if (Arrays.equals(bArr, AbstractC2544l.f9004b)) {
            m11637M(outputStream, c2536dArr);
            return true;
        }
        if (Arrays.equals(bArr, AbstractC2544l.f9006d)) {
            m11635K(outputStream, c2536dArr);
            return true;
        }
        if (Arrays.equals(bArr, AbstractC2544l.f9005c)) {
            m11636L(outputStream, c2536dArr);
            return true;
        }
        if (!Arrays.equals(bArr, AbstractC2544l.f9007e)) {
            return false;
        }
        m11634J(outputStream, c2536dArr);
        return true;
    }

    /* renamed from: C */
    public static void m11627C(OutputStream outputStream, C2536d c2536d) throws IOException {
        int[] iArr = c2536d.f8991h;
        int length = iArr.length;
        int i11 = 0;
        int i12 = 0;
        while (i11 < length) {
            int i13 = iArr[i11];
            AbstractC2537e.m11622p(outputStream, i13 - i12);
            i11++;
            i12 = i13;
        }
    }

    /* renamed from: D */
    public static C2545m m11628D(C2536d[] c2536dArr) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            AbstractC2537e.m11622p(byteArrayOutputStream, c2536dArr.length);
            int i11 = 2;
            for (C2536d c2536d : c2536dArr) {
                AbstractC2537e.m11623q(byteArrayOutputStream, c2536d.f8986c);
                AbstractC2537e.m11623q(byteArrayOutputStream, c2536d.f8987d);
                AbstractC2537e.m11623q(byteArrayOutputStream, c2536d.f8990g);
                String strM11649j = m11649j(c2536d.f8984a, c2536d.f8985b, AbstractC2544l.f9003a);
                int iM11617k = AbstractC2537e.m11617k(strM11649j);
                AbstractC2537e.m11622p(byteArrayOutputStream, iM11617k);
                i11 = i11 + 14 + iM11617k;
                AbstractC2537e.m11620n(byteArrayOutputStream, strM11649j);
            }
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            if (i11 == byteArray.length) {
                C2545m c2545m = new C2545m(FileSectionType.DEX_FILES, i11, byteArray, false);
                byteArrayOutputStream.close();
                return c2545m;
            }
            throw AbstractC2537e.m11609c("Expected size " + i11 + ", does not match actual size " + byteArray.length);
        } catch (Throwable th2) {
            try {
                byteArrayOutputStream.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    /* renamed from: E */
    public static void m11629E(OutputStream outputStream, byte[] bArr) throws IOException {
        outputStream.write(f9001a);
        outputStream.write(bArr);
    }

    /* renamed from: F */
    public static void m11630F(OutputStream outputStream, C2536d c2536d) throws IOException {
        m11633I(outputStream, c2536d);
        m11627C(outputStream, c2536d);
        m11632H(outputStream, c2536d);
    }

    /* renamed from: G */
    public static void m11631G(OutputStream outputStream, C2536d c2536d, String str) throws IOException {
        AbstractC2537e.m11622p(outputStream, AbstractC2537e.m11617k(str));
        AbstractC2537e.m11622p(outputStream, c2536d.f8988e);
        AbstractC2537e.m11623q(outputStream, c2536d.f8989f);
        AbstractC2537e.m11623q(outputStream, c2536d.f8986c);
        AbstractC2537e.m11623q(outputStream, c2536d.f8990g);
        AbstractC2537e.m11620n(outputStream, str);
    }

    /* renamed from: H */
    public static void m11632H(OutputStream outputStream, C2536d c2536d) throws IOException {
        byte[] bArr = new byte[m11650k(c2536d.f8990g)];
        for (Map.Entry entry : c2536d.f8992i.entrySet()) {
            int iIntValue = ((Integer) entry.getKey()).intValue();
            int iIntValue2 = ((Integer) entry.getValue()).intValue();
            if ((iIntValue2 & 2) != 0) {
                m11665z(bArr, 2, iIntValue, c2536d);
            }
            if ((iIntValue2 & 4) != 0) {
                m11665z(bArr, 4, iIntValue, c2536d);
            }
        }
        outputStream.write(bArr);
    }

    /* renamed from: I */
    public static void m11633I(OutputStream outputStream, C2536d c2536d) throws IOException {
        int i11 = 0;
        for (Map.Entry entry : c2536d.f8992i.entrySet()) {
            int iIntValue = ((Integer) entry.getKey()).intValue();
            if ((((Integer) entry.getValue()).intValue() & 1) != 0) {
                AbstractC2537e.m11622p(outputStream, iIntValue - i11);
                AbstractC2537e.m11622p(outputStream, 0);
                i11 = iIntValue;
            }
        }
    }

    /* renamed from: J */
    public static void m11634J(OutputStream outputStream, C2536d[] c2536dArr) throws IOException {
        AbstractC2537e.m11622p(outputStream, c2536dArr.length);
        for (C2536d c2536d : c2536dArr) {
            String strM11649j = m11649j(c2536d.f8984a, c2536d.f8985b, AbstractC2544l.f9007e);
            AbstractC2537e.m11622p(outputStream, AbstractC2537e.m11617k(strM11649j));
            AbstractC2537e.m11622p(outputStream, c2536d.f8992i.size());
            AbstractC2537e.m11622p(outputStream, c2536d.f8991h.length);
            AbstractC2537e.m11623q(outputStream, c2536d.f8986c);
            AbstractC2537e.m11620n(outputStream, strM11649j);
            Iterator it = c2536d.f8992i.keySet().iterator();
            while (it.hasNext()) {
                AbstractC2537e.m11622p(outputStream, ((Integer) it.next()).intValue());
            }
            for (int i11 : c2536d.f8991h) {
                AbstractC2537e.m11622p(outputStream, i11);
            }
        }
    }

    /* renamed from: K */
    public static void m11635K(OutputStream outputStream, C2536d[] c2536dArr) throws IOException {
        AbstractC2537e.m11624r(outputStream, c2536dArr.length);
        for (C2536d c2536d : c2536dArr) {
            int size = c2536d.f8992i.size() * 4;
            String strM11649j = m11649j(c2536d.f8984a, c2536d.f8985b, AbstractC2544l.f9006d);
            AbstractC2537e.m11622p(outputStream, AbstractC2537e.m11617k(strM11649j));
            AbstractC2537e.m11622p(outputStream, c2536d.f8991h.length);
            AbstractC2537e.m11623q(outputStream, size);
            AbstractC2537e.m11623q(outputStream, c2536d.f8986c);
            AbstractC2537e.m11620n(outputStream, strM11649j);
            Iterator it = c2536d.f8992i.keySet().iterator();
            while (it.hasNext()) {
                AbstractC2537e.m11622p(outputStream, ((Integer) it.next()).intValue());
                AbstractC2537e.m11622p(outputStream, 0);
            }
            for (int i11 : c2536d.f8991h) {
                AbstractC2537e.m11622p(outputStream, i11);
            }
        }
    }

    /* renamed from: L */
    public static void m11636L(OutputStream outputStream, C2536d[] c2536dArr) throws IOException {
        byte[] bArrM11641b = m11641b(c2536dArr, AbstractC2544l.f9005c);
        AbstractC2537e.m11624r(outputStream, c2536dArr.length);
        AbstractC2537e.m11619m(outputStream, bArrM11641b);
    }

    /* renamed from: M */
    public static void m11637M(OutputStream outputStream, C2536d[] c2536dArr) throws IOException {
        byte[] bArrM11641b = m11641b(c2536dArr, AbstractC2544l.f9004b);
        AbstractC2537e.m11624r(outputStream, c2536dArr.length);
        AbstractC2537e.m11619m(outputStream, bArrM11641b);
    }

    /* renamed from: N */
    public static void m11638N(OutputStream outputStream, C2536d[] c2536dArr) throws IOException {
        m11639O(outputStream, c2536dArr);
    }

    /* renamed from: O */
    public static void m11639O(OutputStream outputStream, C2536d[] c2536dArr) throws IOException {
        int length;
        ArrayList arrayList = new ArrayList(3);
        ArrayList arrayList2 = new ArrayList(3);
        arrayList.add(m11628D(c2536dArr));
        arrayList.add(m11642c(c2536dArr));
        arrayList.add(m11643d(c2536dArr));
        long length2 = AbstractC2544l.f9003a.length + f9001a.length + 4 + (arrayList.size() * 16);
        AbstractC2537e.m11623q(outputStream, arrayList.size());
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            C2545m c2545m = (C2545m) arrayList.get(i11);
            AbstractC2537e.m11623q(outputStream, c2545m.f9010a.getValue());
            AbstractC2537e.m11623q(outputStream, length2);
            if (c2545m.f9013d) {
                byte[] bArr = c2545m.f9012c;
                long length3 = bArr.length;
                byte[] bArrM11608b = AbstractC2537e.m11608b(bArr);
                arrayList2.add(bArrM11608b);
                AbstractC2537e.m11623q(outputStream, bArrM11608b.length);
                AbstractC2537e.m11623q(outputStream, length3);
                length = bArrM11608b.length;
            } else {
                arrayList2.add(c2545m.f9012c);
                AbstractC2537e.m11623q(outputStream, c2545m.f9012c.length);
                AbstractC2537e.m11623q(outputStream, 0L);
                length = c2545m.f9012c.length;
            }
            length2 += length;
        }
        for (int i12 = 0; i12 < arrayList2.size(); i12++) {
            outputStream.write((byte[]) arrayList2.get(i12));
        }
    }

    /* renamed from: a */
    public static int m11640a(C2536d c2536d) {
        Iterator it = c2536d.f8992i.entrySet().iterator();
        int iIntValue = 0;
        while (it.hasNext()) {
            iIntValue |= ((Integer) ((Map.Entry) it.next()).getValue()).intValue();
        }
        return iIntValue;
    }

    /* renamed from: b */
    public static byte[] m11641b(C2536d[] c2536dArr, byte[] bArr) throws IOException {
        int i11 = 0;
        int iM11617k = 0;
        for (C2536d c2536d : c2536dArr) {
            iM11617k += AbstractC2537e.m11617k(m11649j(c2536d.f8984a, c2536d.f8985b, bArr)) + 16 + (c2536d.f8988e * 2) + c2536d.f8989f + m11650k(c2536d.f8990g);
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(iM11617k);
        if (Arrays.equals(bArr, AbstractC2544l.f9005c)) {
            int length = c2536dArr.length;
            while (i11 < length) {
                C2536d c2536d2 = c2536dArr[i11];
                m11631G(byteArrayOutputStream, c2536d2, m11649j(c2536d2.f8984a, c2536d2.f8985b, bArr));
                m11630F(byteArrayOutputStream, c2536d2);
                i11++;
            }
        } else {
            for (C2536d c2536d3 : c2536dArr) {
                m11631G(byteArrayOutputStream, c2536d3, m11649j(c2536d3.f8984a, c2536d3.f8985b, bArr));
            }
            int length2 = c2536dArr.length;
            while (i11 < length2) {
                m11630F(byteArrayOutputStream, c2536dArr[i11]);
                i11++;
            }
        }
        if (byteArrayOutputStream.size() == iM11617k) {
            return byteArrayOutputStream.toByteArray();
        }
        throw AbstractC2537e.m11609c("The bytes saved do not match expectation. actual=" + byteArrayOutputStream.size() + " expected=" + iM11617k);
    }

    /* renamed from: c */
    public static C2545m m11642c(C2536d[] c2536dArr) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i11 = 0;
        for (int i12 = 0; i12 < c2536dArr.length; i12++) {
            try {
                C2536d c2536d = c2536dArr[i12];
                AbstractC2537e.m11622p(byteArrayOutputStream, i12);
                AbstractC2537e.m11622p(byteArrayOutputStream, c2536d.f8988e);
                i11 = i11 + 4 + (c2536d.f8988e * 2);
                m11627C(byteArrayOutputStream, c2536d);
            } catch (Throwable th2) {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        if (i11 == byteArray.length) {
            C2545m c2545m = new C2545m(FileSectionType.CLASSES, i11, byteArray, true);
            byteArrayOutputStream.close();
            return c2545m;
        }
        throw AbstractC2537e.m11609c("Expected size " + i11 + ", does not match actual size " + byteArray.length);
    }

    /* renamed from: d */
    public static C2545m m11643d(C2536d[] c2536dArr) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i11 = 0;
        for (int i12 = 0; i12 < c2536dArr.length; i12++) {
            try {
                C2536d c2536d = c2536dArr[i12];
                int iM11640a = m11640a(c2536d);
                byte[] bArrM11644e = m11644e(c2536d);
                byte[] bArrM11645f = m11645f(c2536d);
                AbstractC2537e.m11622p(byteArrayOutputStream, i12);
                int length = bArrM11644e.length + 2 + bArrM11645f.length;
                AbstractC2537e.m11623q(byteArrayOutputStream, length);
                AbstractC2537e.m11622p(byteArrayOutputStream, iM11640a);
                byteArrayOutputStream.write(bArrM11644e);
                byteArrayOutputStream.write(bArrM11645f);
                i11 = i11 + 6 + length;
            } catch (Throwable th2) {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        if (i11 == byteArray.length) {
            C2545m c2545m = new C2545m(FileSectionType.METHODS, i11, byteArray, true);
            byteArrayOutputStream.close();
            return c2545m;
        }
        throw AbstractC2537e.m11609c("Expected size " + i11 + ", does not match actual size " + byteArray.length);
    }

    /* renamed from: e */
    public static byte[] m11644e(C2536d c2536d) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            m11632H(byteArrayOutputStream, c2536d);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            byteArrayOutputStream.close();
            return byteArray;
        } catch (Throwable th2) {
            try {
                byteArrayOutputStream.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    /* renamed from: f */
    public static byte[] m11645f(C2536d c2536d) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            m11633I(byteArrayOutputStream, c2536d);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            byteArrayOutputStream.close();
            return byteArray;
        } catch (Throwable th2) {
            try {
                byteArrayOutputStream.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    /* renamed from: g */
    public static String m11646g(String str, String str2) {
        return "!".equals(str2) ? str.replace(StringUtils.PROCESS_POSTFIX_DELIMITER, "!") : StringUtils.PROCESS_POSTFIX_DELIMITER.equals(str2) ? str.replace("!", StringUtils.PROCESS_POSTFIX_DELIMITER) : str;
    }

    /* renamed from: h */
    public static String m11647h(String str) {
        int iIndexOf = str.indexOf("!");
        if (iIndexOf < 0) {
            iIndexOf = str.indexOf(StringUtils.PROCESS_POSTFIX_DELIMITER);
        }
        return iIndexOf > 0 ? str.substring(iIndexOf + 1) : str;
    }

    /* renamed from: i */
    public static C2536d m11648i(C2536d[] c2536dArr, String str) {
        if (c2536dArr.length <= 0) {
            return null;
        }
        String strM11647h = m11647h(str);
        for (int i11 = 0; i11 < c2536dArr.length; i11++) {
            if (c2536dArr[i11].f8985b.equals(strM11647h)) {
                return c2536dArr[i11];
            }
        }
        return null;
    }

    /* renamed from: j */
    public static String m11649j(String str, String str2, byte[] bArr) {
        String strM11666a = AbstractC2544l.m11666a(bArr);
        if (str.length() <= 0) {
            return m11646g(str2, strM11666a);
        }
        if (str2.equals("classes.dex")) {
            return str;
        }
        if (str2.contains("!") || str2.contains(StringUtils.PROCESS_POSTFIX_DELIMITER)) {
            return m11646g(str2, strM11666a);
        }
        if (str2.endsWith(".apk")) {
            return str2;
        }
        return str + AbstractC2544l.m11666a(bArr) + str2;
    }

    /* renamed from: k */
    public static int m11650k(int i11) {
        return m11664y(i11 * 2) / 8;
    }

    /* renamed from: l */
    public static int m11651l(int i11, int i12, int i13) {
        if (i11 == 1) {
            throw AbstractC2537e.m11609c("HOT methods are not stored in the bitmap");
        }
        if (i11 == 2) {
            return i12;
        }
        if (i11 == 4) {
            return i12 + i13;
        }
        throw AbstractC2537e.m11609c("Unexpected flag: " + i11);
    }

    /* renamed from: m */
    public static int[] m11652m(InputStream inputStream, int i11) {
        int[] iArr = new int[i11];
        int iM11614h = 0;
        for (int i12 = 0; i12 < i11; i12++) {
            iM11614h += AbstractC2537e.m11614h(inputStream);
            iArr[i12] = iM11614h;
        }
        return iArr;
    }

    /* renamed from: n */
    public static int m11653n(BitSet bitSet, int i11, int i12) {
        int i13 = bitSet.get(m11651l(2, i11, i12)) ? 2 : 0;
        return bitSet.get(m11651l(4, i11, i12)) ? i13 | 4 : i13;
    }

    /* renamed from: o */
    public static byte[] m11654o(InputStream inputStream, byte[] bArr) {
        if (Arrays.equals(bArr, AbstractC2537e.m11610d(inputStream, bArr.length))) {
            return AbstractC2537e.m11610d(inputStream, AbstractC2544l.f9004b.length);
        }
        throw AbstractC2537e.m11609c("Invalid magic");
    }

    /* renamed from: p */
    public static void m11655p(InputStream inputStream, C2536d c2536d) {
        int iAvailable = inputStream.available() - c2536d.f8989f;
        int iM11614h = 0;
        while (inputStream.available() > iAvailable) {
            iM11614h += AbstractC2537e.m11614h(inputStream);
            c2536d.f8992i.put(Integer.valueOf(iM11614h), 1);
            for (int iM11614h2 = AbstractC2537e.m11614h(inputStream); iM11614h2 > 0; iM11614h2--) {
                m11625A(inputStream);
            }
        }
        if (inputStream.available() != iAvailable) {
            throw AbstractC2537e.m11609c("Read too much data during profile line parse");
        }
    }

    /* renamed from: q */
    public static C2536d[] m11656q(InputStream inputStream, byte[] bArr, byte[] bArr2, C2536d[] c2536dArr) {
        if (Arrays.equals(bArr, AbstractC2544l.f9008f)) {
            if (Arrays.equals(AbstractC2544l.f9003a, bArr2)) {
                throw AbstractC2537e.m11609c("Requires new Baseline Profile Metadata. Please rebuild the APK with Android Gradle Plugin 7.2 Canary 7 or higher");
            }
            return m11657r(inputStream, bArr, c2536dArr);
        }
        if (Arrays.equals(bArr, AbstractC2544l.f9009g)) {
            return m11659t(inputStream, bArr2, c2536dArr);
        }
        throw AbstractC2537e.m11609c("Unsupported meta version");
    }

    /* renamed from: r */
    public static C2536d[] m11657r(InputStream inputStream, byte[] bArr, C2536d[] c2536dArr) throws IOException {
        if (!Arrays.equals(bArr, AbstractC2544l.f9008f)) {
            throw AbstractC2537e.m11609c("Unsupported meta version");
        }
        int iM11616j = AbstractC2537e.m11616j(inputStream);
        byte[] bArrM11611e = AbstractC2537e.m11611e(inputStream, (int) AbstractC2537e.m11615i(inputStream), (int) AbstractC2537e.m11615i(inputStream));
        if (inputStream.read() > 0) {
            throw AbstractC2537e.m11609c("Content found after the end of file");
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrM11611e);
        try {
            C2536d[] c2536dArrM11658s = m11658s(byteArrayInputStream, iM11616j, c2536dArr);
            byteArrayInputStream.close();
            return c2536dArrM11658s;
        } catch (Throwable th2) {
            try {
                byteArrayInputStream.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    /* renamed from: s */
    public static C2536d[] m11658s(InputStream inputStream, int i11, C2536d[] c2536dArr) {
        if (inputStream.available() == 0) {
            return new C2536d[0];
        }
        if (i11 != c2536dArr.length) {
            throw AbstractC2537e.m11609c("Mismatched number of dex files found in metadata");
        }
        String[] strArr = new String[i11];
        int[] iArr = new int[i11];
        for (int i12 = 0; i12 < i11; i12++) {
            int iM11614h = AbstractC2537e.m11614h(inputStream);
            iArr[i12] = AbstractC2537e.m11614h(inputStream);
            strArr[i12] = AbstractC2537e.m11612f(inputStream, iM11614h);
        }
        for (int i13 = 0; i13 < i11; i13++) {
            C2536d c2536d = c2536dArr[i13];
            if (!c2536d.f8985b.equals(strArr[i13])) {
                throw AbstractC2537e.m11609c("Order of dexfiles in metadata did not match baseline");
            }
            int i14 = iArr[i13];
            c2536d.f8988e = i14;
            c2536d.f8991h = m11652m(inputStream, i14);
        }
        return c2536dArr;
    }

    /* renamed from: t */
    public static C2536d[] m11659t(InputStream inputStream, byte[] bArr, C2536d[] c2536dArr) throws IOException {
        int iM11614h = AbstractC2537e.m11614h(inputStream);
        byte[] bArrM11611e = AbstractC2537e.m11611e(inputStream, (int) AbstractC2537e.m11615i(inputStream), (int) AbstractC2537e.m11615i(inputStream));
        if (inputStream.read() > 0) {
            throw AbstractC2537e.m11609c("Content found after the end of file");
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrM11611e);
        try {
            C2536d[] c2536dArrM11660u = m11660u(byteArrayInputStream, bArr, iM11614h, c2536dArr);
            byteArrayInputStream.close();
            return c2536dArrM11660u;
        } catch (Throwable th2) {
            try {
                byteArrayInputStream.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    /* renamed from: u */
    public static C2536d[] m11660u(InputStream inputStream, byte[] bArr, int i11, C2536d[] c2536dArr) {
        if (inputStream.available() == 0) {
            return new C2536d[0];
        }
        if (i11 != c2536dArr.length) {
            throw AbstractC2537e.m11609c("Mismatched number of dex files found in metadata");
        }
        for (int i12 = 0; i12 < i11; i12++) {
            AbstractC2537e.m11614h(inputStream);
            String strM11612f = AbstractC2537e.m11612f(inputStream, AbstractC2537e.m11614h(inputStream));
            long jM11615i = AbstractC2537e.m11615i(inputStream);
            int iM11614h = AbstractC2537e.m11614h(inputStream);
            C2536d c2536dM11648i = m11648i(c2536dArr, strM11612f);
            if (c2536dM11648i == null) {
                throw AbstractC2537e.m11609c("Missing profile key: " + strM11612f);
            }
            c2536dM11648i.f8987d = jM11615i;
            int[] iArrM11652m = m11652m(inputStream, iM11614h);
            if (Arrays.equals(bArr, AbstractC2544l.f9007e)) {
                c2536dM11648i.f8988e = iM11614h;
                c2536dM11648i.f8991h = iArrM11652m;
            }
        }
        return c2536dArr;
    }

    /* renamed from: v */
    public static void m11661v(InputStream inputStream, C2536d c2536d) {
        BitSet bitSetValueOf = BitSet.valueOf(AbstractC2537e.m11610d(inputStream, AbstractC2537e.m11607a(c2536d.f8990g * 2)));
        int i11 = 0;
        while (true) {
            int i12 = c2536d.f8990g;
            if (i11 >= i12) {
                return;
            }
            int iM11653n = m11653n(bitSetValueOf, i11, i12);
            if (iM11653n != 0) {
                Integer num = (Integer) c2536d.f8992i.get(Integer.valueOf(i11));
                if (num == null) {
                    num = 0;
                }
                c2536d.f8992i.put(Integer.valueOf(i11), Integer.valueOf(iM11653n | num.intValue()));
            }
            i11++;
        }
    }

    /* renamed from: w */
    public static C2536d[] m11662w(InputStream inputStream, byte[] bArr, String str) throws IOException {
        if (!Arrays.equals(bArr, AbstractC2544l.f9004b)) {
            throw AbstractC2537e.m11609c("Unsupported version");
        }
        int iM11616j = AbstractC2537e.m11616j(inputStream);
        byte[] bArrM11611e = AbstractC2537e.m11611e(inputStream, (int) AbstractC2537e.m11615i(inputStream), (int) AbstractC2537e.m11615i(inputStream));
        if (inputStream.read() > 0) {
            throw AbstractC2537e.m11609c("Content found after the end of file");
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrM11611e);
        try {
            C2536d[] c2536dArrM11663x = m11663x(byteArrayInputStream, str, iM11616j);
            byteArrayInputStream.close();
            return c2536dArrM11663x;
        } catch (Throwable th2) {
            try {
                byteArrayInputStream.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    /* renamed from: x */
    public static C2536d[] m11663x(InputStream inputStream, String str, int i11) {
        if (inputStream.available() == 0) {
            return new C2536d[0];
        }
        C2536d[] c2536dArr = new C2536d[i11];
        for (int i12 = 0; i12 < i11; i12++) {
            int iM11614h = AbstractC2537e.m11614h(inputStream);
            int iM11614h2 = AbstractC2537e.m11614h(inputStream);
            long jM11615i = AbstractC2537e.m11615i(inputStream);
            c2536dArr[i12] = new C2536d(str, AbstractC2537e.m11612f(inputStream, iM11614h), AbstractC2537e.m11615i(inputStream), 0L, iM11614h2, (int) jM11615i, (int) AbstractC2537e.m11615i(inputStream), new int[iM11614h2], new TreeMap());
        }
        for (int i13 = 0; i13 < i11; i13++) {
            C2536d c2536d = c2536dArr[i13];
            m11655p(inputStream, c2536d);
            c2536d.f8991h = m11652m(inputStream, c2536d.f8988e);
            m11661v(inputStream, c2536d);
        }
        return c2536dArr;
    }

    /* renamed from: y */
    public static int m11664y(int i11) {
        return (i11 + 7) & (-8);
    }

    /* renamed from: z */
    public static void m11665z(byte[] bArr, int i11, int i12, C2536d c2536d) {
        int iM11651l = m11651l(i11, i12, c2536d.f8990g);
        int i13 = iM11651l / 8;
        bArr[i13] = (byte) ((1 << (iM11651l % 8)) | bArr[i13]);
    }
}
