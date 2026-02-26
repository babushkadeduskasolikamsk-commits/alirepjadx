package s20;

import android.content.Context;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* renamed from: s20.f */
/* loaded from: classes.dex */
public final class C21390f {

    /* renamed from: a */
    public final long f63355a;

    /* renamed from: b */
    public final Context f63356b;

    /* renamed from: c */
    public File f63357c;

    public C21390f(Context context) {
        this.f63356b = context;
        this.f63355a = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
    }

    /* renamed from: l */
    public static void m68684l(File file) throws IOException {
        File[] fileArrListFiles;
        if (file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
            for (File file2 : fileArrListFiles) {
                m68684l(file2);
            }
        }
        if (file.exists() && !file.delete()) {
            throw new IOException(String.format("Failed to delete '%s'", file.getAbsolutePath()));
        }
    }

    /* renamed from: m */
    public static void m68685m(File file) {
        file.setWritable(false, true);
        file.setWritable(false, false);
    }

    /* renamed from: p */
    public static boolean m68686p(File file) {
        return !file.canWrite();
    }

    /* renamed from: q */
    public static File m68687q(File file, String str) {
        File file2 = new File(file, str);
        if (file2.getCanonicalPath().startsWith(file.getCanonicalPath())) {
            return file2;
        }
        throw new IllegalArgumentException("split ID cannot be placed in target directory");
    }

    /* renamed from: u */
    public static File m68688u(File file) throws IOException {
        if (!file.exists()) {
            file.mkdirs();
            if (!file.isDirectory()) {
                throw new IOException("Unable to create directory: ".concat(String.valueOf(file.getAbsolutePath())));
            }
        } else if (!file.isDirectory()) {
            throw new IllegalArgumentException("File input must be directory when it exists.");
        }
        return file;
    }

    /* renamed from: x */
    public static String m68689x(String str) {
        return String.valueOf(str).concat(".apk");
    }

    /* renamed from: a */
    public final File m68690a(String str) throws IOException {
        File file = new File(m68707w(), "dex");
        m68688u(file);
        File fileM68687q = m68687q(file, str);
        m68688u(fileM68687q);
        return fileM68687q;
    }

    /* renamed from: b */
    public final File m68691b() throws IOException {
        File file = new File(m68707w(), "unverified-splits");
        m68688u(file);
        return file;
    }

    /* renamed from: c */
    public final File m68692c(String str, String str2) {
        return m68687q(m68704s(str), str2);
    }

    /* renamed from: d */
    public final File m68693d() {
        return new File(m68707w(), "lock.tmp");
    }

    /* renamed from: e */
    public final File m68694e(String str) {
        return m68687q(m68691b(), m68689x(str));
    }

    /* renamed from: f */
    public final File m68695f(File file) {
        return m68687q(m68705t(), file.getName());
    }

    /* renamed from: g */
    public final File m68696g(String str) {
        return m68687q(m68705t(), m68689x(str));
    }

    /* renamed from: h */
    public final List m68697h() {
        ArrayList arrayList = new ArrayList();
        File[] fileArrListFiles = m68703r().listFiles();
        if (fileArrListFiles != null) {
            for (File file : fileArrListFiles) {
                if (file.isDirectory()) {
                    arrayList.add(file.getName());
                }
            }
        }
        return arrayList;
    }

    /* renamed from: i */
    public final Set m68698i(String str) {
        HashSet hashSet = new HashSet();
        File[] fileArrListFiles = m68704s(str).listFiles();
        if (fileArrListFiles != null) {
            for (File file : fileArrListFiles) {
                if (file.isFile()) {
                    hashSet.add(file);
                }
            }
        }
        return hashSet;
    }

    /* renamed from: j */
    public final Set m68699j() throws IOException {
        File fileM68705t = m68705t();
        HashSet hashSet = new HashSet();
        File[] fileArrListFiles = fileM68705t.listFiles();
        if (fileArrListFiles != null) {
            for (File file : fileArrListFiles) {
                if (file.isFile() && file.getName().endsWith(".apk") && m68686p(file)) {
                    hashSet.add(new C21387c(file, file.getName().substring(0, r5.length() - 4)));
                }
            }
        }
        return hashSet;
    }

    /* renamed from: k */
    public final void m68700k() throws IOException {
        File fileM68706v = m68706v();
        String[] list = fileM68706v.list();
        if (list != null) {
            for (String str : list) {
                if (!str.equals(Long.toString(this.f63355a))) {
                    File file = new File(fileM68706v, str);
                    file.toString();
                    m68684l(file);
                }
            }
        }
    }

    /* renamed from: n */
    public final void m68701n(String str) throws IOException {
        m68684l(m68704s(str));
    }

    /* renamed from: o */
    public final void m68702o(File file) throws IOException {
        if (!file.getParentFile().getParentFile().equals(m68703r())) {
            throw new IllegalStateException("File to remove is not a native library");
        }
        m68684l(file);
    }

    /* renamed from: r */
    public final File m68703r() throws IOException {
        File file = new File(m68707w(), "native-libraries");
        m68688u(file);
        return file;
    }

    /* renamed from: s */
    public final File m68704s(String str) throws IOException {
        File fileM68687q = m68687q(m68703r(), str);
        m68688u(fileM68687q);
        return fileM68687q;
    }

    /* renamed from: t */
    public final File m68705t() throws IOException {
        File file = new File(m68707w(), "verified-splits");
        m68688u(file);
        return file;
    }

    /* renamed from: v */
    public final File m68706v() throws IOException {
        if (this.f63357c == null) {
            Context context = this.f63356b;
            if (context == null) {
                throw new IllegalStateException("context must be non-null to populate null filesDir");
            }
            this.f63357c = context.getFilesDir();
        }
        File file = new File(this.f63357c, "splitcompat");
        m68688u(file);
        return file;
    }

    /* renamed from: w */
    public final File m68707w() throws IOException {
        File file = new File(m68706v(), Long.toString(this.f63355a));
        m68688u(file);
        return file;
    }
}
