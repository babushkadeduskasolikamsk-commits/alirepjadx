package com.aliexpress.aer.core.mixer.experimental.view.components.fusion;

import android.net.Uri;
import android.view.LayoutInflater;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import cf.C3677c;
import com.alibaba.aliexpress.masonry.track.TrackUtil;
import com.aliexpress.aer.core.firebase.utils.AbstractC4882b;
import com.aliexpress.aer.core.navigation.presenter.InterfaceC5141d;
import com.aliexpress.aer.core.navigation.presenter.InterfaceC5175j;
import com.aliexpress.service.nav.Nav;
import com.fusion.external.InterfaceC8677a;
import com.fusion.external.InterfaceC8679c;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import org.jetbrains.annotations.NotNull;
import p186ef.C14230c;
import p271hi.AbstractC15143g;
import p364kf.C17759a;
import s30.C21415i;
import sg.AbstractC21543j;
import sg.InterfaceC21538e;
import va0.AbstractC22443a;

/* loaded from: classes.dex */
public final class FusionDeepLinkHandlerImpl implements InterfaceC8677a {

    /* renamed from: g */
    public static final C5003a f17687g = new C5003a(null);

    /* renamed from: a */
    public final Fragment f17688a;

    /* renamed from: b */
    public final String f17689b;

    /* renamed from: c */
    public final String f17690c;

    /* renamed from: d */
    public final Set f17691d;

    /* renamed from: e */
    public final FragmentActivity f17692e;

    /* renamed from: f */
    public final List f17693f;

    @Metadata(m57990d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m57991d2 = {"Lcom/aliexpress/aer/core/mixer/experimental/view/components/fusion/FusionDeepLinkHandlerImpl$DetachedFragmentNavigationException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "source", "", "deepLink", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "core-mixer_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    /* loaded from: classes4.dex */
    public static final class DetachedFragmentNavigationException extends Exception {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DetachedFragmentNavigationException(@NotNull String source, @NotNull String deepLink) {
            super("Trying to navigate from detached fragment ('" + source + "') to '" + deepLink + "'");
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(deepLink, "deepLink");
        }
    }

    /* renamed from: com.aliexpress.aer.core.mixer.experimental.view.components.fusion.FusionDeepLinkHandlerImpl$a */
    public static final class C5003a {
        public /* synthetic */ C5003a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C5003a() {
        }
    }

    /* renamed from: com.aliexpress.aer.core.mixer.experimental.view.components.fusion.FusionDeepLinkHandlerImpl$b */
    /* loaded from: classes4.dex */
    public static final class C5004b implements Function1 {

        /* renamed from: a */
        public static final C5004b f17694a = new C5004b();

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Object obj) {
            return Boolean.valueOf(obj instanceof InterfaceC5175j);
        }
    }

    public FusionDeepLinkHandlerImpl(Fragment fragment, String pageName, String moleculeName) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(moleculeName, "moleculeName");
        this.f17688a = fragment;
        this.f17689b = pageName;
        this.f17690c = moleculeName;
        this.f17691d = SetsKt.setOf((Object[]) new String[]{"order/orderConfirm", "app/messages", "tel://"});
        FragmentActivity fragmentActivityM9613p4 = fragment.m9613p4();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityM9613p4, "requireActivity(...)");
        this.f17692e = fragmentActivityM9613p4;
        this.f17693f = SequencesKt.toList(SequencesKt.generateSequence(fragment, (Function1<? super Fragment, ? extends Fragment>) new Function1() { // from class: com.aliexpress.aer.core.mixer.experimental.view.components.fusion.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FusionDeepLinkHandlerImpl.m20778k((Fragment) obj);
            }
        }));
        if (fragment.m9523H2()) {
            throw new IllegalArgumentException("This code assumes activity will never change");
        }
    }

    /* renamed from: i */
    public static final boolean m20776i(Fragment it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.m9562Y2();
    }

    /* renamed from: j */
    public static final boolean m20777j(InterfaceC5175j it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.mo20627C0().isActive();
    }

    /* renamed from: k */
    public static final Fragment m20778k(Fragment it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.m9640z2();
    }

    @Override // com.fusion.external.InterfaceC8677a
    /* renamed from: a */
    public void mo20779a(String deepLink, Map params, InterfaceC8679c interfaceC8679c, Function1 nonGuaranteedCallback) {
        Intrinsics.checkNotNullParameter(deepLink, "deepLink");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(nonGuaranteedCallback, "nonGuaranteedCallback");
        m20780e(deepLink);
        nonGuaranteedCallback.invoke(Boolean.valueOf(C17759a.m57808F0() ? m20788p(deepLink, params) : m20787o(deepLink, params)));
    }

    /* renamed from: e */
    public final void m20780e(String str) {
        if (this.f17688a.m9562Y2()) {
            return;
        }
        String str2 = this.f17689b + " / " + this.f17690c;
        C21415i c21415iM68740b = C21415i.m68740b();
        Intrinsics.checkNotNullExpressionValue(c21415iM68740b, "getInstance(...)");
        AbstractC4882b.m20318f(c21415iM68740b, new DetachedFragmentNavigationException(str2, str), null, 2, null);
    }

    /* renamed from: f */
    public final InterfaceC5141d m20781f() {
        List listM9705F0 = this.f17692e.m9661l1().m9705F0();
        Intrinsics.checkNotNullExpressionValue(listM9705F0, "getFragments(...)");
        Object objFirst = CollectionsKt.first((List<? extends Object>) listM9705F0);
        InterfaceC5175j interfaceC5175j = objFirst instanceof InterfaceC5175j ? (InterfaceC5175j) objFirst : null;
        if (interfaceC5175j != null) {
            return interfaceC5175j.mo20627C0();
        }
        return null;
    }

    /* renamed from: g */
    public final InterfaceC21538e m20782g() {
        InterfaceC5141d interfaceC5141dM20783h = m20783h();
        if (interfaceC5141dM20783h != null) {
            return AbstractC21543j.m69151a(InterfaceC21538e.f63829a, interfaceC5141dM20783h);
        }
        return null;
    }

    /* renamed from: h */
    public final InterfaceC5141d m20783h() {
        Sequence sequenceFilter = SequencesKt.filter(SequencesKt.filter(CollectionsKt.asSequence(this.f17693f), new Function1() { // from class: com.aliexpress.aer.core.mixer.experimental.view.components.fusion.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(FusionDeepLinkHandlerImpl.m20776i((Fragment) obj));
            }
        }), C5004b.f17694a);
        Intrinsics.checkNotNull(sequenceFilter, "null cannot be cast to non-null type kotlin.sequences.Sequence<R of kotlin.sequences.SequencesKt___SequencesKt.filterIsInstance>");
        InterfaceC5175j interfaceC5175j = (InterfaceC5175j) SequencesKt.firstOrNull(SequencesKt.filter(sequenceFilter, new Function1() { // from class: com.aliexpress.aer.core.mixer.experimental.view.components.fusion.d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(FusionDeepLinkHandlerImpl.m20777j((InterfaceC5175j) obj));
            }
        }));
        InterfaceC5141d interfaceC5141dMo20627C0 = interfaceC5175j != null ? interfaceC5175j.mo20627C0() : null;
        InterfaceC5141d interfaceC5141dM20781f = m20781f();
        LayoutInflater.Factory factory = this.f17692e;
        InterfaceC5175j interfaceC5175j2 = factory instanceof InterfaceC5175j ? (InterfaceC5175j) factory : null;
        return interfaceC5141dMo20627C0 == null ? interfaceC5141dM20781f == null ? interfaceC5175j2 != null ? interfaceC5175j2.mo20627C0() : null : interfaceC5141dM20781f : interfaceC5141dMo20627C0;
    }

    /* renamed from: l */
    public final boolean m20784l(String str) {
        String strM20786n = m20786n(str, "params");
        if (strM20786n == null) {
            return true;
        }
        AbstractC22443a.a aVar = AbstractC22443a.f66721d;
        aVar.mo65355a();
        Object obj = ((JsonObject) aVar.mo65389c(JsonObject.INSTANCE.serializer(), strM20786n)).get("analyticsNeedTrackPage");
        if ((obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null) == null) {
            return true;
        }
        return !Intrinsics.areEqual(StringsKt.toBooleanStrictOrNull(r4.mo59971b()), Boolean.FALSE);
    }

    /* renamed from: m */
    public final boolean m20785m(Map map) {
        return !Intrinsics.areEqual(map.get("analyticsNeedTrackPage") instanceof Boolean ? (Boolean) r2 : null, Boolean.FALSE);
    }

    /* renamed from: n */
    public final String m20786n(String str, String str2) {
        Object objM74317constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM74317constructorimpl = Result.m74317constructorimpl(Uri.parse(str));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM74317constructorimpl = Result.m74317constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m74323isFailureimpl(objM74317constructorimpl)) {
            objM74317constructorimpl = null;
        }
        Uri uri = (Uri) objM74317constructorimpl;
        if (uri != null) {
            return uri.getQueryParameter(str2);
        }
        return null;
    }

    /* renamed from: o */
    public final boolean m20787o(String str, Map map) {
        boolean z11 = false;
        for (String str2 : this.f17691d) {
            Locale locale = Locale.ROOT;
            String lowerCase = str.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            String lowerCase2 = str2.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            if (StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) lowerCase2, false, 2, (Object) null)) {
                z11 = true;
            }
        }
        String strM20789q = m20789q(map);
        m20791s(str, map);
        TrackUtil.needTrackPageLeave = m20784l(str);
        TrackUtil.needTrackPageLeave = m20785m(map);
        return m20790r(z11, str, map, strM20789q);
    }

    /* renamed from: p */
    public final boolean m20788p(String str, Map map) {
        InterfaceC21538e interfaceC21538eM20782g = m20782g();
        if (interfaceC21538eM20782g == null) {
            return false;
        }
        return InterfaceC21538e.b.m69139c(interfaceC21538eM20782g, str, map, null, 4, null);
    }

    /* renamed from: q */
    public final String m20789q(Map map) {
        String strM50295a = C14230c.f42043a.m50295a(this.f17692e, map);
        if (strM50295a == null) {
            return null;
        }
        TrackUtil.tryUpdateNextPageSpmUrl(strM50295a);
        return strM50295a;
    }

    /* renamed from: r */
    public final boolean m20790r(boolean z11, String str, Map map, String str2) {
        if (z11) {
            return Nav.m30740h(this.f17692e).m30750D(str);
        }
        Nav navM30740h = Nav.m30740h(this.f17692e);
        Intrinsics.checkNotNullExpressionValue(navM30740h, "from(...)");
        return AbstractC15143g.m52877a(navM30740h, str, m20792t(map, str2));
    }

    /* renamed from: s */
    public final void m20791s(String str, Map map) {
        String strM20786n;
        Object obj = map.get("bizCode");
        if ((obj == null || (strM20786n = obj.toString()) == null) && (strM20786n = m20786n(str, "bizCode")) == null) {
            return;
        }
        C3677c.f12547a.m15908e(MapsKt.mapOf(TuplesKt.m57998to("bizCode", strM20786n)));
    }

    /* renamed from: t */
    public final Map m20792t(Map map, String str) {
        Map mutableMap = MapsKt.toMutableMap(map);
        if (str != null) {
            mutableMap.put("spm", str);
        }
        return mutableMap;
    }
}
