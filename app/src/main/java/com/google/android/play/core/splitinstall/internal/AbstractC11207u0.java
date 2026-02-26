package com.google.android.play.core.splitinstall.internal;

import android.util.Pair;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.FileChannel;
import java.security.DigestException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.Signature;
import java.security.SignatureException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.MGF1ParameterSpec;
import java.security.spec.PSSParameterSpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.KotlinVersion;

/* renamed from: com.google.android.play.core.splitinstall.internal.u0 */
/* loaded from: classes5.dex */
public abstract class AbstractC11207u0 {
    /* renamed from: a */
    public static X509Certificate[][] m40503a(String str) throws IOException {
        RandomAccessFile randomAccessFile = new RandomAccessFile(str, "r");
        try {
            Pair pairM40519c = AbstractC11209v0.m40519c(randomAccessFile);
            if (pairM40519c == null) {
                throw new zzf("Not an APK file: ZIP End of Central Directory record not found in file with " + randomAccessFile.length() + " bytes");
            }
            ByteBuffer byteBuffer = (ByteBuffer) pairM40519c.first;
            long jLongValue = ((Long) pairM40519c.second).longValue();
            long j11 = (-20) + jLongValue;
            if (j11 >= 0) {
                randomAccessFile.seek(j11);
                if (randomAccessFile.readInt() == 1347094023) {
                    throw new zzf("ZIP64 APK not supported");
                }
            }
            long jM40517a = AbstractC11209v0.m40517a(byteBuffer);
            if (jM40517a >= jLongValue) {
                throw new zzf("ZIP Central Directory offset out of range: " + jM40517a + ". ZIP End of Central Directory offset: " + jLongValue);
            }
            if (AbstractC11209v0.m40518b(byteBuffer) + jM40517a != jLongValue) {
                throw new zzf("ZIP Central Directory is not immediately followed by End of Central Directory");
            }
            if (jM40517a < 32) {
                throw new zzf("APK too small for APK Signing Block. ZIP Central Directory offset: " + jM40517a);
            }
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(24);
            ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
            byteBufferAllocate.order(byteOrder);
            randomAccessFile.seek(jM40517a - byteBufferAllocate.capacity());
            randomAccessFile.readFully(byteBufferAllocate.array(), byteBufferAllocate.arrayOffset(), byteBufferAllocate.capacity());
            if (byteBufferAllocate.getLong(8) != 2334950737559900225L || byteBufferAllocate.getLong(16) != 3617552046287187010L) {
                throw new zzf("No APK Signing Block before ZIP Central Directory");
            }
            int i11 = 0;
            long j12 = byteBufferAllocate.getLong(0);
            if (j12 < byteBufferAllocate.capacity() || j12 > 2147483639) {
                throw new zzf("APK Signing Block size out of range: " + j12);
            }
            int i12 = (int) (8 + j12);
            long j13 = jM40517a - i12;
            if (j13 < 0) {
                throw new zzf("APK Signing Block offset out of range: " + j13);
            }
            ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(i12);
            byteBufferAllocate2.order(byteOrder);
            randomAccessFile.seek(j13);
            randomAccessFile.readFully(byteBufferAllocate2.array(), byteBufferAllocate2.arrayOffset(), byteBufferAllocate2.capacity());
            long j14 = byteBufferAllocate2.getLong(0);
            if (j14 != j12) {
                throw new zzf("APK Signing Block sizes in header and footer do not match: " + j14 + " vs " + j12);
            }
            Pair pairCreate = Pair.create(byteBufferAllocate2, Long.valueOf(j13));
            ByteBuffer byteBuffer2 = (ByteBuffer) pairCreate.first;
            long jLongValue2 = ((Long) pairCreate.second).longValue();
            if (byteBuffer2.order() != byteOrder) {
                throw new IllegalArgumentException("ByteBuffer byte order must be little endian");
            }
            int iCapacity = byteBuffer2.capacity() - 24;
            if (iCapacity < 8) {
                throw new IllegalArgumentException("end < start: " + iCapacity + " < 8");
            }
            int iCapacity2 = byteBuffer2.capacity();
            if (iCapacity > byteBuffer2.capacity()) {
                throw new IllegalArgumentException("end > capacity: " + iCapacity + " > " + iCapacity2);
            }
            int iLimit = byteBuffer2.limit();
            int iPosition = byteBuffer2.position();
            try {
                byteBuffer2.position(0);
                byteBuffer2.limit(iCapacity);
                byteBuffer2.position(8);
                ByteBuffer byteBufferSlice = byteBuffer2.slice();
                byteBufferSlice.order(byteBuffer2.order());
                while (byteBufferSlice.hasRemaining()) {
                    i11++;
                    if (byteBufferSlice.remaining() < 8) {
                        throw new zzf("Insufficient data to read size of APK Signing Block entry #" + i11);
                    }
                    long j15 = byteBufferSlice.getLong();
                    if (j15 < 4 || j15 > 2147483647L) {
                        throw new zzf("APK Signing Block entry #" + i11 + " size out of range: " + j15);
                    }
                    int i13 = (int) j15;
                    int iPosition2 = byteBufferSlice.position() + i13;
                    if (i13 > byteBufferSlice.remaining()) {
                        throw new zzf("APK Signing Block entry #" + i11 + " size out of range: " + i13 + ", available: " + byteBufferSlice.remaining());
                    }
                    if (byteBufferSlice.getInt() == 1896449818) {
                        X509Certificate[][] x509CertificateArrM40514l = m40514l(randomAccessFile.getChannel(), new C11205t0(m40507e(byteBufferSlice, i13 - 4), jLongValue2, jM40517a, jLongValue, byteBuffer, null));
                        randomAccessFile.close();
                        return x509CertificateArrM40514l;
                    }
                    long j16 = jLongValue2;
                    byteBufferSlice.position(iPosition2);
                    jLongValue2 = j16;
                }
                throw new zzf("No APK Signature Scheme v2 block in APK Signing Block");
            } finally {
                byteBuffer2.position(0);
                byteBuffer2.limit(iLimit);
                byteBuffer2.position(iPosition);
            }
        } finally {
            try {
                randomAccessFile.close();
            } catch (IOException unused) {
            }
        }
    }

    /* renamed from: b */
    public static int m40504b(int i11) {
        if (i11 == 1) {
            return 32;
        }
        if (i11 == 2) {
            return 64;
        }
        throw new IllegalArgumentException("Unknown content digest algorthm: " + i11);
    }

    /* renamed from: c */
    public static int m40505c(int i11) {
        if (i11 == 513) {
            return 1;
        }
        if (i11 == 514) {
            return 2;
        }
        if (i11 == 769) {
            return 1;
        }
        switch (i11) {
            case 257:
            case 259:
                return 1;
            case 258:
            case 260:
                return 2;
            default:
                throw new IllegalArgumentException("Unknown signature algorithm: 0x".concat(String.valueOf(Long.toHexString(i11))));
        }
    }

    /* renamed from: d */
    public static String m40506d(int i11) {
        if (i11 == 1) {
            return "SHA-256";
        }
        if (i11 == 2) {
            return "SHA-512";
        }
        throw new IllegalArgumentException("Unknown content digest algorthm: " + i11);
    }

    /* renamed from: e */
    public static ByteBuffer m40507e(ByteBuffer byteBuffer, int i11) {
        int iLimit = byteBuffer.limit();
        int iPosition = byteBuffer.position();
        int i12 = i11 + iPosition;
        if (i12 < iPosition || i12 > iLimit) {
            throw new BufferUnderflowException();
        }
        byteBuffer.limit(i12);
        try {
            ByteBuffer byteBufferSlice = byteBuffer.slice();
            byteBufferSlice.order(byteBuffer.order());
            byteBuffer.position(i12);
            return byteBufferSlice;
        } finally {
            byteBuffer.limit(iLimit);
        }
    }

    /* renamed from: f */
    public static ByteBuffer m40508f(ByteBuffer byteBuffer) throws IOException {
        if (byteBuffer.remaining() < 4) {
            throw new IOException("Remaining buffer too short to contain length of length-prefixed field. Remaining: " + byteBuffer.remaining());
        }
        int i11 = byteBuffer.getInt();
        if (i11 < 0) {
            throw new IllegalArgumentException("Negative length");
        }
        if (i11 <= byteBuffer.remaining()) {
            return m40507e(byteBuffer, i11);
        }
        throw new IOException("Length-prefixed field longer than remaining buffer. Field length: " + i11 + ", remaining: " + byteBuffer.remaining());
    }

    /* renamed from: g */
    public static void m40509g(int i11, byte[] bArr, int i12) {
        bArr[1] = (byte) (i11 & KotlinVersion.MAX_COMPONENT_VALUE);
        bArr[2] = (byte) ((i11 >>> 8) & KotlinVersion.MAX_COMPONENT_VALUE);
        bArr[3] = (byte) ((i11 >>> 16) & KotlinVersion.MAX_COMPONENT_VALUE);
        bArr[4] = (byte) (i11 >> 24);
    }

    /* renamed from: h */
    public static void m40510h(Map map, FileChannel fileChannel, long j11, long j12, long j13, ByteBuffer byteBuffer) {
        if (map.isEmpty()) {
            throw new SecurityException("No digests provided");
        }
        C11197p0 c11197p0 = new C11197p0(fileChannel, 0L, j11);
        C11197p0 c11197p02 = new C11197p0(fileChannel, j12, j13 - j12);
        ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
        byteBufferDuplicate.order(ByteOrder.LITTLE_ENDIAN);
        AbstractC11209v0.m40520d(byteBufferDuplicate, j11);
        C11164a c11164a = new C11164a(byteBufferDuplicate);
        int size = map.size();
        int[] iArr = new int[size];
        Iterator it = map.keySet().iterator();
        int i11 = 0;
        while (it.hasNext()) {
            iArr[i11] = ((Integer) it.next()).intValue();
            i11++;
        }
        try {
            byte[][] bArrM40513k = m40513k(iArr, new InterfaceC11212x[]{c11197p0, c11197p02, c11164a});
            for (int i12 = 0; i12 < size; i12++) {
                int i13 = iArr[i12];
                if (!MessageDigest.isEqual((byte[]) map.get(Integer.valueOf(i13)), bArrM40513k[i12])) {
                    throw new SecurityException(m40506d(i13).concat(" digest of contents did not verify"));
                }
            }
        } catch (DigestException e11) {
            throw new SecurityException("Failed to compute digest(s) of contents", e11);
        }
    }

    /* renamed from: i */
    public static byte[] m40511i(ByteBuffer byteBuffer) throws IOException {
        int i11 = byteBuffer.getInt();
        if (i11 < 0) {
            throw new IOException("Negative length");
        }
        if (i11 <= byteBuffer.remaining()) {
            byte[] bArr = new byte[i11];
            byteBuffer.get(bArr);
            return bArr;
        }
        throw new IOException("Underflow while reading length-prefixed value. Length: " + i11 + ", available: " + byteBuffer.remaining());
    }

    /* renamed from: j */
    public static X509Certificate[] m40512j(ByteBuffer byteBuffer, Map map, CertificateFactory certificateFactory) throws InvalidKeySpecException, NoSuchAlgorithmException, SignatureException, IOException, InvalidKeyException, InvalidAlgorithmParameterException {
        String str;
        Pair pairCreate;
        ByteBuffer byteBufferM40508f = m40508f(byteBuffer);
        ByteBuffer byteBufferM40508f2 = m40508f(byteBuffer);
        byte[] bArrM40511i = m40511i(byteBuffer);
        ArrayList arrayList = new ArrayList();
        byte[] bArrM40511i2 = null;
        byte[] bArrM40511i3 = null;
        int i11 = -1;
        int i12 = 0;
        while (byteBufferM40508f2.hasRemaining()) {
            i12++;
            try {
                ByteBuffer byteBufferM40508f3 = m40508f(byteBufferM40508f2);
                if (byteBufferM40508f3.remaining() < 8) {
                    throw new SecurityException("Signature record too short");
                }
                int i13 = byteBufferM40508f3.getInt();
                arrayList.add(Integer.valueOf(i13));
                if (i13 != 513 && i13 != 514 && i13 != 769) {
                    switch (i13) {
                        case 257:
                        case 258:
                        case 259:
                        case 260:
                            break;
                        default:
                            continue;
                    }
                }
                if (i11 != -1) {
                    int iM40505c = m40505c(i13);
                    int iM40505c2 = m40505c(i11);
                    if (iM40505c != 1 && iM40505c2 == 1) {
                    }
                }
                bArrM40511i3 = m40511i(byteBufferM40508f3);
                i11 = i13;
            } catch (IOException e11) {
                e = e11;
                throw new SecurityException("Failed to parse signature record #" + i12, e);
            } catch (BufferUnderflowException e12) {
                e = e12;
                throw new SecurityException("Failed to parse signature record #" + i12, e);
            }
        }
        if (i11 == -1) {
            if (i12 == 0) {
                throw new SecurityException("No signatures found");
            }
            throw new SecurityException("No supported signatures found");
        }
        if (i11 == 513 || i11 == 514) {
            str = "EC";
        } else if (i11 != 769) {
            switch (i11) {
                case 257:
                case 258:
                case 259:
                case 260:
                    str = "RSA";
                    break;
                default:
                    throw new IllegalArgumentException("Unknown signature algorithm: 0x".concat(String.valueOf(Long.toHexString(i11))));
            }
        } else {
            str = "DSA";
        }
        if (i11 == 513) {
            pairCreate = Pair.create("SHA256withECDSA", null);
        } else if (i11 == 514) {
            pairCreate = Pair.create("SHA512withECDSA", null);
        } else if (i11 != 769) {
            switch (i11) {
                case 257:
                    pairCreate = Pair.create("SHA256withRSA/PSS", new PSSParameterSpec("SHA-256", "MGF1", MGF1ParameterSpec.SHA256, 32, 1));
                    break;
                case 258:
                    pairCreate = Pair.create("SHA512withRSA/PSS", new PSSParameterSpec("SHA-512", "MGF1", MGF1ParameterSpec.SHA512, 64, 1));
                    break;
                case 259:
                    pairCreate = Pair.create("SHA256withRSA", null);
                    break;
                case 260:
                    pairCreate = Pair.create("SHA512withRSA", null);
                    break;
                default:
                    throw new IllegalArgumentException("Unknown signature algorithm: 0x".concat(String.valueOf(Long.toHexString(i11))));
            }
        } else {
            pairCreate = Pair.create("SHA256withDSA", null);
        }
        String str2 = (String) pairCreate.first;
        AlgorithmParameterSpec algorithmParameterSpec = (AlgorithmParameterSpec) pairCreate.second;
        try {
            PublicKey publicKeyGeneratePublic = KeyFactory.getInstance(str).generatePublic(new X509EncodedKeySpec(bArrM40511i));
            Signature signature = Signature.getInstance(str2);
            signature.initVerify(publicKeyGeneratePublic);
            if (algorithmParameterSpec != null) {
                signature.setParameter(algorithmParameterSpec);
            }
            signature.update(byteBufferM40508f);
            if (!signature.verify(bArrM40511i3)) {
                throw new SecurityException(String.valueOf(str2).concat(" signature did not verify"));
            }
            byteBufferM40508f.clear();
            ByteBuffer byteBufferM40508f4 = m40508f(byteBufferM40508f);
            ArrayList arrayList2 = new ArrayList();
            int i14 = 0;
            while (byteBufferM40508f4.hasRemaining()) {
                i14++;
                try {
                    ByteBuffer byteBufferM40508f5 = m40508f(byteBufferM40508f4);
                    if (byteBufferM40508f5.remaining() < 8) {
                        throw new IOException("Record too short");
                    }
                    int i15 = byteBufferM40508f5.getInt();
                    arrayList2.add(Integer.valueOf(i15));
                    if (i15 == i11) {
                        bArrM40511i2 = m40511i(byteBufferM40508f5);
                    }
                } catch (IOException e13) {
                    e = e13;
                    throw new IOException("Failed to parse digest record #" + i14, e);
                } catch (BufferUnderflowException e14) {
                    e = e14;
                    throw new IOException("Failed to parse digest record #" + i14, e);
                }
            }
            if (!arrayList.equals(arrayList2)) {
                throw new SecurityException("Signature algorithms don't match between digests and signatures records");
            }
            int iM40505c3 = m40505c(i11);
            byte[] bArr = (byte[]) map.put(Integer.valueOf(iM40505c3), bArrM40511i2);
            if (bArr != null && !MessageDigest.isEqual(bArr, bArrM40511i2)) {
                throw new SecurityException(m40506d(iM40505c3).concat(" contents digest does not match the digest specified by a preceding signer"));
            }
            ByteBuffer byteBufferM40508f6 = m40508f(byteBufferM40508f);
            ArrayList arrayList3 = new ArrayList();
            int i16 = 0;
            while (byteBufferM40508f6.hasRemaining()) {
                i16++;
                byte[] bArrM40511i4 = m40511i(byteBufferM40508f6);
                try {
                    arrayList3.add(new zzg((X509Certificate) certificateFactory.generateCertificate(new ByteArrayInputStream(bArrM40511i4)), bArrM40511i4));
                } catch (CertificateException e15) {
                    throw new SecurityException("Failed to decode certificate #" + i16, e15);
                }
            }
            if (arrayList3.isEmpty()) {
                throw new SecurityException("No certificates listed");
            }
            if (Arrays.equals(bArrM40511i, ((X509Certificate) arrayList3.get(0)).getPublicKey().getEncoded())) {
                return (X509Certificate[]) arrayList3.toArray(new X509Certificate[arrayList3.size()]);
            }
            throw new SecurityException("Public key mismatch between certificate and signature record");
        } catch (InvalidAlgorithmParameterException e16) {
            e = e16;
            throw new SecurityException("Failed to verify " + str2 + " signature", e);
        } catch (InvalidKeyException e17) {
            e = e17;
            throw new SecurityException("Failed to verify " + str2 + " signature", e);
        } catch (NoSuchAlgorithmException e18) {
            e = e18;
            throw new SecurityException("Failed to verify " + str2 + " signature", e);
        } catch (SignatureException e19) {
            e = e19;
            throw new SecurityException("Failed to verify " + str2 + " signature", e);
        } catch (InvalidKeySpecException e21) {
            e = e21;
            throw new SecurityException("Failed to verify " + str2 + " signature", e);
        }
    }

    /* renamed from: k */
    public static byte[][] m40513k(int[] iArr, InterfaceC11212x[] interfaceC11212xArr) throws DigestException {
        long j11;
        int i11;
        int length;
        int i12;
        String str;
        int i13 = 0;
        int i14 = 0;
        long jZza = 0;
        while (true) {
            j11 = 1048576;
            i11 = 3;
            if (i14 >= 3) {
                break;
            }
            jZza += (interfaceC11212xArr[i14].zza() + 1048575) / 1048576;
            i14++;
        }
        if (jZza >= 2097151) {
            throw new DigestException("Too many chunks: " + jZza);
        }
        byte[][] bArr = new byte[iArr.length][];
        int i15 = 0;
        while (true) {
            length = iArr.length;
            i12 = 1;
            if (i15 >= length) {
                break;
            }
            int i16 = (int) jZza;
            byte[] bArr2 = new byte[(m40504b(iArr[i15]) * i16) + 5];
            bArr2[0] = 90;
            m40509g(i16, bArr2, 1);
            bArr[i15] = bArr2;
            i15++;
        }
        byte[] bArr3 = new byte[5];
        bArr3[0] = -91;
        MessageDigest[] messageDigestArr = new MessageDigest[length];
        int i17 = 0;
        while (true) {
            str = " digest not supported";
            if (i17 >= iArr.length) {
                break;
            }
            String strM40506d = m40506d(iArr[i17]);
            try {
                messageDigestArr[i17] = MessageDigest.getInstance(strM40506d);
                i17++;
            } catch (NoSuchAlgorithmException e11) {
                throw new RuntimeException(strM40506d.concat(" digest not supported"), e11);
            }
        }
        int i18 = 0;
        int i19 = 0;
        while (i18 < i11) {
            InterfaceC11212x interfaceC11212x = interfaceC11212xArr[i18];
            int i21 = i18;
            long jZza2 = interfaceC11212x.zza();
            byte[][] bArr4 = bArr;
            long j12 = 0;
            while (jZza2 > 0) {
                int i22 = i19;
                String str2 = str;
                int iMin = (int) Math.min(jZza2, j11);
                m40509g(iMin, bArr3, i12);
                for (int i23 = 0; i23 < length; i23++) {
                    messageDigestArr[i23].update(bArr3);
                }
                try {
                    interfaceC11212x.mo40442a(messageDigestArr, j12, iMin);
                    for (int i24 = 0; i24 < iArr.length; i24++) {
                        int i25 = iArr[i24];
                        byte[] bArr5 = bArr4[i24];
                        int iM40504b = m40504b(i25);
                        MessageDigest messageDigest = messageDigestArr[i24];
                        int iDigest = messageDigest.digest(bArr5, (i22 * iM40504b) + 5, iM40504b);
                        if (iDigest != iM40504b) {
                            throw new RuntimeException("Unexpected output size of " + messageDigest.getAlgorithm() + " digest: " + iDigest);
                        }
                    }
                    long j13 = iMin;
                    j12 += j13;
                    jZza2 -= j13;
                    i19 = i22 + 1;
                    str = str2;
                    j11 = 1048576;
                    i12 = 1;
                } catch (IOException e12) {
                    throw new DigestException("Failed to digest chunk #" + i22 + " of section #" + i13, e12);
                }
            }
            i13++;
            i18 = i21 + 1;
            bArr = bArr4;
            j11 = 1048576;
            i11 = 3;
            i12 = 1;
        }
        byte[][] bArr6 = bArr;
        String str3 = str;
        byte[][] bArr7 = new byte[iArr.length][];
        for (int i26 = 0; i26 < iArr.length; i26++) {
            int i27 = iArr[i26];
            byte[] bArr8 = bArr6[i26];
            String strM40506d2 = m40506d(i27);
            try {
                bArr7[i26] = MessageDigest.getInstance(strM40506d2).digest(bArr8);
            } catch (NoSuchAlgorithmException e13) {
                throw new RuntimeException(strM40506d2.concat(str3), e13);
            }
        }
        return bArr7;
    }

    /* renamed from: l */
    public static X509Certificate[][] m40514l(FileChannel fileChannel, C11205t0 c11205t0) throws CertificateException {
        HashMap map = new HashMap();
        ArrayList arrayList = new ArrayList();
        try {
            CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
            try {
                ByteBuffer byteBufferM40508f = m40508f(c11205t0.f34892a);
                int i11 = 0;
                while (byteBufferM40508f.hasRemaining()) {
                    i11++;
                    try {
                        arrayList.add(m40512j(m40508f(byteBufferM40508f), map, certificateFactory));
                    } catch (IOException | SecurityException | BufferUnderflowException e11) {
                        throw new SecurityException("Failed to parse/verify signer #" + i11 + " block", e11);
                    }
                }
                if (i11 <= 0) {
                    throw new SecurityException("No signers found");
                }
                if (map.isEmpty()) {
                    throw new SecurityException("No content digests found");
                }
                m40510h(map, fileChannel, c11205t0.f34893b, c11205t0.f34894c, c11205t0.f34895d, c11205t0.f34896e);
                return (X509Certificate[][]) arrayList.toArray(new X509Certificate[arrayList.size()][]);
            } catch (IOException e12) {
                throw new SecurityException("Failed to read list of signers", e12);
            }
        } catch (CertificateException e13) {
            throw new RuntimeException("Failed to obtain X.509 CertificateFactory", e13);
        }
    }
}
