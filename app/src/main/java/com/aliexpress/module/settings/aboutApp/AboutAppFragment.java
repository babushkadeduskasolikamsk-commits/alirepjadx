package com.aliexpress.module.settings.aboutApp;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.alibaba.aliexpress.masonry.track.TrackUtil;
import com.alibaba.global.locale.language.model.Language;
import com.aliexpress.aer.core.localization.tools.C4886a;
import com.aliexpress.aer.core.navigation.presenter.InterfaceC5141d;
import com.aliexpress.aer.core.navigation.presenter.PresenterExtensionsKt;
import com.aliexpress.aer.kernel.design.cells.AerCell;
import com.aliexpress.aer.login.user.data.C7039f;
import com.aliexpress.aer.webviewdeeplink.AerWebViewDeeplink;
import com.aliexpress.common.util.C7869k;
import com.aliexpress.service.app.C8162c;
import com.aliexpress.service.nav.Nav;
import com.aliexpress.service.utils.AbstractC8190i;
import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import dk.C14059a;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference0Impl;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kr.AbstractC18763c;
import p364kf.C17759a;
import p374ku.C18780e;
import p607sp.AbstractC21585b;
import p718wq.AbstractC22815a;
import p718wq.InterfaceC22816b;
import p756xs.AbstractC23035a;
import p756xs.AbstractC23037c;
import p792ys.ViewOnClickListenerC23259a;
import p826zs.C23438b;
import sg.AbstractC21542i;
import sg.InterfaceC21538e;
import sh.C21545a;

@Metadata(m57990d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 /2\u00020\u0001:\u00010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0003J\u000f\u0010\u0012\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0012\u0010\u0003J\u0017\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J!\u0010\u001a\u001a\u00020\u00192\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001c\u0010\u0003J\u000f\u0010\u001d\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001d\u0010\u0003J\u000f\u0010\u001e\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001e\u0010\u0003J\u000f\u0010\u001f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001f\u0010\u0003R\u001b\u0010%\u001a\u00020 8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u001b\u0010*\u001a\u00020&8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b'\u0010\"\u001a\u0004\b(\u0010)R\u0018\u0010.\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-¨\u00061"}, m57991d2 = {"Lcom/aliexpress/module/settings/aboutApp/AboutAppFragment;", "Lcom/aliexpress/service/app/c;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "s3", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "", "M3", "(Landroid/view/View;Landroid/os/Bundle;)V", "v3", "i5", "Landroid/content/Context;", "context", "Z4", "(Landroid/content/Context;)V", "", "url", "", "W4", "(Landroid/content/Context;Ljava/lang/String;)Z", "Y4", "b5", "a5", "X4", "Lcom/aliexpress/aer/core/navigation/presenter/d;", "v0", "Lkotlin/Lazy;", "C0", "()Lcom/aliexpress/aer/core/navigation/presenter/d;", "presenter", "Lsg/e;", "w0", "V4", "()Lsg/e;", "navigator", "Lzs/b;", "x0", "Lzs/b;", "binding", "y0", "a", "module-settings_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nAboutAppFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AboutAppFragment.kt\ncom/aliexpress/module/settings/aboutApp/AboutAppFragment\n+ 2 PresenterDelegates.kt\ncom/aliexpress/aer/core/navigation/presenter/PresenterDelegatesKt\n*L\n1#1,249:1\n15#2,11:250\n*S KotlinDebug\n*F\n+ 1 AboutAppFragment.kt\ncom/aliexpress/module/settings/aboutApp/AboutAppFragment\n*L\n56#1:250,11\n*E\n"})
/* loaded from: classes4.dex */
public final class AboutAppFragment extends C8162c {

    /* renamed from: v0, reason: from kotlin metadata */
    public final Lazy presenter = LazyKt.lazy(new C8055c(this, 0, this));

    /* renamed from: w0, reason: from kotlin metadata */
    public final Lazy navigator = AbstractC21542i.m69149b(new PropertyReference0Impl(this) { // from class: com.aliexpress.module.settings.aboutApp.AboutAppFragment$navigator$2
        @Override // kotlin.jvm.internal.PropertyReference0Impl, kotlin.reflect.KProperty0
        public Object get() {
            return ((AboutAppFragment) this.receiver).m30269C0();
        }
    });

    /* renamed from: x0, reason: from kotlin metadata */
    public C23438b binding;

    /* renamed from: com.aliexpress.module.settings.aboutApp.AboutAppFragment$b */
    public static final class C8054b implements InterfaceC22816b {

        /* renamed from: a */
        public final /* synthetic */ Context f24806a;

        /* renamed from: b */
        public final /* synthetic */ String f24807b;

        public C8054b(Context context, String str) {
            this.f24806a = context;
            this.f24807b = str;
        }

        @Override // p718wq.InterfaceC22816b
        public void onLoginCancel() {
        }

        @Override // p718wq.InterfaceC22816b
        public void onLoginSuccess() {
            Nav.m30740h(this.f24806a).m30750D(this.f24807b);
        }
    }

    /* renamed from: com.aliexpress.module.settings.aboutApp.AboutAppFragment$c */
    public static final class C8055c implements Function0 {

        /* renamed from: a */
        public final /* synthetic */ Fragment f24808a;

        /* renamed from: b */
        public final /* synthetic */ int f24809b;

        /* renamed from: c */
        public final /* synthetic */ Fragment f24810c;

        public C8055c(Fragment fragment, int i11, Fragment fragment2) {
            this.f24808a = fragment;
            this.f24809b = i11;
            this.f24810c = fragment2;
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC5141d invoke() {
            return PresenterExtensionsKt.m20978d(InterfaceC5141d.f17912a, this.f24808a, this.f24810c.m9502A2(), this.f24809b);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: C0 */
    public final InterfaceC5141d m30269C0() {
        return (InterfaceC5141d) this.presenter.getValue();
    }

    /* renamed from: V4 */
    private final InterfaceC21538e m30278V4() {
        return (InterfaceC21538e) this.navigator.getValue();
    }

    /* renamed from: c5 */
    public static final void m30279c5(AboutAppFragment aboutAppFragment, View view) {
        aboutAppFragment.m30290a5();
    }

    /* renamed from: d5 */
    public static final void m30280d5(AboutAppFragment aboutAppFragment, View view) {
        aboutAppFragment.m30286W4(aboutAppFragment.m9576d2(), C7869k.f24015a.m29455a("https://m.aliexpress.com/app/suggestion.html"));
    }

    /* renamed from: e5 */
    public static final void m30281e5(AboutAppFragment aboutAppFragment, View view) {
        Context contextM9619r4 = aboutAppFragment.m9619r4();
        Intrinsics.checkNotNullExpressionValue(contextM9619r4, "requireContext(...)");
        aboutAppFragment.m30289Z4(contextM9619r4);
    }

    /* renamed from: f5 */
    public static final void m30282f5(AboutAppFragment aboutAppFragment, View view) {
        aboutAppFragment.m30288Y4();
    }

    /* renamed from: g5 */
    public static final void m30283g5(AboutAppFragment aboutAppFragment, View view) {
        aboutAppFragment.m30291b5();
    }

    /* renamed from: h5 */
    public static final Unit m30284h5(AboutAppFragment aboutAppFragment) {
        aboutAppFragment.m30287X4();
        return Unit.INSTANCE;
    }

    /* renamed from: j5 */
    public static final void m30285j5(AboutAppFragment aboutAppFragment, View view) {
        if (C17759a.m57808F0()) {
            InterfaceC21538e.b.m69139c(aboutAppFragment.m30278V4(), "aliexpress://debug/tool", null, null, 6, null);
        } else {
            Nav.m30740h(aboutAppFragment.m9576d2()).m30750D("https://m.aliexpress.com/debug-tool/index.html");
        }
    }

    @Override // com.aliexpress.service.app.C8162c, androidx.fragment.app.Fragment
    /* renamed from: M3 */
    public void mo9538M3(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.mo9538M3(view, savedInstanceState);
        C23438b c23438b = this.binding;
        if (c23438b != null) {
            c23438b.f69861m.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.module.settings.aboutApp.c
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    AboutAppFragment.m30279c5(this.f24811a, view2);
                }
            });
            c23438b.f69855g.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.module.settings.aboutApp.d
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    AboutAppFragment.m30280d5(this.f24812a, view2);
                }
            });
            c23438b.f69856h.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.module.settings.aboutApp.e
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    AboutAppFragment.m30281e5(this.f24813a, view2);
                }
            });
            c23438b.f69858j.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.module.settings.aboutApp.f
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    AboutAppFragment.m30282f5(this.f24814a, view2);
                }
            });
            c23438b.f69862n.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.module.settings.aboutApp.g
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    AboutAppFragment.m30283g5(this.f24815a, view2);
                }
            });
            c23438b.f69853e.setText(m9541O2(AbstractC23037c.f68398a, AbstractC21585b.b.m69236b()));
            c23438b.f69854f.setText(m9541O2(AbstractC23037c.f68399b, AbstractC18763c.m60383g().toString()));
            c23438b.f69851c.setOnClickListener(new ViewOnClickListenerC23259a(5, new Function0() { // from class: com.aliexpress.module.settings.aboutApp.h
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return AboutAppFragment.m30284h5(this.f24816a);
                }
            }));
        }
    }

    /* renamed from: W4 */
    public final boolean m30286W4(Context context, String url) {
        try {
            if (!(context instanceof Activity)) {
                return false;
            }
            if (!Intrinsics.areEqual("YES", Uri.parse(url).getQueryParameter("_login")) && !Intrinsics.areEqual(MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES, Uri.parse(url).getQueryParameter("_login"))) {
                return false;
            }
            if (C7039f.f22165a.mo26839a()) {
                Nav.m30740h(context).m30750D(url);
                return true;
            }
            AbstractC22815a.m72456b(context, new C8054b(context, url));
            return true;
        } catch (Exception e11) {
            e11.toString();
            return false;
        }
    }

    /* renamed from: X4 */
    public final void m30287X4() {
        m9613p4().m9661l1().m9794r().m10024p(AbstractC23035a.f68388l, new C8068m()).m10022g("AboutAppFragment").mo9920i();
    }

    /* renamed from: Y4 */
    public final void m30288Y4() {
        String strM69153a = C21545a.m69153a("sale");
        String str = "https://sale." + strM69153a + "/rules.htm";
        try {
            String country = C4886a.m20336i(C4886a.m20334a()).getCountry();
            if (StringsKt.equals(Language.f15955ES.getCode(), country, true)) {
                str = "https://sale." + strM69153a + "/es/__mobile/rules.htm";
            } else if (StringsKt.equals(Language.f15956FR.getCode(), country, true)) {
                str = "https://sale." + strM69153a + "/fr/__mobile/rules.htm";
            } else if (StringsKt.equals(Language.f15953DE.getCode(), country, true)) {
                str = "https://sale." + strM69153a + "/de/__mobile/rules.htm";
            } else if (StringsKt.equals(Language.f15959IT.getCode(), country, true)) {
                str = "https://sale." + strM69153a + "/it/__mobile/rules.htm";
            } else if (StringsKt.equals(Language.f15964PT.getCode(), country, true)) {
                str = "https://sale." + strM69153a + "/pt/__mobile/rules.htm";
            } else if (StringsKt.equals(Language.f15965RU.getCode(), country, true)) {
                str = "https://sale." + strM69153a + "/ru/__mobile/rules.htm";
            } else if (StringsKt.equals("PL", C4886a.m20336i(C4886a.m20334a()).getCountry(), true)) {
                str = "https://sale." + strM69153a + "/pl/__mobile/rules.htm";
            }
            Nav.m30740h(m9594j2()).m30750D(new AerWebViewDeeplink.C7624a(str).m28952c(true).m28951b());
        } catch (Exception e11) {
            AbstractC8190i.m30866d("AboutAppFragment", e11, new Object[0]);
        }
    }

    /* renamed from: Z4 */
    public final void m30289Z4(Context context) {
        try {
            String str = "https://terms.alicdn.com/legal-agreement/terms/suit_bu1_aliexpress/suit_bu1_aliexpress201909171350_82407.html";
            C8065j c8065j = C8065j.f24818a;
            if (c8065j.m30295b()) {
                str = "https://sell.aliexpress.com/ru/__pc/Zj6CxW2d6V.htm";
            } else {
                String strM30294a = c8065j.m30294a();
                if (!TextUtils.isEmpty(strM30294a)) {
                    str = strM30294a;
                }
            }
            Nav.m30740h(context).m30750D(new AerWebViewDeeplink.C7624a(str).m28952c(true).m28951b());
        } catch (Exception e11) {
            AbstractC8190i.m30866d("AboutAppFragment", e11, new Object[0]);
        }
    }

    /* renamed from: a5 */
    public final void m30290a5() {
        C14059a.m49704b().m49712i("hadRated", true);
        if (C8065j.f24818a.m30296c()) {
            TrackUtil.onCommitEvent("rate_to_ae_evaluate_guide", new HashMap());
            if (m9576d2() != null) {
                Nav.m30740h(m9576d2()).m30750D("https://m.aliexpress.com/app/app_evaluate_guide.html");
                return;
            }
            return;
        }
        TrackUtil.onCommitEvent("rate_to_google_play", new HashMap());
        try {
            mo9525H4(new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=" + AbstractC21585b.b.m69235a())));
        } catch (Exception e11) {
            AbstractC8190i.m30866d("AboutAppFragment", e11, new Object[0]);
        }
    }

    /* renamed from: b5 */
    public final void m30291b5() {
        Nav.m30740h(m9594j2()).m30750D(new AerWebViewDeeplink.C7624a("https://business.aliexpress.ru/legal-docs/article/aer_ru_recommendations").m28952c(true).m28951b());
    }

    /* renamed from: i5 */
    public final void m30292i5() {
        C23438b c23438b;
        if (!C18780e.m60429b().m60430a().mo30725c().getBoolean("SHOW_DEBUG_CONFIGS", false) || (c23438b = this.binding) == null) {
            return;
        }
        AerCell aerCell = c23438b.f69857i;
        aerCell.setVisibility(0);
        aerCell.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.module.settings.aboutApp.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AboutAppFragment.m30285j5(this.f24817a, view);
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: s3 */
    public View mo9621s3(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this.binding = C23438b.m74185c(inflater, container, false);
        m30292i5();
        C23438b c23438b = this.binding;
        if (c23438b != null) {
            return c23438b.getRoot();
        }
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: v3 */
    public void mo792v3() {
        super.mo792v3();
        this.binding = null;
    }
}
