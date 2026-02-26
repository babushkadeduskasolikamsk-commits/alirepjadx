package com.google.firebase.crashlytics.internal.common;

import a40.InterfaceC0113d;
import android.app.ApplicationExitInfo;
import android.content.Context;
import com.google.android.gms.tasks.Task;
import com.google.firebase.crashlytics.internal.concurrency.CrashlyticsWorkers;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import com.google.firebase.crashlytics.internal.settings.InterfaceC12082i;
import i10.AbstractC15274l;
import i10.InterfaceC15256c;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.SortedSet;
import java.util.concurrent.Executor;
import p697w4.C22651e;
import t30.C21734g;
import w30.C22633c;
import w30.C22636f;
import w30.C22646p;
import y30.C23130e;
import y30.C23132g;
import z30.C23320b;

/* renamed from: com.google.firebase.crashlytics.internal.common.r0 */
/* loaded from: classes.dex */
public class C12018r0 {

    /* renamed from: a */
    public final C11984a0 f36323a;

    /* renamed from: b */
    public final C23130e f36324b;

    /* renamed from: c */
    public final C23320b f36325c;

    /* renamed from: d */
    public final C22636f f36326d;

    /* renamed from: e */
    public final C22646p f36327e;

    /* renamed from: f */
    public final C12000i0 f36328f;

    /* renamed from: g */
    public final CrashlyticsWorkers f36329g;

    public C12018r0(C11984a0 c11984a0, C23130e c23130e, C23320b c23320b, C22636f c22636f, C22646p c22646p, C12000i0 c12000i0, CrashlyticsWorkers crashlyticsWorkers) {
        this.f36323a = c11984a0;
        this.f36324b = c23130e;
        this.f36325c = c23320b;
        this.f36326d = c22636f;
        this.f36327e = c22646p;
        this.f36328f = c12000i0;
        this.f36329g = crashlyticsWorkers;
    }

    /* renamed from: a */
    public static /* synthetic */ void m43313a(C12018r0 c12018r0, CrashlyticsReport.Session.Event event, C22633c c22633c, boolean z11) {
        c12018r0.getClass();
        C21734g.m69545f().m69547b("disk worker: log non-fatal event to persistence");
        c12018r0.f36324b.m73229w(event, c22633c.m72063b(), z11);
    }

    /* renamed from: h */
    public static CrashlyticsReport.ApplicationExitInfo m43316h(ApplicationExitInfo applicationExitInfo) throws IOException {
        String strM43317i = null;
        try {
            InputStream traceInputStream = applicationExitInfo.getTraceInputStream();
            if (traceInputStream != null) {
                strM43317i = m43317i(traceInputStream);
            }
        } catch (IOException e11) {
            C21734g.m69545f().m69555k("Could not get input trace in application exit info: " + applicationExitInfo.toString() + " Error: " + e11);
        }
        return CrashlyticsReport.ApplicationExitInfo.builder().setImportance(applicationExitInfo.getImportance()).setProcessName(applicationExitInfo.getProcessName()).setReasonCode(applicationExitInfo.getReason()).setTimestamp(applicationExitInfo.getTimestamp()).setPid(applicationExitInfo.getPid()).setPss(applicationExitInfo.getPss()).setRss(applicationExitInfo.getRss()).setTraceFile(strM43317i).build();
    }

    /* renamed from: i */
    public static String m43317i(InputStream inputStream) throws IOException {
        BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream);
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                byte[] bArr = new byte[8192];
                while (true) {
                    int i11 = bufferedInputStream.read(bArr);
                    if (i11 == -1) {
                        String string = byteArrayOutputStream.toString(StandardCharsets.UTF_8.name());
                        byteArrayOutputStream.close();
                        bufferedInputStream.close();
                        return string;
                    }
                    byteArrayOutputStream.write(bArr, 0, i11);
                }
            } finally {
            }
        } catch (Throwable th2) {
            try {
                bufferedInputStream.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    /* renamed from: j */
    public static C12018r0 m43318j(Context context, C12000i0 c12000i0, C23132g c23132g, C11983a c11983a, C22636f c22636f, C22646p c22646p, InterfaceC0113d interfaceC0113d, InterfaceC12082i interfaceC12082i, C12010n0 c12010n0, C12005l c12005l, CrashlyticsWorkers crashlyticsWorkers) {
        return new C12018r0(new C11984a0(context, c12000i0, c11983a, interfaceC0113d, interfaceC12082i), new C23130e(c23132g, interfaceC12082i, c12005l), C23320b.m73779b(context, interfaceC12082i, c12010n0), c22636f, c22646p, c12000i0, crashlyticsWorkers);
    }

    /* renamed from: o */
    public static List m43319o(Map map) {
        ArrayList arrayList = new ArrayList();
        arrayList.ensureCapacity(map.size());
        for (Map.Entry entry : map.entrySet()) {
            arrayList.add(CrashlyticsReport.CustomAttribute.builder().setKey((String) entry.getKey()).setValue((String) entry.getValue()).build());
        }
        Collections.sort(arrayList, new Comparator() { // from class: com.google.firebase.crashlytics.internal.common.q0
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return ((CrashlyticsReport.CustomAttribute) obj).getKey().compareTo(((CrashlyticsReport.CustomAttribute) obj2).getKey());
            }
        });
        return Collections.unmodifiableList(arrayList);
    }

    /* renamed from: d */
    public final CrashlyticsReport.Session.Event m43320d(CrashlyticsReport.Session.Event event, C22636f c22636f, C22646p c22646p) {
        return m43321e(event, c22636f, c22646p, Collections.EMPTY_MAP);
    }

    /* renamed from: e */
    public final CrashlyticsReport.Session.Event m43321e(CrashlyticsReport.Session.Event event, C22636f c22636f, C22646p c22646p, Map map) {
        CrashlyticsReport.Session.Event.Builder builder = event.toBuilder();
        String strM72077c = c22636f.m72077c();
        if (strM72077c != null) {
            builder.setLog(CrashlyticsReport.Session.Event.Log.builder().setContent(strM72077c).build());
        } else {
            C21734g.m69545f().m69553i("No log data to include with this event.");
        }
        List<CrashlyticsReport.CustomAttribute> listM43319o = m43319o(c22646p.m72147g(map));
        List<CrashlyticsReport.CustomAttribute> listM43319o2 = m43319o(c22646p.m72148h());
        if (!listM43319o.isEmpty() || !listM43319o2.isEmpty()) {
            builder.setApp(event.getApp().toBuilder().setCustomAttributes(listM43319o).setInternalKeys(listM43319o2).build());
        }
        return builder.build();
    }

    /* renamed from: f */
    public final CrashlyticsReport.Session.Event m43322f(CrashlyticsReport.Session.Event event, Map map) {
        return m43323g(m43321e(event, this.f36326d, this.f36327e, map), this.f36327e);
    }

    /* renamed from: g */
    public final CrashlyticsReport.Session.Event m43323g(CrashlyticsReport.Session.Event event, C22646p c22646p) {
        List<CrashlyticsReport.Session.Event.RolloutAssignment> listM72149i = c22646p.m72149i();
        if (listM72149i.isEmpty()) {
            return event;
        }
        CrashlyticsReport.Session.Event.Builder builder = event.toBuilder();
        builder.setRollouts(CrashlyticsReport.Session.Event.RolloutsState.builder().setRolloutAssignments(listM72149i).build());
        return builder.build();
    }

    /* renamed from: k */
    public final AbstractC11986b0 m43324k(AbstractC11986b0 abstractC11986b0) {
        if (abstractC11986b0.mo43171b().getFirebaseInstallationId() != null && abstractC11986b0.mo43171b().getFirebaseAuthenticationToken() != null) {
            return abstractC11986b0;
        }
        C11998h0 c11998h0M43226d = this.f36328f.m43226d(true);
        return AbstractC11986b0.m43174a(abstractC11986b0.mo43171b().withFirebaseInstallationId(c11998h0M43226d.m43220b()).withFirebaseAuthenticationToken(c11998h0M43226d.m43219a()), abstractC11986b0.mo43173d(), abstractC11986b0.mo43172c());
    }

    /* renamed from: l */
    public void m43325l(String str, List list, CrashlyticsReport.ApplicationExitInfo applicationExitInfo) {
        C21734g.m69545f().m69547b("SessionReportingCoordinator#finalizeSessionWithNativeEvent");
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            CrashlyticsReport.FilesPayload.File fileMo43207a = ((InterfaceC12006l0) it.next()).mo43207a();
            if (fileMo43207a != null) {
                arrayList.add(fileMo43207a);
            }
        }
        this.f36324b.m73223l(str, CrashlyticsReport.FilesPayload.builder().setFiles(Collections.unmodifiableList(arrayList)).build(), applicationExitInfo);
    }

    /* renamed from: m */
    public void m43326m(long j11, String str) {
        this.f36324b.m73222k(str, j11);
    }

    /* renamed from: n */
    public final ApplicationExitInfo m43327n(String str, List list) {
        long jM73226q = this.f36324b.m73226q(str);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ApplicationExitInfo applicationExitInfoM72179a = C22651e.m72179a(it.next());
            if (applicationExitInfoM72179a.getTimestamp() < jM73226q) {
                return null;
            }
            if (applicationExitInfoM72179a.getReason() == 6) {
                return applicationExitInfoM72179a;
            }
        }
        return null;
    }

    /* renamed from: p */
    public boolean m43328p() {
        return this.f36324b.m73227r();
    }

    /* renamed from: q */
    public SortedSet m43329q() {
        return this.f36324b.m73225p();
    }

    /* renamed from: r */
    public void m43330r(String str, long j11) {
        this.f36324b.m73230x(this.f36323a.m43151e(str, j11));
    }

    /* renamed from: s */
    public final boolean m43331s(Task task) {
        if (!task.mo37733q()) {
            C21734g.m69545f().m69556l("Crashlytics report could not be enqueued to DataTransport", task.mo37728l());
            return false;
        }
        AbstractC11986b0 abstractC11986b0 = (AbstractC11986b0) task.mo37729m();
        C21734g.m69545f().m69547b("Crashlytics report successfully enqueued to DataTransport: " + abstractC11986b0.mo43173d());
        File fileMo43172c = abstractC11986b0.mo43172c();
        if (fileMo43172c.delete()) {
            C21734g.m69545f().m69547b("Deleted report file: " + fileMo43172c.getPath());
            return true;
        }
        C21734g.m69545f().m69555k("Crashlytics could not delete report file: " + fileMo43172c.getPath());
        return true;
    }

    /* renamed from: t */
    public final void m43332t(Throwable th2, Thread thread, String str, final C22633c c22633c, boolean z11) {
        final boolean zEquals = str.equals("crash");
        final CrashlyticsReport.Session.Event eventM43322f = m43322f(this.f36323a.m43150d(th2, thread, str, c22633c.m72064c(), 4, 8, z11), c22633c.m72062a());
        if (z11) {
            this.f36324b.m73229w(eventM43322f, c22633c.m72063b(), zEquals);
        } else {
            this.f36329g.f36367b.m43395e(new Runnable() { // from class: com.google.firebase.crashlytics.internal.common.o0
                @Override // java.lang.Runnable
                public final void run() {
                    C12018r0.m43313a(this.f36311a, eventM43322f, c22633c, zEquals);
                }
            });
        }
    }

    /* renamed from: u */
    public void m43333u(Throwable th2, Thread thread, String str, long j11) {
        C21734g.m69545f().m69553i("Persisting fatal event for session " + str);
        m43332t(th2, thread, "crash", new C22633c(str, j11), true);
    }

    /* renamed from: v */
    public void m43334v(Throwable th2, Thread thread, C22633c c22633c) {
        C21734g.m69545f().m69553i("Persisting non-fatal event for session " + c22633c.m72063b());
        m43332t(th2, thread, "error", c22633c, false);
    }

    /* renamed from: w */
    public void m43335w(String str, List list, C22636f c22636f, C22646p c22646p) {
        ApplicationExitInfo applicationExitInfoM43327n = m43327n(str, list);
        if (applicationExitInfoM43327n == null) {
            C21734g.m69545f().m69553i("No relevant ApplicationExitInfo occurred during session: " + str);
            return;
        }
        CrashlyticsReport.Session.Event eventM43149c = this.f36323a.m43149c(m43316h(applicationExitInfoM43327n));
        C21734g.m69545f().m69547b("Persisting anr for session " + str);
        this.f36324b.m73229w(m43323g(m43320d(eventM43149c, c22636f, c22646p), c22646p), str, true);
    }

    /* renamed from: x */
    public void m43336x() {
        this.f36324b.m73220i();
    }

    /* renamed from: y */
    public Task m43337y(Executor executor) {
        return m43338z(executor, null);
    }

    /* renamed from: z */
    public Task m43338z(Executor executor, String str) {
        List<AbstractC11986b0> listM73228u = this.f36324b.m73228u();
        ArrayList arrayList = new ArrayList();
        for (AbstractC11986b0 abstractC11986b0 : listM73228u) {
            if (str == null || str.equals(abstractC11986b0.mo43173d())) {
                arrayList.add(this.f36325c.m73781c(m43324k(abstractC11986b0), str != null).mo37725i(executor, new InterfaceC15256c() { // from class: com.google.firebase.crashlytics.internal.common.p0
                    @Override // i10.InterfaceC15256c
                    /* renamed from: a */
                    public final Object mo34356a(Task task) {
                        return Boolean.valueOf(this.f36317a.m43331s(task));
                    }
                }));
            }
        }
        return AbstractC15274l.m53187f(arrayList);
    }
}
