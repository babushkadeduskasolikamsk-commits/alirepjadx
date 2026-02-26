package com.google.firebase.perf.session.gauges;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.annotation.Keep;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import b50.C3292c;
import b50.C3298i;
import b50.C3301l;
import c50.C3613k;
import com.google.firebase.components.C11950u;
import com.google.firebase.perf.config.C12159a;
import com.google.firebase.perf.p116v1.ApplicationProcessState;
import com.google.firebase.perf.p116v1.C12229b;
import com.google.firebase.perf.p116v1.C12231d;
import com.google.firebase.perf.p116v1.C12232e;
import com.google.firebase.perf.p116v1.C12233f;
import com.google.firebase.perf.session.PerfSession;
import com.google.firebase.perf.session.gauges.GaugeManager;
import com.google.firebase.perf.util.Timer;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import k40.InterfaceC17676b;
import w40.C22673a;

@Keep
/* loaded from: classes.dex */
public class GaugeManager {
    private static final long APPROX_NUMBER_OF_DATA_POINTS_PER_GAUGE_METRIC = 20;
    private static final long INVALID_GAUGE_COLLECTION_FREQUENCY = -1;
    private static final long TIME_TO_WAIT_BEFORE_FLUSHING_GAUGES_QUEUE_MS = 20;
    private ApplicationProcessState applicationProcessState;
    private final C12159a configResolver;
    private final C11950u cpuGaugeCollector;

    @Nullable
    private ScheduledFuture gaugeManagerDataCollectionJob;
    private final C11950u gaugeManagerExecutor;

    @Nullable
    private C3298i gaugeMetadataManager;
    private final C11950u memoryGaugeCollector;

    @Nullable
    private String sessionId;
    private final C3613k transportManager;
    private static final C22673a logger = C22673a.m72213e();
    private static final GaugeManager instance = new GaugeManager();

    /* renamed from: com.google.firebase.perf.session.gauges.GaugeManager$a */
    /* loaded from: classes5.dex */
    public static /* synthetic */ class C12191a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f36693a;

        static {
            int[] iArr = new int[ApplicationProcessState.values().length];
            f36693a = iArr;
            try {
                iArr[ApplicationProcessState.BACKGROUND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f36693a[ApplicationProcessState.FOREGROUND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    @SuppressLint({"ThreadPoolCreation"})
    private GaugeManager() {
        this(new C11950u(new InterfaceC17676b() { // from class: b50.f
            @Override // k40.InterfaceC17676b
            public final Object get() {
                return Executors.newSingleThreadScheduledExecutor();
            }
        }), C3613k.m15724k(), C12159a.m43689g(), null, new C11950u(new InterfaceC17676b() { // from class: b50.g
            @Override // k40.InterfaceC17676b
            public final Object get() {
                return GaugeManager.m43855c();
            }
        }), new C11950u(new InterfaceC17676b() { // from class: b50.h
            @Override // k40.InterfaceC17676b
            public final Object get() {
                return GaugeManager.m43854b();
            }
        }));
    }

    /* renamed from: b */
    public static /* synthetic */ C3301l m43854b() {
        return new C3301l();
    }

    /* renamed from: c */
    public static /* synthetic */ C3292c m43855c() {
        return new C3292c();
    }

    private long getCpuGaugeCollectionFrequencyMs(ApplicationProcessState applicationProcessState) {
        int i11 = C12191a.f36693a[applicationProcessState.ordinal()];
        long jM43730z = i11 != 1 ? i11 != 2 ? -1L : this.configResolver.m43730z() : this.configResolver.m43729y();
        if (C3292c.m14945f(jM43730z)) {
            return -1L;
        }
        return jM43730z;
    }

    private C12232e getGaugeMetadata() {
        return (C12232e) C12232e.m44023X().m44028C(this.gaugeMetadataManager.m14954a()).m44029D(this.gaugeMetadataManager.m14955b()).m44030E(this.gaugeMetadataManager.m14956c()).m45068r();
    }

    public static synchronized GaugeManager getInstance() {
        return instance;
    }

    private long getMemoryGaugeCollectionFrequencyMs(ApplicationProcessState applicationProcessState) {
        int i11 = C12191a.f36693a[applicationProcessState.ordinal()];
        long jM43692C = i11 != 1 ? i11 != 2 ? -1L : this.configResolver.m43692C() : this.configResolver.m43691B();
        if (C3301l.m14959e(jM43692C)) {
            return -1L;
        }
        return jM43692C;
    }

    private boolean startCollectingCpuMetrics(long j11, Timer timer) {
        if (j11 == -1) {
            logger.m72214a("Invalid Cpu Metrics collection frequency. Did not collect Cpu Metrics.");
            return false;
        }
        ((C3292c) this.cpuGaugeCollector.get()).m14951i(j11, timer);
        return true;
    }

    private boolean startCollectingMemoryMetrics(long j11, Timer timer) {
        if (j11 == -1) {
            logger.m72214a("Invalid Memory Metrics collection frequency. Did not collect Memory Metrics.");
            return false;
        }
        ((C3301l) this.memoryGaugeCollector.get()).m14964h(j11, timer);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void syncFlush(String str, ApplicationProcessState applicationProcessState) {
        C12233f.b bVarM44037g0 = C12233f.m44037g0();
        while (!((C3292c) this.cpuGaugeCollector.get()).f11708a.isEmpty()) {
            bVarM44037g0.m44050D((C12231d) ((C3292c) this.cpuGaugeCollector.get()).f11708a.poll());
        }
        while (!((C3301l) this.memoryGaugeCollector.get()).f11731b.isEmpty()) {
            bVarM44037g0.m44049C((C12229b) ((C3301l) this.memoryGaugeCollector.get()).f11731b.poll());
        }
        bVarM44037g0.m44052F(str);
        this.transportManager.m15742v((C12233f) bVarM44037g0.m45068r(), applicationProcessState);
    }

    public void collectGaugeMetricOnce(Timer timer) {
        collectGaugeMetricOnce((C3292c) this.cpuGaugeCollector.get(), (C3301l) this.memoryGaugeCollector.get(), timer);
    }

    public void initializeGaugeMetadataManager(Context context) {
        this.gaugeMetadataManager = new C3298i(context);
    }

    public boolean logGaugeMetadata(String str, ApplicationProcessState applicationProcessState) {
        if (this.gaugeMetadataManager == null) {
            return false;
        }
        this.transportManager.m15742v((C12233f) C12233f.m44037g0().m44052F(str).m44051E(getGaugeMetadata()).m45068r(), applicationProcessState);
        return true;
    }

    public void startCollectingGauges(PerfSession perfSession, final ApplicationProcessState applicationProcessState) {
        if (this.sessionId != null) {
            stopCollectingGauges();
        }
        long jStartCollectingGauges = startCollectingGauges(applicationProcessState, perfSession.m43844d());
        if (jStartCollectingGauges == -1) {
            logger.m72222j("Invalid gauge collection frequency. Unable to start collecting Gauges.");
            return;
        }
        final String strM43848h = perfSession.m43848h();
        this.sessionId = strM43848h;
        this.applicationProcessState = applicationProcessState;
        try {
            long j11 = jStartCollectingGauges * 20;
            this.gaugeManagerDataCollectionJob = ((ScheduledExecutorService) this.gaugeManagerExecutor.get()).scheduleAtFixedRate(new Runnable() { // from class: b50.e
                @Override // java.lang.Runnable
                public final void run() {
                    this.f11717a.syncFlush(strM43848h, applicationProcessState);
                }
            }, j11, j11, TimeUnit.MILLISECONDS);
        } catch (RejectedExecutionException e11) {
            logger.m72222j("Unable to start collecting Gauges: " + e11.getMessage());
        }
    }

    public void stopCollectingGauges() {
        final String str = this.sessionId;
        if (str == null) {
            return;
        }
        final ApplicationProcessState applicationProcessState = this.applicationProcessState;
        ((C3292c) this.cpuGaugeCollector.get()).m14952j();
        ((C3301l) this.memoryGaugeCollector.get()).m14965i();
        ScheduledFuture scheduledFuture = this.gaugeManagerDataCollectionJob;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        ((ScheduledExecutorService) this.gaugeManagerExecutor.get()).schedule(new Runnable() { // from class: b50.d
            @Override // java.lang.Runnable
            public final void run() {
                this.f11714a.syncFlush(str, applicationProcessState);
            }
        }, 20L, TimeUnit.MILLISECONDS);
        this.sessionId = null;
        this.applicationProcessState = ApplicationProcessState.APPLICATION_PROCESS_STATE_UNKNOWN;
    }

    private static void collectGaugeMetricOnce(C3292c c3292c, C3301l c3301l, Timer timer) {
        c3292c.m14946c(timer);
        c3301l.m14960c(timer);
    }

    @VisibleForTesting
    public GaugeManager(C11950u c11950u, C3613k c3613k, C12159a c12159a, C3298i c3298i, C11950u c11950u2, C11950u c11950u3) {
        this.gaugeManagerDataCollectionJob = null;
        this.sessionId = null;
        this.applicationProcessState = ApplicationProcessState.APPLICATION_PROCESS_STATE_UNKNOWN;
        this.gaugeManagerExecutor = c11950u;
        this.transportManager = c3613k;
        this.configResolver = c12159a;
        this.gaugeMetadataManager = c3298i;
        this.cpuGaugeCollector = c11950u2;
        this.memoryGaugeCollector = c11950u3;
    }

    private long startCollectingGauges(ApplicationProcessState applicationProcessState, Timer timer) {
        long cpuGaugeCollectionFrequencyMs = getCpuGaugeCollectionFrequencyMs(applicationProcessState);
        if (!startCollectingCpuMetrics(cpuGaugeCollectionFrequencyMs, timer)) {
            cpuGaugeCollectionFrequencyMs = -1;
        }
        long memoryGaugeCollectionFrequencyMs = getMemoryGaugeCollectionFrequencyMs(applicationProcessState);
        return startCollectingMemoryMetrics(memoryGaugeCollectionFrequencyMs, timer) ? cpuGaugeCollectionFrequencyMs == -1 ? memoryGaugeCollectionFrequencyMs : Math.min(cpuGaugeCollectionFrequencyMs, memoryGaugeCollectionFrequencyMs) : cpuGaugeCollectionFrequencyMs;
    }
}
