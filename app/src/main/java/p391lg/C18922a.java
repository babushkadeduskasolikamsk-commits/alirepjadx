package p391lg;

import com.aliexpress.aer.core.mixer.feature.data.net.GetMixerFeaturesRepositoryImpl;
import com.aliexpress.aer.core.mixer.feature.domain.FetchMixerFeaturesAndCacheUseCase;
import com.aliexpress.aer.core.mixer.feature.storage.C5114c;

/* renamed from: lg.a */
/* loaded from: classes4.dex */
public final class C18922a {

    /* renamed from: a */
    public static final C18922a f55258a = new C18922a();

    /* renamed from: a */
    public final FetchMixerFeaturesAndCacheUseCase m60826a() {
        return new FetchMixerFeaturesAndCacheUseCase(new GetMixerFeaturesRepositoryImpl(), C5114c.f17872a.m20948d());
    }
}
