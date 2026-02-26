package be;

import com.aliexpress.aer.aernetwork.core.C4603d;
import com.aliexpress.aer.change.data.repositories.ChangePhoneAttemptNewRepository;
import com.aliexpress.aer.change.data.repositories.ChangePhoneAttemptOldRepository;
import com.aliexpress.aer.change.data.repositories.ChangePhoneInitVerifyAccountRepository;
import com.aliexpress.aer.change.data.repositories.ChangePhoneInitVerifyNewRepository;
import com.aliexpress.aer.change.data.repositories.InitVerifyConfigRepositoryImpl;
import com.aliexpress.aer.change.data.repositories.InterfaceC4634a;
import com.aliexpress.aer.change.data.repositories.InterfaceC4635b;
import com.aliexpress.aer.change.p068ui.changePhoneV2.ChangePhoneV2Activity;
import com.aliexpress.aer.change.p068ui.chooseVerificationMethodV2.C4688b;
import com.aliexpress.aer.change.p068ui.chooseVerificationMethodV2.InterfaceC4687a;
import com.aliexpress.aer.login.p077ui.tools.p079ui.analytics.ConfirmCodeAnalytics;
import com.aliexpress.aer.login.p077ui.tools.p079ui.analytics.UserCredentialsChangeAnalyticsV2Impl;
import com.aliexpress.aer.login.tools.data.repositories.InterfaceC5769n;
import com.aliexpress.aer.login.tools.data.repositories.VerificationResendCodeRepositoryImpl;
import de.InterfaceC14020h;
import kotlin.jvm.internal.Intrinsics;
import p040bl.InterfaceC3413b;
import p040bl.InterfaceC3416e;
import p040bl.InterfaceC3422k;
import p160dl.InterfaceC14061a;
import p160dl.InterfaceC14063c;
import p217fe.C14473b;
import p815zg.InterfaceC23407a;
import uk.InterfaceC22258c;
import uk.InterfaceC22261f;

/* renamed from: be.b */
/* loaded from: classes4.dex */
public final class C3357b {

    /* renamed from: a */
    public final ChangePhoneV2Activity f11881a;

    public C3357b(ChangePhoneV2Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.f11881a = activity;
    }

    /* renamed from: a */
    public final InterfaceC4687a m15132a() {
        return new C4688b();
    }

    /* renamed from: b */
    public final InterfaceC14020h m15133b() {
        ChangePhoneV2Activity changePhoneV2Activity = this.f11881a;
        return new C14473b(changePhoneV2Activity, changePhoneV2Activity);
    }

    /* renamed from: c */
    public final InterfaceC23407a m15134c() {
        return C4603d.f16735t.m19293p();
    }

    /* renamed from: d */
    public final ConfirmCodeAnalytics m15135d() {
        return new UserCredentialsChangeAnalyticsV2Impl();
    }

    /* renamed from: e */
    public final InterfaceC3413b m15136e() {
        ChangePhoneV2Activity changePhoneV2Activity = this.f11881a;
        return new C14473b(changePhoneV2Activity, changePhoneV2Activity);
    }

    /* renamed from: f */
    public final InterfaceC14061a m15137f() {
        return new UserCredentialsChangeAnalyticsV2Impl();
    }

    /* renamed from: g */
    public final InterfaceC3416e m15138g() {
        ChangePhoneV2Activity changePhoneV2Activity = this.f11881a;
        return new C14473b(changePhoneV2Activity, changePhoneV2Activity);
    }

    /* renamed from: h */
    public final InterfaceC14063c m15139h() {
        return new UserCredentialsChangeAnalyticsV2Impl();
    }

    /* renamed from: i */
    public final InterfaceC3422k m15140i() {
        ChangePhoneV2Activity changePhoneV2Activity = this.f11881a;
        return new C14473b(changePhoneV2Activity, changePhoneV2Activity);
    }

    /* renamed from: j */
    public final InterfaceC4634a m15141j(InterfaceC23407a networkClient) {
        Intrinsics.checkNotNullParameter(networkClient, "networkClient");
        return new InitVerifyConfigRepositoryImpl(networkClient);
    }

    /* renamed from: k */
    public final InterfaceC4635b m15142k(InterfaceC23407a networkClient) {
        Intrinsics.checkNotNullParameter(networkClient, "networkClient");
        return new ChangePhoneInitVerifyAccountRepository(networkClient);
    }

    /* renamed from: l */
    public final InterfaceC22258c m15143l(InterfaceC23407a networkClient) {
        Intrinsics.checkNotNullParameter(networkClient, "networkClient");
        return new ChangePhoneInitVerifyNewRepository(networkClient);
    }

    /* renamed from: m */
    public final InterfaceC5769n m15144m(InterfaceC23407a networkClient) {
        Intrinsics.checkNotNullParameter(networkClient, "networkClient");
        return new VerificationResendCodeRepositoryImpl(networkClient);
    }

    /* renamed from: n */
    public final InterfaceC22261f m15145n(InterfaceC23407a networkClient) {
        Intrinsics.checkNotNullParameter(networkClient, "networkClient");
        return new ChangePhoneAttemptNewRepository(networkClient);
    }

    /* renamed from: o */
    public final InterfaceC22261f m15146o(InterfaceC23407a networkClient) {
        Intrinsics.checkNotNullParameter(networkClient, "networkClient");
        return new ChangePhoneAttemptOldRepository(networkClient);
    }
}
