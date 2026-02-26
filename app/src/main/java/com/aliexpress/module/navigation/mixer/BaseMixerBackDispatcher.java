package com.aliexpress.module.navigation.mixer;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import com.aliexpress.aer.core.mixer.experimental.view.InterfaceC5022e0;
import com.aliexpress.aer.core.mixer.experimental.view.InterfaceC5091o0;
import com.aliexpress.aer.core.mixer.experimental.view.InterfaceC5095q0;
import com.aliexpress.aer.core.mixer.experimental.view.MixerArgs;
import com.taobao.accs.common.Constants;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(m57990d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J?\u0010\u000e\u001a\u00020\r2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ+\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00102\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\bH&¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0014\u001a\u0004\u0018\u00010\u0010*\u00020\u0006H\u0014¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m57991d2 = {"Lcom/aliexpress/module/navigation/mixer/BaseMixerBackDispatcher;", "Lcom/aliexpress/module/navigation/mixer/BaseMixerDispatcher;", "<init>", "()V", "Landroid/app/Activity;", "activity", "Landroid/content/Context;", "context", "", "", "paramMap", "Lcom/aliexpress/aer/core/mixer/experimental/view/MixerArgs;", "args", "", "o", "(Landroid/app/Activity;Landroid/content/Context;Ljava/util/Map;Lcom/aliexpress/aer/core/mixer/experimental/view/MixerArgs;)V", "Lcom/aliexpress/aer/core/mixer/experimental/view/o0;", Constants.KEY_HOST, "q", "(Lcom/aliexpress/aer/core/mixer/experimental/view/o0;Ljava/util/Map;)V", "p", "(Landroid/content/Context;)Lcom/aliexpress/aer/core/mixer/experimental/view/o0;", "module-navigation_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes.dex */
public abstract class BaseMixerBackDispatcher extends BaseMixerDispatcher {
    @Override // com.aliexpress.module.navigation.mixer.BaseMixerDispatcher
    /* renamed from: o */
    public void mo30226o(Activity activity, Context context, Map paramMap, MixerArgs args) {
        InterfaceC5091o0 interfaceC5091o0Mo30227p;
        Intrinsics.checkNotNullParameter(paramMap, "paramMap");
        Intrinsics.checkNotNullParameter(args, "args");
        if (context == null || (interfaceC5091o0Mo30227p = mo30227p(context)) == null) {
            return;
        }
        mo30228q(interfaceC5091o0Mo30227p, paramMap);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.aliexpress.module.navigation.mixer.BaseMixerDispatcher
    /* renamed from: p */
    public InterfaceC5091o0 mo30227p(Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        boolean z11 = context instanceof InterfaceC5095q0;
        if (z11) {
            return ((InterfaceC5095q0) context).mo17727z0();
        }
        if (context instanceof InterfaceC5091o0) {
            return (InterfaceC5091o0) context;
        }
        if (context instanceof InterfaceC5022e0) {
            InterfaceC5095q0 interfaceC5095q0 = z11 ? (InterfaceC5095q0) context : null;
            if (interfaceC5095q0 != null) {
                return interfaceC5095q0.mo17727z0();
            }
            return null;
        }
        if (!(context instanceof ContextWrapper)) {
            return null;
        }
        Context baseContext = ((ContextWrapper) context).getBaseContext();
        Intrinsics.checkNotNullExpressionValue(baseContext, "getBaseContext(...)");
        return mo30227p(baseContext);
    }

    /* renamed from: q */
    public abstract void mo30228q(InterfaceC5091o0 host, Map paramMap);
}
