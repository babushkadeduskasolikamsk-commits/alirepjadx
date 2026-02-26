package com.aliexpress.module.navigation.mixer;

import com.aliexpress.aer.core.mixer.experimental.view.InterfaceC5091o0;
import com.aliexpress.aer.core.mixer.experimental.view.MixerArgs;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(m57990d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 \u000b2\u00020\u0001:\u0001\fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\r"}, m57991d2 = {"Lcom/aliexpress/module/navigation/mixer/MixerScreenReplaceDispatcher;", "Lcom/aliexpress/module/navigation/mixer/BaseMixerScreenDispatcher;", "<init>", "()V", "Lcom/aliexpress/aer/core/mixer/experimental/view/o0;", "mixerNavigationController", "Lcom/aliexpress/aer/core/mixer/experimental/view/MixerArgs;", "args", "", "r", "(Lcom/aliexpress/aer/core/mixer/experimental/view/o0;Lcom/aliexpress/aer/core/mixer/experimental/view/MixerArgs;)V", "g", "a", "module-navigation_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes.dex */
public final class MixerScreenReplaceDispatcher extends BaseMixerScreenDispatcher {

    /* renamed from: g, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: com.aliexpress.module.navigation.mixer.MixerScreenReplaceDispatcher$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final void m30249a() {
            BaseMixerDispatcher.INSTANCE.m30231b("open/screen/replace", new MixerScreenReplaceDispatcher());
        }

        public Companion() {
        }
    }

    /* renamed from: s */
    public static final void m30248s() {
        INSTANCE.m30249a();
    }

    @Override // com.aliexpress.module.navigation.mixer.BaseMixerScreenDispatcher
    /* renamed from: r */
    public void mo30233r(InterfaceC5091o0 mixerNavigationController, MixerArgs args) {
        Intrinsics.checkNotNullParameter(mixerNavigationController, "mixerNavigationController");
        Intrinsics.checkNotNullParameter(args, "args");
        mixerNavigationController.mo20755a(args);
    }
}
