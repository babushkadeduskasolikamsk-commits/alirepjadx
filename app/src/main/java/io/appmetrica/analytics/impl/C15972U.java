package io.appmetrica.analytics.impl;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.adjust.sdk.Constants;
import io.appmetrica.analytics.coreapi.internal.executors.ICommonExecutor;
import io.appmetrica.analytics.coreapi.internal.identifiers.AdTrackingInfoResult;
import io.appmetrica.analytics.coreapi.internal.identifiers.AdvertisingIdsHolder;
import io.appmetrica.analytics.coreapi.internal.identifiers.IdentifierStatus;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import org.android.agoo.common.AgooConstants;

/* renamed from: io.appmetrica.analytics.impl.U */
/* loaded from: classes6.dex */
public final class C15972U implements InterfaceC16603ta {

    /* renamed from: a */
    public final String f46900a;

    /* renamed from: b */
    public final Object f46901b;

    /* renamed from: c */
    public C16539ql f46902c;

    /* renamed from: d */
    public volatile FutureTask f46903d;

    /* renamed from: e */
    public final InterfaceC15877Q f46904e;

    /* renamed from: f */
    public final InterfaceC15877Q f46905f;

    /* renamed from: g */
    public final InterfaceC15877Q f46906g;

    /* renamed from: h */
    public final InterfaceC15584E f46907h;

    /* renamed from: i */
    public final InterfaceC15584E f46908i;

    /* renamed from: j */
    public final InterfaceC15584E f46909j;

    /* renamed from: k */
    public Context f46910k;

    /* renamed from: l */
    public final ICommonExecutor f46911l;

    /* renamed from: m */
    public volatile AdvertisingIdsHolder f46912m;

    public C15972U(@NonNull InterfaceC15877Q interfaceC15877Q, @NonNull InterfaceC15877Q interfaceC15877Q2, @NonNull InterfaceC15877Q interfaceC15877Q3, @NonNull ICommonExecutor iCommonExecutor, String str) {
        this(interfaceC15877Q, interfaceC15877Q2, interfaceC15877Q3, iCommonExecutor, new C15659H(new C16084Yf(Constants.REFERRER_API_GOOGLE)), new C15659H(new C16084Yf(AgooConstants.MESSAGE_SYSTEM_SOURCE_HUAWEI)), new C15659H(new C16084Yf("yandex")), str);
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16603ta
    /* renamed from: a */
    public final void mo54305a(@NonNull Context context, @Nullable C16539ql c16539ql) {
        this.f46902c = c16539ql;
        mo54307b(context);
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16603ta
    /* renamed from: b */
    public final void mo54307b(@NonNull Context context) {
        this.f46910k = context.getApplicationContext();
        if (this.f46903d == null) {
            synchronized (this.f46901b) {
                try {
                    if (this.f46903d == null) {
                        this.f46903d = new FutureTask(new CallableC15733K(this));
                        this.f46911l.execute(this.f46903d);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16603ta
    /* renamed from: c */
    public final void mo54309c(@NonNull Context context) {
        this.f46910k = context.getApplicationContext();
    }

    @NonNull
    @VisibleForTesting
    /* renamed from: d */
    public final String m54310d() {
        return this.f46900a;
    }

    @NonNull
    @VisibleForTesting
    /* renamed from: e */
    public final InterfaceC15877Q m54311e() {
        return this.f46906g;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.identifiers.SimpleAdvertisingIdGetter
    @NonNull
    public final AdvertisingIdsHolder getIdentifiers(@NonNull Context context) throws ExecutionException, InterruptedException {
        mo54307b(context);
        try {
            this.f46903d.get();
        } catch (InterruptedException | ExecutionException unused) {
        }
        return this.f46912m;
    }

    public C15972U(InterfaceC15877Q interfaceC15877Q, InterfaceC15877Q interfaceC15877Q2, InterfaceC15877Q interfaceC15877Q3, ICommonExecutor iCommonExecutor, C15659H c15659h, C15659H c15659h2, C15659H c15659h3, String str) {
        this.f46901b = new Object();
        this.f46904e = interfaceC15877Q;
        this.f46905f = interfaceC15877Q2;
        this.f46906g = interfaceC15877Q3;
        this.f46907h = c15659h;
        this.f46908i = c15659h2;
        this.f46909j = c15659h3;
        this.f46911l = iCommonExecutor;
        this.f46912m = new AdvertisingIdsHolder();
        this.f46900a = "[AdvertisingIdGetter" + str + "]";
    }

    @NonNull
    @VisibleForTesting
    /* renamed from: c */
    public final InterfaceC15877Q m54308c() {
        return this.f46905f;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16603ta, io.appmetrica.analytics.impl.InterfaceC16664vl
    /* renamed from: a */
    public final void mo53935a(@NonNull C16539ql c16539ql) {
        this.f46902c = c16539ql;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16603ta
    @NonNull
    /* renamed from: a */
    public final AdvertisingIdsHolder mo54303a(@NonNull Context context) {
        return mo54304a(context, new C16631ud());
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16603ta
    @NonNull
    /* renamed from: a */
    public final AdvertisingIdsHolder mo54304a(@NonNull Context context, @NonNull InterfaceC16211di interfaceC16211di) throws ExecutionException, InterruptedException {
        FutureTask futureTask = new FutureTask(new CallableC15757L(this, context.getApplicationContext(), interfaceC16211di));
        this.f46911l.execute(futureTask);
        try {
            futureTask.get();
        } catch (InterruptedException | ExecutionException unused) {
        }
        return this.f46912m;
    }

    /* renamed from: b */
    public static AdTrackingInfoResult m54301b(C15972U c15972u, Context context) {
        if (c15972u.f46905f.mo54001a(c15972u.f46902c)) {
            return c15972u.f46908i.mo53758a(context);
        }
        C16539ql c16539ql = c15972u.f46902c;
        if (c16539ql != null && c16539ql.f48431p) {
            if (!c16539ql.f48429n.f45956e) {
                return new AdTrackingInfoResult(null, IdentifierStatus.FEATURE_DISABLED, "startup forbade advertising identifiers collecting");
            }
            return new AdTrackingInfoResult(null, IdentifierStatus.UNKNOWN, "identifiers collecting is forbidden for unknown reason");
        }
        return new AdTrackingInfoResult(null, IdentifierStatus.NO_STARTUP, "startup has not been received yet");
    }

    /* renamed from: a */
    public static AdTrackingInfoResult m54300a(C15972U c15972u, Context context) {
        if (c15972u.f46904e.mo54001a(c15972u.f46902c)) {
            return c15972u.f46907h.mo53758a(context);
        }
        C16539ql c16539ql = c15972u.f46902c;
        if (c16539ql != null && c16539ql.f48431p) {
            if (!c16539ql.f48429n.f45954c) {
                return new AdTrackingInfoResult(null, IdentifierStatus.FEATURE_DISABLED, "startup forbade advertising identifiers collecting");
            }
            return new AdTrackingInfoResult(null, IdentifierStatus.UNKNOWN, "identifiers collecting is forbidden for unknown reason");
        }
        return new AdTrackingInfoResult(null, IdentifierStatus.NO_STARTUP, "startup has not been received yet");
    }

    @NonNull
    @VisibleForTesting
    /* renamed from: b */
    public final InterfaceC15877Q m54306b() {
        return this.f46904e;
    }

    @NonNull
    @VisibleForTesting
    /* renamed from: a */
    public final ICommonExecutor m54302a() {
        return this.f46911l;
    }
}
