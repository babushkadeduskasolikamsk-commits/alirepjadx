package cv;

import android.os.Build;
import android.os.StrictMode;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* renamed from: cv.a */
/* loaded from: classes.dex */
public final class C13845a implements Closeable {

    /* renamed from: a */
    public final File f41146a;

    /* renamed from: b */
    public final File f41147b;

    /* renamed from: c */
    public final File f41148c;

    /* renamed from: d */
    public final File f41149d;

    /* renamed from: e */
    public final int f41150e;

    /* renamed from: f */
    public long f41151f;

    /* renamed from: g */
    public final int f41152g;

    /* renamed from: i */
    public Writer f41154i;

    /* renamed from: k */
    public int f41156k;

    /* renamed from: h */
    public long f41153h = 0;

    /* renamed from: j */
    public final LinkedHashMap f41155j = new LinkedHashMap(0, 0.75f, true);

    /* renamed from: l */
    public long f41157l = 0;

    /* renamed from: m */
    public final ThreadPoolExecutor f41158m = new ThreadPoolExecutor(0, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue(), new b(null));

    /* renamed from: n */
    public final Callable f41159n = new a();

    /* renamed from: cv.a$a */
    public class a implements Callable {
        public a() {
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() {
            synchronized (C13845a.this) {
                try {
                    if (C13845a.this.f41154i == null) {
                        return null;
                    }
                    C13845a.this.m49104s0();
                    if (C13845a.this.m49095N()) {
                        C13845a.this.m49099i0();
                        C13845a.this.f41156k = 0;
                    }
                    return null;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* renamed from: cv.a$b */
    public static final class b implements ThreadFactory {
        public b() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public synchronized Thread newThread(Runnable runnable) {
            Thread thread;
            thread = new Thread(runnable, "glide-disk-lru-cache-thread");
            thread.setPriority(1);
            return thread;
        }

        public /* synthetic */ b(a aVar) {
            this();
        }
    }

    /* renamed from: cv.a$c */
    public final class c {

        /* renamed from: a */
        public final d f41161a;

        /* renamed from: b */
        public final boolean[] f41162b;

        /* renamed from: c */
        public boolean f41163c;

        public /* synthetic */ c(C13845a c13845a, d dVar, a aVar) {
            this(dVar);
        }

        /* renamed from: a */
        public void m49108a() {
            C13845a.this.m49101n(this, false);
        }

        /* renamed from: b */
        public void m49109b() {
            if (this.f41163c) {
                return;
            }
            try {
                m49108a();
            } catch (IOException unused) {
            }
        }

        /* renamed from: e */
        public void m49110e() {
            C13845a.this.m49101n(this, true);
            this.f41163c = true;
        }

        /* renamed from: f */
        public File m49111f(int i11) {
            File fileM49122k;
            synchronized (C13845a.this) {
                try {
                    if (this.f41161a.f41170f != this) {
                        throw new IllegalStateException();
                    }
                    if (!this.f41161a.f41169e) {
                        this.f41162b[i11] = true;
                    }
                    fileM49122k = this.f41161a.m49122k(i11);
                    C13845a.this.f41146a.mkdirs();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return fileM49122k;
        }

        public c(d dVar) {
            this.f41161a = dVar;
            this.f41162b = dVar.f41169e ? null : new boolean[C13845a.this.f41152g];
        }
    }

    /* renamed from: cv.a$d */
    public final class d {

        /* renamed from: a */
        public final String f41165a;

        /* renamed from: b */
        public final long[] f41166b;

        /* renamed from: c */
        public File[] f41167c;

        /* renamed from: d */
        public File[] f41168d;

        /* renamed from: e */
        public boolean f41169e;

        /* renamed from: f */
        public c f41170f;

        /* renamed from: g */
        public long f41171g;

        public /* synthetic */ d(C13845a c13845a, String str, a aVar) {
            this(str);
        }

        /* renamed from: j */
        public File m49121j(int i11) {
            return this.f41167c[i11];
        }

        /* renamed from: k */
        public File m49122k(int i11) {
            return this.f41168d[i11];
        }

        /* renamed from: l */
        public String m49123l() {
            StringBuilder sb2 = new StringBuilder();
            for (long j11 : this.f41166b) {
                sb2.append(' ');
                sb2.append(j11);
            }
            return sb2.toString();
        }

        /* renamed from: m */
        public final IOException m49124m(String[] strArr) throws IOException {
            throw new IOException("unexpected journal line: " + Arrays.toString(strArr));
        }

        /* renamed from: n */
        public final void m49125n(String[] strArr) throws IOException {
            if (strArr.length != C13845a.this.f41152g) {
                throw m49124m(strArr);
            }
            for (int i11 = 0; i11 < strArr.length; i11++) {
                try {
                    this.f41166b[i11] = Long.parseLong(strArr[i11]);
                } catch (NumberFormatException unused) {
                    throw m49124m(strArr);
                }
            }
        }

        public d(String str) {
            this.f41165a = str;
            this.f41166b = new long[C13845a.this.f41152g];
            this.f41167c = new File[C13845a.this.f41152g];
            this.f41168d = new File[C13845a.this.f41152g];
            StringBuilder sb2 = new StringBuilder(str);
            sb2.append('.');
            int length = sb2.length();
            for (int i11 = 0; i11 < C13845a.this.f41152g; i11++) {
                sb2.append(i11);
                this.f41167c[i11] = new File(C13845a.this.f41146a, sb2.toString());
                sb2.append(".tmp");
                this.f41168d[i11] = new File(C13845a.this.f41146a, sb2.toString());
                sb2.setLength(length);
            }
        }
    }

    /* renamed from: cv.a$e */
    public final class e {

        /* renamed from: a */
        public final String f41173a;

        /* renamed from: b */
        public final long f41174b;

        /* renamed from: c */
        public final long[] f41175c;

        /* renamed from: d */
        public final File[] f41176d;

        public /* synthetic */ e(C13845a c13845a, String str, long j11, File[] fileArr, long[] jArr, a aVar) {
            this(str, j11, fileArr, jArr);
        }

        /* renamed from: a */
        public File m49126a(int i11) {
            return this.f41176d[i11];
        }

        public e(String str, long j11, File[] fileArr, long[] jArr) {
            this.f41173a = str;
            this.f41174b = j11;
            this.f41176d = fileArr;
            this.f41175c = jArr;
        }
    }

    public C13845a(File file, int i11, int i12, long j11) {
        this.f41146a = file;
        this.f41150e = i11;
        this.f41147b = new File(file, "journal");
        this.f41148c = new File(file, "journal.tmp");
        this.f41149d = new File(file, "journal.bkp");
        this.f41152g = i12;
        this.f41151f = j11;
    }

    /* renamed from: I */
    public static void m49079I(Writer writer) throws IOException {
        if (Build.VERSION.SDK_INT < 26) {
            writer.flush();
            return;
        }
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitUnbufferedIo().build());
        try {
            writer.flush();
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    /* renamed from: S */
    public static C13845a m49080S(File file, int i11, int i12, long j11) throws IOException {
        if (j11 <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        if (i12 <= 0) {
            throw new IllegalArgumentException("valueCount <= 0");
        }
        File file2 = new File(file, "journal.bkp");
        if (file2.exists()) {
            File file3 = new File(file, "journal");
            if (file3.exists()) {
                file2.delete();
            } else {
                m49090r0(file2, file3, false);
            }
        }
        C13845a c13845a = new C13845a(file, i11, i12, j11);
        if (c13845a.f41147b.exists()) {
            try {
                c13845a.m49097c0();
                c13845a.m49096U();
                return c13845a;
            } catch (IOException e11) {
                System.out.println("DiskLruCache " + file + " is corrupt: " + e11.getMessage() + ", removing");
                c13845a.m49103s();
            }
        }
        file.mkdirs();
        C13845a c13845a2 = new C13845a(file, i11, i12, j11);
        c13845a2.m49099i0();
        return c13845a2;
    }

    /* renamed from: m */
    public static void m49089m(Writer writer) throws IOException {
        if (Build.VERSION.SDK_INT < 26) {
            writer.close();
            return;
        }
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitUnbufferedIo().build());
        try {
            writer.close();
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    /* renamed from: r0 */
    public static void m49090r0(File file, File file2, boolean z11) throws IOException {
        if (z11) {
            m49091t(file2);
        }
        if (!file.renameTo(file2)) {
            throw new IOException();
        }
    }

    /* renamed from: t */
    public static void m49091t(File file) throws IOException {
        if (file.exists() && !file.delete()) {
            throw new IOException();
        }
    }

    /* renamed from: E */
    public c m49092E(String str) {
        return m49093G(str, -1L);
    }

    /* renamed from: G */
    public final synchronized c m49093G(String str, long j11) {
        m49100k();
        d dVar = (d) this.f41155j.get(str);
        a aVar = null;
        if (j11 != -1 && (dVar == null || dVar.f41171g != j11)) {
            return null;
        }
        if (dVar == null) {
            dVar = new d(this, str, aVar);
            this.f41155j.put(str, dVar);
        } else if (dVar.f41170f != null) {
            return null;
        }
        c cVar = new c(this, dVar, aVar);
        dVar.f41170f = cVar;
        this.f41154i.append((CharSequence) "DIRTY");
        this.f41154i.append(' ');
        this.f41154i.append((CharSequence) str);
        this.f41154i.append('\n');
        m49079I(this.f41154i);
        return cVar;
    }

    /* renamed from: K */
    public synchronized e m49094K(String str) throws Throwable {
        Throwable th2;
        try {
            try {
                m49100k();
                d dVar = (d) this.f41155j.get(str);
                if (dVar == null) {
                    return null;
                }
                if (!dVar.f41169e) {
                    return null;
                }
                for (File file : dVar.f41167c) {
                    try {
                        if (!file.exists()) {
                            return null;
                        }
                    } catch (Throwable th3) {
                        th2 = th3;
                        throw th2;
                    }
                }
                this.f41156k++;
                this.f41154i.append((CharSequence) "READ");
                this.f41154i.append(' ');
                this.f41154i.append((CharSequence) str);
                this.f41154i.append('\n');
                if (m49095N()) {
                    this.f41158m.submit(this.f41159n);
                }
                return new e(this, str, dVar.f41171g, dVar.f41167c, dVar.f41166b, null);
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

    /* renamed from: N */
    public final boolean m49095N() {
        int i11 = this.f41156k;
        return i11 >= 2000 && i11 >= this.f41155j.size();
    }

    /* renamed from: U */
    public final void m49096U() throws IOException {
        m49091t(this.f41148c);
        Iterator it = this.f41155j.values().iterator();
        while (it.hasNext()) {
            d dVar = (d) it.next();
            int i11 = 0;
            if (dVar.f41170f == null) {
                while (i11 < this.f41152g) {
                    this.f41153h += dVar.f41166b[i11];
                    i11++;
                }
            } else {
                dVar.f41170f = null;
                while (i11 < this.f41152g) {
                    m49091t(dVar.m49121j(i11));
                    m49091t(dVar.m49122k(i11));
                    i11++;
                }
                it.remove();
            }
        }
    }

    /* renamed from: c0 */
    public final void m49097c0() throws IOException {
        C13846b c13846b = new C13846b(new FileInputStream(this.f41147b), AbstractC13847c.f41184a);
        try {
            String strM49130e = c13846b.m49130e();
            String strM49130e2 = c13846b.m49130e();
            String strM49130e3 = c13846b.m49130e();
            String strM49130e4 = c13846b.m49130e();
            String strM49130e5 = c13846b.m49130e();
            if (!"libcore.io.DiskLruCache".equals(strM49130e) || !"1".equals(strM49130e2) || !Integer.toString(this.f41150e).equals(strM49130e3) || !Integer.toString(this.f41152g).equals(strM49130e4) || !"".equals(strM49130e5)) {
                throw new IOException("unexpected journal header: [" + strM49130e + AVFSCacheConstants.COMMA_SEP + strM49130e2 + AVFSCacheConstants.COMMA_SEP + strM49130e4 + AVFSCacheConstants.COMMA_SEP + strM49130e5 + "]");
            }
            int i11 = 0;
            while (true) {
                try {
                    m49098d0(c13846b.m49130e());
                    i11++;
                } catch (EOFException unused) {
                    this.f41156k = i11 - this.f41155j.size();
                    if (c13846b.m49129c()) {
                        m49099i0();
                    } else {
                        this.f41154i = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f41147b, true), AbstractC13847c.f41184a));
                    }
                    AbstractC13847c.m49131a(c13846b);
                    return;
                }
            }
        } catch (Throwable th2) {
            AbstractC13847c.m49131a(c13846b);
            throw th2;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        try {
            if (this.f41154i == null) {
                return;
            }
            Iterator it = new ArrayList(this.f41155j.values()).iterator();
            while (it.hasNext()) {
                d dVar = (d) it.next();
                if (dVar.f41170f != null) {
                    dVar.f41170f.m49108a();
                }
            }
            m49104s0();
            m49089m(this.f41154i);
            this.f41154i = null;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: d0 */
    public final void m49098d0(String str) throws IOException {
        String strSubstring;
        int iIndexOf = str.indexOf(32);
        if (iIndexOf == -1) {
            throw new IOException("unexpected journal line: " + str);
        }
        int i11 = iIndexOf + 1;
        int iIndexOf2 = str.indexOf(32, i11);
        if (iIndexOf2 == -1) {
            strSubstring = str.substring(i11);
            if (iIndexOf == 6 && str.startsWith("REMOVE")) {
                this.f41155j.remove(strSubstring);
                return;
            }
        } else {
            strSubstring = str.substring(i11, iIndexOf2);
        }
        d dVar = (d) this.f41155j.get(strSubstring);
        a aVar = null;
        if (dVar == null) {
            dVar = new d(this, strSubstring, aVar);
            this.f41155j.put(strSubstring, dVar);
        }
        if (iIndexOf2 != -1 && iIndexOf == 5 && str.startsWith("CLEAN")) {
            String[] strArrSplit = str.substring(iIndexOf2 + 1).split(" ");
            dVar.f41169e = true;
            dVar.f41170f = null;
            dVar.m49125n(strArrSplit);
            return;
        }
        if (iIndexOf2 == -1 && iIndexOf == 5 && str.startsWith("DIRTY")) {
            dVar.f41170f = new c(this, dVar, aVar);
            return;
        }
        if (iIndexOf2 == -1 && iIndexOf == 4 && str.startsWith("READ")) {
            return;
        }
        throw new IOException("unexpected journal line: " + str);
    }

    /* renamed from: i0 */
    public final synchronized void m49099i0() {
        try {
            Writer writer = this.f41154i;
            if (writer != null) {
                m49089m(writer);
            }
            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f41148c), AbstractC13847c.f41184a));
            try {
                bufferedWriter.write("libcore.io.DiskLruCache");
                bufferedWriter.write("\n");
                bufferedWriter.write("1");
                bufferedWriter.write("\n");
                bufferedWriter.write(Integer.toString(this.f41150e));
                bufferedWriter.write("\n");
                bufferedWriter.write(Integer.toString(this.f41152g));
                bufferedWriter.write("\n");
                bufferedWriter.write("\n");
                for (d dVar : this.f41155j.values()) {
                    if (dVar.f41170f != null) {
                        bufferedWriter.write("DIRTY " + dVar.f41165a + '\n');
                    } else {
                        bufferedWriter.write("CLEAN " + dVar.f41165a + dVar.m49123l() + '\n');
                    }
                }
                m49089m(bufferedWriter);
                if (this.f41147b.exists()) {
                    m49090r0(this.f41147b, this.f41149d, true);
                }
                m49090r0(this.f41148c, this.f41147b, false);
                this.f41149d.delete();
                this.f41154i = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f41147b, true), AbstractC13847c.f41184a));
            } catch (Throwable th2) {
                m49089m(bufferedWriter);
                throw th2;
            }
        } catch (Throwable th3) {
            throw th3;
        }
    }

    /* renamed from: k */
    public final void m49100k() {
        if (this.f41154i == null) {
            throw new IllegalStateException("cache is closed");
        }
    }

    /* renamed from: n */
    public final synchronized void m49101n(c cVar, boolean z11) {
        d dVar = cVar.f41161a;
        if (dVar.f41170f != cVar) {
            throw new IllegalStateException();
        }
        if (z11 && !dVar.f41169e) {
            for (int i11 = 0; i11 < this.f41152g; i11++) {
                if (!cVar.f41162b[i11]) {
                    cVar.m49108a();
                    throw new IllegalStateException("Newly created entry didn't create value for index " + i11);
                }
                if (!dVar.m49122k(i11).exists()) {
                    cVar.m49108a();
                    return;
                }
            }
        }
        for (int i12 = 0; i12 < this.f41152g; i12++) {
            File fileM49122k = dVar.m49122k(i12);
            if (!z11) {
                m49091t(fileM49122k);
            } else if (fileM49122k.exists()) {
                File fileM49121j = dVar.m49121j(i12);
                fileM49122k.renameTo(fileM49121j);
                long j11 = dVar.f41166b[i12];
                long length = fileM49121j.length();
                dVar.f41166b[i12] = length;
                this.f41153h = (this.f41153h - j11) + length;
            }
        }
        this.f41156k++;
        dVar.f41170f = null;
        if (dVar.f41169e || z11) {
            dVar.f41169e = true;
            this.f41154i.append((CharSequence) "CLEAN");
            this.f41154i.append(' ');
            this.f41154i.append((CharSequence) dVar.f41165a);
            this.f41154i.append((CharSequence) dVar.m49123l());
            this.f41154i.append('\n');
            if (z11) {
                long j12 = this.f41157l;
                this.f41157l = 1 + j12;
                dVar.f41171g = j12;
            }
        } else {
            this.f41155j.remove(dVar.f41165a);
            this.f41154i.append((CharSequence) "REMOVE");
            this.f41154i.append(' ');
            this.f41154i.append((CharSequence) dVar.f41165a);
            this.f41154i.append('\n');
        }
        m49079I(this.f41154i);
        if (this.f41153h > this.f41151f || m49095N()) {
            this.f41158m.submit(this.f41159n);
        }
    }

    /* renamed from: q0 */
    public synchronized boolean m49102q0(String str) {
        try {
            m49100k();
            d dVar = (d) this.f41155j.get(str);
            if (dVar != null && dVar.f41170f == null) {
                for (int i11 = 0; i11 < this.f41152g; i11++) {
                    File fileM49121j = dVar.m49121j(i11);
                    if (fileM49121j.exists() && !fileM49121j.delete()) {
                        throw new IOException("failed to delete " + fileM49121j);
                    }
                    this.f41153h -= dVar.f41166b[i11];
                    dVar.f41166b[i11] = 0;
                }
                this.f41156k++;
                this.f41154i.append((CharSequence) "REMOVE");
                this.f41154i.append(' ');
                this.f41154i.append((CharSequence) str);
                this.f41154i.append('\n');
                this.f41155j.remove(str);
                if (m49095N()) {
                    this.f41158m.submit(this.f41159n);
                }
                return true;
            }
            return false;
        } finally {
        }
    }

    /* renamed from: s */
    public void m49103s() throws IOException {
        close();
        AbstractC13847c.m49132b(this.f41146a);
    }

    /* renamed from: s0 */
    public final void m49104s0() {
        while (this.f41153h > this.f41151f) {
            m49102q0((String) ((Map.Entry) this.f41155j.entrySet().iterator().next()).getKey());
        }
    }
}
