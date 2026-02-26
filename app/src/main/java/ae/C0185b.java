package ae;

import com.aliexpress.aer.aernetwork.core.C4603d;
import com.aliexpress.aer.change.data.repositories.AttemptNewRepository;
import com.aliexpress.aer.change.data.repositories.AttemptOldRepository;
import com.aliexpress.aer.change.data.repositories.InitVerifyConfigRepositoryImpl;
import com.aliexpress.aer.change.data.repositories.InitVerifyNewRepository;
import com.aliexpress.aer.change.data.repositories.InitVerifyOldRepositoryImpl;
import com.aliexpress.aer.change.data.repositories.InterfaceC4634a;
import com.aliexpress.aer.change.data.repositories.InterfaceC4635b;
import com.aliexpress.aer.change.p068ui.changeEmailV2.ChangeEmailV2Activity;
import com.aliexpress.aer.change.p068ui.chooseVerificationMethodV2.C4688b;
import com.aliexpress.aer.change.p068ui.chooseVerificationMethodV2.InterfaceC4687a;
import com.aliexpress.aer.login.p077ui.tools.p079ui.analytics.ConfirmCodeAnalytics;
import com.aliexpress.aer.login.p077ui.tools.p079ui.analytics.UserCredentialsChangeAnalyticsV2Impl;
import com.aliexpress.aer.login.tools.data.repositories.InterfaceC5769n;
import com.aliexpress.aer.login.tools.data.repositories.VerificationResendCodeRepositoryImpl;
import de.InterfaceC14020h;
import ee.C14225b;
import kotlin.jvm.internal.Intrinsics;
import p040bl.InterfaceC3413b;
import p040bl.InterfaceC3416e;
import p040bl.InterfaceC3419h;
import p160dl.InterfaceC14061a;
import p160dl.InterfaceC14062b;
import p815zg.InterfaceC23407a;
import uk.InterfaceC22258c;
import uk.InterfaceC22261f;

/* renamed from: ae.b */
/* loaded from: classes4.dex */
public final class C0185b {

    /* renamed from: a */
    public final ChangeEmailV2Activity f453a;

    public C0185b(ChangeEmailV2Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.f453a = activity;
    }

    /* renamed from: a */
    public final InterfaceC4687a m607a() {
        return new C4688b();
    }

    /* renamed from: b */
    public final InterfaceC14020h m608b() {
        ChangeEmailV2Activity changeEmailV2Activity = this.f453a;
        return new C14225b(changeEmailV2Activity, changeEmailV2Activity);
    }

    /* renamed from: c */
    public final InterfaceC23407a m609c() {
        return C4603d.f16735t.m19293p();
    }

    /* renamed from: d */
    public final ConfirmCodeAnalytics m610d() {
        return new UserCredentialsChangeAnalyticsV2Impl();
    }

    /* renamed from: e */
    public final InterfaceC3413b m611e() {
        ChangeEmailV2Activity changeEmailV2Activity = this.f453a;
        return new C14225b(changeEmailV2Activity, changeEmailV2Activity);
    }

    /* renamed from: f */
    public final InterfaceC3416e m612f() {
        ChangeEmailV2Activity changeEmailV2Activity = this.f453a;
        return new C14225b(changeEmailV2Activity, changeEmailV2Activity);
    }

    /* renamed from: g */
    public final InterfaceC14062b m613g() {
        return new UserCredentialsChangeAnalyticsV2Impl();
    }

    /* renamed from: h */
    public final InterfaceC3419h m614h() {
        ChangeEmailV2Activity changeEmailV2Activity = this.f453a;
        return new C14225b(changeEmailV2Activity, changeEmailV2Activity);
    }

    /* renamed from: i */
    public final InterfaceC4634a m615i(InterfaceC23407a networkClient) {
        Intrinsics.checkNotNullParameter(networkClient, "networkClient");
        return new InitVerifyConfigRepositoryImpl(networkClient);
    }

    /* renamed from: j */
    public final InterfaceC4635b m616j(InterfaceC23407a networkClient) {
        Intrinsics.checkNotNullParameter(networkClient, "networkClient");
        return new InitVerifyOldRepositoryImpl(networkClient);
    }

    /* renamed from: k */
    public final InterfaceC22258c m617k(InterfaceC23407a networkClient) {
        Intrinsics.checkNotNullParameter(networkClient, "networkClient");
        return new InitVerifyNewRepository(networkClient);
    }

    /* renamed from: l */
    public final InterfaceC14061a m618l() {
        return new UserCredentialsChangeAnalyticsV2Impl();
    }

    /* renamed from: m */
    public final InterfaceC5769n m619m(InterfaceC23407a networkClient) {
        Intrinsics.checkNotNullParameter(networkClient, "networkClient");
        return new VerificationResendCodeRepositoryImpl(networkClient);
    }

    /* renamed from: n */
    public final InterfaceC22261f m620n(InterfaceC23407a networkClient) {
        Intrinsics.checkNotNullParameter(networkClient, "networkClient");
        return new AttemptNewRepository(networkClient);
    }

    /* renamed from: o */
    public final InterfaceC22261f m621o(InterfaceC23407a networkClient) {
        Intrinsics.checkNotNullParameter(networkClient, "networkClient");
        return new AttemptOldRepository(networkClient);
    }
}
