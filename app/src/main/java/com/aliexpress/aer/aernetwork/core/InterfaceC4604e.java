package com.aliexpress.aer.aernetwork.core;

import com.aliexpress.aer.core.network.shared.interceptors.old.retry.C5225a;
import java.util.Map;

/* renamed from: com.aliexpress.aer.aernetwork.core.e */
/* loaded from: classes.dex */
public interface InterfaceC4604e {

    /* renamed from: com.aliexpress.aer.aernetwork.core.e$a */
    public static final class a {
        /* renamed from: a */
        public static CachePolicy m19295a(InterfaceC4604e interfaceC4604e) {
            return CachePolicy.DEFAULT;
        }

        /* renamed from: b */
        public static C5225a m19296b(InterfaceC4604e interfaceC4604e) {
            return C5225a.f18114f.m21332a();
        }
    }

    Object getBody();

    CachePolicy getCachePolicy();

    Map getHeaders();

    String getKey();

    Method getMethod();

    C5225a getRetryPolicy();

    String getUrl();
}
