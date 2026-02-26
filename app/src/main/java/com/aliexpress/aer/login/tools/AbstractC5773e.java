package com.aliexpress.aer.login.tools;

import com.adjust.sdk.Constants;
import com.aliexpress.aer.login.tools.LoginMethod;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p414mb.C19085e;

/* renamed from: com.aliexpress.aer.login.tools.e */
/* loaded from: classes4.dex */
public abstract class AbstractC5773e {
    /* renamed from: a */
    public static final List m23270a(List list) {
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (C19085e.m61184c().m61188e((String) obj)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* renamed from: b */
    public static final List m23271b(List list) {
        if (list == null) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            LoginMethod.Social socialM23272c = m23272c((String) it.next());
            if (socialM23272c != null) {
                arrayList.add(socialM23272c);
            }
        }
        return arrayList;
    }

    /* renamed from: c */
    public static final LoginMethod.Social m23272c(String str) {
        if (str == null) {
            return null;
        }
        switch (str.hashCode()) {
            case -1240244679:
                if (str.equals(Constants.REFERRER_API_GOOGLE)) {
                    return LoginMethod.Social.Google.f19757a;
                }
                return null;
            case -1081572806:
                if (str.equals("mailru")) {
                    return LoginMethod.Social.MailRu.f19758a;
                }
                return null;
            case -873713414:
                if (str.equals("tiktok")) {
                    return LoginMethod.Social.TikTok.f19760a;
                }
                return null;
            case -737882127:
                if (str.equals("yandex")) {
                    return LoginMethod.Social.Yandex.f19762a;
                }
                return null;
            case 3548:
                if (str.equals("ok")) {
                    return LoginMethod.Social.C5746Ok.f19759a;
                }
                return null;
            case 3765:
                if (str.equals("vk")) {
                    return LoginMethod.Social.C5748Vk.f19761a;
                }
                return null;
            case 497130182:
                if (str.equals("facebook")) {
                    return LoginMethod.Social.Facebook.f19756a;
                }
                return null;
            default:
                return null;
        }
    }

    /* renamed from: d */
    public static final String m23273d(LoginMethod.Social social) {
        Intrinsics.checkNotNullParameter(social, "<this>");
        if (Intrinsics.areEqual(social, LoginMethod.Social.Facebook.f19756a)) {
            return "facebook";
        }
        if (Intrinsics.areEqual(social, LoginMethod.Social.Google.f19757a)) {
            return Constants.REFERRER_API_GOOGLE;
        }
        if (Intrinsics.areEqual(social, LoginMethod.Social.MailRu.f19758a)) {
            return "mailru";
        }
        if (Intrinsics.areEqual(social, LoginMethod.Social.C5746Ok.f19759a)) {
            return "ok";
        }
        if (Intrinsics.areEqual(social, LoginMethod.Social.TikTok.f19760a)) {
            return "tiktok";
        }
        if (Intrinsics.areEqual(social, LoginMethod.Social.C5748Vk.f19761a)) {
            return "vk";
        }
        if (Intrinsics.areEqual(social, LoginMethod.Social.Yandex.f19762a)) {
            return "yandex";
        }
        throw new NoWhenBranchMatchedException();
    }
}
