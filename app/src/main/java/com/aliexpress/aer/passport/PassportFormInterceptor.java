package com.aliexpress.aer.passport;

import android.net.Uri;
import com.aliexpress.aer.core.navigation.presenter.InterfaceC5141d;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import md0.C19103a;
import nd0.InterfaceC19430a;
import p554rg.InterfaceC20810b;
import p554rg.InterfaceC20813e;
import sg.AbstractC21537d;
import sg.InterfaceC21534a;
import sg.InterfaceC21536c;

@Metadata(m57990d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004JE\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\t2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013R(\u0010\u001a\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00160\u00150\u00148\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019R\u001a\u0010\u001e\u001a\u00020\u001b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u0018\u001a\u0004\b\u001d\u0010\u0019¨\u0006\u001f"}, m57991d2 = {"Lcom/aliexpress/aer/passport/PassportFormInterceptor;", "Lsg/a;", "Lnd0/a;", "<init>", "()V", "Lsg/c;", "chain", "Landroid/net/Uri;", "uri", "", "", "", "params", "Lcom/aliexpress/aer/core/navigation/presenter/d;", "presenter", "Lsg/c$a;", "screenCloseCallbackList", "", "b", "(Lsg/c;Landroid/net/Uri;Ljava/util/Map;Lcom/aliexpress/aer/core/navigation/presenter/d;Lsg/c$a;)Z", "", "Ljava/lang/Class;", "Landroid/app/Activity;", "c", "Ljava/util/List;", "()Ljava/util/List;", "activitiesClassList", "Lrg/d;", "d", "a", "filters", "module-passport_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nPassportFormInterceptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PassportFormInterceptor.kt\ncom/aliexpress/aer/passport/PassportFormInterceptor\n+ 2 LoginUtils.kt\nru/aliexpress/buyer/aer/navigation/LoginUtilsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Uri.kt\nandroidx/core/net/UriKt\n*L\n1#1,40:1\n6#2,5:41\n24#2,3:46\n27#2:51\n1#3:49\n29#4:50\n*S KotlinDebug\n*F\n+ 1 PassportFormInterceptor.kt\ncom/aliexpress/aer/passport/PassportFormInterceptor\n*L\n32#1:41,5\n32#1:46,3\n32#1:51\n35#1:50\n*E\n"})
/* loaded from: classes4.dex */
public final class PassportFormInterceptor implements InterfaceC21534a, InterfaceC19430a {

    /* renamed from: c, reason: from kotlin metadata */
    public final List activitiesClassList = CollectionsKt.listOf(PassportFormRedirectActivity.class);

    /* renamed from: d, reason: from kotlin metadata */
    public final List filters = AbstractC21537d.m69134b(this, new Function1() { // from class: com.aliexpress.aer.passport.a
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return PassportFormInterceptor.m27387f((InterfaceC20813e) obj);
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public static final Unit m27387f(InterfaceC20813e filters) {
        Intrinsics.checkNotNullParameter(filters, "$this$filters");
        filters.filter(new Function1() { // from class: com.aliexpress.aer.passport.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PassportFormInterceptor.m27388g((InterfaceC20810b) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public static final Unit m27388g(InterfaceC20810b filter) {
        Intrinsics.checkNotNullParameter(filter, "$this$filter");
        filter.mo66658c("https");
        filter.mo66656a("aliexpress\\.ru");
        filter.mo66657b("/document");
        return Unit.INSTANCE;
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
        Object obj = params.get("loginData");
        String str = null;
        C19103a c19103a = obj instanceof C19103a ? (C19103a) obj : null;
        if (c19103a != null) {
            c19103a.m61436b(true);
            return false;
        }
        String queryParameter = uri.getQueryParameter("passportId");
        if (queryParameter != null && !StringsKt.isBlank(queryParameter)) {
            str = queryParameter;
        }
        return chain.mo69127a(Uri.parse(AbstractC7186c.m27395a(str)), params, presenter, screenCloseCallbackList);
    }

    @Override // nd0.InterfaceC19430a
    /* renamed from: c, reason: from getter */
    public List getActivitiesClassList() {
        return this.activitiesClassList;
    }
}
