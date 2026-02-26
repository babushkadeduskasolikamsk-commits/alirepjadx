package hk;

import com.aliexpress.aer.adultSettings.useCase.SetupAuthorizedUserAdultInfoUseCase;
import dagger.internal.AbstractC13999e;
import dagger.internal.InterfaceC13997c;

/* renamed from: hk.l */
/* loaded from: classes4.dex */
public final class C15162l implements InterfaceC13997c {

    /* renamed from: a */
    public final C15154d f44854a;

    public C15162l(C15154d c15154d) {
        this.f44854a = c15154d;
    }

    /* renamed from: a */
    public static C15162l m52963a(C15154d c15154d) {
        return new C15162l(c15154d);
    }

    /* renamed from: c */
    public static SetupAuthorizedUserAdultInfoUseCase m52964c(C15154d c15154d) {
        return (SetupAuthorizedUserAdultInfoUseCase) AbstractC13999e.m49569e(c15154d.m52941h());
    }

    @Override // ia0.InterfaceC15348a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public SetupAuthorizedUserAdultInfoUseCase get() {
        return m52964c(this.f44854a);
    }
}
