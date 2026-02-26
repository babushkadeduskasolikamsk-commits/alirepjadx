package com.aliexpress.aer.login.p077ui.login;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.view.C2169q0;
import androidx.view.C2177u0;
import androidx.view.InterfaceC2770e;
import androidx.view.ViewModelLazy;
import cl.InterfaceC3711e;
import com.aliexpress.aer.core.utils.summer.BaseSummerActivity;
import com.aliexpress.aer.kernel.design.bar.AerTopNavigationBar;
import com.aliexpress.aer.kernel.design.errorviews.ErrorScreenView;
import com.aliexpress.aer.kernel.design.progress.CircularProgressView;
import com.aliexpress.aer.login.p077ui.login.LoginView;
import com.aliexpress.aer.login.p077ui.login.LoginViewModel;
import com.aliexpress.aer.login.user.data.C7039f;
import com.aliexpress.service.nav.Nav;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import p040bl.InterfaceC3425n;
import p040bl.InterfaceC3426o;
import p301ik.AbstractC15412g;
import p301ik.C15407b;
import p364kf.C17759a;
import p483p3.AbstractC20042a;
import p493pi.C20198a;
import rd0.AbstractC20765e;
import s30.C21415i;
import summer.C21609c;

@Metadata(m57990d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 62\u00020\u00012\u00020\u00022\u00020\u0003:\u00017B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u0019\u0010\n\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000e\u001a\u00020\u00062\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\u0005J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\u0011¢\u0006\u0004\b\u0014\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0015\u0010\u0005J\u000f\u0010\u0016\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0016\u0010\u0005R\u0016\u0010\u001a\u001a\u00020\u00178\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001b\u0010 \u001a\u00020\u001b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001b\u0010%\u001a\u00020!8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010\u001d\u001a\u0004\b#\u0010$R2\u0010,\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020\u00060&\u0012\u0004\u0012\u00020\u00060&8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R+\u00105\u001a\u00020-2\u0006\u0010.\u001a\u00020-8V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104¨\u00068"}, m57991d2 = {"Lcom/aliexpress/aer/login/ui/login/LoginActivity;", "Lcom/aliexpress/aer/core/utils/summer/BaseSummerActivity;", "Lcom/aliexpress/aer/login/ui/login/LoginView;", "Lcl/e;", "<init>", "()V", "", "G2", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/content/Intent;", "intent", "onNewIntent", "(Landroid/content/Intent;)V", "onBackPressed", "Lcom/aliexpress/aer/kernel/design/bar/AerTopNavigationBar;", "A2", "()Lcom/aliexpress/aer/kernel/design/bar/AerTopNavigationBar;", "z2", "D2", "w2", "Lpi/a;", "I", "Lpi/a;", "binding", "Lik/b;", "J", "Lkotlin/Lazy;", "B2", "()Lik/b;", "navigator", "Lcom/aliexpress/aer/login/ui/login/LoginViewModel;", "K", "C2", "()Lcom/aliexpress/aer/login/ui/login/LoginViewModel;", "viewModel", "Lkotlin/Function1;", "Lik/a;", "L", "Lkotlin/jvm/functions/Function1;", "getExecuteNavigation", "()Lkotlin/jvm/functions/Function1;", "executeNavigation", "Lcom/aliexpress/aer/login/ui/login/LoginView$ScreenState;", "<set-?>", "M", "Lsummer/c;", "getScreenState", "()Lcom/aliexpress/aer/login/ui/login/LoginView$ScreenState;", "Q", "(Lcom/aliexpress/aer/login/ui/login/LoginView$ScreenState;)V", "screenState", "N", "a", "module-login_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nLoginActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LoginActivity.kt\ncom/aliexpress/aer/login/ui/login/LoginActivity\n+ 2 ActivityViewModelLazy.kt\nandroidx/activity/ActivityViewModelLazyKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,133:1\n75#2,13:134\n262#3,2:147\n262#3,2:149\n262#3,2:151\n262#3,2:153\n*S KotlinDebug\n*F\n+ 1 LoginActivity.kt\ncom/aliexpress/aer/login/ui/login/LoginActivity\n*L\n31#1:134,13\n98#1:147,2\n42#1:149,2\n43#1:151,2\n44#1:153,2\n*E\n"})
/* loaded from: classes4.dex */
public final class LoginActivity extends BaseSummerActivity implements LoginView, InterfaceC3711e {

    /* renamed from: I, reason: from kotlin metadata */
    public C20198a binding;

    /* renamed from: K, reason: from kotlin metadata */
    public final Lazy viewModel;

    /* renamed from: O */
    public static final /* synthetic */ KProperty[] f19913O = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(LoginActivity.class, "screenState", "getScreenState()Lcom/aliexpress/aer/login/ui/login/LoginView$ScreenState;", 0))};

    /* renamed from: N, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: J, reason: from kotlin metadata */
    public final Lazy navigator = AbstractC15412g.m53514c(new Function0() { // from class: com.aliexpress.aer.login.ui.login.b
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LoginActivity.m23435H2(this.f19941a);
        }
    });

    /* renamed from: L, reason: from kotlin metadata */
    public final Function1 executeNavigation = new Function1() { // from class: com.aliexpress.aer.login.ui.login.d
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return LoginActivity.m23444x2(this.f19943a, (Function1) obj);
        }
    };

    /* renamed from: M, reason: from kotlin metadata */
    public final C21609c screenState = BaseSummerActivity.INSTANCE.m21579a(new Function1() { // from class: com.aliexpress.aer.login.ui.login.e
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return LoginActivity.m23436I2(this.f19944a, (LoginView.ScreenState) obj);
        }
    });

    /* renamed from: com.aliexpress.aer.login.ui.login.LoginActivity$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final Intent m23453a(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return new Intent(context, (Class<?>) LoginActivity.class);
        }

        public Companion() {
        }
    }

    public LoginActivity() {
        final Function0 function0 = null;
        this.viewModel = new ViewModelLazy(Reflection.getOrCreateKotlinClass(LoginViewModel.class), new Function0<C2177u0>() { // from class: com.aliexpress.aer.login.ui.login.LoginActivity$special$$inlined$viewModels$default$2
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
        }, new Function0() { // from class: com.aliexpress.aer.login.ui.login.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LoginActivity.m23437J2(this.f19942a);
            }
        }, new Function0<AbstractC20042a>() { // from class: com.aliexpress.aer.login.ui.login.LoginActivity$special$$inlined$viewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final AbstractC20042a invoke() {
                AbstractC20042a abstractC20042a;
                Function0 function02 = function0;
                if (function02 != null && (abstractC20042a = (AbstractC20042a) function02.invoke()) != null) {
                    return abstractC20042a;
                }
                AbstractC20042a abstractC20042aMo1137c1 = this.mo1137c1();
                Intrinsics.checkNotNullExpressionValue(abstractC20042aMo1137c1, "this.defaultViewModelCreationExtras");
                return abstractC20042aMo1137c1;
            }
        });
    }

    /* renamed from: E2 */
    public static final void m23432E2(LoginActivity loginActivity, View view) {
        loginActivity.mo21578o2().m23475t0();
    }

    /* renamed from: F2 */
    public static final Unit m23433F2(LoginActivity loginActivity) {
        loginActivity.mo21578o2().m23474r0();
        return Unit.INSTANCE;
    }

    /* renamed from: G2 */
    private final void m23434G2() {
        String stringExtra = getIntent().getStringExtra("action");
        if (stringExtra != null && stringExtra.hashCode() == -1728912294 && stringExtra.equals("show_warning")) {
            m23447B2().m53506r();
        }
        mo21578o2().m23471m0();
    }

    /* renamed from: H2 */
    public static final FragmentActivity m23435H2(LoginActivity loginActivity) {
        return loginActivity;
    }

    /* renamed from: I2 */
    public static final Unit m23436I2(LoginActivity loginActivity, LoginView.ScreenState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        C20198a c20198a = loginActivity.binding;
        C20198a c20198a2 = null;
        if (c20198a == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            c20198a = null;
        }
        CircularProgressView progressBar = c20198a.f59169d;
        Intrinsics.checkNotNullExpressionValue(progressBar, "progressBar");
        progressBar.setVisibility(state == LoginView.ScreenState.LOADING ? 0 : 8);
        C20198a c20198a3 = loginActivity.binding;
        if (c20198a3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            c20198a3 = null;
        }
        FrameLayout fragmentContainer = c20198a3.f59168c;
        Intrinsics.checkNotNullExpressionValue(fragmentContainer, "fragmentContainer");
        fragmentContainer.setVisibility(state == LoginView.ScreenState.SUCCESS ? 0 : 8);
        C20198a c20198a4 = loginActivity.binding;
        if (c20198a4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            c20198a2 = c20198a4;
        }
        ErrorScreenView errorView = c20198a2.f59167b;
        Intrinsics.checkNotNullExpressionValue(errorView, "errorView");
        errorView.setVisibility(state == LoginView.ScreenState.ERROR ? 0 : 8);
        return Unit.INSTANCE;
    }

    /* renamed from: J2 */
    public static final C2169q0.b m23437J2(LoginActivity loginActivity) {
        return new LoginViewModel.C5827a(loginActivity);
    }

    /* renamed from: x2 */
    public static final Unit m23444x2(LoginActivity loginActivity, Function1 command) {
        Intrinsics.checkNotNullParameter(command, "command");
        command.invoke(loginActivity.m23447B2());
        return Unit.INSTANCE;
    }

    /* renamed from: y2 */
    public static final Intent m23445y2(Context context) {
        return INSTANCE.m23453a(context);
    }

    @Override // cl.InterfaceC3711e
    /* renamed from: A2, reason: merged with bridge method [inline-methods] */
    public AerTopNavigationBar mo16024u() {
        C20198a c20198a = this.binding;
        if (c20198a == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            c20198a = null;
        }
        AerTopNavigationBar toolbar = c20198a.f59170e;
        Intrinsics.checkNotNullExpressionValue(toolbar, "toolbar");
        return toolbar;
    }

    /* renamed from: B2 */
    public final C15407b m23447B2() {
        return (C15407b) this.navigator.getValue();
    }

    @Override // com.aliexpress.aer.core.utils.summer.BaseSummerActivity
    /* renamed from: C2, reason: merged with bridge method [inline-methods] */
    public LoginViewModel mo21578o2() {
        return (LoginViewModel) this.viewModel.getValue();
    }

    /* renamed from: D2 */
    public final void m23449D2() {
        C20198a c20198a = this.binding;
        if (c20198a == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            c20198a = null;
        }
        c20198a.f59167b.getPrimaryActionButton().setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.login.ui.login.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LoginActivity.m23432E2(this.f19945a, view);
            }
        });
        C20198a c20198a2 = this.binding;
        if (c20198a2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            c20198a2 = null;
        }
        c20198a2.f59170e.m22445h(new Function0() { // from class: com.aliexpress.aer.login.ui.login.g
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LoginActivity.m23433F2(this.f19946a);
            }
        });
        m23452z2().setVisibility(!C17759a.m57807F() ? 0 : 8);
        C20198a c20198a3 = this.binding;
        if (c20198a3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            c20198a3 = null;
        }
        ConstraintLayout root = c20198a3.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        C20198a c20198a4 = this.binding;
        if (c20198a4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            c20198a4 = null;
        }
        AbstractC20765e.m66494c(root, c20198a4.getRoot(), null, 4, null);
    }

    @Override // com.aliexpress.aer.login.p077ui.login.LoginView
    /* renamed from: Q */
    public void mo23450Q(LoginView.ScreenState screenState) {
        Intrinsics.checkNotNullParameter(screenState, "<set-?>");
        this.screenState.setValue(this, f19913O[0], screenState);
    }

    @Override // com.aliexpress.aer.login.p077ui.InterfaceC6457p
    public Function1 getExecuteNavigation() {
        return this.executeNavigation;
    }

    @Override // com.aliexpress.aer.login.p077ui.login.LoginView
    public LoginView.ScreenState getScreenState() {
        return (LoginView.ScreenState) this.screenState.getValue(this, f19913O[0]);
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        List listM9705F0 = m9661l1().m9705F0();
        Intrinsics.checkNotNullExpressionValue(listM9705F0, "getFragments(...)");
        InterfaceC2770e interfaceC2770e = (Fragment) CollectionsKt.lastOrNull(listM9705F0);
        if ((interfaceC2770e instanceof InterfaceC3426o) && ((InterfaceC3426o) interfaceC2770e).mo15285s()) {
            return;
        }
        if ((interfaceC2770e instanceof InterfaceC3425n) && ((InterfaceC3425n) interfaceC2770e).mo15284s()) {
            super.onBackPressed();
        } else {
            if (m9661l1().m9817z0() > 1) {
                m9661l1().m9772i1();
                return;
            }
            if (isTaskRoot()) {
                Nav.m30740h(this).m30750D("aliexpress://home");
            }
            mo21578o2().m23474r0();
        }
    }

    @Override // com.aliexpress.aer.core.utils.summer.BaseSummerActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        C20198a c20198aM64693c = C20198a.m64693c(getLayoutInflater());
        this.binding = c20198aM64693c;
        if (c20198aM64693c == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            c20198aM64693c = null;
        }
        setContentView(c20198aM64693c.getRoot());
        m23449D2();
        m23434G2();
        m23451w2();
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        if (intent != null) {
            setIntent(intent);
            m23434G2();
            m23451w2();
        }
    }

    /* renamed from: w2 */
    public final void m23451w2() {
        if (C7039f.f22165a.mo26839a()) {
            AuthorizedUserTryToLoginException authorizedUserTryToLoginException = new AuthorizedUserTryToLoginException("Already authorized user opened login.");
            C21415i.m68740b().m68750l("intentUrl", String.valueOf(getIntent().getData()));
            C21415i.m68740b().m68743e(authorizedUserTryToLoginException);
        }
    }

    /* renamed from: z2 */
    public final AerTopNavigationBar m23452z2() {
        C20198a c20198a = this.binding;
        if (c20198a == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            c20198a = null;
        }
        AerTopNavigationBar toolbar = c20198a.f59170e;
        Intrinsics.checkNotNullExpressionValue(toolbar, "toolbar");
        return toolbar;
    }
}
