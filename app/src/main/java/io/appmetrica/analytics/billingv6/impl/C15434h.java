package io.appmetrica.analytics.billingv6.impl;

import com.android.billingclient.api.BillingResult;
import io.appmetrica.analytics.billinginterface.internal.library.UtilsProvider;
import io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* renamed from: io.appmetrica.analytics.billingv6.impl.h */
/* loaded from: classes5.dex */
public final class C15434h extends SafeRunnable {

    /* renamed from: a */
    public final /* synthetic */ C15437k f45633a;

    /* renamed from: b */
    public final /* synthetic */ BillingResult f45634b;

    /* renamed from: c */
    public final /* synthetic */ List f45635c;

    public C15434h(C15437k c15437k, BillingResult billingResult, List list) {
        this.f45633a = c15437k;
        this.f45634b = billingResult;
        this.f45635c = list;
    }

    @Override // io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable
    public final void runSafety() {
        C15437k c15437k = this.f45633a;
        BillingResult billingResult = this.f45634b;
        List list = this.f45635c;
        c15437k.getClass();
        if (billingResult.getResponseCode() == 0 && !list.isEmpty()) {
            UtilsProvider utilsProvider = c15437k.f45642c;
            Function0 function0 = c15437k.f45643d;
            List list2 = c15437k.f45644e;
            C15433g c15433g = c15437k.f45645f;
            C15444r c15444r = new C15444r(utilsProvider, function0, list2, list, c15433g);
            c15433g.f45632c.add(c15444r);
            c15437k.f45642c.getUiExecutor().execute(new C15436j(c15437k, c15444r));
        }
        C15437k c15437k2 = this.f45633a;
        c15437k2.f45645f.m53587a(c15437k2);
    }
}
