package cg;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.aliexpress.aer.core.analytics.AbstractC4774e;
import com.aliexpress.aer.core.mixer.experimental.presentation.NewAerMixerViewModel;
import com.aliexpress.aer.core.mixer.experimental.view.InterfaceC5097r0;
import com.p129ut.mini.UTAnalytics;
import ge0.AbstractC14822d;
import ge0.C14821c;
import ge0.C14823e;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import p219fg.AbstractC14488g;
import ru.aliexpress.mixer.experimental.data.dataSources.C20919c;
import ru.aliexpress.mixer.experimental.data.dataSources.MixerResponseBody;
import ru.aliexpress.mixer.experimental.data.models.ABTest;
import ru.aliexpress.mixer.experimental.viewModel.InterfaceC20943a;

/* renamed from: cg.d */
/* loaded from: classes.dex */
public final class C3685d extends FragmentManager.AbstractC2028l {

    /* renamed from: a */
    public static final C3685d f12558a = new C3685d();

    /* renamed from: b */
    public static final HashMap f12559b = new HashMap();

    /* renamed from: cg.d$a */
    /* loaded from: classes4.dex */
    public static final class a implements InterfaceC20943a {

        /* renamed from: a */
        public final /* synthetic */ Fragment f12560a;

        public a(Fragment fragment) {
            this.f12560a = fragment;
        }

        @Override // ru.aliexpress.mixer.experimental.viewModel.InterfaceC20943a
        /* renamed from: a */
        public void mo15927a(C20919c response) {
            Intrinsics.checkNotNullParameter(response, "response");
            C3685d.f12558a.m15925t(new C14823e(response), (AbstractC4774e) this.f12560a);
        }

        @Override // ru.aliexpress.mixer.experimental.viewModel.InterfaceC20943a
        /* renamed from: b */
        public void mo15928b(C20919c c20919c) {
            InterfaceC20943a.a.m67172f(this, c20919c);
        }

        @Override // ru.aliexpress.mixer.experimental.viewModel.InterfaceC20943a
        /* renamed from: c */
        public void mo15929c(MixerResponseBody mixerResponseBody) {
            InterfaceC20943a.a.m67168b(this, mixerResponseBody);
        }

        @Override // ru.aliexpress.mixer.experimental.viewModel.InterfaceC20943a
        /* renamed from: d */
        public void mo15930d(Integer num, String str) {
            C3685d.f12558a.m15925t(new C14821c(num, str), (AbstractC4774e) this.f12560a);
        }

        @Override // ru.aliexpress.mixer.experimental.viewModel.InterfaceC20943a
        /* renamed from: e */
        public void mo15931e(C20919c c20919c) {
            InterfaceC20943a.a.m67171e(this, c20919c);
        }

        @Override // ru.aliexpress.mixer.experimental.viewModel.InterfaceC20943a
        /* renamed from: f */
        public void mo15932f(Integer num, String str) {
            InterfaceC20943a.a.m67167a(this, num, str);
        }
    }

    /* renamed from: s */
    public static final Unit m15922s(NewAerMixerViewModel newAerMixerViewModel, a aVar) {
        newAerMixerViewModel.m67099R0(aVar);
        return Unit.INSTANCE;
    }

    /* renamed from: v */
    public static final CharSequence m15923v(ABTest it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return "aerabtest[" + it.getBucketId() + "][" + it.getBucketValue() + "]";
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.FragmentManager.AbstractC2028l
    /* renamed from: m */
    public void mo9840m(FragmentManager fm2, Fragment f11, View v11, Bundle bundle) {
        Intrinsics.checkNotNullParameter(fm2, "fm");
        Intrinsics.checkNotNullParameter(f11, "f");
        Intrinsics.checkNotNullParameter(v11, "v");
        if ((f11 instanceof InterfaceC5097r0) && (f11 instanceof AbstractC4774e)) {
            final NewAerMixerViewModel viewModel = ((InterfaceC5097r0) f11).mo20695h1().getViewModel();
            final a aVar = new a(f11);
            f12559b.put(f11, new Function0() { // from class: cg.b
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C3685d.m15922s(viewModel, aVar);
                }
            });
            viewModel.m67114r0(aVar);
        }
    }

    @Override // androidx.fragment.app.FragmentManager.AbstractC2028l
    /* renamed from: n */
    public void mo9841n(FragmentManager fm2, Fragment f11) {
        Intrinsics.checkNotNullParameter(fm2, "fm");
        Intrinsics.checkNotNullParameter(f11, "f");
        super.mo9841n(fm2, f11);
        Function0 function0 = (Function0) f12559b.remove(f11);
        if (function0 != null) {
            function0.invoke();
        }
    }

    /* renamed from: r */
    public final String m15924r(AbstractC14822d abstractC14822d) {
        List abtesting;
        if (!(abstractC14822d instanceof C14823e) || (abtesting = ((C14823e) abstractC14822d).m52023a().m66998a().getAbtesting()) == null) {
            return null;
        }
        return m15926u(abtesting);
    }

    /* renamed from: t */
    public final void m15925t(AbstractC14822d abstractC14822d, AbstractC4774e abstractC4774e) {
        Map<String, String> mapEmptyMap;
        AbstractC4774e.m19931g5(abstractC4774e, AbstractC14488g.m50989b(abstractC14822d), false, false, 4, null);
        String strM15924r = m15924r(abstractC14822d);
        if (strM15924r == null || (mapEmptyMap = MapsKt.mapOf(TuplesKt.m57998to("AerABTest", strM15924r))) == null) {
            mapEmptyMap = MapsKt.emptyMap();
        }
        UTAnalytics.getInstance().getDefaultTracker().updatePageProperties(abstractC4774e.mo17149n1(), mapEmptyMap);
        abstractC4774e.getAnalytics().m19964t().putAll(mapEmptyMap);
    }

    /* renamed from: u */
    public final String m15926u(List list) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((ABTest) obj).getBucketId().length() > 0) {
                arrayList.add(obj);
            }
        }
        return CollectionsKt.joinToString$default(arrayList, ".", null, null, 0, null, new Function1() { // from class: cg.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return C3685d.m15923v((ABTest) obj2);
            }
        }, 30, null);
    }
}
