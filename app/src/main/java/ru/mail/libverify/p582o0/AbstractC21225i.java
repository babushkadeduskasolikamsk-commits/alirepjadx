package ru.mail.libverify.p582o0;

import android.os.Build;
import android.os.Process;
import com.adjust.sdk.Constants;
import hh0.AbstractC15131a;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.security.Provider;
import java.security.SecureRandomSpi;
import p315j$.util.Objects;

/* renamed from: ru.mail.libverify.o0.i */
/* loaded from: classes6.dex */
public abstract class AbstractC21225i {

    /* renamed from: a */
    public static final byte[] f63029a;

    /* renamed from: ru.mail.libverify.o0.i$a */
    public static class a extends SecureRandomSpi {

        /* renamed from: b */
        private static final File f63030b = new File("/dev/urandom");

        /* renamed from: c */
        private static final Object f63031c = new Object();

        /* renamed from: d */
        private static DataInputStream f63032d;

        /* renamed from: e */
        private static FileOutputStream f63033e;

        /* renamed from: a */
        private boolean f63034a;

        /* renamed from: a */
        private static DataInputStream m68265a() {
            DataInputStream dataInputStream;
            synchronized (f63031c) {
                if (f63032d == null) {
                    try {
                        f63032d = new DataInputStream(new FileInputStream(f63030b));
                    } catch (IOException e11) {
                        throw new SecurityException("Failed to open " + f63030b + " for reading", e11);
                    }
                }
                dataInputStream = f63032d;
            }
            return dataInputStream;
        }

        /* renamed from: b */
        private static OutputStream m68266b() throws IOException {
            FileOutputStream fileOutputStream;
            synchronized (f63031c) {
                try {
                    if (f63033e == null) {
                        f63033e = new FileOutputStream(f63030b);
                    }
                    fileOutputStream = f63033e;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return fileOutputStream;
        }

        @Override // java.security.SecureRandomSpi
        public final byte[] engineGenerateSeed(int i11) {
            byte[] bArr = new byte[i11];
            engineNextBytes(bArr);
            return bArr;
        }

        @Override // java.security.SecureRandomSpi
        public final void engineNextBytes(byte[] bArr) {
            DataInputStream dataInputStreamM68265a;
            if (!this.f63034a) {
                engineSetSeed(AbstractC21225i.m68263d());
            }
            try {
                synchronized (f63031c) {
                    dataInputStreamM68265a = m68265a();
                }
                synchronized (dataInputStreamM68265a) {
                    dataInputStreamM68265a.readFully(bArr);
                }
            } catch (IOException e11) {
                throw new SecurityException("Failed to read from " + f63030b, e11);
            }
        }

        @Override // java.security.SecureRandomSpi
        public final void engineSetSeed(byte[] bArr) {
            OutputStream outputStreamM68266b;
            try {
                synchronized (f63031c) {
                    outputStreamM68266b = m68266b();
                }
                outputStreamM68266b.write(bArr);
                outputStreamM68266b.flush();
            } catch (IOException unused) {
                Objects.toString(f63030b);
            } finally {
                this.f63034a = true;
            }
        }
    }

    /* renamed from: ru.mail.libverify.o0.i$b */
    public static class b extends Provider {
        public b() {
            super("LinuxPRNG", 1.0d, "A Linux-specific random number provider that uses /dev/urandom");
            put("SecureRandom.SHA1PRNG", a.class.getName());
            put("SecureRandom.SHA1PRNG ImplementedIn", "Software");
        }
    }

    static {
        StringBuilder sb2 = new StringBuilder();
        String str = Build.FINGERPRINT;
        if (str != null) {
            sb2.append(str);
        }
        String str2 = null;
        try {
            str2 = (String) Build.class.getField("SERIAL").get(null);
        } catch (Exception unused) {
        }
        if (str2 != null) {
            sb2.append(str2);
        }
        try {
            f63029a = sb2.toString().getBytes(Constants.ENCODING);
        } catch (UnsupportedEncodingException unused2) {
            throw new RuntimeException("UTF-8 encoding not supported");
        }
    }

    /* renamed from: b */
    public static void m68261b() {
        try {
            m68262c();
            m68264e();
        } catch (Exception e11) {
            AbstractC15131a.m52858g("PRNGFixes", "failed to apply fixes", e11);
        }
    }

    /* renamed from: c */
    public static void m68262c() {
    }

    /* renamed from: d */
    public static byte[] m68263d() throws IOException {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            dataOutputStream.writeLong(System.currentTimeMillis());
            dataOutputStream.writeLong(System.nanoTime());
            dataOutputStream.writeInt(Process.myPid());
            dataOutputStream.writeInt(Process.myUid());
            dataOutputStream.write(f63029a);
            dataOutputStream.close();
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e11) {
            throw new SecurityException("Failed to generate seed", e11);
        }
    }

    /* renamed from: e */
    public static void m68264e() {
    }
}
