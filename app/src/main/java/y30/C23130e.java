package y30;

import com.adjust.sdk.Constants;
import com.google.firebase.crashlytics.internal.common.AbstractC11986b0;
import com.google.firebase.crashlytics.internal.common.C12005l;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import com.google.firebase.crashlytics.internal.model.serialization.CrashlyticsReportJsonTransform;
import com.google.firebase.crashlytics.internal.settings.InterfaceC12082i;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.SortedSet;
import java.util.TreeSet;
import java.util.concurrent.atomic.AtomicInteger;
import org.android.agoo.common.AgooConstants;
import t30.C21734g;
import w30.C22646p;

/* renamed from: y30.e */
/* loaded from: classes.dex */
public class C23130e {

    /* renamed from: e */
    public static final Charset f68587e = Charset.forName(Constants.ENCODING);

    /* renamed from: f */
    public static final int f68588f = 15;

    /* renamed from: g */
    public static final CrashlyticsReportJsonTransform f68589g = new CrashlyticsReportJsonTransform();

    /* renamed from: h */
    public static final Comparator f68590h = new Comparator() { // from class: y30.a
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return ((File) obj2).getName().compareTo(((File) obj).getName());
        }
    };

    /* renamed from: i */
    public static final FilenameFilter f68591i = new FilenameFilter() { // from class: y30.b
        @Override // java.io.FilenameFilter
        public final boolean accept(File file, String str) {
            return str.startsWith("event");
        }
    };

    /* renamed from: a */
    public final AtomicInteger f68592a = new AtomicInteger(0);

    /* renamed from: b */
    public final C23132g f68593b;

    /* renamed from: c */
    public final InterfaceC12082i f68594c;

    /* renamed from: d */
    public final C12005l f68595d;

    public C23130e(C23132g c23132g, InterfaceC12082i interfaceC12082i, C12005l c12005l) {
        this.f68593b = c23132g;
        this.f68594c = interfaceC12082i;
        this.f68595d = c12005l;
    }

    /* renamed from: D */
    public static void m73201D(File file, String str) throws IOException {
        OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream(file), f68587e);
        try {
            outputStreamWriter.write(str);
            outputStreamWriter.close();
        } catch (Throwable th2) {
            try {
                outputStreamWriter.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    /* renamed from: E */
    public static void m73202E(File file, String str, long j11) throws IOException {
        OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream(file), f68587e);
        try {
            outputStreamWriter.write(str);
            file.setLastModified(m73208h(j11));
            outputStreamWriter.close();
        } catch (Throwable th2) {
            try {
                outputStreamWriter.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    /* renamed from: f */
    public static int m73207f(List list, int i11) {
        int size = list.size();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            File file = (File) it.next();
            if (size <= i11) {
                break;
            }
            C23132g.m73235u(file);
            size--;
        }
        return size;
    }

    /* renamed from: h */
    public static long m73208h(long j11) {
        return j11 * 1000;
    }

    /* renamed from: m */
    public static String m73209m(int i11, boolean z11) {
        return "event" + String.format(Locale.US, "%010d", Integer.valueOf(i11)) + (z11 ? "_" : "");
    }

    /* renamed from: o */
    public static String m73210o(String str) {
        return str.substring(0, f68588f);
    }

    /* renamed from: s */
    public static boolean m73211s(String str) {
        return str.startsWith("event") && str.endsWith("_");
    }

    /* renamed from: t */
    public static boolean m73212t(File file, String str) {
        return str.startsWith("event") && !str.endsWith("_");
    }

    /* renamed from: v */
    public static int m73213v(File file, File file2) {
        return m73210o(file.getName()).compareTo(m73210o(file2.getName()));
    }

    /* renamed from: y */
    public static String m73214y(File file) throws IOException {
        byte[] bArr = new byte[8192];
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        FileInputStream fileInputStream = new FileInputStream(file);
        while (true) {
            try {
                int i11 = fileInputStream.read(bArr);
                if (i11 <= 0) {
                    String str = new String(byteArrayOutputStream.toByteArray(), f68587e);
                    fileInputStream.close();
                    return str;
                }
                byteArrayOutputStream.write(bArr, 0, i11);
            } catch (Throwable th2) {
                try {
                    fileInputStream.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        }
    }

    /* renamed from: A */
    public final void m73215A(String str, long j11) {
        boolean z11;
        List<File> listM73254r = this.f68593b.m73254r(str, f68591i);
        if (listM73254r.isEmpty()) {
            C21734g.m69545f().m69553i("Session " + str + " has no events.");
            return;
        }
        Collections.sort(listM73254r);
        ArrayList arrayList = new ArrayList();
        loop0: while (true) {
            z11 = false;
            for (File file : listM73254r) {
                try {
                    arrayList.add(f68589g.eventFromJson(m73214y(file)));
                } catch (IOException e11) {
                    C21734g.m69545f().m69556l("Could not add event to report for " + file, e11);
                }
                if (z11 || m73211s(file.getName())) {
                    z11 = true;
                }
            }
        }
        if (!arrayList.isEmpty()) {
            m73216B(this.f68593b.m73253q(str, AgooConstants.MESSAGE_REPORT), arrayList, j11, z11, C22646p.m72146l(str, this.f68593b), this.f68595d.m43249d(str));
        } else {
            C21734g.m69545f().m69555k("Could not parse event files for session " + str);
        }
    }

    /* renamed from: B */
    public final void m73216B(File file, List list, long j11, boolean z11, String str, String str2) {
        try {
            CrashlyticsReportJsonTransform crashlyticsReportJsonTransform = f68589g;
            CrashlyticsReport crashlyticsReportWithEvents = crashlyticsReportJsonTransform.reportFromJson(m73214y(file)).withSessionEndFields(j11, z11, str).withAppQualitySessionId(str2).withEvents(list);
            CrashlyticsReport.Session session = crashlyticsReportWithEvents.getSession();
            if (session == null) {
                return;
            }
            C21734g.m69545f().m69547b("appQualitySessionId: " + str2);
            m73201D(z11 ? this.f68593b.m73248l(session.getIdentifier()) : this.f68593b.m73250n(session.getIdentifier()), crashlyticsReportJsonTransform.reportToJson(crashlyticsReportWithEvents));
        } catch (IOException e11) {
            C21734g.m69545f().m69556l("Could not synthesize final report file for " + file, e11);
        }
    }

    /* renamed from: C */
    public final int m73217C(String str, int i11) {
        List listM73254r = this.f68593b.m73254r(str, new FilenameFilter() { // from class: y30.c
            @Override // java.io.FilenameFilter
            public final boolean accept(File file, String str2) {
                return C23130e.m73212t(file, str2);
            }
        });
        Collections.sort(listM73254r, new Comparator() { // from class: y30.d
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return C23130e.m73213v((File) obj, (File) obj2);
            }
        });
        return m73207f(listM73254r, i11);
    }

    /* renamed from: e */
    public final SortedSet m73218e(String str) {
        this.f68593b.m73240d();
        SortedSet sortedSetM73225p = m73225p();
        if (str != null) {
            sortedSetM73225p.remove(str);
        }
        if (sortedSetM73225p.size() > 8) {
            while (sortedSetM73225p.size() > 8) {
                String str2 = (String) sortedSetM73225p.last();
                C21734g.m69545f().m69547b("Removing session over cap: " + str2);
                this.f68593b.m73241e(str2);
                sortedSetM73225p.remove(str2);
            }
        }
        return sortedSetM73225p;
    }

    /* renamed from: g */
    public final void m73219g() {
        int i11 = this.f68594c.mo43430b().f36387a.f36399b;
        List listM73224n = m73224n();
        int size = listM73224n.size();
        if (size <= i11) {
            return;
        }
        Iterator it = listM73224n.subList(i11, size).iterator();
        while (it.hasNext()) {
            ((File) it.next()).delete();
        }
    }

    /* renamed from: i */
    public void m73220i() {
        m73221j(this.f68593b.m73251o());
        m73221j(this.f68593b.m73249m());
        m73221j(this.f68593b.m73246j());
    }

    /* renamed from: j */
    public final void m73221j(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((File) it.next()).delete();
        }
    }

    /* renamed from: k */
    public void m73222k(String str, long j11) {
        for (String str2 : m73218e(str)) {
            C21734g.m69545f().m69553i("Finalizing report for session " + str2);
            m73215A(str2, j11);
            this.f68593b.m73241e(str2);
        }
        m73219g();
    }

    /* renamed from: l */
    public void m73223l(String str, CrashlyticsReport.FilesPayload filesPayload, CrashlyticsReport.ApplicationExitInfo applicationExitInfo) {
        File fileM73253q = this.f68593b.m73253q(str, AgooConstants.MESSAGE_REPORT);
        C21734g.m69545f().m69547b("Writing native session report for " + str + " to file: " + fileM73253q);
        m73231z(fileM73253q, filesPayload, str, applicationExitInfo);
    }

    /* renamed from: n */
    public final List m73224n() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.f68593b.m73249m());
        arrayList.addAll(this.f68593b.m73246j());
        Comparator comparator = f68590h;
        Collections.sort(arrayList, comparator);
        List listM73251o = this.f68593b.m73251o();
        Collections.sort(listM73251o, comparator);
        arrayList.addAll(listM73251o);
        return arrayList;
    }

    /* renamed from: p */
    public SortedSet m73225p() {
        return new TreeSet(this.f68593b.m73242f()).descendingSet();
    }

    /* renamed from: q */
    public long m73226q(String str) {
        return this.f68593b.m73253q(str, "start-time").lastModified();
    }

    /* renamed from: r */
    public boolean m73227r() {
        return (this.f68593b.m73251o().isEmpty() && this.f68593b.m73249m().isEmpty() && this.f68593b.m73246j().isEmpty()) ? false : true;
    }

    /* renamed from: u */
    public List m73228u() {
        List<File> listM73224n = m73224n();
        ArrayList arrayList = new ArrayList();
        for (File file : listM73224n) {
            try {
                arrayList.add(AbstractC11986b0.m43174a(f68589g.reportFromJson(m73214y(file)), file.getName(), file));
            } catch (IOException e11) {
                C21734g.m69545f().m69556l("Could not load report file " + file + "; deleting", e11);
                file.delete();
            }
        }
        return arrayList;
    }

    /* renamed from: w */
    public void m73229w(CrashlyticsReport.Session.Event event, String str, boolean z11) {
        int i11 = this.f68594c.mo43430b().f36387a.f36398a;
        try {
            m73201D(this.f68593b.m73253q(str, m73209m(this.f68592a.getAndIncrement(), z11)), f68589g.eventToJson(event));
        } catch (IOException e11) {
            C21734g.m69545f().m69556l("Could not persist event for session " + str, e11);
        }
        m73217C(str, i11);
    }

    /* renamed from: x */
    public void m73230x(CrashlyticsReport crashlyticsReport) {
        CrashlyticsReport.Session session = crashlyticsReport.getSession();
        if (session == null) {
            C21734g.m69545f().m69547b("Could not get session for report");
            return;
        }
        String identifier = session.getIdentifier();
        try {
            m73201D(this.f68593b.m73253q(identifier, AgooConstants.MESSAGE_REPORT), f68589g.reportToJson(crashlyticsReport));
            m73202E(this.f68593b.m73253q(identifier, "start-time"), "", session.getStartedAt());
        } catch (IOException e11) {
            C21734g.m69545f().m69548c("Could not persist report for session " + identifier, e11);
        }
    }

    /* renamed from: z */
    public final void m73231z(File file, CrashlyticsReport.FilesPayload filesPayload, String str, CrashlyticsReport.ApplicationExitInfo applicationExitInfo) {
        String strM43249d = this.f68595d.m43249d(str);
        try {
            CrashlyticsReportJsonTransform crashlyticsReportJsonTransform = f68589g;
            m73201D(this.f68593b.m73245i(str), crashlyticsReportJsonTransform.reportToJson(crashlyticsReportJsonTransform.reportFromJson(m73214y(file)).withNdkPayload(filesPayload).withApplicationExitInfo(applicationExitInfo).withAppQualitySessionId(strM43249d)));
        } catch (IOException e11) {
            C21734g.m69545f().m69556l("Could not synthesize final native report file for " + file, e11);
        }
    }
}
