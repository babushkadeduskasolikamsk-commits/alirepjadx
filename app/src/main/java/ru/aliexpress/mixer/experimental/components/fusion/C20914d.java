package ru.aliexpress.mixer.experimental.components.fusion;

import android.content.Context;
import com.fusion.engine.FusionView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ru.aliexpress.mixer.experimental.MixerView;

/* renamed from: ru.aliexpress.mixer.experimental.components.fusion.d */
/* loaded from: classes3.dex */
public final class C20914d extends FusionView {

    /* renamed from: g */
    public final MixerView f62025g;

    /* JADX WARN: Illegal instructions before constructor call */
    public C20914d(MixerView mixerView) {
        Intrinsics.checkNotNullParameter(mixerView, "mixerView");
        Context context = mixerView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        super(context, null, 0, 6, null);
        this.f62025g = mixerView;
    }

    @NotNull
    public final MixerView getMixerView$mixer_release() {
        return this.f62025g;
    }
}
