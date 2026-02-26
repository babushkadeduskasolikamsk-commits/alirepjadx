package com.aliexpress.aer.notifications.onboarding.presentation.view;

import android.app.Activity;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import bm.AbstractC3429c;
import com.alibaba.aliexpress.masonry.track.C4086e;
import com.aliexpress.aer.notifications.onboarding.AbstractC7125a;
import com.aliexpress.aer.notifications.onboarding.ResultFlow;
import com.aliexpress.framework.base.AEBasicActivity;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import p192em.C14271b;
import p546r7.AbstractC20679a;
import p679vl.C22540h;
import p679vl.InterfaceC22535c;

@Metadata(m57990d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0000\u0018\u0000 /2\u00020\u00012\u00020\u0002:\u00010B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\f\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u001a\u0010\u0016J\u000f\u0010\u001b\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u001b\u0010\u0016J\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u001f\u0010\u0016J\u000f\u0010 \u001a\u00020\u0007H\u0016¢\u0006\u0004\b \u0010\u0004J\u000f\u0010!\u001a\u00020\u0007H\u0014¢\u0006\u0004\b!\u0010\u0004R\u001b\u0010'\u001a\u00020\"8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u001e\u0010+\u001a\n (*\u0004\u0018\u00010\u00120\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u001b\u0010.\u001a\u00020\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b,\u0010$\u001a\u0004\b-\u0010\u001e¨\u00061"}, m57991d2 = {"Lcom/aliexpress/aer/notifications/onboarding/presentation/view/NotificationsOnboardingActivity;", "Lcom/aliexpress/framework/base/AEBasicActivity;", "Lvl/c;", "<init>", "()V", "Landroidx/fragment/app/Fragment;", "fragment", "", "O2", "(Landroidx/fragment/app/Fragment;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "", "needTrack", "()Z", "", "", "H0", "()Ljava/util/Map;", "S0", "()Ljava/lang/String;", "Landroid/app/Activity;", "N1", "()Landroid/app/Activity;", "getPage", "B0", "Lcom/alibaba/aliexpress/masonry/track/e;", "r1", "()Lcom/alibaba/aliexpress/masonry/track/e;", "getSPM_B", "onBackPressed", "onDestroy", "Lvl/h;", "p0", "Lkotlin/Lazy;", "M2", "()Lvl/h;", "dependencies", "kotlin.jvm.PlatformType", "q0", "Ljava/lang/String;", "trackPageId", "r0", "N2", "tracker", "s0", "a", "onboarding_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class NotificationsOnboardingActivity extends AEBasicActivity implements InterfaceC22535c {

    /* renamed from: p0, reason: from kotlin metadata */
    public final Lazy dependencies = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.notifications.onboarding.presentation.view.h
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return NotificationsOnboardingActivity.m27232L2(this.f22490a);
        }
    });

    /* renamed from: q0, reason: from kotlin metadata */
    public String trackPageId = AbstractC20679a.m66168b(this);

    /* renamed from: r0, reason: from kotlin metadata */
    public final Lazy tracker = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.notifications.onboarding.presentation.view.i
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return NotificationsOnboardingActivity.m27234P2(this.f22491a);
        }
    });

    /* renamed from: L2 */
    public static final C22540h m27232L2(NotificationsOnboardingActivity notificationsOnboardingActivity) {
        return new C22540h(notificationsOnboardingActivity);
    }

    /* renamed from: O2 */
    private final void m27233O2(Fragment fragment) {
        m9661l1().m9794r().m10017b(AbstractC7125a.f22447g, fragment).mo9919h();
    }

    /* renamed from: P2 */
    public static final C4086e m27234P2(NotificationsOnboardingActivity notificationsOnboardingActivity) {
        return new C4086e(notificationsOnboardingActivity);
    }

    @Override // com.aliexpress.framework.base.AEBasicActivity, com.alibaba.aliexpress.masonry.track.InterfaceC4085d
    /* renamed from: B0 */
    public String mo17154B0() {
        return "a2g2l";
    }

    @Override // com.aliexpress.framework.base.AEBasicActivity, com.alibaba.aliexpress.masonry.track.InterfaceC4083b
    /* renamed from: H0 */
    public Map mo17146H0() {
        return MapsKt.mapOf(TuplesKt.m57998to("deviceId", AbstractC3429c.m15289d()), TuplesKt.m57998to("memberSeq", AbstractC3429c.m15290e()));
    }

    @Override // p679vl.InterfaceC22535c
    /* renamed from: M2, reason: merged with bridge method [inline-methods] */
    public C22540h mo27235J0() {
        return (C22540h) this.dependencies.getValue();
    }

    @Override // com.aliexpress.framework.base.AEBasicActivity, com.alibaba.aliexpress.masonry.track.InterfaceC4083b
    /* renamed from: N1 */
    public Activity mo17147N1() {
        return this;
    }

    /* renamed from: N2 */
    public final C4086e m27237N2() {
        return (C4086e) this.tracker.getValue();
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
        return "Notification";
    }

    @Override // com.aliexpress.framework.base.AEBasicActivity, com.alibaba.aliexpress.masonry.track.InterfaceC4085d
    public String getSPM_B() {
        return "notification";
    }

    @Override // com.aliexpress.framework.base.AEBasicActivity, com.alibaba.aliexpress.masonry.track.InterfaceC4083b
    public boolean needTrack() {
        return true;
    }

    @Override // com.aliexpress.framework.base.AEBasicActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
    }

    @Override // com.aliexpress.framework.base.AEBasicActivity, com.aliexpress.service.app.BaseCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        C14271b c14271bM50363c = C14271b.m50363c(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(c14271bM50363c, "inflate(...)");
        setContentView(c14271bM50363c.getRoot());
        if (savedInstanceState == null) {
            if (mo27235J0().m71878i().mo27198d() != null) {
                m27233O2(AgreementFragment.INSTANCE.m27229a());
            } else {
                ResultFlow.f22438a.m27193b(false);
                finish();
            }
        }
    }

    @Override // com.aliexpress.framework.base.AEBasicActivity, com.aliexpress.framework.base.BaseBusinessActivity, com.aliexpress.service.app.BaseActivity, com.aliexpress.service.app.BaseCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        mo27235J0().m71877h().clear();
        super.onDestroy();
    }

    @Override // com.aliexpress.framework.base.AEBasicActivity, com.alibaba.aliexpress.masonry.track.InterfaceC4085d
    /* renamed from: r1 */
    public C4086e mo17156r1() {
        return m27237N2();
    }
}
