package bg;

import com.aliexpress.aer.core.mixer.p074ab.data.net.GetMixerABsRepositoryImpl;
import com.aliexpress.aer.core.mixer.p074ab.domain.FetchMixerABsAndCacheUseCase;
import com.aliexpress.aer.core.mixer.p074ab.storage.C4947b;

/* renamed from: bg.a */
/* loaded from: classes.dex */
public final class C3379a {

    /* renamed from: a */
    public static final C3379a f11918a = new C3379a();

    /* renamed from: a */
    public final FetchMixerABsAndCacheUseCase m15200a() {
        return new FetchMixerABsAndCacheUseCase(new GetMixerABsRepositoryImpl(), C4947b.f17514a.m20488d());
    }
}
