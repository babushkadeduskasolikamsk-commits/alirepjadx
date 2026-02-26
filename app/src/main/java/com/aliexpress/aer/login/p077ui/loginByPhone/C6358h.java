package com.aliexpress.aer.login.p077ui.loginByPhone;

import android.content.Context;
import com.aliexpress.aer.core.localization.tools.C4886a;
import com.aliexpress.service.nav.Nav;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p777yc.AbstractC23182d;

/* renamed from: com.aliexpress.aer.login.ui.loginByPhone.h */
/* loaded from: classes4.dex */
public final class C6358h implements InterfaceC6359i {

    /* renamed from: a */
    public final Context f20905a;

    /* renamed from: b */
    public final Lazy f20906b;

    public C6358h(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f20905a = context;
        this.f20906b = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.login.ui.loginByPhone.g
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(C6358h.m24921f());
            }
        });
    }

    /* renamed from: f */
    public static final boolean m24921f() {
        String language = C4886a.m20336i(C4886a.m20334a()).getLanguage();
        Intrinsics.checkNotNullExpressionValue(language, "getLanguage(...)");
        return StringsKt.contains((CharSequence) language, (CharSequence) "ru", true);
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByPhone.InterfaceC6359i
    /* renamed from: a */
    public void mo24922a() {
        String string = m24925e() ? this.f20905a.getString(AbstractC23182d.f69116y) : "https://business.aliexpress.ru/legal-docs/article/aer_ru_confidentiality_agreement";
        Intrinsics.checkNotNull(string);
        Nav.m30740h(this.f20905a).m30750D(string);
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByPhone.InterfaceC6359i
    /* renamed from: b */
    public void mo24923b() {
        String string = m24925e() ? this.f20905a.getString(AbstractC23182d.f69028B) : "https://business.aliexpress.ru/legal-docs/article/feed_use_rules";
        Intrinsics.checkNotNull(string);
        Nav.m30740h(this.f20905a).m30750D(string);
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByPhone.InterfaceC6359i
    /* renamed from: c */
    public void mo24924c() {
        String string = m24925e() ? this.f20905a.getString(AbstractC23182d.f69032D) : "https://business.aliexpress.ru/legal-docs";
        Intrinsics.checkNotNull(string);
        Nav.m30740h(this.f20905a).m30750D(string);
    }

    /* renamed from: e */
    public final boolean m24925e() {
        return ((Boolean) this.f20906b.getValue()).booleanValue();
    }
}
