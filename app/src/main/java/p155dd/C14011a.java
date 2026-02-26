package p155dd;

import ad.InterfaceC0180a;
import com.aliexpress.aer.aernetwork.businessresult.AERBusinessResult;
import com.aliexpress.aer.aernetwork.core.AERNetworkClient;
import com.aliexpress.aer.aernetwork.core.CachePolicy;
import com.aliexpress.aer.aernetwork.core.Method;
import com.aliexpress.aer.core.network.shared.interceptors.old.retry.C5225a;
import com.aliexpress.aer.tokenInfo.refresh.repositories.InterfaceC7497a;
import java.util.Map;
import kotlin.Result;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import p185ed.InterfaceC14221a;

/* renamed from: dd.a */
/* loaded from: classes.dex */
public final class C14011a implements InterfaceC7497a {

    /* renamed from: a */
    public final AERNetworkClient f41526a;

    /* renamed from: dd.a$a */
    /* loaded from: classes4.dex */
    public final class a implements InterfaceC0180a {

        /* renamed from: a */
        public final String f41527a;

        /* renamed from: b */
        public final String f41528b;

        /* renamed from: c */
        public final Object f41529c;

        /* renamed from: d */
        public InterfaceC14221a f41530d;

        /* renamed from: e */
        public final Class f41531e;

        /* renamed from: f */
        public final int f41532f;

        /* renamed from: g */
        public final Map f41533g;

        /* renamed from: h */
        public final Method f41534h;

        /* renamed from: i */
        public final /* synthetic */ C14011a f41535i;

        public a(C14011a c14011a, String key, String url, Object obj, InterfaceC14221a interfaceC14221a, Class responseClass) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(responseClass, "responseClass");
            this.f41535i = c14011a;
            this.f41527a = key;
            this.f41528b = url;
            this.f41529c = obj;
            this.f41530d = interfaceC14221a;
            this.f41531e = responseClass;
            this.f41533g = MapsKt.emptyMap();
            this.f41534h = Method.POST;
        }

        @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
        public Object getBody() {
            return this.f41529c;
        }

        @Override // ad.InterfaceC0180a
        public int getBusinessId() {
            return this.f41532f;
        }

        @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
        public CachePolicy getCachePolicy() {
            return InterfaceC0180a.a.m602a(this);
        }

        @Override // ad.InterfaceC0180a
        public InterfaceC14221a getCallback() {
            return this.f41530d;
        }

        @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
        public Map getHeaders() {
            return this.f41533g;
        }

        @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
        public String getKey() {
            return this.f41527a;
        }

        @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
        public Method getMethod() {
            return this.f41534h;
        }

        @Override // ad.InterfaceC0180a
        public Class getResponseClass() {
            return this.f41531e;
        }

        @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
        public C5225a getRetryPolicy() {
            return InterfaceC0180a.a.m603b(this);
        }

        @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
        public String getUrl() {
            return this.f41528b;
        }

        @Override // ad.InterfaceC0180a
        public void setCallback(InterfaceC14221a interfaceC14221a) {
            this.f41530d = interfaceC14221a;
        }
    }

    /* renamed from: dd.a$b */
    /* loaded from: classes4.dex */
    public static final class b implements InterfaceC14221a {

        /* renamed from: a */
        public final /* synthetic */ Continuation f41536a;

        public b(Continuation continuation) {
            this.f41536a = continuation;
        }

        @Override // p185ed.InterfaceC14221a
        /* renamed from: a */
        public void mo17466a(AERBusinessResult result) {
            Intrinsics.checkNotNullParameter(result, "result");
            this.f41536a.resumeWith(Result.m74317constructorimpl(result));
        }
    }

    public C14011a(AERNetworkClient networkClient) {
        Intrinsics.checkNotNullParameter(networkClient, "networkClient");
        this.f41526a = networkClient;
    }

    @Override // com.aliexpress.aer.tokenInfo.refresh.repositories.InterfaceC7497a
    /* renamed from: a */
    public Object mo28472a(String str, String str2, Object obj, Class cls, Continuation continuation) {
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(continuation));
        AERNetworkClient.m19198p(this.f41526a, new a(this, str, str2, obj, new b(safeContinuation), cls), false, 2, null);
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }
}
