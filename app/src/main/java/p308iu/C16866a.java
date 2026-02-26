package p308iu;

import com.adjust.sdk.Constants;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import java.io.BufferedInputStream;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Reader;
import java.io.StringWriter;
import java.io.Writer;
import java.lang.reflect.Array;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* renamed from: iu.a */
/* loaded from: classes.dex */
public final class C16866a implements Closeable {

    /* renamed from: n */
    public static final Charset f49268n = Charset.forName(Constants.ENCODING);

    /* renamed from: a */
    public final File f49269a;

    /* renamed from: b */
    public final File f49270b;

    /* renamed from: c */
    public final File f49271c;

    /* renamed from: d */
    public final int f49272d;

    /* renamed from: e */
    public final long f49273e;

    /* renamed from: f */
    public final int f49274f;

    /* renamed from: h */
    public Writer f49276h;

    /* renamed from: j */
    public int f49278j;

    /* renamed from: g */
    public long f49275g = 0;

    /* renamed from: i */
    public final LinkedHashMap f49277i = new LinkedHashMap(0, 0.75f, true);

    /* renamed from: k */
    public long f49279k = 0;

    /* renamed from: l */
    public final ExecutorService f49280l = new ThreadPoolExecutor(0, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue());

    /* renamed from: m */
    public final Callable f49281m = new a();

    /* renamed from: iu.a$a */
    public class a implements Callable {
        public a() {
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() {
            synchronized (C16866a.this) {
                try {
                    if (C16866a.this.f49276h == null) {
                        return null;
                    }
                    C16866a.this.m55828D0();
                    if (C16866a.this.m55834d0()) {
                        C16866a.this.m55840w0();
                        C16866a.this.f49278j = 0;
                    }
                    return null;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* renamed from: iu.a$b */
    public final class b {

        /* renamed from: a */
        public final c f49283a;

        /* renamed from: b */
        public boolean f49284b;

        /* renamed from: iu.a$b$a */
        public class a extends FilterOutputStream {
            @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
            public void close() throws IOException {
                try {
                    ((FilterOutputStream) this).out.close();
                } catch (IOException unused) {
                    b.this.f49284b = true;
                }
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Flushable
            public void flush() throws IOException {
                try {
                    ((FilterOutputStream) this).out.flush();
                } catch (IOException unused) {
                    b.this.f49284b = true;
                }
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream
            public void write(int i11) throws IOException {
                try {
                    ((FilterOutputStream) this).out.write(i11);
                } catch (IOException unused) {
                    b.this.f49284b = true;
                }
            }

            public a(OutputStream outputStream) {
                super(outputStream);
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream
            public void write(byte[] bArr, int i11, int i12) throws IOException {
                try {
                    ((FilterOutputStream) this).out.write(bArr, i11, i12);
                } catch (IOException unused) {
                    b.this.f49284b = true;
                }
            }
        }

        /* renamed from: c */
        public void m55845c() {
            C16866a.this.m55837t(this, false);
        }

        /* renamed from: d */
        public void m55846d() {
            if (!this.f49284b) {
                C16866a.this.m55837t(this, true);
            } else {
                C16866a.this.m55837t(this, false);
                C16866a.this.m55841x0(this.f49283a.f49287a);
            }
        }

        /* renamed from: e */
        public OutputStream m55847e(int i11) {
            a aVar;
            synchronized (C16866a.this) {
                try {
                    if (this.f49283a.f49290d != this) {
                        throw new IllegalStateException();
                    }
                    aVar = new a(new FileOutputStream(this.f49283a.m55859k(i11)));
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return aVar;
        }

        /* renamed from: f */
        public void m55848f(int i11, String str) throws Throwable {
            OutputStreamWriter outputStreamWriter;
            OutputStreamWriter outputStreamWriter2 = null;
            try {
                outputStreamWriter = new OutputStreamWriter(m55847e(i11), C16866a.f49268n);
            } catch (Throwable th2) {
                th = th2;
            }
            try {
                outputStreamWriter.write(str);
                C16866a.m55826s(outputStreamWriter);
            } catch (Throwable th3) {
                th = th3;
                outputStreamWriter2 = outputStreamWriter;
                C16866a.m55826s(outputStreamWriter2);
                throw th;
            }
        }

        public b(c cVar) {
            this.f49283a = cVar;
        }
    }

    /* renamed from: iu.a$c */
    public final class c {

        /* renamed from: a */
        public final String f49287a;

        /* renamed from: b */
        public final long[] f49288b;

        /* renamed from: c */
        public boolean f49289c;

        /* renamed from: d */
        public b f49290d;

        /* renamed from: e */
        public long f49291e;

        /* renamed from: j */
        public File m55858j(int i11) {
            return new File(C16866a.this.f49269a, this.f49287a + "." + i11);
        }

        /* renamed from: k */
        public File m55859k(int i11) {
            return new File(C16866a.this.f49269a, this.f49287a + "." + i11 + ".tmp");
        }

        /* renamed from: l */
        public String m55860l() {
            StringBuilder sb2 = new StringBuilder();
            for (long j11 : this.f49288b) {
                sb2.append(' ');
                sb2.append(j11);
            }
            return sb2.toString();
        }

        /* renamed from: m */
        public final IOException m55861m(String[] strArr) throws IOException {
            throw new IOException("unexpected journal line: " + Arrays.toString(strArr));
        }

        /* renamed from: n */
        public final void m55862n(String[] strArr) throws IOException {
            if (strArr.length != C16866a.this.f49274f) {
                throw m55861m(strArr);
            }
            for (int i11 = 0; i11 < strArr.length; i11++) {
                try {
                    this.f49288b[i11] = Long.parseLong(strArr[i11]);
                } catch (NumberFormatException unused) {
                    throw m55861m(strArr);
                }
            }
        }

        public c(String str) {
            this.f49287a = str;
            this.f49288b = new long[C16866a.this.f49274f];
        }
    }

    /* renamed from: iu.a$d */
    public final class d implements Closeable {

        /* renamed from: a */
        public final String f49293a;

        /* renamed from: b */
        public final long f49294b;

        /* renamed from: c */
        public final InputStream[] f49295c;

        /* renamed from: a */
        public InputStream m55863a(int i11) {
            return this.f49295c[i11];
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            for (InputStream inputStream : this.f49295c) {
                C16866a.m55826s(inputStream);
            }
        }

        public String getString(int i11) {
            return C16866a.m55816c0(m55863a(i11));
        }

        public d(String str, long j11, InputStream[] inputStreamArr) {
            this.f49293a = str;
            this.f49294b = j11;
            this.f49295c = inputStreamArr;
        }
    }

    public C16866a(File file, int i11, int i12, long j11) {
        this.f49269a = file;
        this.f49272d = i11;
        this.f49270b = new File(file, "journal");
        this.f49271c = new File(file, "journal.tmp");
        this.f49274f = i12;
        this.f49273e = j11;
    }

    /* renamed from: E */
    public static Object[] m55810E(Object[] objArr, int i11, int i12) {
        int length = objArr.length;
        if (i11 > i12) {
            throw new IllegalArgumentException();
        }
        if (i11 < 0 || i11 > length) {
            throw new ArrayIndexOutOfBoundsException();
        }
        int i13 = i12 - i11;
        int iMin = Math.min(i13, length - i11);
        Object[] objArr2 = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), i13);
        System.arraycopy(objArr, i11, objArr2, 0, iMin);
        return objArr2;
    }

    /* renamed from: I */
    public static void m55811I(File file) throws IOException {
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            throw new IllegalArgumentException("not a directory: " + file);
        }
        for (File file2 : fileArrListFiles) {
            if (file2.isDirectory()) {
                m55811I(file2);
            }
            if (!file2.delete()) {
                throw new IOException("failed to delete file: " + file2);
            }
        }
    }

    /* renamed from: K */
    public static void m55812K(File file) throws IOException {
        if (file.exists() && !file.delete()) {
            throw new IOException();
        }
    }

    /* renamed from: c0 */
    public static String m55816c0(InputStream inputStream) {
        return m55827s0(new InputStreamReader(inputStream, f49268n));
    }

    /* renamed from: i0 */
    public static C16866a m55821i0(File file, int i11, int i12, long j11) throws IOException {
        if (j11 <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        if (i12 <= 0) {
            throw new IllegalArgumentException("valueCount <= 0");
        }
        C16866a c16866a = new C16866a(file, i11, i12, j11);
        if (c16866a.f49270b.exists()) {
            try {
                c16866a.m55838t0();
                c16866a.m55836q0();
                c16866a.f49276h = new BufferedWriter(new FileWriter(c16866a.f49270b, true), 8192);
                return c16866a;
            } catch (IOException unused) {
                c16866a.m55830G();
            }
        }
        file.mkdirs();
        C16866a c16866a2 = new C16866a(file, i11, i12, j11);
        c16866a2.m55840w0();
        return c16866a2;
    }

    /* renamed from: r0 */
    public static String m55825r0(InputStream inputStream) throws IOException {
        StringBuilder sb2 = new StringBuilder(80);
        while (true) {
            int i11 = inputStream.read();
            if (i11 == -1) {
                throw new EOFException();
            }
            if (i11 == 10) {
                int length = sb2.length();
                if (length > 0) {
                    int i12 = length - 1;
                    if (sb2.charAt(i12) == '\r') {
                        sb2.setLength(i12);
                    }
                }
                return sb2.toString();
            }
            sb2.append((char) i11);
        }
    }

    /* renamed from: s */
    public static void m55826s(Closeable closeable) throws IOException {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e11) {
                throw e11;
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: s0 */
    public static String m55827s0(Reader reader) throws IOException {
        try {
            StringWriter stringWriter = new StringWriter();
            char[] cArr = new char[1024];
            while (true) {
                int i11 = reader.read(cArr);
                if (i11 == -1) {
                    String string = stringWriter.toString();
                    reader.close();
                    return string;
                }
                stringWriter.write(cArr, 0, i11);
            }
        } catch (Throwable th2) {
            reader.close();
            throw th2;
        }
    }

    /* renamed from: D0 */
    public final void m55828D0() {
        while (this.f49275g > this.f49273e) {
            m55841x0((String) ((Map.Entry) this.f49277i.entrySet().iterator().next()).getKey());
        }
    }

    /* renamed from: F0 */
    public final void m55829F0(String str) {
        if (str.contains(" ") || str.contains("\n") || str.contains("\r")) {
            throw new IllegalArgumentException("keys must not contain spaces or newlines: \"" + str + "\"");
        }
    }

    /* renamed from: G */
    public void m55830G() throws IOException {
        close();
        m55811I(this.f49269a);
    }

    /* renamed from: N */
    public b m55831N(String str) {
        return m55832S(str, -1L);
    }

    /* renamed from: S */
    public final synchronized b m55832S(String str, long j11) {
        m55835n();
        m55829F0(str);
        c cVar = (c) this.f49277i.get(str);
        if (j11 != -1 && (cVar == null || cVar.f49291e != j11)) {
            return null;
        }
        if (cVar == null) {
            cVar = new c(str);
            this.f49277i.put(str, cVar);
        } else if (cVar.f49290d != null) {
            return null;
        }
        b bVar = new b(cVar);
        cVar.f49290d = bVar;
        this.f49276h.write("DIRTY " + str + '\n');
        this.f49276h.flush();
        return bVar;
    }

    /* renamed from: U */
    public synchronized d m55833U(String str) throws Throwable {
        Throwable th2;
        try {
            try {
                m55835n();
                m55829F0(str);
                c cVar = (c) this.f49277i.get(str);
                if (cVar == null) {
                    return null;
                }
                if (!cVar.f49289c) {
                    return null;
                }
                InputStream[] inputStreamArr = new InputStream[this.f49274f];
                for (int i11 = 0; i11 < this.f49274f; i11++) {
                    try {
                        try {
                            inputStreamArr[i11] = new FileInputStream(cVar.m55858j(i11));
                        } catch (Throwable th3) {
                            th2 = th3;
                            throw th2;
                        }
                    } catch (FileNotFoundException unused) {
                        return null;
                    }
                }
                this.f49278j++;
                this.f49276h.append((CharSequence) ("READ " + str + '\n'));
                if (m55834d0()) {
                    this.f49280l.submit(this.f49281m);
                }
                return new d(str, cVar.f49291e, inputStreamArr);
            } catch (Throwable th4) {
                th = th4;
                th2 = th;
                throw th2;
            }
        } catch (Throwable th5) {
            th = th5;
            th2 = th;
            throw th2;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        try {
            if (this.f49276h == null) {
                return;
            }
            Iterator it = new ArrayList(this.f49277i.values()).iterator();
            while (it.hasNext()) {
                c cVar = (c) it.next();
                if (cVar.f49290d != null) {
                    cVar.f49290d.m55845c();
                }
            }
            m55828D0();
            this.f49276h.close();
            this.f49276h = null;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: d0 */
    public final boolean m55834d0() {
        int i11 = this.f49278j;
        return i11 >= 2000 && i11 >= this.f49277i.size();
    }

    /* renamed from: n */
    public final void m55835n() {
        if (this.f49276h == null) {
            throw new IllegalStateException("cache is closed");
        }
    }

    /* renamed from: q0 */
    public final void m55836q0() throws IOException {
        m55812K(this.f49271c);
        Iterator it = this.f49277i.values().iterator();
        while (it.hasNext()) {
            c cVar = (c) it.next();
            int i11 = 0;
            if (cVar.f49290d == null) {
                while (i11 < this.f49274f) {
                    this.f49275g += cVar.f49288b[i11];
                    i11++;
                }
            } else {
                cVar.f49290d = null;
                while (i11 < this.f49274f) {
                    m55812K(cVar.m55858j(i11));
                    m55812K(cVar.m55859k(i11));
                    i11++;
                }
                it.remove();
            }
        }
    }

    /* renamed from: t */
    public final synchronized void m55837t(b bVar, boolean z11) {
        try {
            c cVar = bVar.f49283a;
            if (cVar.f49290d != bVar) {
                throw new IllegalStateException();
            }
            if (z11 && !cVar.f49289c) {
                for (int i11 = 0; i11 < this.f49274f; i11++) {
                    if (!cVar.m55859k(i11).exists()) {
                        bVar.m55845c();
                        throw new IllegalStateException("edit didn't create file " + i11);
                    }
                }
            }
            for (int i12 = 0; i12 < this.f49274f; i12++) {
                File fileM55859k = cVar.m55859k(i12);
                if (!z11) {
                    m55812K(fileM55859k);
                } else if (fileM55859k.exists()) {
                    File fileM55858j = cVar.m55858j(i12);
                    fileM55859k.renameTo(fileM55858j);
                    long j11 = cVar.f49288b[i12];
                    long length = fileM55858j.length();
                    cVar.f49288b[i12] = length;
                    this.f49275g = (this.f49275g - j11) + length;
                }
            }
            this.f49278j++;
            cVar.f49290d = null;
            if (cVar.f49289c || z11) {
                cVar.f49289c = true;
                this.f49276h.write("CLEAN " + cVar.f49287a + cVar.m55860l() + '\n');
                if (z11) {
                    long j12 = this.f49279k;
                    this.f49279k = 1 + j12;
                    cVar.f49291e = j12;
                }
            } else {
                this.f49277i.remove(cVar.f49287a);
                this.f49276h.write("REMOVE " + cVar.f49287a + '\n');
            }
            if (this.f49275g > this.f49273e || m55834d0()) {
                this.f49280l.submit(this.f49281m);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: t0 */
    public final void m55838t0() throws IOException {
        BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(this.f49270b), 8192);
        try {
            String strM55825r0 = m55825r0(bufferedInputStream);
            String strM55825r02 = m55825r0(bufferedInputStream);
            String strM55825r03 = m55825r0(bufferedInputStream);
            String strM55825r04 = m55825r0(bufferedInputStream);
            String strM55825r05 = m55825r0(bufferedInputStream);
            if (!"libcore.io.DiskLruCache".equals(strM55825r0) || !"1".equals(strM55825r02) || !Integer.toString(this.f49272d).equals(strM55825r03) || !Integer.toString(this.f49274f).equals(strM55825r04) || !"".equals(strM55825r05)) {
                throw new IOException("unexpected journal header: [" + strM55825r0 + AVFSCacheConstants.COMMA_SEP + strM55825r02 + AVFSCacheConstants.COMMA_SEP + strM55825r04 + AVFSCacheConstants.COMMA_SEP + strM55825r05 + "]");
            }
            while (true) {
                try {
                    m55839v0(m55825r0(bufferedInputStream));
                } catch (EOFException unused) {
                    return;
                }
            }
        } finally {
            m55826s(bufferedInputStream);
        }
    }

    /* renamed from: v0 */
    public final void m55839v0(String str) throws IOException {
        String[] strArrSplit = str.split(" ");
        if (strArrSplit.length < 2) {
            throw new IOException("unexpected journal line: " + str);
        }
        String str2 = strArrSplit[1];
        if (strArrSplit[0].equals("REMOVE") && strArrSplit.length == 2) {
            this.f49277i.remove(str2);
            return;
        }
        c cVar = (c) this.f49277i.get(str2);
        if (cVar == null) {
            cVar = new c(str2);
            this.f49277i.put(str2, cVar);
        }
        if (strArrSplit[0].equals("CLEAN") && strArrSplit.length == this.f49274f + 2) {
            cVar.f49289c = true;
            cVar.f49290d = null;
            cVar.m55862n((String[]) m55810E(strArrSplit, 2, strArrSplit.length));
        } else if (strArrSplit[0].equals("DIRTY") && strArrSplit.length == 2) {
            cVar.f49290d = new b(cVar);
        } else {
            if (strArrSplit[0].equals("READ") && strArrSplit.length == 2) {
                return;
            }
            throw new IOException("unexpected journal line: " + str);
        }
    }

    /* renamed from: w0 */
    public final synchronized void m55840w0() {
        try {
            Writer writer = this.f49276h;
            if (writer != null) {
                writer.close();
            }
            BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(this.f49271c), 8192);
            bufferedWriter.write("libcore.io.DiskLruCache");
            bufferedWriter.write("\n");
            bufferedWriter.write("1");
            bufferedWriter.write("\n");
            bufferedWriter.write(Integer.toString(this.f49272d));
            bufferedWriter.write("\n");
            bufferedWriter.write(Integer.toString(this.f49274f));
            bufferedWriter.write("\n");
            bufferedWriter.write("\n");
            for (c cVar : this.f49277i.values()) {
                if (cVar.f49290d != null) {
                    bufferedWriter.write("DIRTY " + cVar.f49287a + '\n');
                } else {
                    bufferedWriter.write("CLEAN " + cVar.f49287a + cVar.m55860l() + '\n');
                }
            }
            bufferedWriter.close();
            this.f49271c.renameTo(this.f49270b);
            this.f49276h = new BufferedWriter(new FileWriter(this.f49270b, true), 8192);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: x0 */
    public synchronized boolean m55841x0(String str) {
        try {
            m55835n();
            m55829F0(str);
            c cVar = (c) this.f49277i.get(str);
            if (cVar != null && cVar.f49290d == null) {
                for (int i11 = 0; i11 < this.f49274f; i11++) {
                    File fileM55858j = cVar.m55858j(i11);
                    if (!fileM55858j.delete()) {
                        throw new IOException("failed to delete " + fileM55858j);
                    }
                    this.f49275g -= cVar.f49288b[i11];
                    cVar.f49288b[i11] = 0;
                }
                this.f49278j++;
                this.f49276h.append((CharSequence) ("REMOVE " + str + '\n'));
                this.f49277i.remove(str);
                if (m55834d0()) {
                    this.f49280l.submit(this.f49281m);
                }
                return true;
            }
            return false;
        } finally {
        }
    }
}
