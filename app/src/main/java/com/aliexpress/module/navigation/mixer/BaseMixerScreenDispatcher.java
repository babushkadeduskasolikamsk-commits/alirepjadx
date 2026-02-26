package com.aliexpress.module.navigation.mixer;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.aliexpress.aer.core.mixer.experimental.view.AerMixerActivity;
import com.aliexpress.aer.core.mixer.experimental.view.InterfaceC5091o0;
import com.aliexpress.aer.core.mixer.experimental.view.MixerArgs;
import com.aliexpress.module.navigation.DispatcherActivity;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(m57990d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J=\u0010\u000e\u001a\u00020\r2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u000bH&¢\u0006\u0004\b\u0012\u0010\u0013J5\u0010\u0014\u001a\u00020\r2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\f\u001a\u00020\u000b2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\bH\u0002¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m57991d2 = {"Lcom/aliexpress/module/navigation/mixer/BaseMixerScreenDispatcher;", "Lcom/aliexpress/module/navigation/mixer/BaseMixerDispatcher;", "<init>", "()V", "Landroid/app/Activity;", "activity", "Landroid/content/Context;", "context", "", "", "paramMap", "Lcom/aliexpress/aer/core/mixer/experimental/view/MixerArgs;", "args", "", "o", "(Landroid/app/Activity;Landroid/content/Context;Ljava/util/Map;Lcom/aliexpress/aer/core/mixer/experimental/view/MixerArgs;)V", "Lcom/aliexpress/aer/core/mixer/experimental/view/o0;", "mixerNavigationController", "r", "(Lcom/aliexpress/aer/core/mixer/experimental/view/o0;Lcom/aliexpress/aer/core/mixer/experimental/view/MixerArgs;)V", "q", "(Landroid/app/Activity;Lcom/aliexpress/aer/core/mixer/experimental/view/MixerArgs;Ljava/util/Map;)V", "module-navigation_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nBaseMixerScreenDispatcher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseMixerScreenDispatcher.kt\ncom/aliexpress/module/navigation/mixer/BaseMixerScreenDispatcher\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,44:1\n1#2:45\n*E\n"})
/* loaded from: classes.dex */
public abstract class BaseMixerScreenDispatcher extends BaseMixerDispatcher {
    @Override // com.aliexpress.module.navigation.mixer.BaseMixerDispatcher
    /* renamed from: o */
    public final void mo30226o(Activity activity, Context context, Map paramMap, MixerArgs args) {
        InterfaceC5091o0 interfaceC5091o0Mo30227p;
        Intrinsics.checkNotNullParameter(paramMap, "paramMap");
        Intrinsics.checkNotNullParameter(args, "args");
        if (context != null && (interfaceC5091o0Mo30227p = mo30227p(context)) != null) {
            mo30233r(interfaceC5091o0Mo30227p, args);
            return;
        }
        m30232q(activity, args, paramMap);
        DispatcherActivity dispatcherActivity = activity instanceof DispatcherActivity ? (DispatcherActivity) activity : null;
        if (dispatcherActivity != null) {
            dispatcherActivity.finish();
        }
    }

    /* renamed from: q */
    public final void m30232q(Activity activity, MixerArgs args, Map paramMap) {
        if (activity != null) {
            Intent intentM20593b = AerMixerActivity.INSTANCE.m20593b(activity, args);
            String str = (String) paramMap.get("spmC");
            if (str != null) {
                intentM20593b.putExtra("spmC", str);
            }
            String str2 = (String) paramMap.get("spmD");
            if (str2 != null) {
                intentM20593b.putExtra("spmD", str2);
            }
            activity.startActivity(intentM20593b);
        }
    }

    /* renamed from: r */
    public abstract void mo30233r(InterfaceC5091o0 mixerNavigationController, MixerArgs args);
}
