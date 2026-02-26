package y30;

import android.content.Context;
import com.google.firebase.crashlytics.internal.common.CommonUtils;
import java.io.File;
import java.io.FilenameFilter;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import t30.C21734g;
import t30.C21736i;

/* renamed from: y30.g */
/* loaded from: classes.dex */
public class C23132g {

    /* renamed from: a */
    public final String f68597a;

    /* renamed from: b */
    public final File f68598b;

    /* renamed from: c */
    public final File f68599c;

    /* renamed from: d */
    public final File f68600d;

    /* renamed from: e */
    public final File f68601e;

    /* renamed from: f */
    public final File f68602f;

    /* renamed from: g */
    public final File f68603g;

    public C23132g(Context context) {
        String str;
        String processName = C21736i.f64155a.m69561e(context).getProcessName();
        this.f68597a = processName;
        File filesDir = context.getFilesDir();
        this.f68598b = filesDir;
        if (m73255x()) {
            str = ".crashlytics.v3" + File.separator + m73237w(processName);
        } else {
            str = ".com.google.firebase.crashlytics.files.v1";
        }
        File fileM73233s = m73233s(new File(filesDir, str));
        this.f68599c = fileM73233s;
        this.f68600d = m73233s(new File(fileM73233s, "open-sessions"));
        this.f68601e = m73233s(new File(fileM73233s, "reports"));
        this.f68602f = m73233s(new File(fileM73233s, "priority-reports"));
        this.f68603g = m73233s(new File(fileM73233s, "native-reports"));
    }

    /* renamed from: s */
    public static synchronized File m73233s(File file) {
        try {
            if (file.exists()) {
                if (file.isDirectory()) {
                    return file;
                }
                C21734g.m69545f().m69547b("Unexpected non-directory file: " + file + "; deleting file and creating new directory.");
                file.delete();
            }
            if (!file.mkdirs()) {
                C21734g.m69545f().m69549d("Could not create Crashlytics-specific directory: " + file);
            }
            return file;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: t */
    public static File m73234t(File file) {
        file.mkdirs();
        return file;
    }

    /* renamed from: u */
    public static boolean m73235u(File file) {
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                m73235u(file2);
            }
        }
        return file.delete();
    }

    /* renamed from: v */
    public static List m73236v(Object[] objArr) {
        return objArr == null ? Collections.EMPTY_LIST : Arrays.asList(objArr);
    }

    /* renamed from: w */
    public static String m73237w(String str) {
        return str.length() > 40 ? CommonUtils.m43114A(str) : str.replaceAll("[^a-zA-Z0-9.]", "_");
    }

    /* renamed from: b */
    public final void m73238b(String str) {
        File file = new File(this.f68598b, str);
        if (file.exists() && m73235u(file)) {
            C21734g.m69545f().m69547b("Deleted previous Crashlytics file system: " + file.getPath());
        }
    }

    /* renamed from: c */
    public final void m73239c(final String str) {
        String[] list;
        if (!this.f68598b.exists() || (list = this.f68598b.list(new FilenameFilter() { // from class: y30.f
            @Override // java.io.FilenameFilter
            public final boolean accept(File file, String str2) {
                return str2.startsWith(str);
            }
        })) == null) {
            return;
        }
        for (String str2 : list) {
            m73238b(str2);
        }
    }

    /* renamed from: d */
    public void m73240d() {
        m73238b(".com.google.firebase.crashlytics");
        m73238b(".com.google.firebase.crashlytics-ndk");
        if (m73255x()) {
            m73238b(".com.google.firebase.crashlytics.files.v1");
            m73239c(".com.google.firebase.crashlytics.files.v2" + File.pathSeparator);
        }
    }

    /* renamed from: e */
    public boolean m73241e(String str) {
        return m73235u(new File(this.f68600d, str));
    }

    /* renamed from: f */
    public List m73242f() {
        return m73236v(this.f68600d.list());
    }

    /* renamed from: g */
    public File m73243g(String str) {
        return new File(this.f68599c, str);
    }

    /* renamed from: h */
    public List m73244h(FilenameFilter filenameFilter) {
        return m73236v(this.f68599c.listFiles(filenameFilter));
    }

    /* renamed from: i */
    public File m73245i(String str) {
        return new File(this.f68603g, str);
    }

    /* renamed from: j */
    public List m73246j() {
        return m73236v(this.f68603g.listFiles());
    }

    /* renamed from: k */
    public File m73247k(String str) {
        return m73234t(new File(m73252p(str), "native"));
    }

    /* renamed from: l */
    public File m73248l(String str) {
        return new File(this.f68602f, str);
    }

    /* renamed from: m */
    public List m73249m() {
        return m73236v(this.f68602f.listFiles());
    }

    /* renamed from: n */
    public File m73250n(String str) {
        return new File(this.f68601e, str);
    }

    /* renamed from: o */
    public List m73251o() {
        return m73236v(this.f68601e.listFiles());
    }

    /* renamed from: p */
    public final File m73252p(String str) {
        return m73234t(new File(this.f68600d, str));
    }

    /* renamed from: q */
    public File m73253q(String str, String str2) {
        return new File(m73252p(str), str2);
    }

    /* renamed from: r */
    public List m73254r(String str, FilenameFilter filenameFilter) {
        return m73236v(m73252p(str).listFiles(filenameFilter));
    }

    /* renamed from: x */
    public final boolean m73255x() {
        return !this.f68597a.isEmpty();
    }
}
