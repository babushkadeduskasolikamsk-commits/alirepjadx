package com.aliexpress.aer.login.p077ui.tools.p079ui.createNewPassword;

import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.MotionEvent;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.view.AbstractC0472t;
import androidx.view.C2169q0;
import by.kirich1409.viewbindingdelegate.AbstractC3468e;
import by.kirich1409.viewbindingdelegate.InterfaceC3469f;
import com.aliexpress.aer.core.analytics.AbstractC4830u;
import com.aliexpress.aer.core.analytics.C4777h;
import com.aliexpress.aer.login.p077ui.tools.p079ui.analytics.UserCredentialsChangeAnalyticsImpl;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import p040bl.C3423l;
import p040bl.C3424m;
import p040bl.InterfaceC3415d;
import p563rq.AbstractC20861f;
import p678vk.C22523e;
import p818zj.C23423c;
import summer.C21609c;
import tk.AbstractC21888e;
import tk.AbstractC21890g;

@Metadata(m57990d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u0000 N2\u00020\u00012\u00020\u0002:\u0001OB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ!\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\f\u0010\rR\u001b\u0010\u0013\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0019\u001a\u00020\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001d\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001a\u0010#\u001a\u00020\u001e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\"\u0010+\u001a\u00020$8\u0016@\u0016X\u0096.¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R2\u00101\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00070,\u0012\u0004\u0012\u00020\u00070,8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R+\u0010:\u001a\u0002022\u0006\u00103\u001a\u0002028V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R+\u0010=\u001a\u0002022\u0006\u00103\u001a\u0002028V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b;\u00105\u001a\u0004\b\u0015\u00107\"\u0004\b<\u00109R+\u0010A\u001a\u0002022\u0006\u00103\u001a\u0002028V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b>\u00105\u001a\u0004\b?\u00107\"\u0004\b@\u00109R7\u0010I\u001a\b\u0012\u0004\u0012\u00020C0B2\f\u00103\u001a\b\u0012\u0004\u0012\u00020C0B8V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\bD\u00105\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR(\u0010M\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010J\u0012\u0004\u0012\u00020\u00070,8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bK\u0010.\u001a\u0004\bL\u00100¨\u0006P"}, m57991d2 = {"Lcom/aliexpress/aer/login/ui/tools/ui/createNewPassword/CreateNewPasswordV2Fragment;", "Lcom/aliexpress/aer/core/analytics/u;", "Lcom/aliexpress/aer/login/ui/tools/ui/createNewPassword/s;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "o3", "(Landroid/os/Bundle;)V", "Landroid/view/View;", "view", "M3", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lvk/e;", "E0", "Lby/kirich1409/viewbindingdelegate/f;", "y5", "()Lvk/e;", "binding", "Lbl/d;", "F0", "Lkotlin/properties/ReadOnlyProperty;", "z5", "()Lbl/d;", "navigator", "Lcom/aliexpress/aer/login/ui/tools/ui/analytics/UserCredentialsChangeAnalyticsImpl;", "G0", "Lcom/aliexpress/aer/login/ui/tools/ui/analytics/UserCredentialsChangeAnalyticsImpl;", "userCredentialsChangeAnalytics", "Lcom/aliexpress/aer/core/analytics/h;", "H0", "Lcom/aliexpress/aer/core/analytics/h;", "R4", "()Lcom/aliexpress/aer/core/analytics/h;", "analytics", "Lcom/aliexpress/aer/login/ui/tools/ui/createNewPassword/CreateNewPasswordV2ViewModel;", "I0", "Lcom/aliexpress/aer/login/ui/tools/ui/createNewPassword/CreateNewPasswordV2ViewModel;", "A5", "()Lcom/aliexpress/aer/login/ui/tools/ui/createNewPassword/CreateNewPasswordV2ViewModel;", "J5", "(Lcom/aliexpress/aer/login/ui/tools/ui/createNewPassword/CreateNewPasswordV2ViewModel;)V", "viewModel", "Lkotlin/Function1;", "J0", "Lkotlin/jvm/functions/Function1;", "getExecuteNavigation", "()Lkotlin/jvm/functions/Function1;", "executeNavigation", "", "<set-?>", "K0", "Lsummer/c;", "p", "()Z", "setLoading", "(Z)V", "isLoading", "L0", "K1", "isPasswordDoNotMatchErrorVisible", "M0", "p1", "f1", "isButtonEnabled", "", "Lfl/d;", "N0", "o1", "()Ljava/util/List;", "b0", "(Ljava/util/List;)V", "passwordValidationResult", "", "O0", "b", "displayToastError", "P0", "a", "module-login-ui-tools_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nCreateNewPasswordV2Fragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CreateNewPasswordV2Fragment.kt\ncom/aliexpress/aer/login/ui/tools/ui/createNewPassword/CreateNewPasswordV2Fragment\n+ 2 FragmentViewBindings.kt\nby/kirich1409/viewbindingdelegate/FragmentViewBindings\n+ 3 NavigatorRegistry.kt\ncom/aliexpress/aer/login/ui/tools/navigation/NavigatorRegistryKt\n+ 4 TextView.kt\nandroidx/core/widget/TextViewKt\n*L\n1#1,132:1\n68#2,3:133\n50#3:136\n58#4,23:137\n93#4,3:160\n58#4,23:163\n93#4,3:186\n*S KotlinDebug\n*F\n+ 1 CreateNewPasswordV2Fragment.kt\ncom/aliexpress/aer/login/ui/tools/ui/createNewPassword/CreateNewPasswordV2Fragment\n*L\n25#1:133,3\n27#1:136\n100#1:137,23\n100#1:160,3\n103#1:163,23\n103#1:186,3\n*E\n"})
/* loaded from: classes4.dex */
public final class CreateNewPasswordV2Fragment extends AbstractC4830u implements InterfaceC6903s {

    /* renamed from: E0, reason: from kotlin metadata */
    public final InterfaceC3469f binding;

    /* renamed from: F0, reason: from kotlin metadata */
    public final ReadOnlyProperty navigator;

    /* renamed from: G0, reason: from kotlin metadata */
    public final UserCredentialsChangeAnalyticsImpl userCredentialsChangeAnalytics;

    /* renamed from: H0, reason: from kotlin metadata */
    public final C4777h analytics;

    /* renamed from: I0, reason: from kotlin metadata */
    public CreateNewPasswordV2ViewModel viewModel;

    /* renamed from: J0, reason: from kotlin metadata */
    public final Function1 executeNavigation;

    /* renamed from: K0, reason: from kotlin metadata */
    public final C21609c isLoading;

    /* renamed from: L0, reason: from kotlin metadata */
    public final C21609c isPasswordDoNotMatchErrorVisible;

    /* renamed from: M0, reason: from kotlin metadata */
    public final C21609c isButtonEnabled;

    /* renamed from: N0, reason: from kotlin metadata */
    public final C21609c passwordValidationResult;

    /* renamed from: O0, reason: from kotlin metadata */
    public final Function1 displayToastError;

    /* renamed from: Q0 */
    public static final /* synthetic */ KProperty[] f21766Q0 = {Reflection.property1(new PropertyReference1Impl(CreateNewPasswordV2Fragment.class, "binding", "getBinding()Lcom/aliexpress/aer/login/ui/tools/databinding/CreateNewPasswordV2FragmentBinding;", 0)), Reflection.property1(new PropertyReference1Impl(CreateNewPasswordV2Fragment.class, "navigator", "getNavigator()Lcom/aliexpress/aer/login/ui/tools/navigation/CreateNewPasswordNavigator;", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(CreateNewPasswordV2Fragment.class, "isLoading", "isLoading()Z", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(CreateNewPasswordV2Fragment.class, "isPasswordDoNotMatchErrorVisible", "isPasswordDoNotMatchErrorVisible()Z", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(CreateNewPasswordV2Fragment.class, "isButtonEnabled", "isButtonEnabled()Z", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(CreateNewPasswordV2Fragment.class, "passwordValidationResult", "getPasswordValidationResult()Ljava/util/List;", 0))};

    /* renamed from: P0, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: com.aliexpress.aer.login.ui.tools.ui.createNewPassword.CreateNewPasswordV2Fragment$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final CreateNewPasswordV2Fragment m26319a(CreateNewPasswordConfig config, InterfaceC3415d navigator) {
            Intrinsics.checkNotNullParameter(config, "config");
            Intrinsics.checkNotNullParameter(navigator, "navigator");
            C3424m.f11988a.m15283d(navigator);
            CreateNewPasswordV2Fragment createNewPasswordV2Fragment = new CreateNewPasswordV2Fragment();
            Bundle bundle = new Bundle();
            bundle.putParcelable("config", config);
            createNewPasswordV2Fragment.m9642z4(bundle);
            return createNewPasswordV2Fragment;
        }

        public Companion() {
        }
    }

    /* renamed from: com.aliexpress.aer.login.ui.tools.ui.createNewPassword.CreateNewPasswordV2Fragment$b */
    public static final class C6860b extends AbstractC0472t {
        public C6860b() {
            super(true);
        }

        @Override // androidx.view.AbstractC0472t
        /* renamed from: d */
        public void mo1265d() {
            CreateNewPasswordV2Fragment.this.userCredentialsChangeAnalytics.mo19578b();
            FragmentActivity fragmentActivityM9576d2 = CreateNewPasswordV2Fragment.this.m9576d2();
            if (fragmentActivityM9576d2 != null) {
                fragmentActivityM9576d2.finish();
            }
        }
    }

    /* renamed from: com.aliexpress.aer.login.ui.tools.ui.createNewPassword.CreateNewPasswordV2Fragment$c */
    public static final class C6861c implements TextWatcher {
        public C6861c() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            CreateNewPasswordV2Fragment.this.mo19403j5().m26337r0(String.valueOf(editable));
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }
    }

    /* renamed from: com.aliexpress.aer.login.ui.tools.ui.createNewPassword.CreateNewPasswordV2Fragment$d */
    public static final class C6862d implements TextWatcher {
        public C6862d() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            CreateNewPasswordV2Fragment.this.mo19403j5().m26336q0(String.valueOf(editable));
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }
    }

    public CreateNewPasswordV2Fragment() {
        super(AbstractC21888e.f65134e);
        this.binding = AbstractC3468e.m15365a(this, new Function1<CreateNewPasswordV2Fragment, C22523e>() { // from class: com.aliexpress.aer.login.ui.tools.ui.createNewPassword.CreateNewPasswordV2Fragment$special$$inlined$viewBindingFragment$default$1
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final C22523e invoke(@NotNull CreateNewPasswordV2Fragment fragment) {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                return C22523e.m71845a(fragment.m9628u4());
            }
        });
        this.navigator = new C3423l(InterfaceC3415d.class);
        this.userCredentialsChangeAnalytics = new UserCredentialsChangeAnalyticsImpl();
        this.analytics = new C4777h("CreateNewPassword");
        this.executeNavigation = new Function1() { // from class: com.aliexpress.aer.login.ui.tools.ui.createNewPassword.m
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CreateNewPasswordV2Fragment.m26307x5(this.f21864a, (Function1) obj);
            }
        };
        AbstractC4830u.a aVar = AbstractC4830u.f17300D0;
        this.isLoading = aVar.m20175a(new Function1() { // from class: com.aliexpress.aer.login.ui.tools.ui.createNewPassword.n
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CreateNewPasswordV2Fragment.m26288C5(this.f21865a, ((Boolean) obj).booleanValue());
            }
        });
        this.isPasswordDoNotMatchErrorVisible = aVar.m20175a(new Function1() { // from class: com.aliexpress.aer.login.ui.tools.ui.createNewPassword.o
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CreateNewPasswordV2Fragment.m26289D5(this.f21866a, ((Boolean) obj).booleanValue());
            }
        });
        this.isButtonEnabled = aVar.m20175a(new Function1() { // from class: com.aliexpress.aer.login.ui.tools.ui.createNewPassword.p
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CreateNewPasswordV2Fragment.m26287B5(this.f21867a, ((Boolean) obj).booleanValue());
            }
        });
        this.passwordValidationResult = aVar.m20175a(new Function1() { // from class: com.aliexpress.aer.login.ui.tools.ui.createNewPassword.q
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CreateNewPasswordV2Fragment.m26294I5(this.f21868a, (List) obj);
            }
        });
        this.displayToastError = new Function1() { // from class: com.aliexpress.aer.login.ui.tools.ui.createNewPassword.r
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CreateNewPasswordV2Fragment.m26306w5(this.f21869a, (String) obj);
            }
        };
    }

    /* renamed from: B5 */
    public static final Unit m26287B5(CreateNewPasswordV2Fragment createNewPasswordV2Fragment, boolean z11) {
        createNewPasswordV2Fragment.m26317y5().f66939f.setEnabled(z11);
        return Unit.INSTANCE;
    }

    /* renamed from: C5 */
    public static final Unit m26288C5(CreateNewPasswordV2Fragment createNewPasswordV2Fragment, boolean z11) {
        createNewPasswordV2Fragment.m26317y5().f66936c.setEnabled(!z11);
        createNewPasswordV2Fragment.m26317y5().f66935b.setEnabled(!z11);
        if (z11) {
            createNewPasswordV2Fragment.m26317y5().f66939f.m22457l();
        } else {
            createNewPasswordV2Fragment.m26317y5().f66939f.m22456k();
        }
        return Unit.INSTANCE;
    }

    /* renamed from: D5 */
    public static final Unit m26289D5(CreateNewPasswordV2Fragment createNewPasswordV2Fragment, boolean z11) {
        if (z11) {
            createNewPasswordV2Fragment.m26317y5().f66935b.setError(AbstractC21890g.f65188m);
        } else {
            createNewPasswordV2Fragment.m26317y5().f66935b.m22608g();
        }
        return Unit.INSTANCE;
    }

    /* renamed from: E5 */
    public static final void m26290E5(CreateNewPasswordV2Fragment createNewPasswordV2Fragment, View view) {
        createNewPasswordV2Fragment.mo19403j5().m26338s0(createNewPasswordV2Fragment.m26317y5().f66936c.getText().toString(), createNewPasswordV2Fragment.m26317y5().f66935b.getText().toString());
        createNewPasswordV2Fragment.userCredentialsChangeAnalytics.m25992a("password");
    }

    /* renamed from: F5 */
    public static final Unit m26291F5(CreateNewPasswordV2Fragment createNewPasswordV2Fragment) {
        createNewPasswordV2Fragment.userCredentialsChangeAnalytics.mo19578b();
        return Unit.INSTANCE;
    }

    /* renamed from: G5 */
    public static final Unit m26292G5(CreateNewPasswordV2Fragment createNewPasswordV2Fragment) {
        createNewPasswordV2Fragment.userCredentialsChangeAnalytics.mo19579c();
        return Unit.INSTANCE;
    }

    /* renamed from: H5 */
    public static final boolean m26293H5(CreateNewPasswordV2Fragment createNewPasswordV2Fragment, View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() != 1) {
            return false;
        }
        createNewPasswordV2Fragment.userCredentialsChangeAnalytics.m25995f("password");
        return false;
    }

    /* renamed from: I5 */
    public static final Unit m26294I5(CreateNewPasswordV2Fragment createNewPasswordV2Fragment, List passwordValidationResult) {
        Intrinsics.checkNotNullParameter(passwordValidationResult, "passwordValidationResult");
        createNewPasswordV2Fragment.m26317y5().f66937d.setRules(passwordValidationResult);
        return Unit.INSTANCE;
    }

    /* renamed from: w5 */
    public static final Unit m26306w5(CreateNewPasswordV2Fragment createNewPasswordV2Fragment, String str) {
        C23423c c23423c = C23423c.f69808a;
        Context contextM9619r4 = createNewPasswordV2Fragment.m9619r4();
        Intrinsics.checkNotNullExpressionValue(contextM9619r4, "requireContext(...)");
        if (str == null) {
            str = createNewPasswordV2Fragment.m9539N2(AbstractC20861f.f61763a);
            Intrinsics.checkNotNullExpressionValue(str, "getString(...)");
        }
        C23423c.m74134f(c23423c, contextM9619r4, str, false, 4, null);
        return Unit.INSTANCE;
    }

    /* renamed from: x5 */
    public static final Unit m26307x5(CreateNewPasswordV2Fragment createNewPasswordV2Fragment, Function1 command) {
        Intrinsics.checkNotNullParameter(command, "command");
        command.invoke(createNewPasswordV2Fragment.m26318z5());
        return Unit.INSTANCE;
    }

    @Override // com.aliexpress.aer.core.analytics.AbstractC4830u
    /* renamed from: A5, reason: merged with bridge method [inline-methods] */
    public CreateNewPasswordV2ViewModel mo19403j5() {
        CreateNewPasswordV2ViewModel createNewPasswordV2ViewModel = this.viewModel;
        if (createNewPasswordV2ViewModel != null) {
            return createNewPasswordV2ViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        return null;
    }

    @Override // com.aliexpress.aer.login.p077ui.tools.p079ui.createNewPassword.InterfaceC6903s
    /* renamed from: F0 */
    public boolean mo26309F0() {
        return ((Boolean) this.isPasswordDoNotMatchErrorVisible.getValue(this, f21766Q0[3])).booleanValue();
    }

    /* renamed from: J5 */
    public void m26310J5(CreateNewPasswordV2ViewModel createNewPasswordV2ViewModel) {
        Intrinsics.checkNotNullParameter(createNewPasswordV2ViewModel, "<set-?>");
        this.viewModel = createNewPasswordV2ViewModel;
    }

    @Override // com.aliexpress.aer.login.p077ui.tools.p079ui.createNewPassword.InterfaceC6903s
    /* renamed from: K1 */
    public void mo26311K1(boolean z11) {
        this.isPasswordDoNotMatchErrorVisible.setValue(this, f21766Q0[3], Boolean.valueOf(z11));
    }

    @Override // com.aliexpress.aer.core.analytics.AbstractC4830u, androidx.fragment.app.Fragment
    /* renamed from: M3 */
    public void mo9538M3(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.mo9538M3(view, savedInstanceState);
        Bundle bundleM9588h2 = m9588h2();
        CreateNewPasswordConfig createNewPasswordConfig = bundleM9588h2 != null ? (CreateNewPasswordConfig) bundleM9588h2.getParcelable("config") : null;
        Intrinsics.checkNotNull(createNewPasswordConfig, "null cannot be cast to non-null type com.aliexpress.aer.login.ui.tools.ui.createNewPassword.CreateNewPasswordConfig");
        m26310J5((CreateNewPasswordV2ViewModel) new C2169q0(this, createNewPasswordConfig.getViewModelFactory()).m10405a(CreateNewPasswordV2ViewModel.class));
        mo19403j5().m26335p0(createNewPasswordConfig.getViewModelConfig());
        m26317y5().f66941h.m22444g(new Function0() { // from class: com.aliexpress.aer.login.ui.tools.ui.createNewPassword.i
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CreateNewPasswordV2Fragment.m26291F5(this.f21860a);
            }
        });
        m26317y5().f66941h.m22445h(new Function0() { // from class: com.aliexpress.aer.login.ui.tools.ui.createNewPassword.j
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CreateNewPasswordV2Fragment.m26292G5(this.f21861a);
            }
        });
        m26317y5().f66936c.getEditText().setOnTouchListener(new View.OnTouchListener() { // from class: com.aliexpress.aer.login.ui.tools.ui.createNewPassword.k
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                return CreateNewPasswordV2Fragment.m26293H5(this.f21862a, view2, motionEvent);
            }
        });
        m26317y5().f66936c.getEditText().addTextChangedListener(new C6861c());
        m26317y5().f66935b.getEditText().addTextChangedListener(new C6862d());
        m26317y5().f66939f.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.login.ui.tools.ui.createNewPassword.l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                CreateNewPasswordV2Fragment.m26290E5(this.f21863a, view2);
            }
        });
    }

    @Override // com.aliexpress.aer.core.analytics.AbstractC4774e
    /* renamed from: R4, reason: from getter */
    public C4777h getAnalytics() {
        return this.analytics;
    }

    @Override // com.aliexpress.aer.login.p077ui.tools.p079ui.createNewPassword.InterfaceC6903s
    /* renamed from: b, reason: from getter */
    public Function1 getDisplayToastError() {
        return this.displayToastError;
    }

    @Override // com.aliexpress.aer.login.p077ui.tools.p079ui.createNewPassword.InterfaceC6903s
    /* renamed from: b0 */
    public void mo26313b0(List list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.passwordValidationResult.setValue(this, f21766Q0[5], list);
    }

    @Override // com.aliexpress.aer.login.p077ui.tools.p079ui.createNewPassword.InterfaceC6903s
    /* renamed from: f1 */
    public void mo26314f1(boolean z11) {
        this.isButtonEnabled.setValue(this, f21766Q0[4], Boolean.valueOf(z11));
    }

    @Override // com.aliexpress.aer.core.utils.summer.InterfaceC5310h
    public Function1 getExecuteNavigation() {
        return this.executeNavigation;
    }

    @Override // com.aliexpress.aer.login.p077ui.tools.p079ui.createNewPassword.InterfaceC6903s
    /* renamed from: o1 */
    public List mo26315o1() {
        return (List) this.passwordValidationResult.getValue(this, f21766Q0[5]);
    }

    @Override // com.aliexpress.aer.core.analytics.AbstractC4774e, androidx.fragment.app.Fragment
    /* renamed from: o3 */
    public void mo791o3(Bundle savedInstanceState) {
        super.mo791o3(savedInstanceState);
        m9613p4().mo1132N0().m1172i(this, new C6860b());
    }

    @Override // com.aliexpress.aer.core.utils.summer.InterfaceC5308f
    /* renamed from: p */
    public boolean mo19547p() {
        return ((Boolean) this.isLoading.getValue(this, f21766Q0[2])).booleanValue();
    }

    @Override // com.aliexpress.aer.login.p077ui.tools.p079ui.createNewPassword.InterfaceC6903s
    /* renamed from: p1 */
    public boolean mo26316p1() {
        return ((Boolean) this.isButtonEnabled.getValue(this, f21766Q0[4])).booleanValue();
    }

    @Override // com.aliexpress.aer.core.utils.summer.InterfaceC5308f
    public void setLoading(boolean z11) {
        this.isLoading.setValue(this, f21766Q0[2], Boolean.valueOf(z11));
    }

    /* renamed from: y5 */
    public final C22523e m26317y5() {
        return (C22523e) this.binding.getValue(this, f21766Q0[0]);
    }

    /* renamed from: z5 */
    public final InterfaceC3415d m26318z5() {
        return (InterfaceC3415d) this.navigator.getValue(this, f21766Q0[1]);
    }
}
