package com.google.firebase.crashlytics.internal.common;

import a40.C0114e;
import a40.InterfaceC0113d;
import android.content.Context;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import android.text.TextUtils;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import com.google.firebase.crashlytics.internal.settings.InterfaceC12082i;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import t30.C21736i;

/* renamed from: com.google.firebase.crashlytics.internal.common.a0 */
/* loaded from: classes.dex */
public class C11984a0 {

    /* renamed from: g */
    public static final Map f36204g;

    /* renamed from: h */
    public static final String f36205h;

    /* renamed from: a */
    public final Context f36206a;

    /* renamed from: b */
    public final C12000i0 f36207b;

    /* renamed from: c */
    public final C11983a f36208c;

    /* renamed from: d */
    public final InterfaceC0113d f36209d;

    /* renamed from: e */
    public final InterfaceC12082i f36210e;

    /* renamed from: f */
    public final C21736i f36211f = C21736i.f64155a;

    static {
        HashMap map = new HashMap();
        f36204g = map;
        map.put("armeabi", 5);
        map.put("armeabi-v7a", 6);
        map.put("arm64-v8a", 9);
        map.put("x86", 0);
        map.put("x86_64", 1);
        f36205h = String.format(Locale.US, "Crashlytics Android SDK/%s", "19.4.4");
    }

    public C11984a0(Context context, C12000i0 c12000i0, C11983a c11983a, InterfaceC0113d interfaceC0113d, InterfaceC12082i interfaceC12082i) {
        this.f36206a = context;
        this.f36207b = c12000i0;
        this.f36208c = c11983a;
        this.f36209d = interfaceC0113d;
        this.f36210e = interfaceC12082i;
    }

    /* renamed from: f */
    public static long m43144f(long j11) {
        if (j11 > 0) {
            return j11;
        }
        return 0L;
    }

    /* renamed from: g */
    public static int m43145g() {
        Integer num;
        String str = Build.CPU_ABI;
        if (TextUtils.isEmpty(str) || (num = (Integer) f36204g.get(str.toLowerCase(Locale.US))) == null) {
            return 7;
        }
        return num.intValue();
    }

    /* renamed from: A */
    public final CrashlyticsReport.Session.Event.Application.ProcessDetails m43146A(CrashlyticsReport.ApplicationExitInfo applicationExitInfo) {
        return this.f36211f.m69558a(applicationExitInfo.getProcessName(), applicationExitInfo.getPid(), applicationExitInfo.getImportance());
    }

    /* renamed from: a */
    public final CrashlyticsReport.ApplicationExitInfo m43147a(CrashlyticsReport.ApplicationExitInfo applicationExitInfo) {
        List<CrashlyticsReport.ApplicationExitInfo.BuildIdMappingForArch> listUnmodifiableList;
        if (!this.f36210e.mo43430b().f36388b.f36397c || this.f36208c.f36198c.size() <= 0) {
            listUnmodifiableList = null;
        } else {
            ArrayList arrayList = new ArrayList();
            for (C11993f c11993f : this.f36208c.f36198c) {
                arrayList.add(CrashlyticsReport.ApplicationExitInfo.BuildIdMappingForArch.builder().setLibraryName(c11993f.m43201c()).setArch(c11993f.m43199a()).setBuildId(c11993f.m43200b()).build());
            }
            listUnmodifiableList = Collections.unmodifiableList(arrayList);
        }
        return CrashlyticsReport.ApplicationExitInfo.builder().setImportance(applicationExitInfo.getImportance()).setProcessName(applicationExitInfo.getProcessName()).setReasonCode(applicationExitInfo.getReasonCode()).setTimestamp(applicationExitInfo.getTimestamp()).setPid(applicationExitInfo.getPid()).setPss(applicationExitInfo.getPss()).setRss(applicationExitInfo.getRss()).setTraceFile(applicationExitInfo.getTraceFile()).setBuildIdMappingForArch(listUnmodifiableList).build();
    }

    /* renamed from: b */
    public final CrashlyticsReport.Builder m43148b() {
        return CrashlyticsReport.builder().setSdkVersion("19.4.4").setGmpAppId(this.f36208c.f36196a).setInstallationUuid(this.f36207b.mo43224a().mo43175c()).setFirebaseInstallationId(this.f36207b.mo43224a().mo43177e()).setFirebaseAuthenticationToken(this.f36207b.mo43224a().mo43176d()).setBuildVersion(this.f36208c.f36201f).setDisplayVersion(this.f36208c.f36202g).setPlatform(4);
    }

    /* renamed from: c */
    public CrashlyticsReport.Session.Event m43149c(CrashlyticsReport.ApplicationExitInfo applicationExitInfo) {
        int i11 = this.f36206a.getResources().getConfiguration().orientation;
        return CrashlyticsReport.Session.Event.builder().setType("anr").setTimestamp(applicationExitInfo.getTimestamp()).setApp(m43155k(i11, m43147a(applicationExitInfo))).setDevice(m43156l(i11)).build();
    }

    /* renamed from: d */
    public CrashlyticsReport.Session.Event m43150d(Throwable th2, Thread thread, String str, long j11, int i11, int i12, boolean z11) {
        int i13 = this.f36206a.getResources().getConfiguration().orientation;
        return CrashlyticsReport.Session.Event.builder().setType(str).setTimestamp(j11).setApp(m43154j(i13, C0114e.m386a(th2, this.f36209d), thread, i11, i12, z11)).setDevice(m43156l(i13)).build();
    }

    /* renamed from: e */
    public CrashlyticsReport m43151e(String str, long j11) {
        return m43148b().setSession(m43164t(str, j11)).build();
    }

    /* renamed from: h */
    public final CrashlyticsReport.Session.Event.Application.Execution.BinaryImage m43152h() {
        return CrashlyticsReport.Session.Event.Application.Execution.BinaryImage.builder().setBaseAddress(0L).setSize(0L).setName(this.f36208c.f36200e).setUuid(this.f36208c.f36197b).build();
    }

    /* renamed from: i */
    public final List m43153i() {
        return Collections.singletonList(m43152h());
    }

    /* renamed from: j */
    public final CrashlyticsReport.Session.Event.Application m43154j(int i11, C0114e c0114e, Thread thread, int i12, int i13, boolean z11) {
        Boolean boolValueOf;
        CrashlyticsReport.Session.Event.Application.ProcessDetails processDetailsM69561e = this.f36211f.m69561e(this.f36206a);
        if (processDetailsM69561e.getImportance() > 0) {
            boolValueOf = Boolean.valueOf(processDetailsM69561e.getImportance() != 100);
        } else {
            boolValueOf = null;
        }
        return CrashlyticsReport.Session.Event.Application.builder().setBackground(boolValueOf).setCurrentProcessDetails(processDetailsM69561e).setAppProcessDetails(this.f36211f.m69560d(this.f36206a)).setUiOrientation(i11).setExecution(m43159o(c0114e, thread, i12, i13, z11)).build();
    }

    /* renamed from: k */
    public final CrashlyticsReport.Session.Event.Application m43155k(int i11, CrashlyticsReport.ApplicationExitInfo applicationExitInfo) {
        return CrashlyticsReport.Session.Event.Application.builder().setBackground(Boolean.valueOf(applicationExitInfo.getImportance() != 100)).setCurrentProcessDetails(m43146A(applicationExitInfo)).setUiOrientation(i11).setExecution(m43160p(applicationExitInfo)).build();
    }

    /* renamed from: l */
    public final CrashlyticsReport.Session.Event.Device m43156l(int i11) {
        C11991e c11991eM43183a = C11991e.m43183a(this.f36206a);
        Float fM43186b = c11991eM43183a.m43186b();
        Double dValueOf = fM43186b != null ? Double.valueOf(fM43186b.doubleValue()) : null;
        int iM43187c = c11991eM43183a.m43187c();
        boolean zM43129n = CommonUtils.m43129n(this.f36206a);
        return CrashlyticsReport.Session.Event.Device.builder().setBatteryLevel(dValueOf).setBatteryVelocity(iM43187c).setProximityOn(zM43129n).setOrientation(i11).setRamUsed(m43144f(CommonUtils.m43117b(this.f36206a) - CommonUtils.m43116a(this.f36206a))).setDiskUsed(CommonUtils.m43118c(Environment.getDataDirectory().getPath())).build();
    }

    /* renamed from: m */
    public final CrashlyticsReport.Session.Event.Application.Execution.Exception m43157m(C0114e c0114e, int i11, int i12) {
        return m43158n(c0114e, i11, i12, 0);
    }

    /* renamed from: n */
    public final CrashlyticsReport.Session.Event.Application.Execution.Exception m43158n(C0114e c0114e, int i11, int i12, int i13) {
        String str = c0114e.f216b;
        String str2 = c0114e.f215a;
        StackTraceElement[] stackTraceElementArr = c0114e.f217c;
        int i14 = 0;
        if (stackTraceElementArr == null) {
            stackTraceElementArr = new StackTraceElement[0];
        }
        C0114e c0114e2 = c0114e.f218d;
        if (i13 >= i12) {
            C0114e c0114e3 = c0114e2;
            while (c0114e3 != null) {
                c0114e3 = c0114e3.f218d;
                i14++;
            }
        }
        CrashlyticsReport.Session.Event.Application.Execution.Exception.Builder overflowCount = CrashlyticsReport.Session.Event.Application.Execution.Exception.builder().setType(str).setReason(str2).setFrames(m43162r(stackTraceElementArr, i11)).setOverflowCount(i14);
        if (c0114e2 != null && i14 == 0) {
            overflowCount.setCausedBy(m43158n(c0114e2, i11, i12, i13 + 1));
        }
        return overflowCount.build();
    }

    /* renamed from: o */
    public final CrashlyticsReport.Session.Event.Application.Execution m43159o(C0114e c0114e, Thread thread, int i11, int i12, boolean z11) {
        return CrashlyticsReport.Session.Event.Application.Execution.builder().setThreads(m43170z(c0114e, thread, i11, z11)).setException(m43157m(c0114e, i11, i12)).setSignal(m43167w()).setBinaries(m43153i()).build();
    }

    /* renamed from: p */
    public final CrashlyticsReport.Session.Event.Application.Execution m43160p(CrashlyticsReport.ApplicationExitInfo applicationExitInfo) {
        return CrashlyticsReport.Session.Event.Application.Execution.builder().setAppExitInfo(applicationExitInfo).setSignal(m43167w()).setBinaries(m43153i()).build();
    }

    /* renamed from: q */
    public final CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame m43161q(StackTraceElement stackTraceElement, CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame.Builder builder) {
        long lineNumber = 0;
        long jMax = stackTraceElement.isNativeMethod() ? Math.max(stackTraceElement.getLineNumber(), 0L) : 0L;
        String str = stackTraceElement.getClassName() + "." + stackTraceElement.getMethodName();
        String fileName = stackTraceElement.getFileName();
        if (!stackTraceElement.isNativeMethod() && stackTraceElement.getLineNumber() > 0) {
            lineNumber = stackTraceElement.getLineNumber();
        }
        return builder.setPc(jMax).setSymbol(str).setFile(fileName).setOffset(lineNumber).build();
    }

    /* renamed from: r */
    public final List m43162r(StackTraceElement[] stackTraceElementArr, int i11) {
        ArrayList arrayList = new ArrayList();
        for (StackTraceElement stackTraceElement : stackTraceElementArr) {
            arrayList.add(m43161q(stackTraceElement, CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame.builder().setImportance(i11)));
        }
        return Collections.unmodifiableList(arrayList);
    }

    /* renamed from: s */
    public final CrashlyticsReport.Session.Application m43163s() {
        return CrashlyticsReport.Session.Application.builder().setIdentifier(this.f36207b.m43227f()).setVersion(this.f36208c.f36201f).setDisplayVersion(this.f36208c.f36202g).setInstallationUuid(this.f36207b.mo43224a().mo43175c()).setDevelopmentPlatform(this.f36208c.f36203h.m69540d()).setDevelopmentPlatformVersion(this.f36208c.f36203h.m69541e()).build();
    }

    /* renamed from: t */
    public final CrashlyticsReport.Session m43164t(String str, long j11) {
        return CrashlyticsReport.Session.builder().setStartedAt(j11).setIdentifier(str).setGenerator(f36205h).setApp(m43163s()).setOs(m43166v()).setDevice(m43165u()).setGeneratorType(3).build();
    }

    /* renamed from: u */
    public final CrashlyticsReport.Session.Device m43165u() {
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        int iM43145g = m43145g();
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        long jM43117b = CommonUtils.m43117b(this.f36206a);
        long blockCount = statFs.getBlockCount() * statFs.getBlockSize();
        boolean zM43139x = CommonUtils.m43139x();
        int iM43127l = CommonUtils.m43127l();
        return CrashlyticsReport.Session.Device.builder().setArch(iM43145g).setModel(Build.MODEL).setCores(iAvailableProcessors).setRam(jM43117b).setDiskSpace(blockCount).setSimulator(zM43139x).setState(iM43127l).setManufacturer(Build.MANUFACTURER).setModelClass(Build.PRODUCT).build();
    }

    /* renamed from: v */
    public final CrashlyticsReport.Session.OperatingSystem m43166v() {
        return CrashlyticsReport.Session.OperatingSystem.builder().setPlatform(3).setVersion(Build.VERSION.RELEASE).setBuildVersion(Build.VERSION.CODENAME).setJailbroken(CommonUtils.m43140y()).build();
    }

    /* renamed from: w */
    public final CrashlyticsReport.Session.Event.Application.Execution.Signal m43167w() {
        return CrashlyticsReport.Session.Event.Application.Execution.Signal.builder().setName("0").setCode("0").setAddress(0L).build();
    }

    /* renamed from: x */
    public final CrashlyticsReport.Session.Event.Application.Execution.Thread m43168x(Thread thread, StackTraceElement[] stackTraceElementArr) {
        return m43169y(thread, stackTraceElementArr, 0);
    }

    /* renamed from: y */
    public final CrashlyticsReport.Session.Event.Application.Execution.Thread m43169y(Thread thread, StackTraceElement[] stackTraceElementArr, int i11) {
        return CrashlyticsReport.Session.Event.Application.Execution.Thread.builder().setName(thread.getName()).setImportance(i11).setFrames(m43162r(stackTraceElementArr, i11)).build();
    }

    /* renamed from: z */
    public final List m43170z(C0114e c0114e, Thread thread, int i11, boolean z11) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(m43169y(thread, c0114e.f217c, i11));
        if (z11) {
            for (Map.Entry<Thread, StackTraceElement[]> entry : Thread.getAllStackTraces().entrySet()) {
                Thread key = entry.getKey();
                if (!key.equals(thread)) {
                    arrayList.add(m43168x(key, this.f36209d.mo383a(entry.getValue())));
                }
            }
        }
        return Collections.unmodifiableList(arrayList);
    }
}
