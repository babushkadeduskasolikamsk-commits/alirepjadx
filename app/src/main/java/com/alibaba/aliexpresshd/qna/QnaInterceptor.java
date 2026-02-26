package com.alibaba.aliexpresshd.qna;

import android.net.Uri;
import com.alibaba.aliexpresshd.home.p059ui.RealMainActivity;
import com.alibaba.aliexpresshd.qna.QnaInterceptor;
import com.aliexpress.aer.core.mixer.experimental.view.MixerArgs;
import com.aliexpress.aer.core.navigation.presenter.InterfaceC5141d;
import com.aliexpress.common.util.AbstractC7863e;
import com.alipay.alipaysecuritysdk.rds.constant.DictionaryKeys;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.C19103a;
import nd0.InterfaceC19430a;
import p554rg.InterfaceC20810b;
import p554rg.InterfaceC20813e;
import ru.aliexpress.mixer.data.MixerRequestMeta;
import sg.AbstractC21537d;
import sg.InterfaceC21534a;
import sg.InterfaceC21536c;

@Metadata(m57990d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 %2\u00020\u00012\u00020\u0002:\u0001\u001eB\u0007¢\u0006\u0004\b\u0003\u0010\u0004JE\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\t2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J'\u0010\u0016\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0019\u0010\u001aR\u001a\u0010 \u001a\u00020\u001b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\"\u0010$\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020#0\"0!8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001f¨\u0006&"}, m57991d2 = {"Lcom/alibaba/aliexpresshd/qna/QnaInterceptor;", "Lsg/a;", "Lnd0/a;", "<init>", "()V", "Lsg/c;", "chain", "Landroid/net/Uri;", "uri", "", "", "", "params", "Lcom/aliexpress/aer/core/navigation/presenter/d;", "presenter", "Lsg/c$a;", "screenCloseCallbackList", "", "b", "(Lsg/c;Landroid/net/Uri;Ljava/util/Map;Lcom/aliexpress/aer/core/navigation/presenter/d;Lsg/c$a;)Z", "templatePath", DictionaryKeys.V2_PAGENAME, "f", "(Landroid/net/Uri;Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri;", "Lcom/aliexpress/aer/core/mixer/experimental/view/MixerArgs$Builder$ScreenType;", "i", "(Landroid/net/Uri;)Lcom/aliexpress/aer/core/mixer/experimental/view/MixerArgs$Builder$ScreenType;", "Lrg/d;", "c", "Ljava/util/List;", "a", "()Ljava/util/List;", "filters", "", "Ljava/lang/Class;", "Landroid/app/Activity;", "activitiesClassList", "d", "AliExpressHD_playRelease"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nQnaInterceptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 QnaInterceptor.kt\ncom/alibaba/aliexpresshd/qna/QnaInterceptor\n+ 2 LoginUtils.kt\nru/aliexpress/buyer/aer/navigation/LoginUtilsKt\n+ 3 Uri.kt\nandroidx/core/net/UriKt\n*L\n1#1,82:1\n6#2,5:83\n24#2,4:88\n29#3:92\n*S KotlinDebug\n*F\n+ 1 QnaInterceptor.kt\ncom/alibaba/aliexpresshd/qna/QnaInterceptor\n*L\n41#1:83,5\n41#1:88,4\n59#1:92\n*E\n"})
/* loaded from: classes.dex */
public final class QnaInterceptor implements InterfaceC21534a, InterfaceC19430a {

    /* renamed from: c, reason: from kotlin metadata */
    public final List filters = AbstractC21537d.m69134b(this, new Function1() { // from class: w8.a
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return QnaInterceptor.m17753g((InterfaceC20813e) obj);
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public static final Unit m17753g(InterfaceC20813e filters) {
        Intrinsics.checkNotNullParameter(filters, "$this$filters");
        filters.filter(new Function1() { // from class: w8.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return QnaInterceptor.m17754h((InterfaceC20810b) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h */
    public static final Unit m17754h(InterfaceC20810b filter) {
        Intrinsics.checkNotNullParameter(filter, "$this$filter");
        filter.mo66658c("aliexpress");
        filter.mo66656a("qna");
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
        String queryParameter = uri.getQueryParameter("questionId");
        if (queryParameter != null && queryParameter.length() != 0) {
            return chain.mo69127a(m17755f(uri, "/mobile-layout/qna/question-details", "Question_Details"), params, presenter, screenCloseCallbackList);
        }
        Uri uriM17755f = m17755f(uri, "/mobile-layout/qna/user-list", "User_Question_Answer");
        Object obj = params.get("loginData");
        C19103a c19103a = obj instanceof C19103a ? (C19103a) obj : null;
        if (c19103a == null) {
            return chain.mo69127a(uriM17755f, params, presenter, screenCloseCallbackList);
        }
        c19103a.m61436b(true);
        return false;
    }

    @Override // nd0.InterfaceC19430a
    /* renamed from: c */
    public List getActivitiesClassList() {
        return CollectionsKt.listOf(RealMainActivity.class);
    }

    /* renamed from: f */
    public final Uri m17755f(Uri uri, String templatePath, String pageName) {
        HashMap mapM29441c = AbstractC7863e.m29441c(uri.toString());
        MixerArgs.Builder builder = new MixerArgs.Builder(templatePath);
        builder.m20732m(uri.toString());
        Intrinsics.checkNotNull(mapM29441c);
        builder.m20728i(mapM29441c);
        builder.m20731l(MixerRequestMeta.Method.POST);
        builder.m20733n(mapM29441c);
        builder.m20727h(new MixerArgs.Builder.C4989a(pageName, true));
        return Uri.parse(builder.m20723c(m17756i(uri)));
    }

    /* renamed from: i */
    public final MixerArgs.Builder.ScreenType m17756i(Uri uri) {
        String queryParameter = uri.getQueryParameter("navigationFlow");
        if (queryParameter != null) {
            int iHashCode = queryParameter.hashCode();
            if (iHashCode != -620399116) {
                if (iHashCode != 96417) {
                    if (iHashCode == 110066619 && queryParameter.equals("fullscreen")) {
                        return MixerArgs.Builder.ScreenType.FULLSCREEN;
                    }
                } else if (queryParameter.equals("add")) {
                    return MixerArgs.Builder.ScreenType.SCREEN_ADD;
                }
            } else if (queryParameter.equals("bottomSheet")) {
                return MixerArgs.Builder.ScreenType.BOTTOM_SHEET;
            }
        }
        return MixerArgs.Builder.ScreenType.FULLSCREEN;
    }
}
