package com.aliexpress.aer.home.fusion;

import android.os.Bundle;
import androidx.view.AbstractC2180w;
import androidx.view.InterfaceC2178v;
import com.alibaba.aliexpress.masonry.track.TrackUtil;
import com.aliexpress.aer.core.mixer.experimental.data.datasource.AbstractC4960b;
import com.aliexpress.aer.core.mixer.experimental.view.AerMixerFragment;
import com.aliexpress.aer.core.mixer.experimental.view.MixerArgs;
import com.aliexpress.service.eventcenter.EventCenter;
import gg.AbstractC14837a;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AbstractC18431j;
import kotlinx.coroutines.InterfaceC18512v1;
import kotlinx.serialization.json.JsonObject;
import od0.InterfaceC19638c;

@Metadata(m57990d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 \u001c2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001\u001dB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\u0005J\u000f\u0010\b\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\b\u0010\u0005J\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000e\u0010\fJ\u000f\u0010\u000f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\u0005R\"\u0010\u0017\u001a\u00020\u00108\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001e"}, m57991d2 = {"Lcom/aliexpress/aer/home/fusion/HomeFragment;", "Lcom/aliexpress/aer/core/mixer/experimental/view/AerMixerFragment;", "Lod0/c;", "Lcom/aliexpress/aer/home/fusion/c;", "<init>", "()V", "", "Q0", "D5", "Landroid/os/Bundle;", "savedInstanceState", "o3", "(Landroid/os/Bundle;)V", "outState", "J3", "onLowMemory", "", "U0", "Z", "m1", "()Z", "o6", "(Z)V", "needSaveState", "Lkotlinx/coroutines/v1;", "V0", "Lkotlinx/coroutines/v1;", "scrollToTopJob", "W0", "a", "module-aer-home_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes.dex */
public final class HomeFragment extends AerMixerFragment implements InterfaceC19638c, InterfaceC5505c {

    /* renamed from: W0, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: U0, reason: from kotlin metadata */
    public boolean needSaveState = true;

    /* renamed from: V0, reason: from kotlin metadata */
    public InterfaceC18512v1 scrollToTopJob;

    /* renamed from: com.aliexpress.aer.home.fusion.HomeFragment$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: b */
        public static /* synthetic */ HomeFragment m22204b(Companion companion, MixerArgs mixerArgs, boolean z11, int i11, Object obj) {
            if ((i11 & 2) != 0) {
                z11 = false;
            }
            return companion.m22205a(mixerArgs, z11);
        }

        /* renamed from: a */
        public final HomeFragment m22205a(MixerArgs args, boolean z11) {
            Intrinsics.checkNotNullParameter(args, "args");
            HomeFragment homeFragment = new HomeFragment();
            JsonObject jsonObject = args.get_paramsJsonElement();
            if (jsonObject != null ? Intrinsics.areEqual(AbstractC14837a.m52028a(jsonObject, "analyticsNeedTrackPage"), Boolean.FALSE) : false) {
                args.putToParams("analyticsPageName", TrackUtil.curPage);
            }
            Bundle bundle = new Bundle();
            AbstractC4960b.m20546c(bundle, args);
            bundle.putBoolean("use_auto_measure_key", z11);
            homeFragment.m9642z4(bundle);
            return homeFragment;
        }

        public Companion() {
        }
    }

    @Override // com.aliexpress.aer.core.mixer.experimental.view.AerMixerFragment
    /* renamed from: D5 */
    public void mo20669D5() {
        m22203o6(false);
        super.mo20669D5();
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: J3 */
    public void mo9530J3(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.mo9530J3(outState);
        outState.putString("root_context", m9619r4().toString());
    }

    @Override // od0.InterfaceC19638c
    /* renamed from: Q0 */
    public void mo22201Q0() {
        EventCenter.m30730c("scrollOnTabTapNotificationHome", 0);
        InterfaceC18512v1 interfaceC18512v1 = this.scrollToTopJob;
        if (interfaceC18512v1 == null || !interfaceC18512v1.isActive()) {
            InterfaceC2178v interfaceC2178vM9551T2 = m9551T2();
            Intrinsics.checkNotNullExpressionValue(interfaceC2178vM9551T2, "getViewLifecycleOwner(...)");
            this.scrollToTopJob = AbstractC18431j.m59116d(AbstractC2180w.m10425a(interfaceC2178vM9551T2), null, null, new HomeFragment$onTabReselected$1(this, null), 3, null);
        }
    }

    @Override // com.aliexpress.aer.home.fusion.InterfaceC5505c
    /* renamed from: m1, reason: from getter */
    public boolean getNeedSaveState() {
        return this.needSaveState;
    }

    @Override // com.aliexpress.aer.core.mixer.experimental.view.AerMixerFragment, com.aliexpress.aer.core.analytics.AbstractC4774e, androidx.fragment.app.Fragment
    /* renamed from: o3 */
    public void mo791o3(Bundle savedInstanceState) {
        super.mo791o3(savedInstanceState);
        m22203o6(getNeedSaveState() && (savedInstanceState == null || Intrinsics.areEqual(savedInstanceState.getString("root_context"), m9619r4().toString())));
        if (savedInstanceState != null) {
            savedInstanceState.putString("root_context", m9619r4().toString());
        }
    }

    /* renamed from: o6 */
    public void m22203o6(boolean z11) {
        this.needSaveState = z11;
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onLowMemory() {
        m22203o6(false);
        super.onLowMemory();
    }
}
