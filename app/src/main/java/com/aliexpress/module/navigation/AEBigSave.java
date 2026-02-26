package com.aliexpress.module.navigation;

import android.app.Activity;
import com.aliexpress.aer.core.mixer.experimental.view.MixerArgs;
import kotlin.Metadata;
import p317j0.InterfaceC17370c;

@Metadata(m57990d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m57991d2 = {"Lcom/aliexpress/module/navigation/AEBigSave;", "Lcom/aliexpress/module/navigation/AEDispatcher;", "<init>", "()V", "Lj0/c;", "webView", "Landroid/app/Activity;", "activity", "", "url", "", "l", "(Lj0/c;Landroid/app/Activity;Ljava/lang/String;)V", "module-navigation_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes.dex */
public final class AEBigSave extends AEDispatcher {
    @Override // com.aliexpress.module.navigation.AEDispatcher
    /* renamed from: l */
    public void mo30092l(InterfaceC17370c webView, Activity activity, String url) {
        if (activity != null) {
            AbstractC8026d.m30199d(activity, url, "bigsave", "BigSave", MixerArgs.Builder.ScreenType.SCREEN_ADD, null, 16, null);
        }
    }
}
