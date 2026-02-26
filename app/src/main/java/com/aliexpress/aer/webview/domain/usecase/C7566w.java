package com.aliexpress.aer.webview.domain.usecase;

import ao.C3078b;
import com.aliexpress.aer.webview.data.pojo.Whitelist;
import com.taobao.orange.OConstant;
import java.util.Set;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.aliexpress.aer.webview.domain.usecase.w */
/* loaded from: classes4.dex */
public final class C7566w {

    /* renamed from: b */
    public static final a f23441b = new a(null);

    /* renamed from: c */
    public static final Set f23442c = SetsKt.setOf((Object[]) new String[]{"https", OConstant.HTTP});

    /* renamed from: d */
    public static final Set f23443d = SetsKt.setOf((Object[]) new String[]{"*.17track.net", "*.aerwallet.ru", "*.aliexpress.com", "*.aliexpress.ru", "*.cainiao.ru", "*.cse.ru", "*.dev.aliexpress.ru", "*.inplat-tech.com", "*.ipt-merch.com", "*.mirconnect.ru", "*.mixer-dev.aliexpress.ru", "*.mixer-stg.aliexpress.ru", "*.money.mail.ru", "*.pochta.ru", "aliexpress.ru", "aerwallet.ru", "bixi-intl.alicdn.com", "dostavka.yandex.ru", "esia.gosuslugi.ru", "fivepost.ru", "g.alicdn.com", "kazanexpress.ru", "kupi-ne-kopi.com", "mc.yandex.ru", "pecom.ru", "pickpoint.ru", "vyxy.adj.st", "webview.mixer-dev.aliexpress.ru"});

    /* renamed from: a */
    public final C3078b f23444a;

    /* renamed from: com.aliexpress.aer.webview.domain.usecase.w$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public C7566w(C3078b remoteWhitelistRepository) {
        Intrinsics.checkNotNullParameter(remoteWhitelistRepository, "remoteWhitelistRepository");
        this.f23444a = remoteWhitelistRepository;
    }

    /* renamed from: a */
    public final Whitelist m28629a() {
        return new Whitelist(f23443d, f23442c).plus(this.f23444a.m14441b());
    }
}
