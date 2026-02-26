package io.appmetrica.analytics.billingv6.internal;

import android.content.Context;
import androidx.annotation.WorkerThread;
import com.android.billingclient.api.BillingClient;
import io.appmetrica.analytics.billinginterface.internal.config.BillingConfig;
import io.appmetrica.analytics.billinginterface.internal.library.UtilsProvider;
import io.appmetrica.analytics.billinginterface.internal.monitor.BillingMonitor;
import io.appmetrica.analytics.billinginterface.internal.storage.BillingInfoManager;
import io.appmetrica.analytics.billinginterface.internal.storage.BillingInfoSender;
import io.appmetrica.analytics.billinginterface.internal.storage.BillingInfoStorage;
import io.appmetrica.analytics.billinginterface.internal.update.UpdatePolicy;
import io.appmetrica.analytics.billingv6.impl.C15430d;
import io.appmetrica.analytics.billingv6.impl.C15431e;
import io.appmetrica.analytics.billingv6.impl.C15433g;
import io.appmetrica.analytics.billingv6.impl.C15445s;
import io.appmetrica.analytics.billingv6.impl.C15447u;
import io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\b\u0010\u0003\u001a\u00020\u0002H\u0017J\u0012\u0010\u0006\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¨\u0006\u0016"}, m57991d2 = {"Lio/appmetrica/analytics/billingv6/internal/BillingLibraryMonitor;", "Lio/appmetrica/analytics/billinginterface/internal/monitor/BillingMonitor;", "", "onSessionResumed", "Lio/appmetrica/analytics/billinginterface/internal/config/BillingConfig;", "billingConfig", "onBillingConfigChanged", "Landroid/content/Context;", "context", "Ljava/util/concurrent/Executor;", "workerExecutor", "uiExecutor", "Lio/appmetrica/analytics/billinginterface/internal/storage/BillingInfoStorage;", "billingInfoStorage", "Lio/appmetrica/analytics/billinginterface/internal/storage/BillingInfoSender;", "billingInfoSender", "Lio/appmetrica/analytics/billinginterface/internal/storage/BillingInfoManager;", "billingInfoManager", "Lio/appmetrica/analytics/billinginterface/internal/update/UpdatePolicy;", "updatePolicy", "<init>", "(Landroid/content/Context;Ljava/util/concurrent/Executor;Ljava/util/concurrent/Executor;Lio/appmetrica/analytics/billinginterface/internal/storage/BillingInfoStorage;Lio/appmetrica/analytics/billinginterface/internal/storage/BillingInfoSender;Lio/appmetrica/analytics/billinginterface/internal/storage/BillingInfoManager;Lio/appmetrica/analytics/billinginterface/internal/update/UpdatePolicy;)V", "billing-v6_release"}, m57992k = 1, m57993mv = {1, 6, 0})
/* loaded from: classes5.dex */
public final class BillingLibraryMonitor implements BillingMonitor {

    /* renamed from: a */
    private final Context f45671a;

    /* renamed from: b */
    private final Executor f45672b;

    /* renamed from: c */
    private final Executor f45673c;

    /* renamed from: d */
    private final BillingInfoSender f45674d;

    /* renamed from: e */
    private final BillingInfoManager f45675e;

    /* renamed from: f */
    private final UpdatePolicy f45676f;

    /* renamed from: g */
    private BillingConfig f45677g;

    public BillingLibraryMonitor(@NotNull Context context, @NotNull Executor executor, @NotNull Executor executor2, @NotNull BillingInfoStorage billingInfoStorage, @NotNull BillingInfoSender billingInfoSender, @NotNull BillingInfoManager billingInfoManager, @NotNull UpdatePolicy updatePolicy) {
        this.f45671a = context;
        this.f45672b = executor;
        this.f45673c = executor2;
        this.f45674d = billingInfoSender;
        this.f45675e = billingInfoManager;
        this.f45676f = updatePolicy;
    }

    @Override // io.appmetrica.analytics.billinginterface.internal.config.BillingConfigChangedListener
    public synchronized void onBillingConfigChanged(@Nullable BillingConfig billingConfig) {
        this.f45677g = billingConfig;
    }

    @Override // io.appmetrica.analytics.billinginterface.internal.monitor.BillingMonitor
    @WorkerThread
    public void onSessionResumed() {
        final BillingConfig billingConfig = this.f45677g;
        if (billingConfig == null) {
            return;
        }
        this.f45673c.execute(new SafeRunnable() { // from class: io.appmetrica.analytics.billingv6.internal.BillingLibraryMonitor.onSessionResumed.1
            /* JADX WARN: Type inference failed for: r3v0, types: [io.appmetrica.analytics.billingv6.internal.BillingLibraryMonitor$onSessionResumed$1$runSafety$1] */
            @Override // io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable
            public void runSafety() {
                BillingClient billingClientBuild = BillingClient.newBuilder(BillingLibraryMonitor.this.f45671a).setListener(new C15445s()).enablePendingPurchases().build();
                BillingConfig billingConfig2 = billingConfig;
                final BillingLibraryMonitor billingLibraryMonitor = BillingLibraryMonitor.this;
                ?? r32 = new UtilsProvider() { // from class: io.appmetrica.analytics.billingv6.internal.BillingLibraryMonitor$onSessionResumed$1$runSafety$1
                    @Override // io.appmetrica.analytics.billinginterface.internal.library.UtilsProvider
                    @NotNull
                    public BillingInfoManager getBillingInfoManager() {
                        return billingLibraryMonitor.f45675e;
                    }

                    @Override // io.appmetrica.analytics.billinginterface.internal.library.UtilsProvider
                    @NotNull
                    public BillingInfoSender getBillingInfoSender() {
                        return billingLibraryMonitor.f45674d;
                    }

                    @Override // io.appmetrica.analytics.billinginterface.internal.library.UtilsProvider
                    @NotNull
                    public Executor getUiExecutor() {
                        return billingLibraryMonitor.f45673c;
                    }

                    @Override // io.appmetrica.analytics.billinginterface.internal.library.UtilsProvider
                    @NotNull
                    public UpdatePolicy getUpdatePolicy() {
                        return billingLibraryMonitor.f45676f;
                    }

                    @Override // io.appmetrica.analytics.billinginterface.internal.library.UtilsProvider
                    @NotNull
                    public Executor getWorkerExecutor() {
                        return billingLibraryMonitor.f45672b;
                    }
                };
                billingClientBuild.startConnection(new C15430d(billingConfig2, billingClientBuild, r32, new C15433g(billingClientBuild, r32)));
            }
        });
    }

    public /* synthetic */ BillingLibraryMonitor(Context context, Executor executor, Executor executor2, BillingInfoStorage billingInfoStorage, BillingInfoSender billingInfoSender, BillingInfoManager billingInfoManager, UpdatePolicy updatePolicy, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        UpdatePolicy c15447u;
        BillingInfoManager c15431e = (i11 & 32) != 0 ? new C15431e(billingInfoStorage) : billingInfoManager;
        if ((i11 & 64) != 0) {
            c15447u = new C15447u(null, 1, 0 == true ? 1 : 0);
        } else {
            c15447u = updatePolicy;
        }
        this(context, executor, executor2, billingInfoStorage, billingInfoSender, c15431e, c15447u);
    }
}
