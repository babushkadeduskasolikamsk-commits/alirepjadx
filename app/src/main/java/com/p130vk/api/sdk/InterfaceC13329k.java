package com.p130vk.api.sdk;

import com.p130vk.api.sdk.exceptions.VKApiExecutionException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p030b2.AbstractC3269r;

/* renamed from: com.vk.api.sdk.k */
/* loaded from: classes.dex */
public interface InterfaceC13329k {

    /* renamed from: com.vk.api.sdk.k$a */
    /* loaded from: classes5.dex */
    public static class a {

        /* renamed from: a */
        public final d f39681a;

        /* renamed from: b */
        public volatile Object f39682b;

        public a(d lock) {
            Intrinsics.checkNotNullParameter(lock, "lock");
            this.f39681a = lock;
        }

        /* renamed from: a */
        public void m47559a() {
            this.f39681a.m47570c();
        }

        /* renamed from: b */
        public final Object m47560b() {
            return this.f39682b;
        }

        /* renamed from: c */
        public void m47561c(Object obj) {
            this.f39682b = obj;
            this.f39681a.m47570c();
        }
    }

    /* renamed from: com.vk.api.sdk.k$b */
    /* loaded from: classes5.dex */
    public static final class b {

        /* renamed from: e */
        public static final a f39683e = new a(null);

        /* renamed from: f */
        public static final b f39684f = new b("", "", null);

        /* renamed from: a */
        public final String f39685a;

        /* renamed from: b */
        public final String f39686b;

        /* renamed from: c */
        public final Integer f39687c;

        /* renamed from: d */
        public final boolean f39688d;

        /* renamed from: com.vk.api.sdk.k$b$a */
        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* renamed from: a */
            public final b m47566a() {
                return b.f39684f;
            }

            public a() {
            }
        }

        public b(String str, String str2, Integer num) {
            this.f39685a = str;
            this.f39686b = str2;
            this.f39687c = num;
            this.f39688d = true ^ (str2 == null || StringsKt.isBlank(str2));
        }

        /* renamed from: b */
        public final String m47563b() {
            return this.f39685a;
        }

        /* renamed from: c */
        public final String m47564c() {
            return this.f39686b;
        }

        /* renamed from: d */
        public final boolean m47565d() {
            return this.f39688d;
        }
    }

    /* renamed from: com.vk.api.sdk.k$c */
    /* loaded from: classes5.dex */
    public static final class c {
        /* renamed from: a */
        public static void m47567a(InterfaceC13329k interfaceC13329k, VKApiExecutionException ex2, VKApiManager apiManager) throws VKApiExecutionException {
            Intrinsics.checkNotNullParameter(interfaceC13329k, "this");
            Intrinsics.checkNotNullParameter(ex2, "ex");
            Intrinsics.checkNotNullParameter(apiManager, "apiManager");
            throw ex2;
        }
    }

    /* renamed from: com.vk.api.sdk.k$d */
    public static final class d {

        /* renamed from: a */
        public final AtomicReference f39689a = new AtomicReference();

        /* renamed from: a */
        public final boolean m47568a() {
            return AbstractC3269r.m14909a(this.f39689a, null, new CountDownLatch(1));
        }

        /* renamed from: b */
        public final void m47569b() throws InterruptedException {
            CountDownLatch countDownLatch = (CountDownLatch) this.f39689a.get();
            if (countDownLatch == null) {
                return;
            }
            countDownLatch.await();
        }

        /* renamed from: c */
        public final void m47570c() {
            Unit unit = null;
            CountDownLatch countDownLatch = (CountDownLatch) this.f39689a.getAndSet(null);
            if (countDownLatch != null) {
                countDownLatch.countDown();
                unit = Unit.INSTANCE;
            }
            if (unit == null) {
                throw new NullPointerException("Latch is null!");
            }
        }
    }

    /* renamed from: a */
    void mo47555a(String str, a aVar);

    /* renamed from: b */
    void mo47556b(String str, a aVar);

    /* renamed from: c */
    void mo47557c(VKApiExecutionException vKApiExecutionException, VKApiManager vKApiManager);

    /* renamed from: d */
    void mo47558d(String str, a aVar);
}
