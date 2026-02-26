package com.taobao.process.interaction.api;

import com.taobao.process.interaction.common.Proxiable;

/* loaded from: classes5.dex */
public interface MonitorService extends Proxiable {
    void monitorApiCallCount(String str, int i11);

    void monitorApiCallPerformance(String str, long j11);

    void monitorBindCount();

    void monitorBindSuccessCost(long j11);

    void monitorError(String str);

    void monitorLifecycleCount();

    void monitorLifecycleErrorCount();

    void monitorMessageFinishPerformance(long j11);

    void monitorMessageStartCount(int i11);
}
