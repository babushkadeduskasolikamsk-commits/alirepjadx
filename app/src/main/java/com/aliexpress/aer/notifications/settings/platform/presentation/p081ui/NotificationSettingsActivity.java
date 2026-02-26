package com.aliexpress.aer.notifications.settings.platform.presentation.p081ui;

import android.app.Activity;
import android.os.Bundle;
import com.alibaba.aliexpress.masonry.track.C4086e;
import com.aliexpress.framework.base.AEBasicActivity;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import mm.AbstractC19195b;
import om.AbstractC19833c;
import p434nm.C19483a;
import p546r7.AbstractC20679a;

@Metadata(m57990d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0010\u0010\fJ\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0014\u0010\fJ\u000f\u0010\u0015\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0015\u0010\fJ\u0019\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001e\u001a\u00020\u001b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001e\u0010\"\u001a\n \u001f*\u0004\u0018\u00010\b0\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u001b\u0010&\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010\u0013¨\u0006'"}, m57991d2 = {"Lcom/aliexpress/aer/notifications/settings/platform/presentation/ui/NotificationSettingsActivity;", "Lcom/aliexpress/framework/base/AEBasicActivity;", "<init>", "()V", "", "needTrack", "()Z", "", "", "H0", "()Ljava/util/Map;", "S0", "()Ljava/lang/String;", "Landroid/app/Activity;", "N1", "()Landroid/app/Activity;", "getPage", "Lcom/alibaba/aliexpress/masonry/track/e;", "r1", "()Lcom/alibaba/aliexpress/masonry/track/e;", "B0", "getSPM_B", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Lnm/a;", "p0", "Lnm/a;", "binding", "kotlin.jvm.PlatformType", "q0", "Ljava/lang/String;", "trackPageId", "r0", "Lkotlin/Lazy;", "K2", "tracker", "settings_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes.dex */
public final class NotificationSettingsActivity extends AEBasicActivity {

    /* renamed from: p0, reason: from kotlin metadata */
    public C19483a binding;

    /* renamed from: q0, reason: from kotlin metadata */
    public String trackPageId = AbstractC20679a.m66168b(this);

    /* renamed from: r0, reason: from kotlin metadata */
    public final Lazy tracker = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.notifications.settings.platform.presentation.ui.a
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return NotificationSettingsActivity.m27320L2(this.f22556a);
        }
    });

    /* renamed from: K2 */
    private final C4086e m27319K2() {
        return (C4086e) this.tracker.getValue();
    }

    /* renamed from: L2 */
    public static final C4086e m27320L2(NotificationSettingsActivity notificationSettingsActivity) {
        return new C4086e(notificationSettingsActivity);
    }

    @Override // com.aliexpress.framework.base.AEBasicActivity, com.alibaba.aliexpress.masonry.track.InterfaceC4085d
    /* renamed from: B0 */
    public String mo17154B0() {
        return "a2g2l";
    }

    @Override // com.aliexpress.framework.base.AEBasicActivity, com.alibaba.aliexpress.masonry.track.InterfaceC4083b
    /* renamed from: H0 */
    public Map mo17146H0() {
        return MapsKt.mapOf(TuplesKt.m57998to("deviceId", AbstractC19833c.m64053d()), TuplesKt.m57998to("memberSeq", AbstractC19833c.m64054e()));
    }

    @Override // com.aliexpress.framework.base.AEBasicActivity, com.alibaba.aliexpress.masonry.track.InterfaceC4083b
    /* renamed from: N1 */
    public Activity mo17147N1() {
        return this;
    }

    @Override // com.aliexpress.framework.base.AEBasicActivity, com.alibaba.aliexpress.masonry.track.InterfaceC4083b
    /* renamed from: S0 */
    public String mo17148S0() {
        String trackPageId = this.trackPageId;
        Intrinsics.checkNotNullExpressionValue(trackPageId, "trackPageId");
        return trackPageId;
    }

    @Override // com.aliexpress.framework.base.AEBasicActivity, com.alibaba.aliexpress.masonry.track.InterfaceC4083b
    public String getPage() {
        return "NotificationSettings";
    }

    @Override // com.aliexpress.framework.base.AEBasicActivity, com.alibaba.aliexpress.masonry.track.InterfaceC4085d
    public String getSPM_B() {
        return "notificationsettings";
    }

    @Override // com.aliexpress.framework.base.AEBasicActivity, com.alibaba.aliexpress.masonry.track.InterfaceC4083b
    public boolean needTrack() {
        return true;
    }

    @Override // com.aliexpress.framework.base.AEBasicActivity, com.aliexpress.service.app.BaseCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        C19483a c19483aM62435c = C19483a.m62435c(getLayoutInflater());
        this.binding = c19483aM62435c;
        if (c19483aM62435c == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            c19483aM62435c = null;
        }
        setContentView(c19483aM62435c.getRoot());
        if (savedInstanceState == null) {
            m9661l1().m9794r().m10025q(AbstractC19195b.f55985e, NotificationSettingsFragment.INSTANCE.m27349a(getIntent().getStringExtra("notificationCode")), this.f24421K).mo9920i();
        }
    }

    @Override // com.aliexpress.framework.base.AEBasicActivity, com.alibaba.aliexpress.masonry.track.InterfaceC4085d
    /* renamed from: r1 */
    public C4086e mo17156r1() {
        return m27319K2();
    }
}
