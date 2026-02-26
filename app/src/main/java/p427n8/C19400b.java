package p427n8;

import com.alibaba.aliexpress.masonry.track.TrackUtil;
import com.aliexpress.aer.module.push.analytics.presentation.PushAnalyticsTracker;
import com.aliexpress.service.utils.AbstractC8190i;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: n8.b */
/* loaded from: classes4.dex */
public final class C19400b implements InterfaceC19399a {
    @Override // p427n8.InterfaceC19399a
    /* renamed from: a */
    public void mo62161a(Map map, boolean z11) {
        Intrinsics.checkNotNullParameter(map, "map");
        String str = z11 ? "ReceivePushNotiInForeground" : "ReceivePushNoti";
        try {
            PushAnalyticsTracker.m26894b(str, map);
        } catch (Throwable th2) {
            AbstractC8190i.m30863a("PushNotificationAnalyticImpl", "error in push receiving", th2);
        }
        TrackUtil.onCommitEvent(str, map);
    }
}
