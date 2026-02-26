package p515qd;

import com.aliexpress.aer.aernetwork.core.C4603d;
import com.aliexpress.aer.binding.platform.emailV2.BindingEmailV2Activity;
import com.aliexpress.aer.binding.platform.unified.enterCredential.BindingVerifyInitRepository;
import com.aliexpress.aer.binding.platform.unified.verifyBindedCredential.BindingVerifyAttemptRepositoryImpl;
import com.aliexpress.aer.binding.platform.unified.verifyPrimaryCredential.BindingVerifyConfirmRepositoryImpl;
import com.aliexpress.aer.login.p077ui.tools.p079ui.analytics.ConfirmCodeAnalytics;
import com.aliexpress.aer.login.p077ui.tools.p079ui.analytics.UserCredentialsChangeAnalyticsV2Impl;
import com.aliexpress.aer.login.tools.data.repositories.InterfaceC5769n;
import com.aliexpress.aer.login.tools.data.repositories.VerificationResendCodeRepositoryImpl;
import kotlin.jvm.internal.Intrinsics;
import p040bl.InterfaceC3412a;
import p040bl.InterfaceC3416e;
import p040bl.InterfaceC3419h;
import p160dl.InterfaceC14061a;
import p160dl.InterfaceC14062b;
import p815zg.InterfaceC23407a;
import td.C21844b;
import uk.InterfaceC22256a;
import uk.InterfaceC22257b;
import uk.InterfaceC22258c;

/* renamed from: qd.b */
/* loaded from: classes4.dex */
public final class C20449b {

    /* renamed from: a */
    public final BindingEmailV2Activity f60166a;

    public C20449b(BindingEmailV2Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.f60166a = activity;
    }

    /* renamed from: a */
    public final InterfaceC22257b m65408a(InterfaceC23407a networkClient) {
        Intrinsics.checkNotNullParameter(networkClient, "networkClient");
        return new BindingVerifyConfirmRepositoryImpl(networkClient);
    }

    /* renamed from: b */
    public final InterfaceC23407a m65409b() {
        return C4603d.f16735t.m19293p();
    }

    /* renamed from: c */
    public final ConfirmCodeAnalytics m65410c() {
        return new UserCredentialsChangeAnalyticsV2Impl();
    }

    /* renamed from: d */
    public final InterfaceC3412a m65411d() {
        BindingEmailV2Activity bindingEmailV2Activity = this.f60166a;
        return new C21844b(bindingEmailV2Activity, bindingEmailV2Activity);
    }

    /* renamed from: e */
    public final InterfaceC14061a m65412e() {
        return new UserCredentialsChangeAnalyticsV2Impl();
    }

    /* renamed from: f */
    public final InterfaceC3416e m65413f() {
        BindingEmailV2Activity bindingEmailV2Activity = this.f60166a;
        return new C21844b(bindingEmailV2Activity, bindingEmailV2Activity);
    }

    /* renamed from: g */
    public final InterfaceC14062b m65414g() {
        return new UserCredentialsChangeAnalyticsV2Impl();
    }

    /* renamed from: h */
    public final InterfaceC3419h m65415h() {
        BindingEmailV2Activity bindingEmailV2Activity = this.f60166a;
        return new C21844b(bindingEmailV2Activity, bindingEmailV2Activity);
    }

    /* renamed from: i */
    public final InterfaceC22258c m65416i(InterfaceC23407a networkClient) {
        Intrinsics.checkNotNullParameter(networkClient, "networkClient");
        return new BindingVerifyInitRepository(networkClient);
    }

    /* renamed from: j */
    public final InterfaceC5769n m65417j(InterfaceC23407a networkClient) {
        Intrinsics.checkNotNullParameter(networkClient, "networkClient");
        return new VerificationResendCodeRepositoryImpl(networkClient);
    }

    /* renamed from: k */
    public final InterfaceC22256a m65418k(InterfaceC23407a networkClient) {
        Intrinsics.checkNotNullParameter(networkClient, "networkClient");
        return new BindingVerifyAttemptRepositoryImpl(networkClient);
    }
}
