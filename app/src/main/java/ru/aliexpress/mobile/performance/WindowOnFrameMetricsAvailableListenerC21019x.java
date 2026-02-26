package ru.aliexpress.mobile.performance;

import android.os.Handler;
import android.os.Looper;
import android.view.FrameMetrics;
import android.view.Window;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: ru.aliexpress.mobile.performance.x */
/* loaded from: classes3.dex */
public final class WindowOnFrameMetricsAvailableListenerC21019x extends PageMeasurerImpl implements Window.OnFrameMetricsAvailableListener {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WindowOnFrameMetricsAvailableListenerC21019x(C20995g0 collector, String page, long j11) {
        super(collector, page, j11);
        Intrinsics.checkNotNullParameter(collector, "collector");
        Intrinsics.checkNotNullParameter(page, "page");
    }

    @Override // android.view.Window.OnFrameMetricsAvailableListener
    public void onFrameMetricsAvailable(Window window, FrameMetrics frameMetrics, int i11) {
        Intrinsics.checkNotNullParameter(window, "window");
        Intrinsics.checkNotNullParameter(frameMetrics, "frameMetrics");
        if (frameMetrics.getMetric(9) == 1) {
            return;
        }
        long metric = frameMetrics.getMetric(8);
        if (metric > 0) {
            m67240n("time_frame", metric / 1000000.0d);
        }
    }

    @Override // ru.aliexpress.mobile.performance.PageMeasurerImpl
    /* renamed from: x */
    public void mo67248x(Window window) {
        Intrinsics.checkNotNullParameter(window, "window");
        window.addOnFrameMetricsAvailableListener(this, new Handler(Looper.getMainLooper()));
    }

    @Override // ru.aliexpress.mobile.performance.PageMeasurerImpl
    /* renamed from: y */
    public void mo67249y(Window window) {
        Intrinsics.checkNotNullParameter(window, "window");
        window.removeOnFrameMetricsAvailableListener(this);
    }
}
