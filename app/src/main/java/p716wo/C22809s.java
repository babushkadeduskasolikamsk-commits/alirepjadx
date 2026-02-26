package p716wo;

import androidx.view.C2141c0;
import androidx.view.LiveData;
import com.aliexpress.aer.core.mixer.experimental.presentation.NewAerMixerViewModel;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.C18668a;
import ru.aliexpress.mixer.data.C20900a;
import ru.aliexpress.mixer.experimental.MetaTemplateFetcher;
import ru.aliexpress.mixer.experimental.viewModel.NewMixerViewModel;
import zd0.C23396b;

/* renamed from: wo.s */
/* loaded from: classes4.dex */
public final class C22809s extends NewAerMixerViewModel {

    /* renamed from: V */
    public final C2141c0 f67707V;

    /* renamed from: W */
    public final LiveData f67708W;

    /* renamed from: X */
    public final C22791a f67709X;

    /* renamed from: Y */
    public long f67710Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22809s(C20900a requestInterceptor, MetaTemplateFetcher metaTemplateFetcher) {
        super(null, requestInterceptor, metaTemplateFetcher, 1, null);
        Intrinsics.checkNotNullParameter(requestInterceptor, "requestInterceptor");
        C2141c0 c2141c0 = new C2141c0();
        this.f67707V = c2141c0;
        this.f67708W = c2141c0;
        C22791a c22791a = new C22791a(new Function1() { // from class: wo.q
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C22809s.m72448E1(this.f67705a, ((Long) obj).longValue());
            }
        }, new Function1() { // from class: wo.r
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C22809s.m72449F1(this.f67706a, ((Long) obj).longValue());
            }
        });
        this.f67709X = c22791a;
        EventCenter.m30729a().m30735g(c22791a, new EventType[0]);
    }

    /* renamed from: E1 */
    public static final Unit m72448E1(C22809s c22809s, long j11) {
        NewMixerViewModel.m67060Q0(c22809s, false, null, null, null, null, null, false, 127, null);
        return Unit.INSTANCE;
    }

    /* renamed from: F1 */
    public static final Unit m72449F1(C22809s c22809s, long j11) {
        c22809s.f67707V.mo10283o(Long.valueOf(j11));
        return Unit.INSTANCE;
    }

    /* renamed from: C1 */
    public final LiveData m72450C1() {
        return this.f67708W;
    }

    /* renamed from: D1 */
    public final void m72451D1(long j11) {
        if (this.f67710Y != j11) {
            C23396b.m74045g(m67121z0(), "reloadEvent", C18668a.INSTANCE, null, 4, null);
            this.f67710Y = j11;
        }
    }

    @Override // com.aliexpress.aer.core.mixer.experimental.presentation.NewAerMixerViewModel, ru.aliexpress.mixer.experimental.components.fusion.FusionMixerViewModel, yd0.AbstractC23200a, androidx.view.AbstractC2165o0
    /* renamed from: P */
    public void mo9939P() {
        super.mo9939P();
        EventCenter.m30729a().m30737i(this.f67709X);
    }
}
