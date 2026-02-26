package ru.aliexpress.mixer.experimental.viewModel;

import he0.C15111b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.time.Duration;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\r\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u001d\u0010\t\u001a\u0019\u0018\u00010\u0004j\u0013\u0018\u0001`\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\bH\n¢\u0006\u0004\b\u000b\u0010\f"}, m57991d2 = {"Lhe0/b;", "<anonymous parameter 0>", "Lkotlin/time/Duration;", "<anonymous parameter 1>", "Ljava/lang/Exception;", "Lkotlin/Exception;", "Lkotlin/ParameterName;", "name", "error", "<anonymous parameter 2>", "", "invoke-8Mi8wO0", "(Lhe0/b;JLjava/lang/Exception;)V", "<anonymous>"}, m57992k = 3, m57993mv = {1, 9, 0})
/* loaded from: classes6.dex */
final class WidgetControllersManager$updateTemplate$2 extends Lambda implements Function3<C15111b, Duration, Exception, Unit> {
    public static final WidgetControllersManager$updateTemplate$2 INSTANCE = new WidgetControllersManager$updateTemplate$2();

    public WidgetControllersManager$updateTemplate$2() {
        super(3);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(C15111b c15111b, Duration duration, Exception exc) {
        m75837invoke8Mi8wO0(c15111b, duration.getRawValue(), exc);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke-8Mi8wO0, reason: not valid java name */
    public final void m75837invoke8Mi8wO0(@NotNull C15111b c15111b, long j11, @Nullable Exception exc) {
        Intrinsics.checkNotNullParameter(c15111b, "<anonymous parameter 0>");
    }
}
