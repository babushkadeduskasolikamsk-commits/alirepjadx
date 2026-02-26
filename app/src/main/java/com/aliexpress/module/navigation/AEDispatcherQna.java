package com.aliexpress.module.navigation;

import android.app.Activity;
import android.net.Uri;
import android.text.TextUtils;
import com.aliexpress.aer.core.mixer.experimental.view.MixerArgs;
import com.aliexpress.aer.login.user.data.C7039f;
import com.aliexpress.common.util.AbstractC7863e;
import com.aliexpress.service.nav.Nav;
import com.alipay.alipaysecuritysdk.rds.constant.DictionaryKeys;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p317j0.InterfaceC17370c;
import p718wq.AbstractC22815a;
import p718wq.InterfaceC22816b;
import ru.aliexpress.mixer.data.MixerRequestMeta;

@Metadata(m57990d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001cB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J'\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001d"}, m57991d2 = {"Lcom/aliexpress/module/navigation/AEDispatcherQna;", "Lcom/aliexpress/module/navigation/AEDispatcher;", "<init>", "()V", "Lj0/c;", "webView", "Landroid/app/Activity;", "activity", "", "url", "", "l", "(Lj0/c;Landroid/app/Activity;Ljava/lang/String;)V", "r", "(Ljava/lang/String;)Ljava/lang/String;", "q", "", "s", "(Ljava/lang/String;)Z", "Lcom/aliexpress/aer/core/mixer/experimental/view/MixerArgs$Builder$ScreenType;", "o", "(Ljava/lang/String;)Lcom/aliexpress/aer/core/mixer/experimental/view/MixerArgs$Builder$ScreenType;", "path", DictionaryKeys.V2_PAGENAME, "Lcom/aliexpress/aer/core/mixer/experimental/view/MixerArgs$Builder;", "p", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/aliexpress/aer/core/mixer/experimental/view/MixerArgs$Builder;", "e", "a", "module-navigation_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes.dex */
public final class AEDispatcherQna extends AEDispatcher {

    /* renamed from: com.aliexpress.module.navigation.AEDispatcherQna$b */
    /* loaded from: classes4.dex */
    public static final class C7994b implements InterfaceC22816b {

        /* renamed from: a */
        public final /* synthetic */ Activity f24666a;

        /* renamed from: b */
        public final /* synthetic */ AEDispatcherQna f24667b;

        /* renamed from: c */
        public final /* synthetic */ String f24668c;

        public C7994b(Activity activity, AEDispatcherQna aEDispatcherQna, String str) {
            this.f24666a = activity;
            this.f24667b = aEDispatcherQna;
            this.f24668c = str;
        }

        @Override // p718wq.InterfaceC22816b
        public void onLoginCancel() {
        }

        @Override // p718wq.InterfaceC22816b
        public void onLoginSuccess() {
            Nav.m30740h(this.f24666a).m30750D(this.f24667b.m30117r(this.f24668c));
        }
    }

    @Override // com.aliexpress.module.navigation.AEDispatcher
    /* renamed from: l */
    public void mo30092l(InterfaceC17370c webView, Activity activity, String url) {
        if (TextUtils.isEmpty(url)) {
            return;
        }
        Intrinsics.checkNotNull(url);
        if (!m30118s(url)) {
            Nav.m30740h(activity).m30750D(m30116q(url));
        } else if (C7039f.f22165a.mo26839a()) {
            Nav.m30740h(activity).m30750D(m30117r(url));
        } else {
            AbstractC22815a.m72456b(activity, new C7994b(activity, this, url));
        }
    }

    /* renamed from: o */
    public final MixerArgs.Builder.ScreenType m30114o(String url) {
        Uri uri = Uri.parse(url);
        String queryParameter = uri != null ? uri.getQueryParameter("navigationFlow") : null;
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

    /* renamed from: p */
    public final MixerArgs.Builder m30115p(String path, String pageName, String url) {
        HashMap mapM29441c = AbstractC7863e.m29441c(url);
        MixerArgs.Builder builder = new MixerArgs.Builder(path);
        builder.m20731l(MixerRequestMeta.Method.POST);
        Intrinsics.checkNotNull(mapM29441c);
        builder.m20728i(mapM29441c);
        builder.m20727h(new MixerArgs.Builder.C4989a(pageName, true));
        builder.m20733n(mapM29441c);
        return builder;
    }

    /* renamed from: q */
    public final String m30116q(String url) {
        return m30115p("mobile-layout/qna/question-details", "Question_Details", url).m20723c(m30114o(url));
    }

    /* renamed from: r */
    public final String m30117r(String url) {
        return m30115p("mobile-layout/qna/user-list", "User_Question_Answer", url).m20723c(m30114o(url));
    }

    /* renamed from: s */
    public final boolean m30118s(String url) {
        Uri uri = Uri.parse(url);
        return TextUtils.isEmpty(uri != null ? uri.getQueryParameter("questionId") : null);
    }
}
