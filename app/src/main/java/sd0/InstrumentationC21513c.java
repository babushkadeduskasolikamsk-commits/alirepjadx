package sd0;

import android.app.Activity;
import android.app.Instrumentation;
import android.os.Bundle;
import kotlin.jvm.internal.Intrinsics;
import ru.aliexpress.buyer.core.leaks.InputMethodManagerLeaksFixer;

/* renamed from: sd0.c */
/* loaded from: classes6.dex */
public class InstrumentationC21513c extends AbstractInstrumentationC21512b {

    /* renamed from: b */
    public final InterfaceC21511a f63772b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstrumentationC21513c(Instrumentation delegate) {
        super(delegate);
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.f63772b = InterfaceC21511a.f63769a.m69040a();
    }

    @Override // sd0.AbstractInstrumentationC21512b, android.app.Instrumentation
    public void callActivityOnCreate(Activity activity, Bundle bundle) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.f63772b.onActivityPreCreated(activity, bundle);
        super.callActivityOnCreate(activity, bundle);
        this.f63772b.onActivityPostCreated(activity, bundle);
    }

    @Override // sd0.AbstractInstrumentationC21512b, android.app.Instrumentation
    public void callActivityOnDestroy(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        super.callActivityOnDestroy(activity);
        InputMethodManagerLeaksFixer.f61930a.m66830c(activity);
    }
}
