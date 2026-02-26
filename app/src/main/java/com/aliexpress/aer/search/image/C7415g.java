package com.aliexpress.aer.search.image;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import androidx.view.InterfaceC2770e;
import com.aliexpress.aer.core.mixer.experimental.data.datasource.AbstractC4960b;
import com.aliexpress.aer.core.mixer.experimental.view.AerMixerFragment;
import com.aliexpress.aer.core.mixer.experimental.view.MixerArgs;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p364kf.C17759a;
import zd0.C23396b;

@Metadata(m57990d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u00152\u00020\u0001:\u0001\u0016B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\u0003J\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eR\u001b\u0010\u0014\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0017"}, m57991d2 = {"Lcom/aliexpress/aer/search/image/g;", "Lcom/aliexpress/aer/core/mixer/experimental/view/AerMixerFragment;", "<init>", "()V", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "", "M3", "(Landroid/view/View;Landroid/os/Bundle;)V", "v3", "Lcom/aliexpress/aer/core/mixer/experimental/view/MixerArgs$Builder;", "r6", "()Lcom/aliexpress/aer/core/mixer/experimental/view/MixerArgs$Builder;", "Lcom/aliexpress/aer/search/image/d;", "U0", "Lkotlin/Lazy;", "p6", "()Lcom/aliexpress/aer/search/image/d;", "handler", "V0", "a", "module-aer-search-image_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* renamed from: com.aliexpress.aer.search.image.g */
/* loaded from: classes4.dex */
public final class C7415g extends AerMixerFragment {

    /* renamed from: V0, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: U0, reason: from kotlin metadata */
    public final Lazy handler = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.search.image.f
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C7415g.m28220q6(this.f23130a);
        }
    });

    /* renamed from: com.aliexpress.aer.search.image.g$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final C7415g m28223a() {
            return new C7415g();
        }

        public Companion() {
        }
    }

    public C7415g() {
        Bundle bundle = new Bundle();
        AbstractC4960b.m20546c(bundle, m28222r6().m20722b());
        m9642z4(bundle);
    }

    /* renamed from: q6 */
    public static final C7409d m28220q6(C7415g c7415g) {
        if (C17759a.m57808F0()) {
            InterfaceC2770e interfaceC2770eM9640z2 = c7415g.m9640z2();
            Intrinsics.checkNotNull(interfaceC2770eM9640z2, "null cannot be cast to non-null type com.aliexpress.aer.search.image.AdultDialogConfirmEventHandler");
            return new C7409d((InterfaceC7406c) interfaceC2770eM9640z2);
        }
        LayoutInflater.Factory factoryM9613p4 = c7415g.m9613p4();
        Intrinsics.checkNotNull(factoryM9613p4, "null cannot be cast to non-null type com.aliexpress.aer.search.image.AdultDialogConfirmEventHandler");
        return new C7409d((InterfaceC7406c) factoryM9613p4);
    }

    @Override // com.aliexpress.aer.core.mixer.experimental.view.AerMixerFragment, androidx.fragment.app.Fragment
    /* renamed from: M3 */
    public void mo9538M3(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.mo9538M3(view, savedInstanceState);
        C23396b.m74046i(mo20682Q5().m67121z0(), m28221p6(), false, false, 6, null);
    }

    /* renamed from: p6 */
    public final C7409d m28221p6() {
        return (C7409d) this.handler.getValue();
    }

    /* renamed from: r6 */
    public final MixerArgs.Builder m28222r6() {
        MixerArgs.Builder builder = new MixerArgs.Builder("/mobile-layout/searchAdultDialog/app");
        builder.m20727h(new MixerArgs.Builder.C4989a("SearchAdultDialog", false));
        return builder;
    }

    @Override // com.aliexpress.aer.core.mixer.experimental.view.AerMixerFragment, com.aliexpress.aer.core.analytics.AbstractC4774e, androidx.fragment.app.Fragment
    /* renamed from: v3 */
    public void mo792v3() {
        mo20682Q5().m67121z0().m74053j(m28221p6());
        super.mo792v3();
    }
}
