package hk;

import android.content.Context;
import com.aliexpress.aer.adultSettings.useCase.SetupAuthorizedUserAdultInfoUseCase;
import com.aliexpress.aer.aernetwork.core.C4603d;
import com.aliexpress.aer.login.data.repositories.InterfaceC5673c;
import com.aliexpress.aer.login.data.repositories.InterfaceC5677e;
import com.aliexpress.aer.login.data.repositories.InterfaceC5680f0;
import com.aliexpress.aer.login.data.repositories.InterfaceC5685i;
import com.aliexpress.aer.login.domain.BindPhoneUseCase;
import com.aliexpress.aer.login.domain.C5723a;
import com.aliexpress.aer.login.domain.ExecuteOnAuthSuccess;
import com.aliexpress.aer.login.domain.PhoneInitUseCase;
import com.aliexpress.aer.login.domain.ProcessUseCase;
import com.aliexpress.aer.login.tools.data.repositories.C5765j;
import com.aliexpress.aer.login.tools.usecase.C5786a;
import com.aliexpress.service.app.AbstractC8160a;
import kotlin.jvm.internal.Intrinsics;
import p367kl.C17799b;
import p811zc.C23389d;
import p815zg.InterfaceC23407a;

/* renamed from: hk.d */
/* loaded from: classes4.dex */
public final class C15154d {
    /* renamed from: a */
    public final BindPhoneUseCase m52934a(InterfaceC5677e entrySuggestedAccountBindRepository) {
        Intrinsics.checkNotNullParameter(entrySuggestedAccountBindRepository, "entrySuggestedAccountBindRepository");
        return new BindPhoneUseCase(entrySuggestedAccountBindRepository);
    }

    /* renamed from: b */
    public final C5723a m52935b(InterfaceC5673c bindPhoneRepository) {
        Intrinsics.checkNotNullParameter(bindPhoneRepository, "bindPhoneRepository");
        return new C5723a(bindPhoneRepository);
    }

    /* renamed from: c */
    public final InterfaceC23407a m52936c() {
        return C4603d.f16735t.m19293p();
    }

    /* renamed from: d */
    public final Context m52937d() {
        Context contextM30717b = AbstractC8160a.m30717b();
        Intrinsics.checkNotNullExpressionValue(contextM30717b, "getContext(...)");
        return contextM30717b;
    }

    /* renamed from: e */
    public final ExecuteOnAuthSuccess m52938e() {
        return new ExecuteOnAuthSuccess();
    }

    /* renamed from: f */
    public final PhoneInitUseCase m52939f(InterfaceC5680f0 preCheckRepository, InterfaceC5685i entryByPhoneInitRepository, ProcessUseCase processUseCase) {
        Intrinsics.checkNotNullParameter(preCheckRepository, "preCheckRepository");
        Intrinsics.checkNotNullParameter(entryByPhoneInitRepository, "entryByPhoneInitRepository");
        Intrinsics.checkNotNullParameter(processUseCase, "processUseCase");
        return new PhoneInitUseCase(preCheckRepository, entryByPhoneInitRepository, processUseCase);
    }

    /* renamed from: g */
    public final C5786a m52940g() {
        return new C5786a(new C17799b(), new C5765j());
    }

    /* renamed from: h */
    public final SetupAuthorizedUserAdultInfoUseCase m52941h() {
        return C23389d.f69684a.m74026i();
    }
}
