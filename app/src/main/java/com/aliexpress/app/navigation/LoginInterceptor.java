package com.aliexpress.app.navigation;

import android.net.Uri;
import com.aliexpress.aer.core.navigation.presenter.InterfaceC5141d;
import com.aliexpress.aer.core.navigation.presenter.InterfaceC5178m;
import com.aliexpress.aer.login.user.data.C7039f;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.C19103a;
import sg.AbstractC21537d;
import sg.InterfaceC21534a;
import sg.InterfaceC21536c;

@Metadata(m57990d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00142\u00020\u0001:\u0001\u0019B\u0007¢\u0006\u0004\b\u0002\u0010\u0003JE\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\n0\b2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015R\u001a\u0010\u001b\u001a\u00020\u00168\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, m57991d2 = {"Lcom/aliexpress/app/navigation/LoginInterceptor;", "Lsg/a;", "<init>", "()V", "Lsg/c;", "chain", "Landroid/net/Uri;", "uri", "", "", "", "params", "Lcom/aliexpress/aer/core/navigation/presenter/d;", "presenter", "Lsg/c$a;", "screenCloseCallbackList", "", "b", "(Lsg/c;Landroid/net/Uri;Ljava/util/Map;Lcom/aliexpress/aer/core/navigation/presenter/d;Lsg/c$a;)Z", "Lmd0/a;", "d", "()Lmd0/a;", "Lrg/d;", "c", "Ljava/util/List;", "a", "()Ljava/util/List;", "filters", "-no-jdk"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nLoginInterceptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LoginInterceptor.kt\ncom/aliexpress/app/navigation/LoginInterceptor\n+ 2 Uri.kt\nandroidx/core/net/UriKt\n*L\n1#1,61:1\n29#2:62\n*S KotlinDebug\n*F\n+ 1 LoginInterceptor.kt\ncom/aliexpress/app/navigation/LoginInterceptor\n*L\n39#1:62\n*E\n"})
/* loaded from: classes.dex */
public final class LoginInterceptor implements InterfaceC21534a {

    /* renamed from: c, reason: from kotlin metadata */
    public final List filters = AbstractC21537d.m69133a(this);

    /* renamed from: e */
    public static final void m29363e(InterfaceC21536c interfaceC21536c, Uri uri, Map map, InterfaceC5141d interfaceC5141d, InterfaceC21536c.a aVar, String str) {
        if (C7039f.f22165a.mo26839a()) {
            interfaceC21536c.mo69127a(uri, map, interfaceC5141d, aVar);
        }
    }

    @Override // sg.InterfaceC21534a
    /* renamed from: a, reason: from getter */
    public List getFilters() {
        return this.filters;
    }

    @Override // sg.InterfaceC21534a
    /* renamed from: b */
    public boolean mo16852b(final InterfaceC21536c chain, final Uri uri, final Map params, final InterfaceC5141d presenter, final InterfaceC21536c.a screenCloseCallbackList) {
        boolean zM61435a;
        boolean z11;
        Intrinsics.checkNotNullParameter(chain, "chain");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        Intrinsics.checkNotNullParameter(screenCloseCallbackList, "screenCloseCallbackList");
        if (C7039f.f22165a.mo26839a()) {
            return chain.mo69127a(uri, params, presenter, screenCloseCallbackList);
        }
        if (Boolean.parseBoolean(uri.getQueryParameter("_login"))) {
            z11 = false;
            zM61435a = true;
        } else {
            C19103a c19103aM29364d = m29364d();
            boolean zMo69127a = chain.mo69127a(uri, MapsKt.plus(params, TuplesKt.m57998to("loginData", c19103aM29364d)), presenter, screenCloseCallbackList);
            zM61435a = c19103aM29364d.m61435a();
            z11 = zMo69127a;
        }
        return zM61435a ? chain.mo69127a(Uri.parse("https://login.aliexpress.ru"), params, presenter, screenCloseCallbackList.mo69131c(new InterfaceC5178m() { // from class: com.aliexpress.app.navigation.j
            @Override // com.aliexpress.aer.core.navigation.presenter.InterfaceC5178m
            /* renamed from: a */
            public final void mo21105a(String str) {
                LoginInterceptor.m29363e(chain, uri, params, presenter, screenCloseCallbackList, str);
            }
        })) : z11;
    }

    /* renamed from: d */
    public final C19103a m29364d() {
        return new C19103a(false);
    }
}
