package zg0;

import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* renamed from: zg0.a */
/* loaded from: classes6.dex */
public final class C23408a implements Closeable {

    /* renamed from: o */
    public static final Pattern f69754o = Pattern.compile("[a-z0-9_-]{1,120}");

    /* renamed from: p */
    public static final OutputStream f69755p = new b();

    /* renamed from: a */
    public final File f69756a;

    /* renamed from: b */
    public final File f69757b;

    /* renamed from: c */
    public final File f69758c;

    /* renamed from: d */
    public final File f69759d;

    /* renamed from: i */
    public BufferedWriter f69764i;

    /* renamed from: k */
    public int f69766k;

    /* renamed from: h */
    public long f69763h = 0;

    /* renamed from: j */
    public final LinkedHashMap f69765j = new LinkedHashMap(0, 0.75f, true);

    /* renamed from: l */
    public long f69767l = 0;

    /* renamed from: m */
    public final ThreadPoolExecutor f69768m = new ThreadPoolExecutor(0, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue());

    /* renamed from: n */
    public final Callable f69769n = new a();

    /* renamed from: e */
    public final int f69760e = 1;

    /* renamed from: g */
    public final int f69762g = 1;

    /* renamed from: f */
    public long f69761f = 10311680;

    /* renamed from: zg0.a$a */
    public class a implements Callable {
        public a() {
        }

        @Override // java.util.concurrent.Callable
        public final Object call() {
            synchronized (C23408a.this) {
                try {
                    C23408a c23408a = C23408a.this;
                    if (c23408a.f69764i == null) {
                        return null;
                    }
                    while (c23408a.f69763h > c23408a.f69761f) {
                        c23408a.m74101c0((String) ((Map.Entry) c23408a.f69765j.entrySet().iterator().next()).getKey());
                    }
                    C23408a c23408a2 = C23408a.this;
                    int i11 = c23408a2.f69766k;
                    if (i11 >= 2000 && i11 >= c23408a2.f69765j.size()) {
                        C23408a.this.m74100U();
                        C23408a.this.f69766k = 0;
                    }
                    return null;
                } finally {
                }
            }
        }
    }

    /* renamed from: zg0.a$c */
    public final class c {

        /* renamed from: a */
        public final d f69771a;

        /* renamed from: b */
        public final boolean[] f69772b;

        /* renamed from: c */
        public boolean f69773c;

        /* renamed from: d */
        public boolean f69774d;

        /* renamed from: zg0.a$c$a */
        public class a extends FilterOutputStream {
            @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
            public final void close() throws IOException {
                try {
                    ((FilterOutputStream) this).out.close();
                } catch (IOException unused) {
                    c.this.f69773c = true;
                }
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Flushable
            public final void flush() throws IOException {
                try {
                    ((FilterOutputStream) this).out.flush();
                } catch (IOException unused) {
                    c.this.f69773c = true;
                }
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream
            public final void write(int i11) throws IOException {
                try {
                    ((FilterOutputStream) this).out.write(i11);
                } catch (IOException unused) {
                    c.this.f69773c = true;
                }
            }

            public a(FileOutputStream fileOutputStream) {
                super(fileOutputStream);
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream
            public final void write(byte[] bArr, int i11, int i12) throws IOException {
                try {
                    ((FilterOutputStream) this).out.write(bArr, i11, i12);
                } catch (IOException unused) {
                    c.this.f69773c = true;
                }
            }
        }

        /* renamed from: d */
        public final void m74106d() {
            if (this.f69774d) {
                return;
            }
            try {
                C23408a.this.m74095G(this, false);
            } catch (IOException unused) {
            }
        }

        /* renamed from: e */
        public final void m74107e() {
            if (this.f69773c) {
                C23408a.this.m74095G(this, false);
                C23408a.this.m74101c0(this.f69771a.f69777a);
            } else {
                C23408a.this.m74095G(this, true);
            }
            this.f69774d = true;
        }

        /* renamed from: f */
        public final OutputStream m74108f() {
            FileOutputStream fileOutputStream;
            a aVar;
            C23408a c23408a = C23408a.this;
            if (c23408a.f69762g <= 0) {
                throw new IllegalArgumentException("Expected index 0 to be greater than 0 and less than the maximum value count of " + C23408a.this.f69762g);
            }
            synchronized (c23408a) {
                try {
                    d dVar = this.f69771a;
                    if (dVar.f69780d != this) {
                        throw new IllegalStateException();
                    }
                    if (!dVar.f69779c) {
                        this.f69772b[0] = true;
                    }
                    File fileM74116h = dVar.m74116h(0);
                    try {
                        fileOutputStream = new FileOutputStream(fileM74116h);
                    } catch (FileNotFoundException unused) {
                        C23408a.this.f69756a.mkdirs();
                        try {
                            fileOutputStream = new FileOutputStream(fileM74116h);
                        } catch (FileNotFoundException unused2) {
                            return C23408a.f69755p;
                        }
                    }
                    aVar = new a(fileOutputStream);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return aVar;
        }

        public c(d dVar) {
            this.f69771a = dVar;
            this.f69772b = dVar.f69779c ? null : new boolean[C23408a.this.f69762g];
        }
    }

    /* renamed from: zg0.a$d */
    public final class d {

        /* renamed from: a */
        public final String f69777a;

        /* renamed from: b */
        public final long[] f69778b;

        /* renamed from: c */
        public boolean f69779c;

        /* renamed from: d */
        public c f69780d;

        /* renamed from: g */
        public final File m74115g(int i11) {
            return new File(C23408a.this.f69756a, this.f69777a + "." + i11);
        }

        /* renamed from: h */
        public final File m74116h(int i11) {
            return new File(C23408a.this.f69756a, this.f69777a + "." + i11 + ".tmp");
        }

        public d(String str) {
            this.f69777a = str;
            this.f69778b = new long[C23408a.this.f69762g];
        }
    }

    /* renamed from: zg0.a$e */
    public final class e implements Closeable {

        /* renamed from: a */
        public final InputStream[] f69782a;

        /* renamed from: a */
        public final InputStream m74117a() {
            return this.f69782a[0];
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws IOException {
            for (InputStream inputStream : this.f69782a) {
                Charset charset = AbstractC23411d.f69789a;
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (RuntimeException e11) {
                        throw e11;
                    } catch (Exception unused) {
                    }
                }
            }
        }

        public e(InputStream[] inputStreamArr) {
            this.f69782a = inputStreamArr;
        }
    }

    public C23408a(File file) {
        this.f69756a = file;
        this.f69757b = new File(file, "journal");
        this.f69758c = new File(file, "journal.tmp");
        this.f69759d = new File(file, "journal.bkp");
    }

    /* renamed from: t */
    public static C23408a m74093t(File file) throws IOException {
        File file2 = new File(file, "journal.bkp");
        if (file2.exists()) {
            File file3 = new File(file, "journal");
            if (file3.exists()) {
                file2.delete();
            } else if (!file2.renameTo(file3)) {
                throw new IOException();
            }
        }
        C23408a c23408a = new C23408a(file);
        if (c23408a.f69757b.exists()) {
            try {
                c23408a.m74098N();
                c23408a.m74097K();
                return c23408a;
            } catch (IOException e11) {
                System.out.println("DiskLruCache " + file + " is corrupt: " + e11.getMessage() + ", removing");
                c23408a.close();
                AbstractC23411d.m74121a(c23408a.f69756a);
            }
        }
        file.mkdirs();
        C23408a c23408a2 = new C23408a(file);
        c23408a2.m74100U();
        return c23408a2;
    }

    /* renamed from: E */
    public final synchronized void m74094E() {
        try {
            if (this.f69764i == null) {
                throw new IllegalStateException("cache is closed");
            }
            while (this.f69763h > this.f69761f) {
                m74101c0((String) ((Map.Entry) this.f69765j.entrySet().iterator().next()).getKey());
            }
            this.f69764i.flush();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: G */
    public final synchronized void m74095G(c cVar, boolean z11) {
        int i11;
        d dVar = cVar.f69771a;
        if (dVar.f69780d != cVar) {
            throw new IllegalStateException();
        }
        if (z11 && !dVar.f69779c) {
            for (int i12 = 0; i12 < this.f69762g; i12++) {
                if (!cVar.f69772b[i12]) {
                    C23408a.this.m74095G(cVar, false);
                    throw new IllegalStateException("Newly created entry didn't create value for index " + i12);
                }
                if (!dVar.m74116h(i12).exists()) {
                    C23408a.this.m74095G(cVar, false);
                    return;
                }
            }
        }
        for (int i13 = 0; i13 < this.f69762g; i13++) {
            File fileM74116h = dVar.m74116h(i13);
            if (z11) {
                if (fileM74116h.exists()) {
                    File fileM74115g = dVar.m74115g(i13);
                    fileM74116h.renameTo(fileM74115g);
                    long j11 = dVar.f69778b[i13];
                    long length = fileM74115g.length();
                    dVar.f69778b[i13] = length;
                    this.f69763h = (this.f69763h - j11) + length;
                }
            } else if (fileM74116h.exists() && !fileM74116h.delete()) {
                throw new IOException();
            }
        }
        this.f69766k++;
        dVar.f69780d = null;
        if (dVar.f69779c || z11) {
            dVar.f69779c = true;
            BufferedWriter bufferedWriter = this.f69764i;
            StringBuilder sb2 = new StringBuilder("CLEAN ");
            sb2.append(dVar.f69777a);
            StringBuilder sb3 = new StringBuilder();
            for (long j12 : dVar.f69778b) {
                sb3.append(' ');
                sb3.append(j12);
            }
            sb2.append(sb3.toString());
            sb2.append('\n');
            bufferedWriter.write(sb2.toString());
            if (z11) {
                this.f69767l++;
            }
        } else {
            this.f69765j.remove(dVar.f69777a);
            this.f69764i.write("REMOVE " + dVar.f69777a + '\n');
        }
        this.f69764i.flush();
        if (this.f69763h > this.f69761f || ((i11 = this.f69766k) >= 2000 && i11 >= this.f69765j.size())) {
            this.f69768m.submit(this.f69769n);
        }
    }

    /* renamed from: I */
    public final synchronized e m74096I(String str) {
        InputStream inputStream;
        if (this.f69764i == null) {
            throw new IllegalStateException("cache is closed");
        }
        if (!f69754o.matcher(str).matches()) {
            throw new IllegalArgumentException("keys must match regex [a-z0-9_-]{1,120}: \"" + str + "\"");
        }
        d dVar = (d) this.f69765j.get(str);
        if (dVar == null) {
            return null;
        }
        if (!dVar.f69779c) {
            return null;
        }
        InputStream[] inputStreamArr = new InputStream[this.f69762g];
        for (int i11 = 0; i11 < this.f69762g; i11++) {
            try {
                inputStreamArr[i11] = new FileInputStream(dVar.m74115g(i11));
            } catch (FileNotFoundException unused) {
                for (int i12 = 0; i12 < this.f69762g && (inputStream = inputStreamArr[i12]) != null; i12++) {
                    Charset charset = AbstractC23411d.f69789a;
                    try {
                        inputStream.close();
                    } catch (RuntimeException e11) {
                        throw e11;
                    } catch (Exception unused2) {
                    }
                }
                return null;
            }
        }
        this.f69766k++;
        this.f69764i.append((CharSequence) ("READ " + str + '\n'));
        int i13 = this.f69766k;
        if (i13 >= 2000 && i13 >= this.f69765j.size()) {
            this.f69768m.submit(this.f69769n);
        }
        return new e(inputStreamArr);
    }

    /* renamed from: K */
    public final void m74097K() throws IOException {
        File file = this.f69758c;
        if (file.exists() && !file.delete()) {
            throw new IOException();
        }
        Iterator it = this.f69765j.values().iterator();
        while (it.hasNext()) {
            d dVar = (d) it.next();
            int i11 = 0;
            if (dVar.f69780d == null) {
                while (i11 < this.f69762g) {
                    this.f69763h += dVar.f69778b[i11];
                    i11++;
                }
            } else {
                dVar.f69780d = null;
                while (i11 < this.f69762g) {
                    File fileM74115g = dVar.m74115g(i11);
                    if (fileM74115g.exists() && !fileM74115g.delete()) {
                        throw new IOException();
                    }
                    File fileM74116h = dVar.m74116h(i11);
                    if (fileM74116h.exists() && !fileM74116h.delete()) {
                        throw new IOException();
                    }
                    i11++;
                }
                it.remove();
            }
        }
    }

    /* renamed from: N */
    public final void m74098N() {
        C23410c c23410c = new C23410c(new FileInputStream(this.f69757b), AbstractC23411d.f69789a);
        try {
            String strM74120c = c23410c.m74120c();
            String strM74120c2 = c23410c.m74120c();
            String strM74120c3 = c23410c.m74120c();
            String strM74120c4 = c23410c.m74120c();
            String strM74120c5 = c23410c.m74120c();
            if (!"libcore.io.DiskLruCache".equals(strM74120c) || !"1".equals(strM74120c2) || !Integer.toString(this.f69760e).equals(strM74120c3) || !Integer.toString(this.f69762g).equals(strM74120c4) || !"".equals(strM74120c5)) {
                throw new IOException("unexpected journal header: [" + strM74120c + AVFSCacheConstants.COMMA_SEP + strM74120c2 + AVFSCacheConstants.COMMA_SEP + strM74120c4 + AVFSCacheConstants.COMMA_SEP + strM74120c5 + "]");
            }
            int i11 = 0;
            while (true) {
                try {
                    m74099S(c23410c.m74120c());
                    i11++;
                } catch (EOFException unused) {
                    this.f69766k = i11 - this.f69765j.size();
                    if (c23410c.m74119b()) {
                        m74100U();
                    } else {
                        this.f69764i = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f69757b, true), AbstractC23411d.f69789a));
                    }
                    try {
                        c23410c.close();
                        return;
                    } catch (RuntimeException e11) {
                        throw e11;
                    } catch (Exception unused2) {
                        return;
                    }
                }
            }
        } catch (Throwable th2) {
            try {
                c23410c.close();
            } catch (RuntimeException e12) {
                throw e12;
            } catch (Exception unused3) {
            }
            throw th2;
        }
    }

    /* renamed from: S */
    public final void m74099S(String str) throws IOException {
        String strSubstring;
        int iIndexOf = str.indexOf(32);
        if (iIndexOf == -1) {
            throw new IOException("unexpected journal line: ".concat(str));
        }
        int i11 = iIndexOf + 1;
        int iIndexOf2 = str.indexOf(32, i11);
        if (iIndexOf2 == -1) {
            strSubstring = str.substring(i11);
            if (iIndexOf == 6 && str.startsWith("REMOVE")) {
                this.f69765j.remove(strSubstring);
                return;
            }
        } else {
            strSubstring = str.substring(i11, iIndexOf2);
        }
        d dVar = (d) this.f69765j.get(strSubstring);
        if (dVar == null) {
            dVar = new d(strSubstring);
            this.f69765j.put(strSubstring, dVar);
        }
        if (iIndexOf2 == -1 || iIndexOf != 5 || !str.startsWith("CLEAN")) {
            if (iIndexOf2 == -1 && iIndexOf == 5 && str.startsWith("DIRTY")) {
                dVar.f69780d = new c(dVar);
                return;
            } else {
                if (iIndexOf2 != -1 || iIndexOf != 4 || !str.startsWith("READ")) {
                    throw new IOException("unexpected journal line: ".concat(str));
                }
                return;
            }
        }
        String[] strArrSplit = str.substring(iIndexOf2 + 1).split(" ");
        dVar.f69779c = true;
        dVar.f69780d = null;
        if (strArrSplit.length != C23408a.this.f69762g) {
            throw new IOException("unexpected journal line: " + Arrays.toString(strArrSplit));
        }
        for (int i12 = 0; i12 < strArrSplit.length; i12++) {
            try {
                dVar.f69778b[i12] = Long.parseLong(strArrSplit[i12]);
            } catch (NumberFormatException unused) {
                throw new IOException("unexpected journal line: " + Arrays.toString(strArrSplit));
            }
        }
    }

    /* renamed from: U */
    public final synchronized void m74100U() {
        try {
            BufferedWriter bufferedWriter = this.f69764i;
            if (bufferedWriter != null) {
                bufferedWriter.close();
            }
            BufferedWriter bufferedWriter2 = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f69758c), AbstractC23411d.f69789a));
            try {
                bufferedWriter2.write("libcore.io.DiskLruCache");
                bufferedWriter2.write("\n");
                bufferedWriter2.write("1");
                bufferedWriter2.write("\n");
                bufferedWriter2.write(Integer.toString(this.f69760e));
                bufferedWriter2.write("\n");
                bufferedWriter2.write(Integer.toString(this.f69762g));
                bufferedWriter2.write("\n");
                bufferedWriter2.write("\n");
                for (d dVar : this.f69765j.values()) {
                    if (dVar.f69780d != null) {
                        bufferedWriter2.write("DIRTY " + dVar.f69777a + '\n');
                    } else {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("CLEAN ");
                        sb2.append(dVar.f69777a);
                        StringBuilder sb3 = new StringBuilder();
                        for (long j11 : dVar.f69778b) {
                            sb3.append(' ');
                            sb3.append(j11);
                        }
                        sb2.append(sb3.toString());
                        sb2.append('\n');
                        bufferedWriter2.write(sb2.toString());
                    }
                }
                bufferedWriter2.close();
                if (this.f69757b.exists()) {
                    File file = this.f69757b;
                    File file2 = this.f69759d;
                    if (file2.exists() && !file2.delete()) {
                        throw new IOException();
                    }
                    if (!file.renameTo(file2)) {
                        throw new IOException();
                    }
                }
                if (!this.f69758c.renameTo(this.f69757b)) {
                    throw new IOException();
                }
                this.f69759d.delete();
                this.f69764i = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f69757b, true), AbstractC23411d.f69789a));
            } catch (Throwable th2) {
                bufferedWriter2.close();
                throw th2;
            }
        } catch (Throwable th3) {
            throw th3;
        }
    }

    /* renamed from: c0 */
    public final synchronized boolean m74101c0(String str) {
        try {
            if (this.f69764i == null) {
                throw new IllegalStateException("cache is closed");
            }
            if (!f69754o.matcher(str).matches()) {
                throw new IllegalArgumentException("keys must match regex [a-z0-9_-]{1,120}: \"" + str + "\"");
            }
            d dVar = (d) this.f69765j.get(str);
            if (dVar != null && dVar.f69780d == null) {
                for (int i11 = 0; i11 < this.f69762g; i11++) {
                    File fileM74115g = dVar.m74115g(i11);
                    if (fileM74115g.exists() && !fileM74115g.delete()) {
                        throw new IOException("failed to delete " + fileM74115g);
                    }
                    long j11 = this.f69763h;
                    long[] jArr = dVar.f69778b;
                    this.f69763h = j11 - jArr[i11];
                    jArr[i11] = 0;
                }
                this.f69766k++;
                this.f69764i.append((CharSequence) ("REMOVE " + str + '\n'));
                this.f69765j.remove(str);
                int i12 = this.f69766k;
                if (i12 >= 2000 && i12 >= this.f69765j.size()) {
                    this.f69768m.submit(this.f69769n);
                }
                return true;
            }
            return false;
        } finally {
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        try {
            if (this.f69764i == null) {
                return;
            }
            Iterator it = new ArrayList(this.f69765j.values()).iterator();
            while (it.hasNext()) {
                c cVar = ((d) it.next()).f69780d;
                if (cVar != null) {
                    C23408a.this.m74095G(cVar, false);
                }
            }
            while (this.f69763h > this.f69761f) {
                m74101c0((String) ((Map.Entry) this.f69765j.entrySet().iterator().next()).getKey());
            }
            this.f69764i.close();
            this.f69764i = null;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: s */
    public final c m74102s(String str) {
        synchronized (this) {
            try {
                if (this.f69764i == null) {
                    throw new IllegalStateException("cache is closed");
                }
                if (!f69754o.matcher(str).matches()) {
                    throw new IllegalArgumentException("keys must match regex [a-z0-9_-]{1,120}: \"" + str + "\"");
                }
                d dVar = (d) this.f69765j.get(str);
                if (dVar == null) {
                    dVar = new d(str);
                    this.f69765j.put(str, dVar);
                } else if (dVar.f69780d != null) {
                    return null;
                }
                c cVar = new c(dVar);
                dVar.f69780d = cVar;
                this.f69764i.write("DIRTY " + str + '\n');
                this.f69764i.flush();
                return cVar;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: zg0.a$b */
    public class b extends OutputStream {
        @Override // java.io.OutputStream
        public final void write(int i11) {
        }
    }
}
