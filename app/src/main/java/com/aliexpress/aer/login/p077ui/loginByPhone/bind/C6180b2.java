package com.aliexpress.aer.login.p077ui.loginByPhone.bind;

import android.content.Context;
import com.aliexpress.aer.login.tools.LoginMethod;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import p777yc.AbstractC23179a;
import p777yc.AbstractC23182d;

/* renamed from: com.aliexpress.aer.login.ui.loginByPhone.bind.b2 */
/* loaded from: classes4.dex */
public final class C6180b2 {

    /* renamed from: a */
    public static final C6180b2 f20672a = new C6180b2();

    /* renamed from: a */
    public final int m24630a(LoginMethod.Social method) {
        Intrinsics.checkNotNullParameter(method, "method");
        if (Intrinsics.areEqual(method, LoginMethod.Social.Facebook.f19756a)) {
            return AbstractC23179a.f68838a;
        }
        if (Intrinsics.areEqual(method, LoginMethod.Social.Google.f19757a)) {
            return AbstractC23179a.f68839b;
        }
        if (Intrinsics.areEqual(method, LoginMethod.Social.MailRu.f19758a)) {
            return AbstractC23179a.f68840c;
        }
        if (Intrinsics.areEqual(method, LoginMethod.Social.C5746Ok.f19759a)) {
            return AbstractC23179a.f68841d;
        }
        if (Intrinsics.areEqual(method, LoginMethod.Social.TikTok.f19760a)) {
            return AbstractC23179a.f68848k;
        }
        if (Intrinsics.areEqual(method, LoginMethod.Social.C5748Vk.f19761a)) {
            return AbstractC23179a.f68849l;
        }
        if (Intrinsics.areEqual(method, LoginMethod.Social.Yandex.f19762a)) {
            return AbstractC23179a.f68847j;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* renamed from: b */
    public final String m24631b(Context context, LoginMethod.Social method) {
        int i11;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(method, "method");
        if (Intrinsics.areEqual(method, LoginMethod.Social.Facebook.f19756a)) {
            i11 = AbstractC23182d.f69107t0;
        } else if (Intrinsics.areEqual(method, LoginMethod.Social.Google.f19757a)) {
            i11 = AbstractC23182d.f69109u0;
        } else if (Intrinsics.areEqual(method, LoginMethod.Social.MailRu.f19758a)) {
            i11 = AbstractC23182d.f69111v0;
        } else if (Intrinsics.areEqual(method, LoginMethod.Social.C5746Ok.f19759a)) {
            i11 = AbstractC23182d.f69113w0;
        } else if (Intrinsics.areEqual(method, LoginMethod.Social.TikTok.f19760a)) {
            i11 = AbstractC23182d.f69115x0;
        } else if (Intrinsics.areEqual(method, LoginMethod.Social.C5748Vk.f19761a)) {
            i11 = AbstractC23182d.f69117y0;
        } else {
            if (!Intrinsics.areEqual(method, LoginMethod.Social.Yandex.f19762a)) {
                throw new NoWhenBranchMatchedException();
            }
            i11 = AbstractC23182d.f69119z0;
        }
        String string = context.getString(i11);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }
}
