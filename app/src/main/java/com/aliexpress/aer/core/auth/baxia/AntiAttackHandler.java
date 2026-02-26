package com.aliexpress.aer.core.auth.baxia;

import android.content.Context;
import android.os.Bundle;
import androidx.paging.AbstractC2394o;
import com.aliexpress.aer.core.cookie.C4855e;
import com.aliexpress.aer.webviewdeeplink.AerWebViewDeeplink;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import com.aliexpress.service.eventcenter.InterfaceC8163a;
import com.aliexpress.service.nav.Nav;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.AbstractC18384i;
import kotlinx.coroutines.C18451o;
import kotlinx.coroutines.InterfaceC18443m;
import org.jetbrains.annotations.NotNull;
import p196eq.C14286a;
import p218ff.AbstractC14479b;

/* loaded from: classes.dex */
public final class AntiAttackHandler {

    /* renamed from: a */
    public final Context f17322a;

    /* renamed from: b */
    public final ReentrantLock f17323b;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m57991d2 = {"Lcom/aliexpress/aer/core/auth/baxia/AntiAttackHandler$AwaitResult;", "", "<init>", "(Ljava/lang/String;I)V", "SUCCESS", "FINISH", "NO_RESULT", "core-auth_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    /* loaded from: classes4.dex */
    public static final class AwaitResult {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ AwaitResult[] $VALUES;
        public static final AwaitResult SUCCESS = new AwaitResult("SUCCESS", 0);
        public static final AwaitResult FINISH = new AwaitResult("FINISH", 1);
        public static final AwaitResult NO_RESULT = new AwaitResult("NO_RESULT", 2);

        private static final /* synthetic */ AwaitResult[] $values() {
            return new AwaitResult[]{SUCCESS, FINISH, NO_RESULT};
        }

        static {
            AwaitResult[] awaitResultArr$values = $values();
            $VALUES = awaitResultArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(awaitResultArr$values);
        }

        private AwaitResult(String str, int i11) {
        }

        @NotNull
        public static EnumEntries<AwaitResult> getEntries() {
            return $ENTRIES;
        }

        public static AwaitResult valueOf(String str) {
            return (AwaitResult) Enum.valueOf(AwaitResult.class, str);
        }

        public static AwaitResult[] values() {
            return (AwaitResult[]) $VALUES.clone();
        }
    }

    /* renamed from: com.aliexpress.aer.core.auth.baxia.AntiAttackHandler$a */
    /* loaded from: classes4.dex */
    public static final class C4842a {

        /* renamed from: a */
        public final AwaitResult f17324a;

        /* renamed from: b */
        public final boolean f17325b;

        public C4842a(AwaitResult awaitResult, boolean z11) {
            Intrinsics.checkNotNullParameter(awaitResult, "awaitResult");
            this.f17324a = awaitResult;
            this.f17325b = z11;
        }

        /* renamed from: a */
        public final AwaitResult m20213a() {
            return this.f17324a;
        }

        /* renamed from: b */
        public final boolean m20214b() {
            return this.f17325b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C4842a)) {
                return false;
            }
            C4842a c4842a = (C4842a) obj;
            return this.f17324a == c4842a.f17324a && this.f17325b == c4842a.f17325b;
        }

        public int hashCode() {
            return (this.f17324a.hashCode() * 31) + AbstractC2394o.m11299a(this.f17325b);
        }

        public String toString() {
            return "HandlingResult(awaitResult=" + this.f17324a + ", hasCookie=" + this.f17325b + ")";
        }
    }

    /* renamed from: com.aliexpress.aer.core.auth.baxia.AntiAttackHandler$b */
    /* loaded from: classes4.dex */
    public static final class C4843b implements InterfaceC8163a {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC18443m f17326a;

        /* renamed from: b */
        public final /* synthetic */ C4845d f17327b;

        public C4843b(InterfaceC18443m interfaceC18443m, C4845d c4845d) {
            this.f17326a = interfaceC18443m;
            this.f17327b = c4845d;
        }

        @Override // com.aliexpress.service.eventcenter.InterfaceC8163a
        public final void onEventHandler(EventBean eventBean) {
            if (this.f17326a.isActive()) {
                InterfaceC18443m interfaceC18443m = this.f17326a;
                Result.Companion companion = Result.INSTANCE;
                interfaceC18443m.resumeWith(Result.m74317constructorimpl(Integer.valueOf(eventBean.getEventId())));
            }
            EventCenter.m30729a().m30737i((InterfaceC8163a) this.f17327b.m20216a());
        }
    }

    /* renamed from: com.aliexpress.aer.core.auth.baxia.AntiAttackHandler$c */
    /* loaded from: classes4.dex */
    public static final class C4844c implements Function1 {

        /* renamed from: a */
        public final /* synthetic */ C4845d f17328a;

        public C4844c(C4845d c4845d) {
            this.f17328a = c4845d;
        }

        /* renamed from: a */
        public final void m20215a(Throwable th2) {
            EventCenter.m30729a().m30737i((InterfaceC8163a) this.f17328a.m20216a());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m20215a((Throwable) obj);
            return Unit.INSTANCE;
        }
    }

    /* renamed from: com.aliexpress.aer.core.auth.baxia.AntiAttackHandler$d */
    /* loaded from: classes4.dex */
    public static final class C4845d {

        /* renamed from: a */
        public Object f17329a;

        public C4845d(Object obj) {
            this.f17329a = obj;
        }

        /* renamed from: a */
        public final Object m20216a() {
            return this.f17329a;
        }

        /* renamed from: b */
        public final void m20217b(Object obj) {
            this.f17329a = obj;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof C4845d) && Intrinsics.areEqual(this.f17329a, ((C4845d) obj).f17329a);
        }

        public int hashCode() {
            Object obj = this.f17329a;
            if (obj == null) {
                return 0;
            }
            return obj.hashCode();
        }

        public String toString() {
            return "Wrapper(value=" + this.f17329a + ")";
        }
    }

    public AntiAttackHandler(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f17322a = context;
        this.f17323b = new ReentrantLock();
    }

    /* renamed from: g */
    public static final Unit m20208g(Context context, String str) {
        Nav navM30740h = Nav.m30740h(context);
        Bundle bundle = new Bundle();
        bundle.putBoolean("anti_attack", true);
        navM30740h.m30755I(bundle).m30750D(str);
        return Unit.INSTANCE;
    }

    /* renamed from: c */
    public final Object m20209c(Continuation continuation) {
        C18451o c18451o = new C18451o(IntrinsicsKt.intercepted(continuation), 1);
        c18451o.m59156I();
        C4845d c4845d = new C4845d(null);
        c4845d.m20217b(new C4843b(c18451o, c4845d));
        EventCenter.m30729a().m30735g((InterfaceC8163a) c4845d.m20216a(), EventType.build("captcha_event", 50), EventType.build("captcha_event", 51));
        c18451o.mo59129l(new C4844c(c4845d));
        Object objM59153B = c18451o.m59153B();
        if (objM59153B == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objM59153B;
    }

    /* renamed from: d */
    public final C4842a m20210d(String requestUrl, String url) {
        Intrinsics.checkNotNullParameter(requestUrl, "requestUrl");
        Intrinsics.checkNotNullParameter(url, "url");
        AwaitResult awaitResult = AwaitResult.NO_RESULT;
        if (this.f17323b.tryLock()) {
            try {
                Context contextM50433f = C14286a.m50428c().m50433f();
                if (contextM50433f == null) {
                    contextM50433f = this.f17322a;
                }
                m20212f(contextM50433f, url);
                int iIntValue = ((Number) AbstractC18384i.m58950b(null, new AntiAttackHandler$handle$result$1(this, null), 1, null)).intValue();
                if (iIntValue == 50) {
                    awaitResult = AwaitResult.SUCCESS;
                } else if (iIntValue == 51) {
                    awaitResult = AwaitResult.FINISH;
                }
            } finally {
                this.f17323b.unlock();
            }
        } else {
            ReentrantLock reentrantLock = this.f17323b;
            reentrantLock.lock();
            try {
                Unit unit = Unit.INSTANCE;
            } finally {
                reentrantLock.unlock();
            }
        }
        return new C4842a(awaitResult, m20211e(requestUrl));
    }

    /* renamed from: e */
    public final boolean m20211e(String str) {
        String strM20228i = C4855e.f17346a.m20250g().m20228i(str);
        return strM20228i != null && StringsKt.contains$default((CharSequence) strM20228i, (CharSequence) "x5sec=", false, 2, (Object) null);
    }

    /* renamed from: f */
    public final void m20212f(final Context context, String str) {
        final String strM28951b = new AerWebViewDeeplink.C7624a(str).m28955f(false).m28954e("aliexpress.ru://captcha/verify/finish").m28951b();
        AbstractC14479b.m50964b(new Function0() { // from class: com.aliexpress.aer.core.auth.baxia.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AntiAttackHandler.m20208g(context, strM28951b);
            }
        });
    }
}
