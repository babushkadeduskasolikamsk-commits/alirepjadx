package ru.mail.libverify.p585r;

import android.util.AtomicFile;
import android.util.Base64;
import gg0.AbstractC14840c;
import gg0.C14838a;
import hh0.AbstractC15131a;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.nio.charset.StandardCharsets;
import java.util.Map;

/* renamed from: ru.mail.libverify.r.a */
/* loaded from: classes6.dex */
public final class C21236a {

    /* renamed from: a */
    public final File f63058a;

    /* renamed from: b */
    public final AbstractC14840c f63059b;

    /* renamed from: ru.mail.libverify.r.a$a */
    public static final class a implements Serializable {

        /* renamed from: a */
        final Integer f63060a;

        /* renamed from: b */
        final String f63061b;

        /* renamed from: c */
        final Map<String, Object> f63062c;

        /* renamed from: d */
        final Map<String, String> f63063d;

        public a(C14838a c14838a) {
            this.f63060a = c14838a.m52036e();
            this.f63061b = c14838a.m52034c();
            this.f63062c = c14838a.m52032a();
            this.f63063d = c14838a.m52035d();
        }
    }

    public C21236a(File file, AbstractC14840c abstractC14840c) {
        this.f63058a = file;
        this.f63059b = abstractC14840c;
    }

    /* renamed from: a */
    public final synchronized C14838a m68302a(String str) {
        File fileM68305d = m68305d(str);
        if (!fileM68305d.exists()) {
            return null;
        }
        try {
            ObjectInputStream objectInputStream = new ObjectInputStream(new FileInputStream(fileM68305d));
            try {
                a aVar = (a) objectInputStream.readObject();
                C14838a.a aVarM52043g = C14838a.m52031f().m52041e(aVar.f63060a).m52042f(aVar.f63061b).m52043g(aVar.f63063d);
                for (Map.Entry<String, Object> entry : aVar.f63062c.entrySet()) {
                    aVarM52043g.m52045i(entry.getKey(), entry.getValue());
                }
                C14838a c14838aM52044h = aVarM52043g.m52044h();
                objectInputStream.close();
                return c14838aM52044h;
            } catch (Throwable th2) {
                try {
                    objectInputStream.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        } catch (ClassCastException e11) {
            e = e11;
            m68303b();
            this.f63059b.getClass();
            AbstractC15131a.m52853b("Omicron", "onGetDataError " + e + ", Data is cleared");
            return null;
        } catch (IllegalArgumentException e12) {
            e = e12;
            m68303b();
            this.f63059b.getClass();
            AbstractC15131a.m52853b("Omicron", "onGetDataError " + e + ", Data is cleared");
            return null;
        } catch (Exception e13) {
            this.f63059b.getClass();
            AbstractC15131a.m52853b("Omicron", "onGetDataError " + e13 + ", Data is not cleared");
            return null;
        } catch (OutOfMemoryError e14) {
            e = e14;
            m68303b();
            this.f63059b.getClass();
            AbstractC15131a.m52853b("Omicron", "onGetDataError " + e + ", Data is cleared");
            return null;
        }
    }

    /* renamed from: b */
    public final synchronized void m68303b() {
        File[] fileArrListFiles = this.f63058a.listFiles();
        if (fileArrListFiles != null) {
            for (File file : fileArrListFiles) {
                if (file != null) {
                    file.delete();
                }
            }
        }
    }

    /* renamed from: c */
    public final synchronized void m68304c(String str, C14838a c14838a) {
        FileOutputStream fileOutputStreamStartWrite;
        a aVar = new a(c14838a);
        AtomicFile atomicFile = new AtomicFile(m68305d(str));
        try {
            fileOutputStreamStartWrite = atomicFile.startWrite();
        } catch (IOException unused) {
            fileOutputStreamStartWrite = null;
        }
        if (fileOutputStreamStartWrite != null) {
            try {
                ObjectOutputStream objectOutputStream = new ObjectOutputStream(fileOutputStreamStartWrite);
                try {
                    objectOutputStream.writeObject(aVar);
                    atomicFile.finishWrite(fileOutputStreamStartWrite);
                    objectOutputStream.close();
                } catch (Throwable th2) {
                    try {
                        objectOutputStream.close();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                    throw th2;
                }
            } catch (IOException unused2) {
                atomicFile.failWrite(fileOutputStreamStartWrite);
            }
        }
    }

    /* renamed from: d */
    public final synchronized File m68305d(String str) {
        return new File(this.f63058a, Base64.encodeToString(str.getBytes(StandardCharsets.UTF_8), 3));
    }
}
