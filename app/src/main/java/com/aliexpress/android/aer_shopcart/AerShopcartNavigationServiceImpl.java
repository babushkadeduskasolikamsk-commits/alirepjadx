package com.aliexpress.android.aer_shopcart;

import android.app.Application;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.aliexpress.aer.core.mixer.experimental.data.datasource.AbstractC4960b;
import com.aliexpress.aer.core.mixer.experimental.view.MixerArgs;
import com.aliexpress.aer.core.utils.C5294f;
import com.aliexpress.android.aer_shopcart.C7661a;
import com.aliexpress.module.shopcart.service.IShopcartNavigationService;
import com.p125uc.webview.export.extension.UCCore;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0012\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0014¨\u0006\f"}, m57991d2 = {"Lcom/aliexpress/android/aer_shopcart/AerShopcartNavigationServiceImpl;", "Lcom/aliexpress/module/shopcart/service/IShopcartNavigationService;", "<init>", "()V", "getShopcartFragment", "Landroidx/fragment/app/Fragment;", "args", "Landroid/os/Bundle;", UCCore.LEGACY_EVENT_INIT, "", "p0", "Landroid/app/Application;", "module-aer-shopcart_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class AerShopcartNavigationServiceImpl extends IShopcartNavigationService {
    @Override // com.aliexpress.module.shopcart.service.IShopcartNavigationService
    @NotNull
    public Fragment getShopcartFragment(@NotNull Bundle args) {
        Intrinsics.checkNotNullParameter(args, "args");
        MixerArgs.Builder builder = new MixerArgs.Builder("/mobile-layout/" + C5294f.m21560m().m21517b());
        builder.m20727h(new MixerArgs.Builder.C4989a("Cart", true));
        MixerArgs mixerArgsM20722b = builder.m20722b();
        C7661a.Companion companion = C7661a.INSTANCE;
        AbstractC4960b.m20546c(args, mixerArgsM20722b);
        return companion.m29082a(args);
    }

    @Override // p548r9.AbstractC20694c
    public void init(@Nullable Application p02) {
    }
}
