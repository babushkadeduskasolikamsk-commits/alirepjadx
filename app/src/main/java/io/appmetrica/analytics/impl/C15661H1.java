package io.appmetrica.analytics.impl;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.WorkerThread;
import com.taobao.process.interaction.ipc.IpcMessageConstants;
import io.appmetrica.analytics.AppMetrica;
import io.appmetrica.analytics.coreapi.internal.executors.ICommonExecutor;
import io.appmetrica.analytics.coreapi.internal.executors.IHandlerExecutor;
import io.appmetrica.analytics.coreutils.internal.p305io.FileUtils;
import io.appmetrica.analytics.internal.CounterConfiguration;
import io.appmetrica.analytics.ndkcrashesapi.internal.NativeCrashServiceConfig;
import io.appmetrica.analytics.ndkcrashesapi.internal.NativeCrashServiceModule;
import io.appmetrica.analytics.networktasks.internal.NetworkServiceLocator;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: io.appmetrica.analytics.impl.H1 */
/* loaded from: classes6.dex */
public final class C15661H1 implements InterfaceC16594t1, InterfaceC16393l0 {

    /* renamed from: a */
    public boolean f46167a;

    /* renamed from: b */
    public final Context f46168b;

    /* renamed from: c */
    public volatile InterfaceC16569s1 f46169c;

    /* renamed from: d */
    public final C16622u4 f46170d;

    /* renamed from: e */
    public final C15902R1 f46171e;

    /* renamed from: f */
    public C16659vg f46172f;

    /* renamed from: g */
    public final C16054X9 f46173g;

    /* renamed from: h */
    public final C16481od f46174h;

    /* renamed from: i */
    public final C16470o2 f46175i;

    /* renamed from: j */
    public final ICommonExecutor f46176j;

    /* renamed from: k */
    public final C15686I1 f46177k;

    /* renamed from: l */
    public final C15611F1 f46178l;

    /* renamed from: m */
    public final C15626Fg f46179m;

    /* renamed from: n */
    public C16299h6 f46180n;

    @MainThread
    public C15661H1(@NonNull Context context, @NonNull InterfaceC16569s1 interfaceC16569s1) {
        this(context, interfaceC16569s1, new C16498p5(context));
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16594t1
    @WorkerThread
    /* renamed from: a */
    public final void mo53762a(Intent intent, int i11) {
        m53841b(intent, i11);
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16594t1
    @WorkerThread
    /* renamed from: b */
    public final void mo53765b(Intent intent) throws NumberFormatException {
        this.f46171e.m54179e(intent);
        if (intent != null) {
            String action = intent.getAction();
            Uri data = intent.getData();
            String encodedAuthority = data == null ? null : data.getEncodedAuthority();
            if ("io.appmetrica.analytics.IAppMetricaService".equals(action) && data != null && data.getPath().equals("/client")) {
                int i11 = Integer.parseInt(data.getQueryParameter(IpcMessageConstants.EXTRA_PID));
                this.f46170d.m55467a(i11, encodedAuthority, data.getQueryParameter("psid"));
                this.f46175i.m55172a(i11);
            }
        }
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16594t1
    @WorkerThread
    /* renamed from: c */
    public final void mo53766c(Intent intent) {
        C15902R1 c15902r1 = this.f46171e;
        if (intent == null) {
            c15902r1.getClass();
            return;
        }
        c15902r1.getClass();
        String action = intent.getAction();
        if (!TextUtils.isEmpty(action)) {
            c15902r1.f46756a.m54956a(action, Integer.valueOf(C15902R1.m54166a(intent)));
        }
        for (Map.Entry entry : c15902r1.f46757b.entrySet()) {
            if (((InterfaceC15855P1) entry.getValue()).mo54002a(intent)) {
                ((InterfaceC15879Q1) entry.getKey()).mo53816a(intent);
            }
        }
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16594t1
    @WorkerThread
    public final void onConfigurationChanged(@NonNull Configuration configuration) {
        C16278ga.f47728C.m54874s().m53740a(configuration);
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16594t1
    @WorkerThread
    public final void onCreate() {
        if (this.f46167a) {
            C16278ga.f47728C.m54874s().m53740a(this.f46168b.getResources().getConfiguration());
        } else {
            this.f46173g.m54426b(this.f46168b);
            C16278ga c16278ga = C16278ga.f47728C;
            synchronized (c16278ga) {
                c16278ga.f47730B.initAsync();
                c16278ga.f47751u.m55400b(c16278ga.f47731a);
                c16278ga.f47751u.m55399a(new C16341in(c16278ga.f47730B));
                NetworkServiceLocator.init();
                c16278ga.m54864i().m55312a(c16278ga.f47747q);
                c16278ga.m54856A();
            }
            AbstractC16537qj.f48408a.m55362e();
            C16589sl c16589sl = C16278ga.f47728C.f47751u;
            C16539ql c16539qlM55398a = c16589sl.m55398a();
            C16539ql c16539qlM55398a2 = c16589sl.m55398a();
            C15818Nc c15818NcM54868m = C16278ga.f47728C.m54868m();
            c15818NcM54868m.m54094a(new C16637uj(new C15770Lc(this.f46171e)), c16539qlM55398a2);
            c16589sl.m55399a(c15818NcM54868m);
            ((C15730Jk) C16278ga.f47728C.m54879x()).getClass();
            C15902R1 c15902r1 = this.f46171e;
            c15902r1.f46757b.put(new C15636G1(this), new C15807N1(c15902r1));
            C16278ga.f47728C.m54865j().init();
            C15972U c15972uM54877v = C16278ga.f47728C.m54877v();
            Context context = this.f46168b;
            c15972uM54877v.f46902c = c16539qlM55398a;
            c15972uM54877v.mo54307b(context);
            C15686I1 c15686i1 = this.f46177k;
            Context context2 = this.f46168b;
            C16622u4 c16622u4 = this.f46170d;
            c15686i1.getClass();
            this.f46172f = new C16659vg(context2, c16622u4, C16278ga.f47728C.f47734d.m53645e(), new C15982U9());
            AppMetrica.getReporter(this.f46168b, "20799a27-fa80-4b36-b2db-0f8141f24180");
            File crashesDirectory = FileUtils.getCrashesDirectory(this.f46168b);
            if (crashesDirectory != null) {
                C15686I1 c15686i12 = this.f46177k;
                C15611F1 c15611f1 = this.f46178l;
                c15686i12.getClass();
                this.f46180n = new C16299h6(new FileObserverC16324i6(crashesDirectory, c15611f1, new C15982U9()), crashesDirectory, new C16349j6());
                this.f46176j.execute(new RunnableC16558rf(crashesDirectory, this.f46178l, C15958T9.m54285a(this.f46168b)));
                C16299h6 c16299h6 = this.f46180n;
                C16349j6 c16349j6 = c16299h6.f47803c;
                File file = c16299h6.f47802b;
                c16349j6.getClass();
                if (file != null) {
                    if (!file.exists()) {
                        file.mkdir();
                    } else if (!file.isDirectory() && file.delete()) {
                        file.mkdir();
                    }
                }
                c16299h6.f47801a.startWatching();
            }
            C16481od c16481od = this.f46174h;
            Context context3 = this.f46168b;
            C16659vg c16659vg = this.f46172f;
            c16481od.getClass();
            File nativeCrashDirectory = FileUtils.getNativeCrashDirectory(context3);
            C16431md c16431md = null;
            String absolutePath = nativeCrashDirectory != null ? nativeCrashDirectory.getAbsolutePath() : null;
            if (absolutePath != null) {
                c16481od.f48298a.init(context3, new NativeCrashServiceConfig(absolutePath));
                C16431md c16431md2 = new C16431md(c16659vg, new C16456nd(c16481od));
                c16481od.f48299b = c16431md2;
                c16431md2.m55108a(c16481od.f48298a.getAllCrashes());
                NativeCrashServiceModule nativeCrashServiceModule = c16481od.f48298a;
                C16431md c16431md3 = c16481od.f48299b;
                if (c16431md3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("crashReporter");
                } else {
                    c16431md = c16431md3;
                }
                nativeCrashServiceModule.setDefaultCrashHandler(c16431md);
            }
            new RunnableC15811N5(CollectionsKt.listOf(new RunnableC15501Ag())).run();
            this.f46167a = true;
        }
        C16278ga.f47728C.m54864i().m55311a();
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16594t1
    @MainThread
    public final void onDestroy() {
        C16554rb c16554rbM54864i = C16278ga.f47728C.m54864i();
        synchronized (c16554rbM54864i) {
            Iterator it = c16554rbM54864i.f48473c.iterator();
            while (it.hasNext()) {
                ((InterfaceC15529Bj) it.next()).onDestroy();
            }
        }
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16594t1
    @WorkerThread
    public final void pauseUserSession(@NonNull Bundle bundle) {
        C16035We c16035We;
        bundle.setClassLoader(C16035We.class.getClassLoader());
        String str = C16035We.f47022c;
        try {
            c16035We = (C16035We) bundle.getParcelable("PROCESS_CFG_OBJ");
        } catch (Throwable unused) {
            c16035We = null;
        }
        Integer asInteger = c16035We != null ? c16035We.f47023a.getAsInteger("PROCESS_CFG_PROCESS_ID") : null;
        if (asInteger != null) {
            this.f46175i.m55173b(asInteger.intValue());
        }
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16594t1
    @WorkerThread
    public final void reportData(int i11, Bundle bundle) {
        this.f46179m.getClass();
        List listEmptyList = (List) C16278ga.f47728C.f47752v.f48830a.get(Integer.valueOf(i11));
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        if (listEmptyList.isEmpty()) {
            return;
        }
        Iterator it = listEmptyList.iterator();
        while (it.hasNext()) {
            ((InterfaceC16662vj) it.next()).reportData(i11, bundle);
        }
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16594t1
    @WorkerThread
    public final void resumeUserSession(@NonNull Bundle bundle) {
        C16035We c16035We;
        bundle.setClassLoader(C16035We.class.getClassLoader());
        String str = C16035We.f47022c;
        try {
            c16035We = (C16035We) bundle.getParcelable("PROCESS_CFG_OBJ");
        } catch (Throwable unused) {
            c16035We = null;
        }
        Integer asInteger = c16035We != null ? c16035We.f47023a.getAsInteger("PROCESS_CFG_PROCESS_ID") : null;
        if (asInteger != null) {
            this.f46175i.m55174c(asInteger.intValue());
        }
    }

    public C15661H1(Context context, InterfaceC16569s1 interfaceC16569s1, C16498p5 c16498p5) {
        this(context, interfaceC16569s1, new C16622u4(context, c16498p5), new C15902R1(), C16054X9.f47078d, C16278ga.m54855h().m54859c(), C16278ga.m54855h().m54876u().m53645e(), new C15686I1());
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16594t1
    @WorkerThread
    /* renamed from: a */
    public final void mo53763a(Intent intent, int i11, int i12) {
        m53841b(intent, i12);
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16594t1
    @WorkerThread
    /* renamed from: a */
    public final void mo53761a(Intent intent) {
        C15902R1 c15902r1 = this.f46171e;
        if (intent != null) {
            c15902r1.getClass();
            String action = intent.getAction();
            if (!TextUtils.isEmpty(action)) {
                c15902r1.f46756a.m54956a(action, Integer.valueOf(C15902R1.m54166a(intent)));
            }
            for (Map.Entry entry : c15902r1.f46757b.entrySet()) {
                if (((InterfaceC15855P1) entry.getValue()).mo54002a(intent)) {
                    ((InterfaceC15879Q1) entry.getKey()).mo53816a(intent);
                }
            }
            return;
        }
        c15902r1.getClass();
    }

    public C15661H1(Context context, InterfaceC16569s1 interfaceC16569s1, C16622u4 c16622u4, C15902R1 c15902r1, C16054X9 c16054x9, C16470o2 c16470o2, IHandlerExecutor iHandlerExecutor, C15686I1 c15686i1) {
        this.f46167a = false;
        this.f46178l = new C15611F1(this);
        this.f46168b = context;
        this.f46169c = interfaceC16569s1;
        this.f46170d = c16622u4;
        this.f46171e = c15902r1;
        this.f46173g = c16054x9;
        this.f46175i = c16470o2;
        this.f46176j = iHandlerExecutor;
        this.f46177k = c15686i1;
        this.f46174h = C16278ga.m54855h().m54870o();
        this.f46179m = new C15626Fg();
    }

    /* renamed from: b */
    public final void m53841b(Intent intent, int i11) {
        Bundle extras;
        C16297h4 c16297h4M54910a;
        if (intent != null) {
            intent.getExtras().setClassLoader(CounterConfiguration.class.getClassLoader());
            if (intent.getData() != null && (c16297h4M54910a = C16297h4.m54910a(this.f46168b, (extras = intent.getExtras()))) != null) {
                C15954T5 c15954t5M54255b = C15954T5.m54255b(extras);
                if (!(c15954t5M54255b.m54281l() | c15954t5M54255b.m54282m())) {
                    try {
                        C16659vg c16659vg = this.f46172f;
                        C16422m4 c16422m4M55097a = C16422m4.m55097a(c16297h4M54910a);
                        C15639G4 c15639g4 = new C15639G4(c16297h4M54910a);
                        c16659vg.f48784c.m55466a(c16422m4M55097a, c15639g4).mo53831a(c15954t5M54255b, c15639g4);
                        c16659vg.f48784c.m55467a(c16422m4M55097a.f48130c.intValue(), c16422m4M55097a.f48129b, c16422m4M55097a.f48131d);
                    } catch (Throwable unused) {
                    }
                }
            }
        }
        ((C16519q1) this.f46169c).f48371a.stopSelfResult(i11);
    }

    @WorkerThread
    /* renamed from: a */
    public final void m53839a(Bundle bundle) {
        bundle.setClassLoader(CounterConfiguration.class.getClassLoader());
        C15954T5.m54255b(bundle);
        C16659vg c16659vg = this.f46172f;
        C15954T5 c15954t5M54255b = C15954T5.m54255b(bundle);
        c16659vg.getClass();
        if (c15954t5M54255b.m54282m()) {
            return;
        }
        c16659vg.f48783b.execute(new RunnableC15822Ng(c16659vg.f48782a, c15954t5M54255b, bundle, c16659vg.f48784c));
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16594t1
    /* renamed from: a */
    public final void mo53764a(@NonNull InterfaceC16569s1 interfaceC16569s1) {
        this.f46169c = interfaceC16569s1;
    }

    @WorkerThread
    /* renamed from: a */
    public final void m53840a(@NonNull File file) {
        C16659vg c16659vg = this.f46172f;
        c16659vg.getClass();
        C16179cb c16179cb = new C16179cb();
        c16659vg.f48783b.execute(new RunnableC16533qf(file, c16179cb, c16179cb, new C16559rg(c16659vg)));
    }
}
