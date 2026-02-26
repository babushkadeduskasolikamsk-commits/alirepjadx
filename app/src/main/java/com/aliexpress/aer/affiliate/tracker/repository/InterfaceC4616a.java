package com.aliexpress.aer.affiliate.tracker.repository;

import com.aliexpress.aer.aernetwork.core.C4603d;
import com.aliexpress.aer.aernetwork.core.compatibility.AbstractC4595a;
import kotlin.coroutines.Continuation;

/* renamed from: com.aliexpress.aer.affiliate.tracker.repository.a */
/* loaded from: classes.dex */
public interface InterfaceC4616a {

    /* renamed from: a */
    public static final a f16806a = a.f16807a;

    /* renamed from: com.aliexpress.aer.affiliate.tracker.repository.a$a */
    public static final class a {

        /* renamed from: a */
        public static final /* synthetic */ a f16807a = new a();

        /* renamed from: a */
        public final InterfaceC4616a m19338a() {
            return new AffiliateTrackerRepositoryImpl(AbstractC4595a.m19235a(C4603d.f16735t.m19289l()));
        }
    }

    /* renamed from: a */
    Object mo19313a(String str, String str2, Continuation continuation);

    /* renamed from: b */
    Object mo19314b(String str, String str2, String str3, Continuation continuation);

    /* renamed from: c */
    Object mo19315c(String str, String str2, Continuation continuation);

    /* renamed from: d */
    Object mo19316d(String str, String str2, Continuation continuation);
}
