package com.aliexpress.module.navigation.mixer;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.aliexpress.aer.core.mixer.experimental.view.AerMixerActivity;
import com.aliexpress.aer.core.mixer.experimental.view.MixerArgs;
import com.aliexpress.module.navigation.DispatcherActivity;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(m57990d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 \u00102\u00020\u0001:\u0001\u0011B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J?\u0010\u000e\u001a\u00020\r2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0012"}, m57991d2 = {"Lcom/aliexpress/module/navigation/mixer/MixerFlowFullscreenDispatcher;", "Lcom/aliexpress/module/navigation/mixer/BaseMixerDispatcher;", "<init>", "()V", "Landroid/app/Activity;", "activity", "Landroid/content/Context;", "context", "", "", "paramMap", "Lcom/aliexpress/aer/core/mixer/experimental/view/MixerArgs;", "args", "", "o", "(Landroid/app/Activity;Landroid/content/Context;Ljava/util/Map;Lcom/aliexpress/aer/core/mixer/experimental/view/MixerArgs;)V", "g", "a", "module-navigation_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes.dex */
public final class MixerFlowFullscreenDispatcher extends BaseMixerDispatcher {

    /* renamed from: g, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: com.aliexpress.module.navigation.mixer.MixerFlowFullscreenDispatcher$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final void m30243a() {
            BaseMixerDispatcher.INSTANCE.m30231b("open/flow/fullscreen", new MixerFlowFullscreenDispatcher());
        }

        public Companion() {
        }
    }

    /* renamed from: q */
    public static final void m30242q() {
        INSTANCE.m30243a();
    }

    @Override // com.aliexpress.module.navigation.mixer.BaseMixerDispatcher
    /* renamed from: o */
    public void mo30226o(Activity activity, Context context, Map paramMap, MixerArgs args) {
        Intrinsics.checkNotNullParameter(paramMap, "paramMap");
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNull(activity);
        Intent intentM20593b = AerMixerActivity.INSTANCE.m20593b(activity, args);
        intentM20593b.putExtra("spmC", (String) paramMap.get("spmC"));
        intentM20593b.putExtra("spmD", (String) paramMap.get("spmD"));
        activity.startActivity(intentM20593b);
        DispatcherActivity dispatcherActivity = activity instanceof DispatcherActivity ? (DispatcherActivity) activity : null;
        if (dispatcherActivity != null) {
            dispatcherActivity.finish();
        }
    }
}
