package io.appmetrica.analytics.networktasks.internal;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.appmetrica.analytics.coreapi.internal.p303io.IExecutionPolicy;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import javax.net.ssl.SSLSocketFactory;

/* loaded from: classes6.dex */
public class NetworkTask {

    /* renamed from: a */
    private int f49106a = 1;

    /* renamed from: b */
    private final Executor f49107b;

    /* renamed from: c */
    private final IExecutionPolicy f49108c;

    /* renamed from: d */
    private final ExponentialBackoffPolicy f49109d;

    /* renamed from: e */
    private final UnderlyingNetworkTask f49110e;

    /* renamed from: f */
    private final List f49111f;

    /* renamed from: g */
    private final String f49112g;

    public enum Method {
        GET,
        POST
    }

    public interface ShouldTryNextHostCondition {
        boolean shouldTryNextHost(int i11);
    }

    public NetworkTask(@NonNull Executor executor, @NonNull IExecutionPolicy iExecutionPolicy, @NonNull ExponentialBackoffPolicy exponentialBackoffPolicy, @NonNull UnderlyingNetworkTask underlyingNetworkTask, @NonNull List<ShouldTryNextHostCondition> list, @NonNull String str) {
        this.f49107b = executor;
        this.f49108c = iExecutionPolicy;
        this.f49109d = exponentialBackoffPolicy;
        this.f49110e = underlyingNetworkTask;
        this.f49111f = list;
        this.f49112g = str;
    }

    /* renamed from: a */
    private synchronized boolean m55680a(int i11) {
        if (!m55681a(i11)) {
            return false;
        }
        this.f49106a = i11;
        return true;
    }

    @NonNull
    public String description() {
        return this.f49110e.description();
    }

    @NonNull
    public IExecutionPolicy getConnectionExecutionPolicy() {
        return this.f49108c;
    }

    @NonNull
    public Executor getExecutor() {
        return this.f49107b;
    }

    @NonNull
    public ExponentialBackoffPolicy getExponentialBackoffPolicy() {
        return this.f49109d;
    }

    @NonNull
    public RequestDataHolder getRequestDataHolder() {
        return this.f49110e.getRequestDataHolder();
    }

    @NonNull
    public ResponseDataHolder getResponseDataHolder() {
        return this.f49110e.getResponseDataHolder();
    }

    @Nullable
    public RetryPolicyConfig getRetryPolicyConfig() {
        return this.f49110e.getRetryPolicyConfig();
    }

    @Nullable
    public SSLSocketFactory getSslSocketFactory() {
        return this.f49110e.getSslSocketFactory();
    }

    @NonNull
    public UnderlyingNetworkTask getUnderlyingTask() {
        return this.f49110e;
    }

    @Nullable
    public String getUrl() {
        return this.f49110e.getFullUrlFormer().getUrl();
    }

    @NonNull
    public String getUserAgent() {
        return this.f49112g;
    }

    public boolean onCreateNetworkTask() {
        if (m55680a(3)) {
            return this.f49110e.onCreateTask();
        }
        return false;
    }

    public boolean onPerformRequest() {
        boolean zM55680a = m55680a(4);
        if (zM55680a) {
            this.f49110e.getFullUrlFormer().incrementAttemptNumber();
            this.f49110e.getFullUrlFormer().buildAndSetFullHostUrl();
            this.f49110e.onPerformRequest();
        }
        return zM55680a;
    }

    public boolean onRequestComplete() {
        boolean zOnRequestComplete;
        boolean z11;
        synchronized (this) {
            try {
                if (m55681a(5, 6)) {
                    zOnRequestComplete = this.f49110e.onRequestComplete();
                    if (zOnRequestComplete) {
                        this.f49106a = 5;
                    } else {
                        this.f49106a = 6;
                    }
                    z11 = true;
                } else {
                    zOnRequestComplete = false;
                    z11 = false;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (z11) {
            this.f49110e.onPostRequestComplete(zOnRequestComplete);
        }
        return zOnRequestComplete;
    }

    public void onRequestError(@Nullable Throwable th2) {
        if (m55680a(6)) {
            this.f49110e.onRequestError(th2);
        }
    }

    public void onShouldNotExecute() {
        if (m55680a(7)) {
            this.f49110e.onShouldNotExecute();
        }
    }

    public boolean onTaskAdded() {
        boolean zM55680a = m55680a(2);
        if (zM55680a) {
            this.f49110e.onTaskAdded();
        }
        return zM55680a;
    }

    public void onTaskFinished() {
        int i11;
        boolean zM55680a;
        synchronized (this) {
            i11 = this.f49106a;
            zM55680a = m55680a(8);
        }
        if (zM55680a) {
            this.f49110e.onTaskFinished();
            if (i11 == 5) {
                this.f49110e.onSuccessfulTaskFinished();
            } else if (i11 == 6 || i11 == 7) {
                this.f49110e.onUnsuccessfulTaskFinished();
            }
        }
    }

    public void onTaskRemoved() {
        if (m55680a(9)) {
            this.f49110e.onTaskRemoved();
        }
    }

    public synchronized boolean shouldTryNextHost() {
        boolean zHasMoreHosts;
        boolean z11;
        int i11;
        try {
            zHasMoreHosts = this.f49110e.getFullUrlFormer().hasMoreHosts();
            int responseCode = this.f49110e.getResponseDataHolder().getResponseCode();
            Iterator it = this.f49111f.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z11 = true;
                    break;
                }
                if (!((ShouldTryNextHostCondition) it.next()).shouldTryNextHost(responseCode)) {
                    z11 = false;
                    break;
                }
            }
            i11 = this.f49106a;
        } catch (Throwable th2) {
            throw th2;
        }
        return i11 != 9 && i11 != 8 && zHasMoreHosts && z11;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0070  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private synchronized boolean m55681a(int... r14) {
        /*
            r13 = this;
            monitor-enter(r13)
            java.lang.Boolean r0 = java.lang.Boolean.TRUE     // Catch: java.lang.Throwable -> L1f
            int r1 = r13.f49106a     // Catch: java.lang.Throwable -> L1f
            int r2 = r14.length     // Catch: java.lang.Throwable -> L1f
            r3 = 0
            r4 = 0
        L8:
            if (r4 >= r2) goto L7e
            r5 = r14[r4]     // Catch: java.lang.Throwable -> L1f
            int r5 = io.appmetrica.analytics.networktasks.impl.AbstractC16811e.m55678a(r5)     // Catch: java.lang.Throwable -> L1f
            r6 = 4
            r7 = 3
            r8 = 2
            r9 = 6
            r10 = 5
            r11 = 9
            r12 = 1
            switch(r5) {
                case 0: goto L70;
                case 1: goto L67;
                case 2: goto L5d;
                case 3: goto L4e;
                case 4: goto L44;
                case 5: goto L44;
                case 6: goto L5d;
                case 7: goto L2e;
                case 8: goto L22;
                default: goto L1b;
            }     // Catch: java.lang.Throwable -> L1f
        L1b:
            java.lang.Boolean r5 = java.lang.Boolean.FALSE     // Catch: java.lang.Throwable -> L1f
            goto L71
        L1f:
            r14 = move-exception
            goto L89
        L22:
            if (r1 != r12) goto L25
            goto L70
        L25:
            if (r1 == r11) goto L28
            goto L29
        L28:
            r12 = 0
        L29:
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r12)     // Catch: java.lang.Throwable -> L1f
            goto L71
        L2e:
            if (r1 == r10) goto L41
            if (r1 == r9) goto L41
            r5 = 7
            if (r1 == r5) goto L41
            if (r1 == r8) goto L41
            if (r1 == r7) goto L41
            if (r1 != r6) goto L3c
            goto L41
        L3c:
            if (r1 != r11) goto L70
            java.lang.Boolean r5 = java.lang.Boolean.FALSE     // Catch: java.lang.Throwable -> L1f
            goto L71
        L41:
            java.lang.Boolean r5 = java.lang.Boolean.TRUE     // Catch: java.lang.Throwable -> L1f
            goto L71
        L44:
            if (r1 != r6) goto L49
            java.lang.Boolean r5 = java.lang.Boolean.TRUE     // Catch: java.lang.Throwable -> L1f
            goto L71
        L49:
            if (r1 != r11) goto L70
            java.lang.Boolean r5 = java.lang.Boolean.FALSE     // Catch: java.lang.Throwable -> L1f
            goto L71
        L4e:
            if (r1 == r7) goto L5a
            if (r1 == r10) goto L5a
            if (r1 != r9) goto L55
            goto L5a
        L55:
            if (r1 != r11) goto L70
            java.lang.Boolean r5 = java.lang.Boolean.FALSE     // Catch: java.lang.Throwable -> L1f
            goto L71
        L5a:
            java.lang.Boolean r5 = java.lang.Boolean.TRUE     // Catch: java.lang.Throwable -> L1f
            goto L71
        L5d:
            if (r1 != r8) goto L62
            java.lang.Boolean r5 = java.lang.Boolean.TRUE     // Catch: java.lang.Throwable -> L1f
            goto L71
        L62:
            if (r1 != r11) goto L70
            java.lang.Boolean r5 = java.lang.Boolean.FALSE     // Catch: java.lang.Throwable -> L1f
            goto L71
        L67:
            if (r1 != r12) goto L6a
            goto L6b
        L6a:
            r12 = 0
        L6b:
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r12)     // Catch: java.lang.Throwable -> L1f
            goto L71
        L70:
            r5 = 0
        L71:
            java.lang.Boolean r6 = java.lang.Boolean.TRUE     // Catch: java.lang.Throwable -> L1f
            boolean r6 = r6.equals(r5)     // Catch: java.lang.Throwable -> L1f
            if (r6 != 0) goto L7b
            r0 = r5
            goto L7e
        L7b:
            int r4 = r4 + 1
            goto L8
        L7e:
            java.lang.Boolean r14 = java.lang.Boolean.TRUE     // Catch: java.lang.Throwable -> L1f
            r14.equals(r0)     // Catch: java.lang.Throwable -> L1f
            boolean r14 = r14.equals(r0)     // Catch: java.lang.Throwable -> L1f
            monitor-exit(r13)
            return r14
        L89:
            monitor-exit(r13)     // Catch: java.lang.Throwable -> L1f
            throw r14
        */
        throw new UnsupportedOperationException("Method not decompiled: io.appmetrica.analytics.networktasks.internal.NetworkTask.m55681a(int[]):boolean");
    }
}
