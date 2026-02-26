package com.aliexpress.module.share.service.systemSharing.clipboard;

import android.content.ClipboardManager;
import com.aliexpress.module.share.service.pojo.AerSystemSharingAnalyticsInfo;
import com.aliexpress.module.share.service.systemSharing.SharingChooserAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(m57990d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\b\u001a\u00020\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, m57991d2 = {"Lcom/aliexpress/module/share/service/systemSharing/clipboard/ClipboardChangedListener;", "Landroid/content/ClipboardManager$OnPrimaryClipChangedListener;", "analyticsInfo", "Lcom/aliexpress/module/share/service/pojo/AerSystemSharingAnalyticsInfo;", "onFinishedAction", "Ljava/lang/Runnable;", "<init>", "(Lcom/aliexpress/module/share/service/pojo/AerSystemSharingAnalyticsInfo;Ljava/lang/Runnable;)V", "onPrimaryClipChanged", "", "module-share_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class ClipboardChangedListener implements ClipboardManager.OnPrimaryClipChangedListener {

    @NotNull
    private final AerSystemSharingAnalyticsInfo analyticsInfo;

    @NotNull
    private final Runnable onFinishedAction;

    public ClipboardChangedListener(@NotNull AerSystemSharingAnalyticsInfo analyticsInfo, @NotNull Runnable onFinishedAction) {
        Intrinsics.checkNotNullParameter(analyticsInfo, "analyticsInfo");
        Intrinsics.checkNotNullParameter(onFinishedAction, "onFinishedAction");
        this.analyticsInfo = analyticsInfo;
        this.onFinishedAction = onFinishedAction;
    }

    @Override // android.content.ClipboardManager.OnPrimaryClipChangedListener
    public void onPrimaryClipChanged() {
        SharingChooserAnalytics.Companion companion = SharingChooserAnalytics.INSTANCE;
        companion.trackUtClickEvent(this.analyticsInfo.getUTParameters(), SharingChooserAnalytics.SHARE_VIA_COPY_LINK_WAY);
        companion.trackLtShareViaClipboardEvent(this.analyticsInfo.getLTParameters());
        this.onFinishedAction.run();
    }
}
