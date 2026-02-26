package com.aliexpress.app.main;

import android.content.Intent;
import android.os.Bundle;
import androidx.view.C2169q0;
import androidx.view.C2177u0;
import androidx.view.InterfaceC2770e;
import androidx.view.ViewModelLazy;
import com.aliexpress.aer.core.mixer.experimental.data.datasource.C4959a;
import com.aliexpress.aer.core.navigation.C5129d;
import com.aliexpress.aer.core.navigation.presenter.InterfaceC5141d;
import com.aliexpress.aer.core.navigation.presenter.InterfaceC5175j;
import com.aliexpress.app.main.MainTabBarFragment;
import com.aliexpress.app.navigation.AbstractC7804g;
import com.aliexpress.app.navigation.NavigationLocaleActivity;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;
import p271hi.InterfaceC15141e;
import p483p3.AbstractC20042a;
import se.C21519a;
import sg.AbstractC21543j;
import sg.InterfaceC21538e;

@Metadata(m57990d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000f\u0010\u0005J\u0019\u0010\u0011\u001a\u00020\b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u0011\u0010\nR\u001a\u0010\u0017\u001a\u00020\u00128\u0016X\u0096D¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001b\u0010\u001d\u001a\u00020\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, m57991d2 = {"Lcom/aliexpress/app/main/NewMainActivity;", "Lcom/aliexpress/app/navigation/NavigationLocaleActivity;", "Lhi/e;", "", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/content/Intent;", "intent", "s2", "(Landroid/content/Intent;)V", "u2", "bundle", "v2", "", "J", "Z", "q2", "()Z", "handleOriginalIntentInActivity", "Lcom/aliexpress/aer/core/navigation/d;", "K", "Lkotlin/Lazy;", "getViewModel", "()Lcom/aliexpress/aer/core/navigation/d;", "viewModel", "-no-jdk"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nNewMainActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NewMainActivity.kt\ncom/aliexpress/app/main/NewMainActivity\n+ 2 ActivityViewModelLazy.kt\nandroidx/activity/ActivityViewModelLazyKt\n*L\n1#1,58:1\n75#2,13:59\n*S KotlinDebug\n*F\n+ 1 NewMainActivity.kt\ncom/aliexpress/app/main/NewMainActivity\n*L\n22#1:59,13\n*E\n"})
/* loaded from: classes.dex */
public final class NewMainActivity extends NavigationLocaleActivity implements InterfaceC15141e {

    /* renamed from: J, reason: from kotlin metadata */
    public final boolean handleOriginalIntentInActivity;

    /* renamed from: K, reason: from kotlin metadata */
    public final Lazy viewModel;

    public NewMainActivity() {
        super(0, 1, null);
        Function0<C2169q0.b> function0 = new Function0<C2169q0.b>() { // from class: com.aliexpress.app.main.NewMainActivity$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C2169q0.b invoke() {
                C2169q0.b defaultViewModelProviderFactory = this.mo1136b1();
                Intrinsics.checkNotNullExpressionValue(defaultViewModelProviderFactory, "defaultViewModelProviderFactory");
                return defaultViewModelProviderFactory;
            }
        };
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(C5129d.class);
        Function0<C2177u0> function02 = new Function0<C2177u0>() { // from class: com.aliexpress.app.main.NewMainActivity$special$$inlined$viewModels$default$2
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
        this.viewModel = new ViewModelLazy(orCreateKotlinClass, function02, function0, new Function0<AbstractC20042a>() { // from class: com.aliexpress.app.main.NewMainActivity$special$$inlined$viewModels$default$3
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
    }

    @Override // com.aliexpress.app.navigation.NavigationLocaleActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        m29307v2(savedInstanceState);
        if (savedInstanceState == null) {
            m29306u2();
        }
    }

    @Override // com.aliexpress.app.navigation.NavigationLocaleActivity
    /* renamed from: q2, reason: from getter */
    public boolean getHandleOriginalIntentInActivity() {
        return this.handleOriginalIntentInActivity;
    }

    @Override // com.aliexpress.app.navigation.NavigationLocaleActivity
    /* renamed from: s2 */
    public void mo29305s2(Intent intent) {
        InterfaceC5141d interfaceC5141dMo20627C0;
        Intrinsics.checkNotNullParameter(intent, "intent");
        InterfaceC2770e interfaceC2770eMo21001j = mo20627C0().mo21001j();
        InterfaceC5175j interfaceC5175j = interfaceC2770eMo21001j instanceof InterfaceC5175j ? (InterfaceC5175j) interfaceC2770eMo21001j : null;
        if (interfaceC5175j == null || (interfaceC5141dMo20627C0 = interfaceC5175j.mo20627C0()) == null) {
            interfaceC5141dMo20627C0 = mo20627C0();
        }
        AbstractC7804g.m29388a(AbstractC21543j.m69151a(InterfaceC21538e.f63829a, interfaceC5141dMo20627C0), intent);
    }

    /* renamed from: u2 */
    public final void m29306u2() {
        InterfaceC5141d interfaceC5141dMo20627C0 = mo20627C0();
        MainTabBarFragment.Companion companion = MainTabBarFragment.INSTANCE;
        Intent intent = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
        InterfaceC5141d.b.m21010d(interfaceC5141dMo20627C0, companion.m29301c(intent), "MainTabBarFragment", null, 4, null);
    }

    /* renamed from: v2 */
    public final void m29307v2(Bundle bundle) {
        if (bundle != null) {
            return;
        }
        C21519a.f63778d.m69064c();
        C4959a.f17548d.m69064c();
    }
}
