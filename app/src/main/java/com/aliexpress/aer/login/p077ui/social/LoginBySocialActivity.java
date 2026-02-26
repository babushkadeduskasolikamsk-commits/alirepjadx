package com.aliexpress.aer.login.p077ui.social;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import androidx.view.C2169q0;
import androidx.view.C2177u0;
import androidx.view.InterfaceC2143d0;
import androidx.view.ViewModelLazy;
import bb.InterfaceC3341a;
import com.alibaba.sky.auth.snsuser.bean.LoginErrorInfo;
import com.alibaba.snsauth.user.bean.internal.BaseSnsUserInfo;
import com.alibaba.snsauth.user.bean.internal.SnsAuthErrorInfo;
import com.alibaba.snsauth.user.interf.ISnsUserPlugin;
import com.aliexpress.aer.core.analytics.AERAnalyticsActivity;
import com.aliexpress.aer.core.analytics.C4777h;
import com.aliexpress.aer.login.p077ui.social.LoginBySocialActivity;
import com.aliexpress.aer.login.tools.data.models.ProcessStateRequestBody;
import com.aliexpress.service.eventcenter.EventCenter;
import com.p125uc.webview.export.media.MessageID;
import com.taobao.agoo.control.data.BaseDO;
import fk.C14505a;
import fk.C14506b;
import gb.AbstractC14807a;
import hk.AbstractC15151a;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;
import p056cb.AbstractC3640a;
import p394ll.C18951i;
import p414mb.C19085e;
import p483p3.AbstractC20042a;
import p490pb.InterfaceC20126a;
import p777yc.AbstractC23181c;
import p777yc.AbstractC23182d;

@Metadata(m57990d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 H2\u00020\u0001:\u0001IB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\f\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0014¢\u0006\u0004\b\f\u0010\rJ)\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0015\u0010\u0003J\u000f\u0010\u0016\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0016\u0010\u0003J\u000f\u0010\u0017\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0017\u0010\u0003J\u001f\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001b\u0010\u0003J\u0019\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010#\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b#\u0010$J\u0017\u0010&\u001a\u00020\u00042\u0006\u0010%\u001a\u00020\u001cH\u0002¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u0004H\u0002¢\u0006\u0004\b(\u0010\u0003J\u0017\u0010+\u001a\u00020\u00042\u0006\u0010*\u001a\u00020)H\u0002¢\u0006\u0004\b+\u0010,R\"\u00104\u001a\u00020-8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u001b\u0010:\u001a\u0002058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R\u0018\u0010>\u001a\u0004\u0018\u00010;8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u0018\u0010A\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u001a\u0010G\u001a\u00020B8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F¨\u0006J"}, m57991d2 = {"Lcom/aliexpress/aer/login/ui/social/LoginBySocialActivity;", "Lcom/aliexpress/aer/core/analytics/AERAnalyticsActivity;", "<init>", "()V", "", "B2", "Lcom/alibaba/snsauth/user/bean/internal/BaseSnsUserInfo;", "userInfo", "J2", "(Lcom/alibaba/snsauth/user/bean/internal/BaseSnsUserInfo;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "", "requestCode", BaseDO.JSON_ERRORCODE, "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "onResume", MessageID.onPause, "onDestroy", "intent", "startActivityForResult", "(Landroid/content/Intent;I)V", "onBackPressed", "", "snsAuthType", "Lcom/alibaba/snsauth/user/interf/ISnsUserPlugin;", "E2", "(Ljava/lang/String;)Lcom/alibaba/snsauth/user/interf/ISnsUserPlugin;", "Lfk/b;", "snsSuccessInfo", "N2", "(Lfk/b;)V", "restoredLink", "K2", "(Ljava/lang/String;)V", "L2", "Lfk/a;", "snsErrorInfo", "M2", "(Lfk/a;)V", "Lll/i;", "G", "Lll/i;", "D2", "()Lll/i;", "setViewModelFactory", "(Lll/i;)V", "viewModelFactory", "Lcom/aliexpress/aer/login/ui/social/LoginBySocialViewModel;", "H", "Lkotlin/Lazy;", "C2", "()Lcom/aliexpress/aer/login/ui/social/LoginBySocialViewModel;", "viewModel", "Lbb/a;", "I", "Lbb/a;", "callback", "J", "Lcom/alibaba/snsauth/user/interf/ISnsUserPlugin;", "userPlugin", "Lcom/aliexpress/aer/core/analytics/h;", "K", "Lcom/aliexpress/aer/core/analytics/h;", "p2", "()Lcom/aliexpress/aer/core/analytics/h;", "analytics", "L", "a", "module-login_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nLoginBySocialActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LoginBySocialActivity.kt\ncom/aliexpress/aer/login/ui/social/LoginBySocialActivity\n+ 2 ActivityViewModelLazy.kt\nandroidx/activity/ActivityViewModelLazyKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,213:1\n75#2,13:214\n1#3:227\n*S KotlinDebug\n*F\n+ 1 LoginBySocialActivity.kt\ncom/aliexpress/aer/login/ui/social/LoginBySocialActivity\n*L\n34#1:214,13\n*E\n"})
/* loaded from: classes4.dex */
public final class LoginBySocialActivity extends AERAnalyticsActivity {

    /* renamed from: L, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: G, reason: from kotlin metadata */
    public C18951i viewModelFactory;

    /* renamed from: H, reason: from kotlin metadata */
    public final Lazy viewModel;

    /* renamed from: I, reason: from kotlin metadata */
    public InterfaceC3341a callback;

    /* renamed from: J, reason: from kotlin metadata */
    public ISnsUserPlugin userPlugin;

    /* renamed from: K, reason: from kotlin metadata */
    public final C4777h analytics;

    /* renamed from: com.aliexpress.aer.login.ui.social.LoginBySocialActivity$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final Intent m25806a(Activity activity, ProcessStateRequestBody.ProcessType processType, String snsAuthType, String str, boolean z11, InterfaceC3341a callback) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(processType, "processType");
            Intrinsics.checkNotNullParameter(snsAuthType, "snsAuthType");
            Intrinsics.checkNotNullParameter(callback, "callback");
            Intent intent = new Intent(activity, (Class<?>) LoginBySocialActivity.class);
            AbstractC3640a.m15837b(callback);
            intent.putExtra("process_type", processType.name());
            intent.putExtra("SnsAuthType", snsAuthType);
            intent.putExtra("flow_session_id", str);
            intent.putExtra("is_bind", z11);
            return intent;
        }

        public Companion() {
        }
    }

    /* renamed from: com.aliexpress.aer.login.ui.social.LoginBySocialActivity$b */
    public static final class C6696b extends C4777h {

        /* renamed from: l */
        public boolean f21452l;

        public C6696b() {
            super("");
        }

        @Override // com.aliexpress.aer.core.analytics.C4777h
        /* renamed from: G */
        public void mo19494G(boolean z11) {
            this.f21452l = z11;
        }

        @Override // com.aliexpress.aer.core.analytics.C4777h
        /* renamed from: v */
        public boolean mo19495v() {
            return this.f21452l;
        }
    }

    /* renamed from: com.aliexpress.aer.login.ui.social.LoginBySocialActivity$c */
    public static final class C6697c implements InterfaceC20126a {
        public C6697c() {
        }

        /* renamed from: g */
        public static final void m25810g(LoginBySocialActivity loginBySocialActivity) {
            loginBySocialActivity.m25803L2();
        }

        /* renamed from: h */
        public static final void m25811h(LoginBySocialActivity loginBySocialActivity, SnsAuthErrorInfo snsAuthErrorInfo) {
            LoginErrorInfo loginErrorInfo = new LoginErrorInfo();
            loginErrorInfo.err_code = snsAuthErrorInfo.err_code;
            loginErrorInfo.err_msg = snsAuthErrorInfo.err_msg;
            loginErrorInfo.snsAuthInfo = null;
            loginBySocialActivity.m25804M2(new C14505a(loginErrorInfo, null));
        }

        /* renamed from: i */
        public static final void m25812i(LoginBySocialActivity loginBySocialActivity, BaseSnsUserInfo baseSnsUserInfo) {
            loginBySocialActivity.m25790J2(baseSnsUserInfo);
        }

        @Override // p490pb.InterfaceC20126a
        /* renamed from: a */
        public void mo18911a(final SnsAuthErrorInfo errorInfo) {
            Intrinsics.checkNotNullParameter(errorInfo, "errorInfo");
            final LoginBySocialActivity loginBySocialActivity = LoginBySocialActivity.this;
            loginBySocialActivity.runOnUiThread(new Runnable() { // from class: com.aliexpress.aer.login.ui.social.f
                @Override // java.lang.Runnable
                public final void run() {
                    LoginBySocialActivity.C6697c.m25811h(loginBySocialActivity, errorInfo);
                }
            });
        }

        @Override // p490pb.InterfaceC20126a
        /* renamed from: b */
        public void mo18912b(final BaseSnsUserInfo userInfo) {
            Intrinsics.checkNotNullParameter(userInfo, "userInfo");
            final LoginBySocialActivity loginBySocialActivity = LoginBySocialActivity.this;
            loginBySocialActivity.runOnUiThread(new Runnable() { // from class: com.aliexpress.aer.login.ui.social.g
                @Override // java.lang.Runnable
                public final void run() {
                    LoginBySocialActivity.C6697c.m25812i(loginBySocialActivity, userInfo);
                }
            });
        }

        @Override // p490pb.InterfaceC20126a
        /* renamed from: c */
        public void mo18913c(String from) {
            Intrinsics.checkNotNullParameter(from, "from");
            final LoginBySocialActivity loginBySocialActivity = LoginBySocialActivity.this;
            loginBySocialActivity.runOnUiThread(new Runnable() { // from class: com.aliexpress.aer.login.ui.social.h
                @Override // java.lang.Runnable
                public final void run() {
                    LoginBySocialActivity.C6697c.m25810g(loginBySocialActivity);
                }
            });
        }
    }

    /* renamed from: com.aliexpress.aer.login.ui.social.LoginBySocialActivity$d */
    public static final class C6698d implements InterfaceC2143d0, FunctionAdapter {

        /* renamed from: a */
        public final /* synthetic */ Function1 f21454a;

        public C6698d(Function1 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.f21454a = function;
        }

        @Override // androidx.view.InterfaceC2143d0
        /* renamed from: a */
        public final /* synthetic */ void mo3238a(Object obj) {
            this.f21454a.invoke(obj);
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof InterfaceC2143d0) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function getFunctionDelegate() {
            return this.f21454a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }
    }

    public LoginBySocialActivity() {
        super(0, 1, null);
        Function0 function0 = new Function0() { // from class: com.aliexpress.aer.login.ui.social.e
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LoginBySocialActivity.m25791O2(this.f21565a);
            }
        };
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(LoginBySocialViewModel.class);
        Function0<C2177u0> function02 = new Function0<C2177u0>() { // from class: com.aliexpress.aer.login.ui.social.LoginBySocialActivity$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C2177u0 invoke() {
                C2177u0 viewModelStore = this.mo1134W();
                Intrinsics.checkNotNullExpressionValue(viewModelStore, "viewModelStore");
                return viewModelStore;
            }
        };
        final byte b11 = 0 == true ? 1 : 0;
        this.viewModel = new ViewModelLazy(orCreateKotlinClass, function02, function0, new Function0<AbstractC20042a>() { // from class: com.aliexpress.aer.login.ui.social.LoginBySocialActivity$special$$inlined$viewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final AbstractC20042a invoke() {
                AbstractC20042a abstractC20042a;
                Function0 function03 = b11;
                if (function03 != null && (abstractC20042a = (AbstractC20042a) function03.invoke()) != null) {
                    return abstractC20042a;
                }
                AbstractC20042a abstractC20042aMo1137c1 = this.mo1137c1();
                Intrinsics.checkNotNullExpressionValue(abstractC20042aMo1137c1, "this.defaultViewModelCreationExtras");
                return abstractC20042aMo1137c1;
            }
        });
        this.analytics = new C6696b();
    }

    /* renamed from: B2 */
    private final void m25785B2() {
        ISnsUserPlugin iSnsUserPlugin = this.userPlugin;
        if (iSnsUserPlugin != null) {
            iSnsUserPlugin.snsAuthLogin(this, new C6697c());
        }
    }

    /* renamed from: F2 */
    public static final void m25786F2(LoginBySocialActivity loginBySocialActivity) {
        loginBySocialActivity.m25785B2();
    }

    /* renamed from: G2 */
    public static final Unit m25787G2(LoginBySocialActivity loginBySocialActivity, C14506b c14506b) {
        Intrinsics.checkNotNull(c14506b);
        loginBySocialActivity.m25805N2(c14506b);
        return Unit.INSTANCE;
    }

    /* renamed from: H2 */
    public static final Unit m25788H2(LoginBySocialActivity loginBySocialActivity, String str) {
        Intrinsics.checkNotNull(str);
        loginBySocialActivity.m25802K2(str);
        return Unit.INSTANCE;
    }

    /* renamed from: I2 */
    public static final Unit m25789I2(LoginBySocialActivity loginBySocialActivity, C14505a c14505a) {
        Intrinsics.checkNotNull(c14505a);
        loginBySocialActivity.m25804M2(c14505a);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: J2 */
    public final void m25790J2(BaseSnsUserInfo userInfo) {
        Intent intent = getIntent();
        if (intent == null || !intent.getBooleanExtra("is_bind", false)) {
            m25799C2().m25827f0(userInfo);
        } else {
            m25799C2().m25829h0(userInfo);
        }
    }

    /* renamed from: O2 */
    public static final C2169q0.b m25791O2(LoginBySocialActivity loginBySocialActivity) {
        return loginBySocialActivity.m25800D2();
    }

    /* renamed from: C2 */
    public final LoginBySocialViewModel m25799C2() {
        return (LoginBySocialViewModel) this.viewModel.getValue();
    }

    /* renamed from: D2 */
    public final C18951i m25800D2() {
        C18951i c18951i = this.viewModelFactory;
        if (c18951i != null) {
            return c18951i;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    /* renamed from: E2 */
    public final ISnsUserPlugin m25801E2(String snsAuthType) {
        return C19085e.m61184c().m61186b(snsAuthType);
    }

    /* renamed from: K2 */
    public final void m25802K2(String restoredLink) {
        InterfaceC3341a interfaceC3341a = this.callback;
        if (interfaceC3341a != null) {
            interfaceC3341a.mo15105e(restoredLink);
        }
        AbstractC3640a.m15837b(null);
        finish();
    }

    /* renamed from: L2 */
    public final void m25803L2() {
        InterfaceC3341a interfaceC3341a = this.callback;
        if (interfaceC3341a != null) {
            interfaceC3341a.onLoginCancel();
        }
        AbstractC3640a.m15837b(null);
        finish();
    }

    /* renamed from: M2 */
    public final void m25804M2(C14505a snsErrorInfo) {
        String string;
        LoginErrorInfo loginErrorInfoM51050a = snsErrorInfo.m51050a();
        if (loginErrorInfoM51050a != null) {
            LoginErrorInfo loginErrorInfoM51050a2 = snsErrorInfo.m51050a();
            if (loginErrorInfoM51050a2 == null || (string = loginErrorInfoM51050a2.err_msg) == null) {
                string = null;
            } else if (string.length() == 0) {
                string = getString(AbstractC23182d.f69035E0);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            }
            loginErrorInfoM51050a.err_msg = string;
        }
        InterfaceC3341a interfaceC3341a = this.callback;
        if (interfaceC3341a != null) {
            interfaceC3341a.mo15104d(snsErrorInfo.m51050a(), snsErrorInfo.m51051b());
        }
        AbstractC3640a.m15837b(null);
        finish();
    }

    /* renamed from: N2 */
    public final void m25805N2(C14506b snsSuccessInfo) {
        InterfaceC3341a interfaceC3341a = this.callback;
        if (interfaceC3341a != null) {
            interfaceC3341a.mo15103c(snsSuccessInfo.m51052a(), snsSuccessInfo.m51053b());
        }
        AbstractC3640a.m15837b(null);
        EventCenter.m30730c(AbstractC14807a.f43793a, 100);
        finish();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        InterfaceC3341a interfaceC3341a = this.callback;
        if (interfaceC3341a != null) {
            interfaceC3341a.mo15102b();
        }
        super.onActivityResult(requestCode, resultCode, data);
        ISnsUserPlugin iSnsUserPlugin = this.userPlugin;
        if (iSnsUserPlugin != null) {
            iSnsUserPlugin.onActivityResult(requestCode, resultCode, data);
        }
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        m25803L2();
    }

    @Override // com.aliexpress.aer.core.analytics.AERAnalyticsActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        String stringExtra;
        super.onCreate(savedInstanceState);
        AbstractC15151a.m52886a().mo52887a().mo52917j(this);
        setContentView(AbstractC23181c.f69000a);
        InterfaceC3341a interfaceC3341aM15836a = AbstractC3640a.m15836a();
        this.callback = interfaceC3341aM15836a;
        if (interfaceC3341aM15836a != null) {
            String stringExtra2 = getIntent().getStringExtra("process_type");
            if (stringExtra2 == null || (stringExtra = getIntent().getStringExtra("SnsAuthType")) == null) {
                return;
            }
            String stringExtra3 = getIntent().getStringExtra("flow_session_id");
            m25799C2().m25826e0(ProcessStateRequestBody.ProcessType.valueOf(stringExtra2), stringExtra);
            if (stringExtra3 == null) {
                ISnsUserPlugin iSnsUserPluginM25801E2 = m25801E2(stringExtra);
                this.userPlugin = iSnsUserPluginM25801E2;
                if (iSnsUserPluginM25801E2 != null) {
                    iSnsUserPluginM25801E2.initialize(getApplicationContext());
                }
                new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.aliexpress.aer.login.ui.social.a
                    @Override // java.lang.Runnable
                    public final void run() {
                        LoginBySocialActivity.m25786F2(this.f21467a);
                    }
                }, 300L);
            } else {
                m25799C2().m25828g0(stringExtra3);
            }
        } else {
            finish();
        }
        m25799C2().m25823Z().m10277i(this, new C6698d(new Function1() { // from class: com.aliexpress.aer.login.ui.social.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoginBySocialActivity.m25787G2(this.f21562a, (C14506b) obj);
            }
        }));
        m25799C2().m25822Y().m10277i(this, new C6698d(new Function1() { // from class: com.aliexpress.aer.login.ui.social.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoginBySocialActivity.m25788H2(this.f21563a, (String) obj);
            }
        }));
        m25799C2().m25821X().m10277i(this, new C6698d(new Function1() { // from class: com.aliexpress.aer.login.ui.social.d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoginBySocialActivity.m25789I2(this.f21564a, (C14505a) obj);
            }
        }));
    }

    @Override // com.aliexpress.aer.core.analytics.AERAnalyticsActivity, com.aliexpress.aer.core.localization.LocaleActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        ISnsUserPlugin iSnsUserPlugin = this.userPlugin;
        if (iSnsUserPlugin != null) {
            iSnsUserPlugin.onDestroy(this);
        }
    }

    @Override // com.aliexpress.aer.core.analytics.AERAnalyticsActivity, com.aliexpress.aer.core.localization.LocaleActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        ISnsUserPlugin iSnsUserPlugin = this.userPlugin;
        if (iSnsUserPlugin != null) {
            iSnsUserPlugin.onPause(this);
        }
    }

    @Override // com.aliexpress.aer.core.analytics.AERAnalyticsActivity, com.aliexpress.aer.core.localization.LocaleActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        ISnsUserPlugin iSnsUserPlugin = this.userPlugin;
        if (iSnsUserPlugin != null) {
            iSnsUserPlugin.onResume(this);
        }
    }

    @Override // com.aliexpress.aer.core.analytics.AERAnalyticsActivity
    /* renamed from: p2, reason: from getter */
    public C4777h getAnalytics() {
        return this.analytics;
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void startActivityForResult(Intent intent, int requestCode) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        super.startActivityForResult(intent, requestCode);
        InterfaceC3341a interfaceC3341a = this.callback;
        if (interfaceC3341a != null) {
            interfaceC3341a.onLoginCancel();
        }
    }
}
