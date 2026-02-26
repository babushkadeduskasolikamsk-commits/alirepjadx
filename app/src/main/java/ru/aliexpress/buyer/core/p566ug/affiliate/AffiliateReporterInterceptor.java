package ru.aliexpress.buyer.core.p566ug.affiliate;

import android.net.Uri;
import com.aliexpress.aer.core.navigation.presenter.InterfaceC5141d;
import com.aliexpress.aer.core.navigation.presenter.PresenterExtensionsKt;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import p461oh.C19668d;
import ru.aliexpress.buyer.core.p566ug.affiliate.repo.AffiliateTrackerRepositoryImpl;
import sg.AbstractC21537d;
import sg.InterfaceC21534a;
import sg.InterfaceC21536c;
import td0.C21845a;
import td0.C21847c;
import td0.C21848d;

@Metadata(m57990d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003JE\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\n0\b2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0018\u001a\u00020\u00138\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001b\u0010\u001e\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, m57991d2 = {"Lru/aliexpress/buyer/core/ug/affiliate/AffiliateReporterInterceptor;", "Lsg/a;", "<init>", "()V", "Lsg/c;", "chain", "Landroid/net/Uri;", "uri", "", "", "", "params", "Lcom/aliexpress/aer/core/navigation/presenter/d;", "presenter", "Lsg/c$a;", "screenCloseCallbackList", "", "b", "(Lsg/c;Landroid/net/Uri;Ljava/util/Map;Lcom/aliexpress/aer/core/navigation/presenter/d;Lsg/c$a;)Z", "Lrg/d;", "c", "Ljava/util/List;", "a", "()Ljava/util/List;", "filters", "Lru/aliexpress/buyer/core/ug/affiliate/AffiliateTrafficReporter;", "d", "Lkotlin/Lazy;", "e", "()Lru/aliexpress/buyer/core/ug/affiliate/AffiliateTrafficReporter;", "affiliateTrafficReporter", "affiliate_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes6.dex */
public final class AffiliateReporterInterceptor implements InterfaceC21534a {

    /* renamed from: c, reason: from kotlin metadata */
    public final List filters = AbstractC21537d.m69133a(this);

    /* renamed from: d, reason: from kotlin metadata */
    public final Lazy affiliateTrafficReporter = LazyKt.lazy(new Function0() { // from class: ru.aliexpress.buyer.core.ug.affiliate.d
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AffiliateReporterInterceptor.m66832d();
        }
    });

    /* renamed from: d */
    public static final AffiliateTrafficReporter m66832d() {
        return new AffiliateTrafficReporter(new AffiliateTrackerRepositoryImpl(C19668d.f57656a.m62792c()), new C21845a(new C21847c(), new C21848d()), null, 4, null);
    }

    @Override // sg.InterfaceC21534a
    /* renamed from: a, reason: from getter */
    public List getFilters() {
        return this.filters;
    }

    @Override // sg.InterfaceC21534a
    /* renamed from: b */
    public boolean mo16852b(InterfaceC21536c chain, Uri uri, Map params, InterfaceC5141d presenter, InterfaceC21536c.a screenCloseCallbackList) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        Intrinsics.checkNotNullParameter(screenCloseCallbackList, "screenCloseCallbackList");
        return chain.mo69127a(uri, m66833e().m66840f(PresenterExtensionsKt.m20984j(presenter), uri, params), presenter, screenCloseCallbackList);
    }

    /* renamed from: e */
    public final AffiliateTrafficReporter m66833e() {
        return (AffiliateTrafficReporter) this.affiliateTrafficReporter.getValue();
    }
}
