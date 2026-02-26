package p552rd;

import com.aliexpress.aer.aernetwork.core.C4603d;
import com.aliexpress.aer.binding.platform.phoneV2.BindingPhoneV2Activity;
import com.aliexpress.aer.binding.platform.unified.enterCredential.BindingVerifyInitRepository;
import com.aliexpress.aer.binding.platform.unified.verifyBindedCredential.BindingVerifyAttemptRepositoryImpl;
import com.aliexpress.aer.binding.platform.unified.verifyPrimaryCredential.BindingVerifyConfirmRepositoryImpl;
import com.aliexpress.aer.login.p077ui.tools.p079ui.analytics.ConfirmCodeAnalytics;
import com.aliexpress.aer.login.p077ui.tools.p079ui.analytics.UserCredentialsChangeAnalyticsV2Impl;
import com.aliexpress.aer.login.tools.data.repositories.GetPhoneMasksRepositoryImpl;
import com.aliexpress.aer.login.tools.data.repositories.InterfaceC5757b;
import com.aliexpress.aer.login.tools.data.repositories.InterfaceC5769n;
import com.aliexpress.aer.login.tools.data.repositories.VerificationResendCodeRepositoryImpl;
import kotlin.jvm.internal.Intrinsics;
import p040bl.InterfaceC3412a;
import p040bl.InterfaceC3416e;
import p040bl.InterfaceC3422k;
import p160dl.InterfaceC14061a;
import p160dl.InterfaceC14063c;
import p674vd.C22489b;
import p815zg.InterfaceC23407a;
import uk.InterfaceC22256a;
import uk.InterfaceC22257b;
import uk.InterfaceC22258c;

/* renamed from: rd.b */
/* loaded from: classes4.dex */
public final class C20746b {

    /* renamed from: a */
    public final BindingPhoneV2Activity f61322a;

    public C20746b(BindingPhoneV2Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.f61322a = activity;
    }

    /* renamed from: a */
    public final InterfaceC22257b m66434a(InterfaceC23407a networkClient) {
        Intrinsics.checkNotNullParameter(networkClient, "networkClient");
        return new BindingVerifyConfirmRepositoryImpl(networkClient);
    }

    /* renamed from: b */
    public final InterfaceC23407a m66435b() {
        return C4603d.f16735t.m19293p();
    }

    /* renamed from: c */
    public final ConfirmCodeAnalytics m66436c() {
        return new UserCredentialsChangeAnalyticsV2Impl();
    }

    /* renamed from: d */
    public final InterfaceC3412a m66437d() {
        BindingPhoneV2Activity bindingPhoneV2Activity = this.f61322a;
        return new C22489b(bindingPhoneV2Activity, bindingPhoneV2Activity);
    }

    /* renamed from: e */
    public final InterfaceC14061a m66438e() {
        return new UserCredentialsChangeAnalyticsV2Impl();
    }

    /* renamed from: f */
    public final InterfaceC3416e m66439f() {
        BindingPhoneV2Activity bindingPhoneV2Activity = this.f61322a;
        return new C22489b(bindingPhoneV2Activity, bindingPhoneV2Activity);
    }

    /* renamed from: g */
    public final InterfaceC14063c m66440g() {
        return new UserCredentialsChangeAnalyticsV2Impl();
    }

    /* renamed from: h */
    public final InterfaceC3422k m66441h() {
        BindingPhoneV2Activity bindingPhoneV2Activity = this.f61322a;
        return new C22489b(bindingPhoneV2Activity, bindingPhoneV2Activity);
    }

    /* renamed from: i */
    public final InterfaceC5757b m66442i(InterfaceC23407a client) {
        Intrinsics.checkNotNullParameter(client, "client");
        return new GetPhoneMasksRepositoryImpl(client);
    }

    /* renamed from: j */
    public final InterfaceC22258c m66443j(InterfaceC23407a aERNetworkClient) {
        Intrinsics.checkNotNullParameter(aERNetworkClient, "aERNetworkClient");
        return new BindingVerifyInitRepository(aERNetworkClient);
    }

    /* renamed from: k */
    public final InterfaceC5769n m66444k(InterfaceC23407a networkClient) {
        Intrinsics.checkNotNullParameter(networkClient, "networkClient");
        return new VerificationResendCodeRepositoryImpl(networkClient);
    }

    /* renamed from: l */
    public final InterfaceC22256a m66445l(InterfaceC23407a networkClient) {
        Intrinsics.checkNotNullParameter(networkClient, "networkClient");
        return new BindingVerifyAttemptRepositoryImpl(networkClient);
    }
}
