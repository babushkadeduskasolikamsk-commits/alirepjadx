package com.aliexpress.aer.notifications.settings.platform.presentation.p081ui;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.View;
import android.widget.ProgressBar;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.app.NotificationManagerCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.view.AbstractC2180w;
import androidx.view.C2169q0;
import androidx.view.C2177u0;
import androidx.view.InterfaceC2164o;
import androidx.view.InterfaceC2178v;
import androidx.view.InterfaceC2179v0;
import by.kirich1409.viewbindingdelegate.AbstractC3468e;
import by.kirich1409.viewbindingdelegate.InterfaceC3469f;
import com.aliexpress.aer.core.analytics.AbstractC4774e;
import com.aliexpress.aer.core.analytics.C4777h;
import com.aliexpress.aer.core.localization.tools.C4886a;
import com.aliexpress.aer.core.utils.C5295g;
import com.aliexpress.aer.kernel.design.errorviews.ErrorScreenView;
import com.aliexpress.aer.notifications.settings.platform.data.repository.InterfaceC7157a;
import com.aliexpress.aer.notifications.settings.platform.presentation.model.NotificationSettingsItem;
import com.aliexpress.aer.notifications.settings.platform.presentation.model.SettingToggle;
import com.aliexpress.aer.notifications.settings.platform.presentation.viewmodel.C7179a;
import com.aliexpress.aer.notifications.settings.platform.presentation.viewmodel.NotificationSettingsViewModel;
import com.google.android.material.appbar.AppBarLayout;
import com.p125uc.webview.export.internal.interfaces.IWaStat;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import kotlinx.coroutines.AbstractC18431j;
import mm.AbstractC19196c;
import mm.AbstractC19197d;
import om.C19835e;
import org.jetbrains.annotations.NotNull;
import p434nm.C19484b;
import p483p3.AbstractC20042a;
import p546r7.AbstractC20679a;
import p560rm.AbstractC20851c;
import p649uj.AbstractC22255g;
import p754xq.C23030d;
import p818zj.C23423c;
import sm.C21578b;
import sm.C21579c;

@Metadata(m57990d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0000\u0018\u0000 ?2\u00020\u0001:\u0001@B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\u0003J\u000f\u0010\u000e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u0003J\u000f\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u0003J\u0017\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001a\u0010\u0003J\u000f\u0010\u001b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001b\u0010\u0003J\u001f\u0010\u001f\u001a\u00020\u00062\u000e\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001cH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0019\u0010#\u001a\u00020\u00062\b\u0010\"\u001a\u0004\u0018\u00010!H\u0002¢\u0006\u0004\b#\u0010$R\u001b\u0010*\u001a\u00020%8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u001a\u00100\u001a\u00020+8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u001c\u00105\u001a\u0004\u0018\u00010!8\u0014X\u0094\u0004¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u001b\u0010;\u001a\u0002068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:R\u0016\u0010>\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=¨\u0006A"}, m57991d2 = {"Lcom/aliexpress/aer/notifications/settings/platform/presentation/ui/NotificationSettingsFragment;", "Lcom/aliexpress/aer/core/analytics/e;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "o3", "(Landroid/os/Bundle;)V", "Landroid/view/View;", "view", "M3", "(Landroid/view/View;Landroid/os/Bundle;)V", "I3", "C5", "", "q5", "()Z", "v5", "Lrm/c$a;", IWaStat.KEY_VERIFY_RESULT, "t5", "(Lrm/c$a;)V", "Lrm/c$b;", "u5", "(Lrm/c$b;)V", "w5", "y5", "", "Lcom/aliexpress/aer/notifications/settings/platform/presentation/model/NotificationSettingsItem;", "items", "A5", "(Ljava/util/List;)V", "", "message", "z5", "(Ljava/lang/String;)V", "Lnm/b;", "A0", "Lby/kirich1409/viewbindingdelegate/f;", "r5", "()Lnm/b;", "binding", "Lcom/aliexpress/aer/core/analytics/h;", "B0", "Lcom/aliexpress/aer/core/analytics/h;", "R4", "()Lcom/aliexpress/aer/core/analytics/h;", "analytics", "C0", "Ljava/lang/String;", "U4", "()Ljava/lang/String;", "localTrackerPageName", "Lcom/aliexpress/aer/notifications/settings/platform/presentation/viewmodel/NotificationSettingsViewModel;", "D0", "Lkotlin/Lazy;", "s5", "()Lcom/aliexpress/aer/notifications/settings/platform/presentation/viewmodel/NotificationSettingsViewModel;", "viewModel", "E0", "Z", "shouldShowInformer", "F0", "a", "settings_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nNotificationSettingsFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NotificationSettingsFragment.kt\ncom/aliexpress/aer/notifications/settings/platform/presentation/ui/NotificationSettingsFragment\n+ 2 FragmentViewBindings.kt\nby/kirich1409/viewbindingdelegate/FragmentViewBindings\n+ 3 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 4 View.kt\nandroidx/core/view/ViewKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,265:1\n68#2,3:266\n106#3,15:269\n304#4,2:284\n304#4,2:286\n262#4,2:289\n1#5:288\n*S KotlinDebug\n*F\n+ 1 NotificationSettingsFragment.kt\ncom/aliexpress/aer/notifications/settings/platform/presentation/ui/NotificationSettingsFragment\n*L\n43#1:266,3\n48#1:269,15\n179#1:284,2\n185#1:286,2\n240#1:289,2\n*E\n"})
/* loaded from: classes4.dex */
public final class NotificationSettingsFragment extends AbstractC4774e {

    /* renamed from: A0, reason: from kotlin metadata */
    public final InterfaceC3469f binding;

    /* renamed from: B0, reason: from kotlin metadata */
    public final C4777h analytics;

    /* renamed from: C0, reason: from kotlin metadata */
    public final String localTrackerPageName;

    /* renamed from: D0, reason: from kotlin metadata */
    public final Lazy viewModel;

    /* renamed from: E0, reason: from kotlin metadata */
    public boolean shouldShowInformer;

    /* renamed from: G0 */
    public static final /* synthetic */ KProperty[] f22543G0 = {Reflection.property1(new PropertyReference1Impl(NotificationSettingsFragment.class, "binding", "getBinding()Lcom/aliexpress/aer/notifications/settings/databinding/FragmentNotificationSettingsBinding;", 0))};

    /* renamed from: F0, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: com.aliexpress.aer.notifications.settings.platform.presentation.ui.NotificationSettingsFragment$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final NotificationSettingsFragment m27349a(String str) {
            NotificationSettingsFragment notificationSettingsFragment = new NotificationSettingsFragment();
            if (str != null && str.length() != 0) {
                Bundle bundle = new Bundle();
                bundle.putString("notificationCode", str);
                notificationSettingsFragment.m9642z4(bundle);
            }
            return notificationSettingsFragment;
        }

        public Companion() {
        }
    }

    /* renamed from: com.aliexpress.aer.notifications.settings.platform.presentation.ui.NotificationSettingsFragment$b */
    public static final class C7165b implements AppBarLayout.InterfaceC10784e {

        /* renamed from: a */
        public boolean f22549a;

        /* renamed from: b */
        public int f22550b = -1;

        /* renamed from: c */
        public final /* synthetic */ C19484b f22551c;

        /* renamed from: d */
        public final /* synthetic */ NotificationSettingsFragment f22552d;

        public C7165b(C19484b c19484b, NotificationSettingsFragment notificationSettingsFragment) {
            this.f22551c = c19484b;
            this.f22552d = notificationSettingsFragment;
        }

        @Override // com.google.android.material.appbar.AppBarLayout.InterfaceC10781b
        /* renamed from: a */
        public void mo27350a(AppBarLayout appBarLayout, int i11) {
            Intrinsics.checkNotNullParameter(appBarLayout, "appBarLayout");
            if (this.f22550b == -1) {
                this.f22550b = appBarLayout.getTotalScrollRange();
            }
            if (this.f22550b + i11 == 0) {
                this.f22551c.f57134c.setTitle(this.f22552d.m9520G2().getString(AbstractC19197d.f56003b));
                this.f22549a = true;
            } else if (this.f22549a) {
                this.f22551c.f57134c.setTitle("");
                this.f22549a = false;
            }
        }
    }

    public NotificationSettingsFragment() {
        super(AbstractC19196c.f55998b);
        this.binding = AbstractC3468e.m15365a(this, new Function1<NotificationSettingsFragment, C19484b>() { // from class: com.aliexpress.aer.notifications.settings.platform.presentation.ui.NotificationSettingsFragment$special$$inlined$viewBindingFragment$default$1
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final C19484b invoke(@NotNull NotificationSettingsFragment fragment) {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                return C19484b.m62438a(fragment.m9628u4());
            }
        });
        this.analytics = new C4777h("");
        this.localTrackerPageName = "";
        Function0 function0 = new Function0() { // from class: com.aliexpress.aer.notifications.settings.platform.presentation.ui.e
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return NotificationSettingsFragment.m27328D5(this.f22557a);
            }
        };
        final Function0<Fragment> function02 = new Function0<Fragment>() { // from class: com.aliexpress.aer.notifications.settings.platform.presentation.ui.NotificationSettingsFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Fragment invoke() {
                return this;
            }
        };
        final Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<InterfaceC2179v0>() { // from class: com.aliexpress.aer.notifications.settings.platform.presentation.ui.NotificationSettingsFragment$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final InterfaceC2179v0 invoke() {
                return (InterfaceC2179v0) function02.invoke();
            }
        });
        final Function0 function03 = null;
        this.viewModel = FragmentViewModelLazyKt.m9859c(this, Reflection.getOrCreateKotlinClass(NotificationSettingsViewModel.class), new Function0<C2177u0>() { // from class: com.aliexpress.aer.notifications.settings.platform.presentation.ui.NotificationSettingsFragment$special$$inlined$viewModels$default$3
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C2177u0 invoke() {
                return FragmentViewModelLazyKt.m9861e(lazy).mo1134W();
            }
        }, new Function0<AbstractC20042a>() { // from class: com.aliexpress.aer.notifications.settings.platform.presentation.ui.NotificationSettingsFragment$special$$inlined$viewModels$default$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final AbstractC20042a invoke() {
                AbstractC20042a abstractC20042a;
                Function0 function04 = function03;
                if (function04 != null && (abstractC20042a = (AbstractC20042a) function04.invoke()) != null) {
                    return abstractC20042a;
                }
                InterfaceC2179v0 interfaceC2179v0M9861e = FragmentViewModelLazyKt.m9861e(lazy);
                InterfaceC2164o interfaceC2164o = interfaceC2179v0M9861e instanceof InterfaceC2164o ? (InterfaceC2164o) interfaceC2179v0M9861e : null;
                return interfaceC2164o != null ? interfaceC2164o.mo1137c1() : AbstractC20042a.a.f58777b;
            }
        }, function0);
        this.shouldShowInformer = true;
    }

    /* renamed from: B5 */
    public static final void m27327B5(NotificationSettingsFragment notificationSettingsFragment, View view) {
        notificationSettingsFragment.m27347y5();
    }

    /* renamed from: D5 */
    public static final C2169q0.b m27328D5(NotificationSettingsFragment notificationSettingsFragment) {
        InterfaceC7157a interfaceC7157aM27317a = InterfaceC7157a.f22534a.m27317a();
        String strM66168b = AbstractC20679a.m66168b(notificationSettingsFragment.m9619r4());
        Intrinsics.checkNotNullExpressionValue(strM66168b, "getUuid(...)");
        return new C7179a(interfaceC7157aM27317a, new C19835e(strM66168b), 600L);
    }

    /* renamed from: x5 */
    public static final void m27337x5(NotificationSettingsFragment notificationSettingsFragment, View view) {
        notificationSettingsFragment.m9613p4().onBackPressed();
    }

    /* renamed from: A5 */
    public final void m27338A5(List items) {
        Object next;
        String string;
        C19484b c19484bM27341r5 = m27341r5();
        RecyclerView itemsList = c19484bM27341r5.f57136e;
        Intrinsics.checkNotNullExpressionValue(itemsList, "itemsList");
        AbstractC22255g.m70904d(itemsList);
        AppCompatTextView title = c19484bM27341r5.f57139h;
        Intrinsics.checkNotNullExpressionValue(title, "title");
        AbstractC22255g.m70904d(title);
        ErrorScreenView noNetworkError = c19484bM27341r5.f57138g;
        Intrinsics.checkNotNullExpressionValue(noNetworkError, "noNetworkError");
        noNetworkError.setVisibility(8);
        ProgressBar itemsProgressBar = c19484bM27341r5.f57137f;
        Intrinsics.checkNotNullExpressionValue(itemsProgressBar, "itemsProgressBar");
        AbstractC22255g.m70901a(itemsProgressBar);
        List list = items;
        if (list == null || list.isEmpty()) {
            m27348z5("");
            return;
        }
        C21579c c21579c = new C21579c(new C21579c.a() { // from class: com.aliexpress.aer.notifications.settings.platform.presentation.ui.NotificationSettingsFragment$onSuccessGetItems$1$settingAdapter$1
            @Override // sm.C21579c.a
            /* renamed from: a */
            public void mo27353a() {
                C5295g c5295g = C5295g.f18346a;
                Context contextM9619r4 = this.f22555a.m9619r4();
                Intrinsics.checkNotNullExpressionValue(contextM9619r4, "requireContext(...)");
                c5295g.m21562a(contextM9619r4);
            }

            @Override // sm.C21579c.a
            /* renamed from: b */
            public void mo27354b(SettingToggle toggle) {
                Intrinsics.checkNotNullParameter(toggle, "toggle");
                AbstractC18431j.m59116d(AbstractC2180w.m10425a(this.f22555a), null, null, new C7169xbd296aa2(this.f22555a, toggle, null), 3, null);
            }
        }, items, this.shouldShowInformer);
        RecyclerView recyclerView = c19484bM27341r5.f57136e;
        recyclerView.setVisibility(0);
        recyclerView.setLayoutManager(new LinearLayoutManager(m9619r4()));
        recyclerView.setAdapter(c21579c);
        Context context = recyclerView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        recyclerView.m11829h(new C21578b(context));
        C23030d.m72944c(this, getPage());
        Bundle bundleM9588h2 = m9588h2();
        Integer intOrNull = (bundleM9588h2 == null || (string = bundleM9588h2.getString("notificationCode", "")) == null) ? null : StringsKt.toIntOrNull(string);
        if (intOrNull != null) {
            Iterator it = items.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                NotificationSettingsItem notificationSettingsItem = (NotificationSettingsItem) next;
                if ((notificationSettingsItem instanceof SettingToggle) && ((SettingToggle) notificationSettingsItem).getSubscriptionCode() == intOrNull.intValue()) {
                    break;
                }
            }
            SettingToggle settingToggle = next instanceof SettingToggle ? (SettingToggle) next : null;
            if (settingToggle == null || settingToggle.getIsChecked()) {
                return;
            }
            m27342s5().m27371h0(new SettingToggle(settingToggle.getTitle(), settingToggle.getDescription(), true, settingToggle.getNotificationType(), settingToggle.getSubscriptionCode()));
            InterfaceC2178v interfaceC2178vM9551T2 = m9551T2();
            Intrinsics.checkNotNullExpressionValue(interfaceC2178vM9551T2, "getViewLifecycleOwner(...)");
            AbstractC18431j.m59116d(AbstractC2180w.m10425a(interfaceC2178vM9551T2), null, null, new NotificationSettingsFragment$onSuccessGetItems$1$2(c21579c, intOrNull, null), 3, null);
        }
    }

    /* renamed from: C5 */
    public final void m27339C5() {
        C19484b c19484bM27341r5 = m27341r5();
        DisplayMetrics displayMetrics = m9520G2().getDisplayMetrics();
        Configuration configuration = m9520G2().getConfiguration();
        configuration.locale = C4886a.m20336i(C4886a.m20334a());
        m9520G2().updateConfiguration(configuration, displayMetrics);
        c19484bM27341r5.f57139h.setText(AbstractC19197d.f56003b);
    }

    @Override // com.aliexpress.aer.core.analytics.AbstractC4774e, androidx.fragment.app.Fragment
    /* renamed from: I3 */
    public void mo9527I3() {
        C19484b c19484bM27341r5 = m27341r5();
        super.mo9527I3();
        m27339C5();
        if (c19484bM27341r5.f57136e.getAdapter() == null || this.shouldShowInformer != m27340q5()) {
            return;
        }
        RecyclerView.Adapter adapter = c19484bM27341r5.f57136e.getAdapter();
        Intrinsics.checkNotNull(adapter, "null cannot be cast to non-null type com.aliexpress.aer.notifications.settings.platform.presentation.adapters.NotificationSettingsAdapter");
        C21579c c21579c = (C21579c) adapter;
        boolean z11 = !m27340q5();
        this.shouldShowInformer = z11;
        c21579c.m69220T(z11);
        c21579c.m69217Q();
        if (this.shouldShowInformer) {
            m27342s5().m27370g0();
        }
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: M3 */
    public void mo9538M3(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.mo9538M3(view, savedInstanceState);
        C19484b c19484bM27341r5 = m27341r5();
        c19484bM27341r5.f57134c.setTitle("");
        c19484bM27341r5.f57133b.m37746d(new C7165b(c19484bM27341r5, this));
        c19484bM27341r5.f57138g.getPrimaryActionButton().setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.notifications.settings.platform.presentation.ui.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                NotificationSettingsFragment.m27327B5(this.f22558a, view2);
            }
        });
        m27346w5();
        boolean zM27340q5 = m27340q5();
        this.shouldShowInformer = !zM27340q5;
        if (zM27340q5) {
            return;
        }
        m27342s5().m27370g0();
    }

    @Override // com.aliexpress.aer.core.analytics.AbstractC4774e
    /* renamed from: R4, reason: from getter */
    public C4777h getAnalytics() {
        return this.analytics;
    }

    @Override // com.aliexpress.aer.core.analytics.AbstractC4774e
    /* renamed from: U4, reason: from getter */
    public String getLocalTrackerPageName() {
        return this.localTrackerPageName;
    }

    @Override // com.aliexpress.aer.core.analytics.AbstractC4774e, androidx.fragment.app.Fragment
    /* renamed from: o3 */
    public void mo791o3(Bundle savedInstanceState) {
        super.mo791o3(savedInstanceState);
        m27347y5();
        m27345v5();
    }

    /* renamed from: q5 */
    public final boolean m27340q5() {
        return NotificationManagerCompat.m6702b(m9619r4()).m6703a();
    }

    /* renamed from: r5 */
    public final C19484b m27341r5() {
        return (C19484b) this.binding.getValue(this, f22543G0[0]);
    }

    /* renamed from: s5 */
    public final NotificationSettingsViewModel m27342s5() {
        return (NotificationSettingsViewModel) this.viewModel.getValue();
    }

    /* renamed from: t5 */
    public final void m27343t5(AbstractC20851c.a result) {
        C19484b c19484bM27341r5 = m27341r5();
        C23423c c23423c = C23423c.f69808a;
        Context contextM9619r4 = m9619r4();
        Intrinsics.checkNotNullExpressionValue(contextM9619r4, "requireContext(...)");
        C23423c.m74133e(c23423c, contextM9619r4, AbstractC19197d.f56002a, false, 4, null);
        RecyclerView.Adapter adapter = c19484bM27341r5.f57136e.getAdapter();
        Intrinsics.checkNotNull(adapter, "null cannot be cast to non-null type com.aliexpress.aer.notifications.settings.platform.presentation.adapters.NotificationSettingsAdapter");
        ((C21579c) adapter).m69218R(result.m66732a());
    }

    /* renamed from: u5 */
    public final void m27344u5(AbstractC20851c.b result) {
        m27342s5().m27369f0(result.m66734b(), result.m66733a());
    }

    /* renamed from: v5 */
    public final void m27345v5() {
        AbstractC18431j.m59116d(AbstractC2180w.m10425a(this), null, null, new NotificationSettingsFragment$initSwitchResult$1(this, null), 3, null);
    }

    /* renamed from: w5 */
    public final void m27346w5() {
        m27341r5().f57140i.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.notifications.settings.platform.presentation.ui.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NotificationSettingsFragment.m27337x5(this.f22559a, view);
            }
        });
    }

    /* renamed from: y5 */
    public final void m27347y5() {
        AbstractC2180w.m10425a(this).m10268f(new NotificationSettingsFragment$loadItems$1(this, null));
    }

    /* renamed from: z5 */
    public final void m27348z5(String message) {
        C19484b c19484bM27341r5 = m27341r5();
        if (message == null) {
            message = "Message is missed";
        }
        Log.e("NotificationSettingsFra", message);
        RecyclerView itemsList = c19484bM27341r5.f57136e;
        Intrinsics.checkNotNullExpressionValue(itemsList, "itemsList");
        AbstractC22255g.m70901a(itemsList);
        AppCompatTextView title = c19484bM27341r5.f57139h;
        Intrinsics.checkNotNullExpressionValue(title, "title");
        AbstractC22255g.m70901a(title);
        ErrorScreenView noNetworkError = c19484bM27341r5.f57138g;
        Intrinsics.checkNotNullExpressionValue(noNetworkError, "noNetworkError");
        noNetworkError.setVisibility(0);
        ProgressBar itemsProgressBar = c19484bM27341r5.f57137f;
        Intrinsics.checkNotNullExpressionValue(itemsProgressBar, "itemsProgressBar");
        AbstractC22255g.m70901a(itemsProgressBar);
        C23030d.m72944c(this, getPage());
    }
}
