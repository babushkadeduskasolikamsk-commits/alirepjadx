package com.p125uc.webview.export.internal.utility;

import android.util.Pair;
import com.p125uc.webview.export.extension.UCCore;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.math.BigInteger;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.security.DigestException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.Principal;
import java.security.PublicKey;
import java.security.Signature;
import java.security.SignatureException;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateExpiredException;
import java.security.cert.CertificateFactory;
import java.security.cert.CertificateNotYetValidException;
import java.security.cert.X509Certificate;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.MGF1ParameterSpec;
import java.security.spec.PSSParameterSpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.KotlinVersion;
import kotlin.UShort;

/* renamed from: com.uc.webview.export.internal.utility.a */
/* loaded from: classes5.dex */
public final class C13249a {

    /* renamed from: com.uc.webview.export.internal.utility.a$a */
    public static class a extends Exception {
        public a(String str) {
            super(str);
        }

        public a(String str, Throwable th2) {
            super(str, th2);
        }
    }

    /* renamed from: com.uc.webview.export.internal.utility.a$b */
    public static class b extends c {

        /* renamed from: a */
        private byte[] f39456a;

        public b(X509Certificate x509Certificate, byte[] bArr) {
            super(x509Certificate);
            this.f39456a = bArr;
        }

        @Override // com.p125uc.webview.export.internal.utility.C13249a.c, java.security.cert.Certificate
        public final byte[] getEncoded() throws CertificateEncodingException {
            return this.f39456a;
        }
    }

    /* renamed from: com.uc.webview.export.internal.utility.a$c */
    public static class c extends X509Certificate {

        /* renamed from: a */
        private final X509Certificate f39457a;

        public c(X509Certificate x509Certificate) {
            this.f39457a = x509Certificate;
        }

        @Override // java.security.cert.X509Certificate
        public void checkValidity() throws CertificateNotYetValidException, CertificateExpiredException {
            this.f39457a.checkValidity();
        }

        @Override // java.security.cert.X509Certificate
        public int getBasicConstraints() {
            return this.f39457a.getBasicConstraints();
        }

        @Override // java.security.cert.X509Extension
        public Set<String> getCriticalExtensionOIDs() {
            return this.f39457a.getCriticalExtensionOIDs();
        }

        @Override // java.security.cert.Certificate
        public byte[] getEncoded() throws CertificateEncodingException {
            return this.f39457a.getEncoded();
        }

        @Override // java.security.cert.X509Extension
        public byte[] getExtensionValue(String str) {
            return this.f39457a.getExtensionValue(str);
        }

        @Override // java.security.cert.X509Certificate
        public Principal getIssuerDN() {
            return this.f39457a.getIssuerDN();
        }

        @Override // java.security.cert.X509Certificate
        public boolean[] getIssuerUniqueID() {
            return this.f39457a.getIssuerUniqueID();
        }

        @Override // java.security.cert.X509Certificate
        public boolean[] getKeyUsage() {
            return this.f39457a.getKeyUsage();
        }

        @Override // java.security.cert.X509Extension
        public Set<String> getNonCriticalExtensionOIDs() {
            return this.f39457a.getNonCriticalExtensionOIDs();
        }

        @Override // java.security.cert.X509Certificate
        public Date getNotAfter() {
            return this.f39457a.getNotAfter();
        }

        @Override // java.security.cert.X509Certificate
        public Date getNotBefore() {
            return this.f39457a.getNotBefore();
        }

        @Override // java.security.cert.Certificate
        public PublicKey getPublicKey() {
            return this.f39457a.getPublicKey();
        }

        @Override // java.security.cert.X509Certificate
        public BigInteger getSerialNumber() {
            return this.f39457a.getSerialNumber();
        }

        @Override // java.security.cert.X509Certificate
        public String getSigAlgName() {
            return this.f39457a.getSigAlgName();
        }

        @Override // java.security.cert.X509Certificate
        public String getSigAlgOID() {
            return this.f39457a.getSigAlgOID();
        }

        @Override // java.security.cert.X509Certificate
        public byte[] getSigAlgParams() {
            return this.f39457a.getSigAlgParams();
        }

        @Override // java.security.cert.X509Certificate
        public byte[] getSignature() {
            return this.f39457a.getSignature();
        }

        @Override // java.security.cert.X509Certificate
        public Principal getSubjectDN() {
            return this.f39457a.getSubjectDN();
        }

        @Override // java.security.cert.X509Certificate
        public boolean[] getSubjectUniqueID() {
            return this.f39457a.getSubjectUniqueID();
        }

        @Override // java.security.cert.X509Certificate
        public byte[] getTBSCertificate() throws CertificateEncodingException {
            return this.f39457a.getTBSCertificate();
        }

        @Override // java.security.cert.X509Certificate
        public int getVersion() {
            return this.f39457a.getVersion();
        }

        @Override // java.security.cert.X509Extension
        public boolean hasUnsupportedCriticalExtension() {
            return this.f39457a.hasUnsupportedCriticalExtension();
        }

        @Override // java.security.cert.Certificate
        public String toString() {
            return this.f39457a.toString();
        }

        @Override // java.security.cert.Certificate
        public void verify(PublicKey publicKey) throws NoSuchAlgorithmException, SignatureException, InvalidKeyException, CertificateException, NoSuchProviderException {
            this.f39457a.verify(publicKey);
        }

        @Override // java.security.cert.X509Certificate
        public void checkValidity(Date date) throws CertificateNotYetValidException, CertificateExpiredException {
            this.f39457a.checkValidity(date);
        }

        @Override // java.security.cert.Certificate
        public void verify(PublicKey publicKey, String str) throws NoSuchAlgorithmException, SignatureException, InvalidKeyException, CertificateException, NoSuchProviderException {
            this.f39457a.verify(publicKey, str);
        }
    }

    /* renamed from: a */
    public static boolean m47256a(String str) throws Throwable {
        Throwable th2;
        RandomAccessFile randomAccessFile = null;
        try {
            RandomAccessFile randomAccessFile2 = new RandomAccessFile(str, "r");
            try {
                long length = randomAccessFile2.length();
                if (length > 2147483647L) {
                    randomAccessFile2.close();
                    return false;
                }
                try {
                    MappedByteBuffer map = randomAccessFile2.getChannel().map(FileChannel.MapMode.READ_ONLY, 0L, length);
                    map.order(ByteOrder.LITTLE_ENDIAN);
                    int iM47251a = (int) m47251a(map, m47261b(map));
                    m47269e(m47252a(map, m47266c(map, iM47251a), iM47251a));
                    randomAccessFile2.close();
                    return true;
                } catch (IOException e11) {
                    if (!(e11.getCause() instanceof OutOfMemoryError)) {
                        throw new IOException("Failed to memory-map APK", e11);
                    }
                    randomAccessFile2.close();
                    return false;
                }
            } catch (a unused) {
                randomAccessFile = randomAccessFile2;
                if (randomAccessFile != null) {
                    randomAccessFile.close();
                }
                return false;
            } catch (Throwable th3) {
                th2 = th3;
                randomAccessFile = randomAccessFile2;
                if (randomAccessFile == null) {
                    throw th2;
                }
                randomAccessFile.close();
                throw th2;
            }
        } catch (a unused2) {
        } catch (Throwable th4) {
            th2 = th4;
        }
    }

    /* renamed from: b */
    public static X509Certificate[][] m47264b(String str) throws Throwable {
        RandomAccessFile randomAccessFile;
        RandomAccessFile randomAccessFile2 = null;
        try {
            randomAccessFile = new RandomAccessFile(str, "r");
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            X509Certificate[][] x509CertificateArrM47258a = m47258a(randomAccessFile);
            randomAccessFile.close();
            return x509CertificateArrM47258a;
        } catch (Throwable th3) {
            th = th3;
            randomAccessFile2 = randomAccessFile;
            if (randomAccessFile2 != null) {
                randomAccessFile2.close();
            }
            throw th;
        }
    }

    /* renamed from: c */
    private static int m47265c(int i11) {
        if (i11 == 1) {
            return 32;
        }
        if (i11 == 2) {
            return 64;
        }
        throw new IllegalArgumentException("Unknown content digest algorthm: " + i11);
    }

    /* renamed from: d */
    private static byte[] m47268d(ByteBuffer byteBuffer) throws IOException {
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

    /* renamed from: e */
    private static ByteBuffer m47269e(ByteBuffer byteBuffer) throws a {
        m47270f(byteBuffer);
        ByteBuffer byteBufferM47252a = m47252a(byteBuffer, 8, byteBuffer.capacity() - 24);
        int i11 = 0;
        while (byteBufferM47252a.hasRemaining()) {
            i11++;
            if (byteBufferM47252a.remaining() < 8) {
                throw new a("Insufficient data to read size of APK Signing Block entry #" + i11);
            }
            long j11 = byteBufferM47252a.getLong();
            if (j11 < 4 || j11 > 2147483647L) {
                throw new a("APK Signing Block entry #" + i11 + " size out of range: " + j11);
            }
            int i12 = (int) j11;
            int iPosition = byteBufferM47252a.position() + i12;
            if (i12 > byteBufferM47252a.remaining()) {
                throw new a("APK Signing Block entry #" + i11 + " size out of range: " + i12 + ", available: " + byteBufferM47252a.remaining());
            }
            if (byteBufferM47252a.getInt() == 1896449818) {
                return m47263b(byteBufferM47252a, i12 - 4);
            }
            byteBufferM47252a.position(iPosition);
        }
        throw new a("No APK Signature Scheme v2 block in APK Signing Block");
    }

    /* renamed from: f */
    private static void m47270f(ByteBuffer byteBuffer) {
        if (byteBuffer.order() != ByteOrder.LITTLE_ENDIAN) {
            throw new IllegalArgumentException("ByteBuffer byte order must be little endian");
        }
    }

    /* renamed from: c */
    private static ByteBuffer m47267c(ByteBuffer byteBuffer) throws IOException {
        if (byteBuffer.remaining() < 4) {
            throw new IOException("Remaining buffer too short to contain length of length-prefixed field. Remaining: " + byteBuffer.remaining());
        }
        int i11 = byteBuffer.getInt();
        if (i11 < 0) {
            throw new IllegalArgumentException("Negative length");
        }
        if (i11 <= byteBuffer.remaining()) {
            return m47263b(byteBuffer, i11);
        }
        throw new IOException("Length-prefixed field longer than remaining buffer. Field length: " + i11 + ", remaining: " + byteBuffer.remaining());
    }

    /* renamed from: b */
    private static String m47262b(int i11) {
        if (i11 == 1) {
            return "SHA-256";
        }
        if (i11 == 2) {
            return "SHA-512";
        }
        throw new IllegalArgumentException("Unknown content digest algorthm: " + i11);
    }

    /* renamed from: b */
    private static ByteBuffer m47263b(ByteBuffer byteBuffer, int i11) throws BufferUnderflowException {
        if (i11 >= 0) {
            int iLimit = byteBuffer.limit();
            int iPosition = byteBuffer.position();
            int i12 = i11 + iPosition;
            if (i12 >= iPosition && i12 <= iLimit) {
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
            throw new BufferUnderflowException();
        }
        throw new IllegalArgumentException("size: " + i11);
    }

    /* renamed from: c */
    private static int m47266c(ByteBuffer byteBuffer, int i11) throws a {
        m47270f(byteBuffer);
        if (i11 < 32) {
            throw new a("APK too small for APK Signing Block. ZIP Central Directory offset: " + i11);
        }
        if (byteBuffer.getLong(i11 - 16) == 2334950737559900225L && byteBuffer.getLong(i11 - 8) == 3617552046287187010L) {
            long j11 = byteBuffer.getLong(i11 - 24);
            if (j11 < 24 || j11 > 2147483639) {
                throw new a("APK Signing Block size out of range: " + j11);
            }
            int i12 = (int) j11;
            int i13 = i11 - (i12 + 8);
            if (i13 >= 0) {
                long j12 = byteBuffer.getLong(i13);
                if (j12 == i12) {
                    return i13;
                }
                throw new a("APK Signing Block sizes in header and footer do not match: " + j12 + " vs " + i12);
            }
            throw new a("APK Signing Block offset out of range: " + i13);
        }
        throw new a("No APK Signing Block before ZIP Central Directory");
    }

    /* renamed from: a */
    private static X509Certificate[][] m47258a(RandomAccessFile randomAccessFile) throws a, IOException, SecurityException {
        long length = randomAccessFile.length();
        if (length <= 2147483647L) {
            try {
                MappedByteBuffer map = randomAccessFile.getChannel().map(FileChannel.MapMode.READ_ONLY, 0L, length);
                map.load();
                return m47259a(map);
            } catch (IOException e11) {
                if (e11.getCause() instanceof OutOfMemoryError) {
                    throw new a("Failed to memory-map APK", e11);
                }
                throw new IOException("Failed to memory-map APK", e11);
            }
        }
        throw new IOException("File too large: " + randomAccessFile.length() + " bytes");
    }

    /* renamed from: b */
    private static int m47261b(ByteBuffer byteBuffer) throws a {
        int i11;
        AbstractC13272x.m47432a(byteBuffer);
        int iCapacity = byteBuffer.capacity();
        if (iCapacity < 22) {
            System.out.println("File size smaller than EOCD min size");
        } else {
            int i12 = iCapacity - 22;
            int iMin = Math.min(i12, 65535);
            for (int i13 = 0; i13 < iMin; i13++) {
                i11 = i12 - i13;
                if (byteBuffer.getInt(i11) == 101010256 && (byteBuffer.getShort(i11 + 20) & UShort.MAX_VALUE) == i13) {
                    break;
                }
            }
        }
        i11 = -1;
        if (i11 != -1) {
            return i11;
        }
        throw new a("Not an APK file: ZIP End of Central Directory record not found");
    }

    /* renamed from: a */
    public static X509Certificate[][] m47259a(ByteBuffer byteBuffer) throws a, SecurityException {
        ByteBuffer byteBufferSlice = byteBuffer.slice();
        byteBufferSlice.order(ByteOrder.LITTLE_ENDIAN);
        int iM47261b = m47261b(byteBufferSlice);
        int iM47251a = (int) m47251a(byteBufferSlice, iM47261b);
        int iM47266c = m47266c(byteBufferSlice, iM47251a);
        return m47260a(byteBufferSlice, m47269e(m47252a(byteBufferSlice, iM47266c, iM47251a)), iM47266c, iM47251a, iM47261b);
    }

    /* renamed from: a */
    private static X509Certificate[][] m47260a(ByteBuffer byteBuffer, ByteBuffer byteBuffer2, int i11, int i12, int i13) throws NoSuchAlgorithmException, SecurityException, CertificateException, BufferUnderflowException {
        HashMap map = new HashMap();
        ArrayList arrayList = new ArrayList();
        try {
            CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
            try {
                ByteBuffer byteBufferM47267c = m47267c(byteBuffer2);
                int i14 = 0;
                while (byteBufferM47267c.hasRemaining()) {
                    i14++;
                    try {
                        arrayList.add(m47257a(m47267c(byteBufferM47267c), map, certificateFactory));
                    } catch (IOException | SecurityException | BufferUnderflowException e11) {
                        throw new SecurityException("Failed to parse/verify signer #" + i14 + " block", e11);
                    }
                }
                if (i14 > 0) {
                    if (!map.isEmpty()) {
                        m47255a(map, byteBuffer, i11, i12, i13);
                        return (X509Certificate[][]) arrayList.toArray(new X509Certificate[arrayList.size()][]);
                    }
                    throw new SecurityException("No content digests found");
                }
                throw new SecurityException("No signers found");
            } catch (IOException e12) {
                throw new SecurityException("Failed to read list of signers", e12);
            }
        } catch (CertificateException e13) {
            throw new RuntimeException("Failed to obtain X.509 CertificateFactory", e13);
        }
    }

    /* renamed from: a */
    private static X509Certificate[] m47257a(ByteBuffer byteBuffer, Map<Integer, byte[]> map, CertificateFactory certificateFactory) throws InvalidKeySpecException, NoSuchAlgorithmException, SignatureException, IOException, InvalidKeyException, SecurityException, InvalidAlgorithmParameterException {
        String str;
        byte[] bArrM47268d;
        Pair pairCreate;
        ByteBuffer byteBufferM47267c = m47267c(byteBuffer);
        ByteBuffer byteBufferM47267c2 = m47267c(byteBuffer);
        byte[] bArrM47268d2 = m47268d(byteBuffer);
        ArrayList arrayList = new ArrayList();
        int i11 = -1;
        int i12 = 0;
        byte[] bArrM47268d3 = null;
        while (byteBufferM47267c2.hasRemaining()) {
            i12++;
            try {
                ByteBuffer byteBufferM47267c3 = m47267c(byteBufferM47267c2);
                if (byteBufferM47267c3.remaining() >= 8) {
                    int i13 = byteBufferM47267c3.getInt();
                    arrayList.add(Integer.valueOf(i13));
                    if (i13 != 513 && i13 != 514 && i13 != 769 && i13 != 770) {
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
                        int iM47250a = m47250a(i13);
                        int iM47250a2 = m47250a(i11);
                        if (iM47250a != 1) {
                            if (iM47250a != 2) {
                                throw new IllegalArgumentException("Unknown digestAlgorithm1: " + iM47250a);
                            }
                            if (iM47250a2 != 1) {
                                if (iM47250a2 != 2) {
                                    throw new IllegalArgumentException("Unknown digestAlgorithm2: " + iM47250a2);
                                }
                            }
                        } else if (iM47250a2 != 1 && iM47250a2 != 2) {
                            throw new IllegalArgumentException("Unknown digestAlgorithm2: " + iM47250a2);
                        }
                    }
                    bArrM47268d3 = m47268d(byteBufferM47267c3);
                    i11 = i13;
                } else {
                    throw new SecurityException("Signature record too short");
                }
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
        } else if (i11 != 769 && i11 != 770) {
            switch (i11) {
                case 257:
                case 258:
                case 259:
                case 260:
                    str = "RSA";
                    break;
                default:
                    throw new IllegalArgumentException("Unknown signature algorithm: 0x" + Long.toHexString(i11));
            }
        } else {
            str = "DSA";
        }
        if (i11 == 513) {
            bArrM47268d = null;
            pairCreate = Pair.create("SHA256withECDSA", null);
        } else if (i11 == 514) {
            bArrM47268d = null;
            pairCreate = Pair.create("SHA512withECDSA", null);
        } else if (i11 == 769) {
            bArrM47268d = null;
            pairCreate = Pair.create("SHA256withDSA", null);
        } else if (i11 != 770) {
            switch (i11) {
                case 257:
                    pairCreate = Pair.create("SHA256withRSA/PSS", new PSSParameterSpec("SHA-256", "MGF1", MGF1ParameterSpec.SHA256, 32, 1));
                    bArrM47268d = null;
                    break;
                case 258:
                    pairCreate = Pair.create("SHA512withRSA/PSS", new PSSParameterSpec("SHA-512", "MGF1", MGF1ParameterSpec.SHA512, 64, 1));
                    bArrM47268d = null;
                    break;
                case 259:
                    bArrM47268d = null;
                    pairCreate = Pair.create("SHA256withRSA", null);
                    break;
                case 260:
                    bArrM47268d = null;
                    pairCreate = Pair.create("SHA512withRSA", null);
                    break;
                default:
                    throw new IllegalArgumentException("Unknown signature algorithm: 0x" + Long.toHexString(i11));
            }
        } else {
            bArrM47268d = null;
            pairCreate = Pair.create("SHA512withDSA", null);
        }
        String str2 = (String) pairCreate.first;
        AlgorithmParameterSpec algorithmParameterSpec = (AlgorithmParameterSpec) pairCreate.second;
        try {
            PublicKey publicKeyGeneratePublic = KeyFactory.getInstance(str).generatePublic(new X509EncodedKeySpec(bArrM47268d2));
            Signature signature = Signature.getInstance(str2);
            signature.initVerify(publicKeyGeneratePublic);
            if (algorithmParameterSpec != null) {
                signature.setParameter(algorithmParameterSpec);
            }
            signature.update(byteBufferM47267c);
            if (signature.verify(bArrM47268d3)) {
                byteBufferM47267c.clear();
                ByteBuffer byteBufferM47267c4 = m47267c(byteBufferM47267c);
                ArrayList arrayList2 = new ArrayList();
                int i14 = 0;
                while (byteBufferM47267c4.hasRemaining()) {
                    i14++;
                    try {
                        ByteBuffer byteBufferM47267c5 = m47267c(byteBufferM47267c4);
                        if (byteBufferM47267c5.remaining() >= 8) {
                            int i15 = byteBufferM47267c5.getInt();
                            arrayList2.add(Integer.valueOf(i15));
                            if (i15 == i11) {
                                bArrM47268d = m47268d(byteBufferM47267c5);
                            }
                        } else {
                            throw new IOException("Record too short");
                        }
                    } catch (IOException e13) {
                        e = e13;
                        throw new IOException("Failed to parse digest record #" + i14, e);
                    } catch (BufferUnderflowException e14) {
                        e = e14;
                        throw new IOException("Failed to parse digest record #" + i14, e);
                    }
                }
                if (arrayList.equals(arrayList2)) {
                    int iM47250a3 = m47250a(i11);
                    byte[] bArrPut = map.put(Integer.valueOf(iM47250a3), bArrM47268d);
                    if (bArrPut != null && !MessageDigest.isEqual(bArrPut, bArrM47268d)) {
                        throw new SecurityException(m47262b(iM47250a3) + " contents digest does not match the digest specified by a preceding signer");
                    }
                    ByteBuffer byteBufferM47267c6 = m47267c(byteBufferM47267c);
                    ArrayList arrayList3 = new ArrayList();
                    int i16 = 0;
                    while (byteBufferM47267c6.hasRemaining()) {
                        i16++;
                        byte[] bArrM47268d4 = m47268d(byteBufferM47267c6);
                        try {
                            arrayList3.add(new b((X509Certificate) certificateFactory.generateCertificate(new ByteArrayInputStream(bArrM47268d4)), bArrM47268d4));
                        } catch (CertificateException e15) {
                            throw new SecurityException("Failed to decode certificate #" + i16, e15);
                        }
                    }
                    if (!arrayList3.isEmpty()) {
                        if (Arrays.equals(bArrM47268d2, ((X509Certificate) arrayList3.get(0)).getPublicKey().getEncoded())) {
                            return (X509Certificate[]) arrayList3.toArray(new X509Certificate[arrayList3.size()]);
                        }
                        throw new SecurityException("Public key mismatch between certificate and signature record");
                    }
                    throw new SecurityException("No certificates listed");
                }
                throw new SecurityException("Signature algorithms don't match between digests and signatures records");
            }
            throw new SecurityException(str2 + " signature did not verify");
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

    /* renamed from: a */
    private static void m47255a(Map<Integer, byte[]> map, ByteBuffer byteBuffer, int i11, int i12, int i13) throws NoSuchAlgorithmException, SecurityException, BufferUnderflowException {
        if (!map.isEmpty()) {
            ByteBuffer byteBufferM47252a = m47252a(byteBuffer, 0, i11);
            ByteBuffer byteBufferM47252a2 = m47252a(byteBuffer, i12, i13);
            byte[] bArr = new byte[byteBuffer.capacity() - i13];
            byteBuffer.position(i13);
            byteBuffer.get(bArr);
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
            byteBufferWrap.order(byteBuffer.order());
            long j11 = i11;
            AbstractC13272x.m47432a(byteBufferWrap);
            int iPosition = byteBufferWrap.position() + 16;
            if (j11 >= 0 && j11 <= 4294967295L) {
                byteBufferWrap.putInt(byteBufferWrap.position() + iPosition, (int) j11);
                int[] iArr = new int[map.size()];
                Iterator<Integer> it = map.keySet().iterator();
                int i14 = 0;
                while (it.hasNext()) {
                    iArr[i14] = it.next().intValue();
                    i14++;
                }
                try {
                    Map<Integer, byte[]> mapM47253a = m47253a(iArr, new ByteBuffer[]{byteBufferM47252a, byteBufferM47252a2, byteBufferWrap});
                    for (Map.Entry<Integer, byte[]> entry : map.entrySet()) {
                        Integer key = entry.getKey();
                        int iIntValue = key.intValue();
                        if (!MessageDigest.isEqual(entry.getValue(), mapM47253a.get(key))) {
                            throw new SecurityException(m47262b(iIntValue) + " digest of contents did not verify");
                        }
                    }
                    return;
                } catch (DigestException e11) {
                    throw new SecurityException("Failed to compute digest(s) of contents", e11);
                }
            }
            throw new IllegalArgumentException("uint32 value of out range: " + j11);
        }
        throw new SecurityException("No digests provided");
    }

    /* renamed from: a */
    private static Map<Integer, byte[]> m47253a(int[] iArr, ByteBuffer[] byteBufferArr) throws NoSuchAlgorithmException, DigestException, BufferUnderflowException {
        int i11;
        int i12 = 0;
        int iRemaining = 0;
        while (true) {
            i11 = UCCore.VERIFY_POLICY_WITH_MD5;
            if (i12 >= 3) {
                break;
            }
            iRemaining += (byteBufferArr[i12].remaining() + 1048575) / UCCore.VERIFY_POLICY_WITH_MD5;
            i12++;
        }
        HashMap map = new HashMap(iRemaining);
        for (int i13 : iArr) {
            byte[] bArr = new byte[(m47265c(i13) * iRemaining) + 5];
            bArr[0] = 90;
            m47254a(iRemaining, bArr);
            map.put(Integer.valueOf(i13), bArr);
        }
        byte[] bArr2 = new byte[5];
        bArr2[0] = -91;
        int i14 = 0;
        int i15 = 0;
        while (i14 < 3) {
            ByteBuffer byteBuffer = byteBufferArr[i14];
            while (byteBuffer.hasRemaining()) {
                ByteBuffer byteBufferM47263b = m47263b(byteBuffer, Math.min(byteBuffer.remaining(), i11));
                for (int i16 : iArr) {
                    String strM47262b = m47262b(i16);
                    try {
                        MessageDigest messageDigest = MessageDigest.getInstance(strM47262b);
                        byteBufferM47263b.clear();
                        m47254a(byteBufferM47263b.remaining(), bArr2);
                        messageDigest.update(bArr2);
                        messageDigest.update(byteBufferM47263b);
                        byte[] bArr3 = (byte[]) map.get(Integer.valueOf(i16));
                        int iM47265c = m47265c(i16);
                        int iDigest = messageDigest.digest(bArr3, (i15 * iM47265c) + 5, iM47265c);
                        if (iDigest != iM47265c) {
                            throw new RuntimeException("Unexpected output size of " + messageDigest.getAlgorithm() + " digest: " + iDigest);
                        }
                    } catch (NoSuchAlgorithmException e11) {
                        throw new RuntimeException(strM47262b + " digest not supported", e11);
                    }
                }
                i15++;
                i11 = UCCore.VERIFY_POLICY_WITH_MD5;
            }
            i14++;
            i11 = UCCore.VERIFY_POLICY_WITH_MD5;
        }
        HashMap map2 = new HashMap(iArr.length);
        for (Map.Entry entry : map.entrySet()) {
            Integer num = (Integer) entry.getKey();
            int iIntValue = num.intValue();
            byte[] bArr4 = (byte[]) entry.getValue();
            String strM47262b2 = m47262b(iIntValue);
            try {
                map2.put(num, MessageDigest.getInstance(strM47262b2).digest(bArr4));
            } catch (NoSuchAlgorithmException e12) {
                throw new RuntimeException(strM47262b2 + " digest not supported", e12);
            }
        }
        return map2;
    }

    /* renamed from: a */
    private static int m47250a(int i11) {
        if (i11 == 513) {
            return 1;
        }
        if (i11 == 514) {
            return 2;
        }
        if (i11 == 769) {
            return 1;
        }
        if (i11 == 770) {
            return 2;
        }
        switch (i11) {
            case 257:
            case 259:
                return 1;
            case 258:
            case 260:
                return 2;
            default:
                throw new IllegalArgumentException("Unknown signature algorithm: 0x" + Long.toHexString(i11));
        }
    }

    /* renamed from: a */
    private static ByteBuffer m47252a(ByteBuffer byteBuffer, int i11, int i12) {
        if (i11 < 0) {
            throw new IllegalArgumentException("start: " + i11);
        }
        if (i12 >= i11) {
            int iCapacity = byteBuffer.capacity();
            if (i12 <= byteBuffer.capacity()) {
                int iLimit = byteBuffer.limit();
                int iPosition = byteBuffer.position();
                try {
                    byteBuffer.position(0);
                    byteBuffer.limit(i12);
                    byteBuffer.position(i11);
                    ByteBuffer byteBufferSlice = byteBuffer.slice();
                    byteBufferSlice.order(byteBuffer.order());
                    return byteBufferSlice;
                } finally {
                    byteBuffer.position(0);
                    byteBuffer.limit(iLimit);
                    byteBuffer.position(iPosition);
                }
            }
            throw new IllegalArgumentException("end > capacity: " + i12 + " > " + iCapacity);
        }
        throw new IllegalArgumentException("end < start: " + i12 + " < " + i11);
    }

    /* renamed from: a */
    private static void m47254a(int i11, byte[] bArr) {
        bArr[1] = (byte) (i11 & KotlinVersion.MAX_COMPONENT_VALUE);
        bArr[2] = (byte) ((i11 >>> 8) & KotlinVersion.MAX_COMPONENT_VALUE);
        bArr[3] = (byte) ((i11 >>> 16) & KotlinVersion.MAX_COMPONENT_VALUE);
        bArr[4] = (byte) ((i11 >>> 24) & KotlinVersion.MAX_COMPONENT_VALUE);
    }

    /* renamed from: a */
    private static long m47251a(ByteBuffer byteBuffer, int i11) throws a {
        AbstractC13272x.m47432a(byteBuffer);
        int i12 = i11 - 20;
        if (i12 >= 0 && byteBuffer.getInt(i12) == 117853008) {
            throw new a("ZIP64 APK not supported");
        }
        ByteBuffer byteBufferM47252a = m47252a(byteBuffer, i11, byteBuffer.capacity());
        AbstractC13272x.m47432a(byteBufferM47252a);
        long jM47431a = AbstractC13272x.m47431a(byteBufferM47252a, byteBufferM47252a.position() + 16);
        long j11 = i11;
        if (jM47431a < j11) {
            AbstractC13272x.m47432a(byteBufferM47252a);
            if (AbstractC13272x.m47431a(byteBufferM47252a, byteBufferM47252a.position() + 12) + jM47431a == j11) {
                return jM47431a;
            }
            throw new a("ZIP Central Directory is not immediately followed by End of Central Directory");
        }
        throw new a("ZIP Central Directory offset out of range: " + jM47431a + ". ZIP End of Central Directory offset: " + i11);
    }
}
