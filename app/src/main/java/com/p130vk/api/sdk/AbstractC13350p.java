package com.p130vk.api.sdk;

import com.p130vk.api.sdk.okhttp.C13349g;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.C19769x;

/* renamed from: com.vk.api.sdk.p */
/* loaded from: classes.dex */
public abstract class AbstractC13350p {

    /* renamed from: com.vk.api.sdk.p$a */
    /* loaded from: classes5.dex */
    public interface a {
        /* renamed from: a */
        C19769x.a mo47643a(C19769x.a aVar);
    }

    /* renamed from: com.vk.api.sdk.p$b */
    public static final class b extends AbstractC13350p {

        /* renamed from: a */
        public volatile C19769x f39762a;

        @Override // com.p130vk.api.sdk.AbstractC13350p
        /* renamed from: a */
        public C19769x mo47680a() {
            if (this.f39762a == null) {
                C19769x.a aVar = new C19769x.a();
                TimeUnit timeUnit = TimeUnit.SECONDS;
                this.f39762a = aVar.m63633g(20L, timeUnit).m63622T(30L, timeUnit).m63626X(20L, timeUnit).m63638l(true).m63639m(true).m63627a(new C13349g(C13292VK.f39590a.m47465p())).m63630d();
            }
            C19769x c19769x = this.f39762a;
            Intrinsics.checkNotNull(c19769x);
            return c19769x;
        }

        @Override // com.p130vk.api.sdk.AbstractC13350p
        /* renamed from: b */
        public void mo47681b(a f11) {
            Intrinsics.checkNotNullParameter(f11, "f");
            this.f39762a = f11.mo47643a(mo47680a().m63573C()).m63630d();
        }
    }

    /* renamed from: a */
    public abstract C19769x mo47680a();

    /* renamed from: b */
    public abstract void mo47681b(a aVar);
}
