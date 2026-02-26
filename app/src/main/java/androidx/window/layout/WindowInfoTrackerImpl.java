package androidx.window.layout;

import android.app.Activity;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.AbstractC18300f;
import kotlinx.coroutines.flow.InterfaceC18294d;

/* loaded from: classes3.dex */
public final class WindowInfoTrackerImpl implements InterfaceC2906p {

    /* renamed from: d */
    public static final C2890a f10486d = new C2890a(null);

    /* renamed from: b */
    public final InterfaceC2911u f10487b;

    /* renamed from: c */
    public final InterfaceC2904n f10488c;

    /* renamed from: androidx.window.layout.WindowInfoTrackerImpl$a */
    public static final class C2890a {
        public /* synthetic */ C2890a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C2890a() {
        }
    }

    public WindowInfoTrackerImpl(InterfaceC2911u windowMetricsCalculator, InterfaceC2904n windowBackend) {
        Intrinsics.checkNotNullParameter(windowMetricsCalculator, "windowMetricsCalculator");
        Intrinsics.checkNotNullParameter(windowBackend, "windowBackend");
        this.f10487b = windowMetricsCalculator;
        this.f10488c = windowBackend;
    }

    @Override // androidx.window.layout.InterfaceC2906p
    /* renamed from: a */
    public InterfaceC18294d mo13642a(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return AbstractC18300f.m58786J(new WindowInfoTrackerImpl$windowLayoutInfo$1(this, activity, null));
    }
}
