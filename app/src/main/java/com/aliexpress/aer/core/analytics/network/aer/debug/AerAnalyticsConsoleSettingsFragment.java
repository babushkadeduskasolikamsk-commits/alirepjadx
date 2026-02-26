package com.aliexpress.aer.core.analytics.network.aer.debug;

import af.C0205a;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.Switch;
import android.widget.TextView;
import androidx.core.os.AbstractC1586d;
import androidx.fragment.app.Fragment;
import androidx.view.AbstractC2180w;
import by.kirich1409.viewbindingdelegate.AbstractC3468e;
import by.kirich1409.viewbindingdelegate.InterfaceC3469f;
import com.aliexpress.aer.core.analytics.aer.AnalyticsCounter;
import com.taobao.accs.common.Constants;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.AbstractC18431j;
import kotlinx.coroutines.InterfaceC18512v1;
import org.jetbrains.annotations.NotNull;
import p707we.AbstractC22738b;

@Metadata(m57990d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0018\b\u0000\u0018\u0000 >2\u00020\u0001:\u0001?B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\u0003R\u001b\u0010\u0013\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R+\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00148B@BX\u0082\u008e\u0002¢\u0006\u0012\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019*\u0004\b\u001a\u0010\u001bR+\u0010 \u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00148B@BX\u0082\u008e\u0002¢\u0006\u0012\u001a\u0004\b\u001d\u0010\u0017\"\u0004\b\u001e\u0010\u0019*\u0004\b\u001f\u0010\u001bR+\u0010'\u001a\u00020!2\u0006\u0010\u0015\u001a\u00020!8B@BX\u0082\u008e\u0002¢\u0006\u0012\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%*\u0004\b&\u0010\u001bR\u001b\u0010,\u001a\u00020(8BX\u0082\u0084\u0002¢\u0006\f\u001a\u0004\b)\u0010**\u0004\b+\u0010\u001bR+\u00101\u001a\u00020(2\u0006\u0010\u0015\u001a\u00020(8B@BX\u0082\u008e\u0002¢\u0006\u0012\u001a\u0004\b-\u0010*\"\u0004\b.\u0010/*\u0004\b0\u0010\u001bR+\u00105\u001a\u00020(2\u0006\u0010\u0015\u001a\u00020(8B@BX\u0082\u008e\u0002¢\u0006\u0012\u001a\u0004\b2\u0010*\"\u0004\b3\u0010/*\u0004\b4\u0010\u001bR+\u00109\u001a\u00020!2\u0006\u0010\u0015\u001a\u00020!8B@BX\u0082\u008e\u0002¢\u0006\u0012\u001a\u0004\b6\u0010#\"\u0004\b7\u0010%*\u0004\b8\u0010\u001bR+\u0010=\u001a\u00020!2\u0006\u0010\u0015\u001a\u00020!8B@BX\u0082\u008e\u0002¢\u0006\u0012\u001a\u0004\b:\u0010#\"\u0004\b;\u0010%*\u0004\b<\u0010\u001b¨\u0006@"}, m57991d2 = {"Lcom/aliexpress/aer/core/analytics/network/aer/debug/AerAnalyticsConsoleSettingsFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "o3", "(Landroid/os/Bundle;)V", "Landroid/view/View;", "view", "M3", "(Landroid/view/View;Landroid/os/Bundle;)V", "T4", "Laf/a;", "t0", "Lby/kirich1409/viewbindingdelegate/f;", "U4", "()Laf/a;", "binding", "", "<set-?>", "X4", "()Ljava/lang/String;", "k5", "(Ljava/lang/String;)V", "getConsoleHost$delegate", "(Lcom/aliexpress/aer/core/analytics/network/aer/debug/AerAnalyticsConsoleSettingsFragment;)Ljava/lang/Object;", "consoleHost", "Y4", "l5", "getConsoleId$delegate", "consoleId", "", "a5", "()Z", "m5", "(Z)V", "getEnableAnalyticsCounter$delegate", "enableAnalyticsCounter", "", "Z4", "()I", "getDuplicatesCount$delegate", "duplicatesCount", "b5", "setEventTrackedCount", "(I)V", "getEventTrackedCount$delegate", "eventTrackedCount", "c5", "setSentEventsCount", "getSentEventsCount$delegate", "sentEventsCount", "W4", "j5", "getConsoleEnabledOnStart$delegate", "consoleEnabledOnStart", "V4", "i5", "getConsoleEnabled$delegate", "consoleEnabled", "u0", "a", "network_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nAerAnalyticsConsoleSettingsFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AerAnalyticsConsoleSettingsFragment.kt\ncom/aliexpress/aer/core/analytics/network/aer/debug/AerAnalyticsConsoleSettingsFragment\n+ 2 FragmentViewBindings.kt\nby/kirich1409/viewbindingdelegate/FragmentViewBindings\n+ 3 TextView.kt\nandroidx/core/widget/TextViewKt\n+ 4 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,149:1\n68#2,3:150\n65#3,16:153\n93#3,3:169\n65#3,16:172\n93#3,3:188\n262#4,2:191\n262#4,2:193\n262#4,2:195\n262#4,2:197\n*S KotlinDebug\n*F\n+ 1 AerAnalyticsConsoleSettingsFragment.kt\ncom/aliexpress/aer/core/analytics/network/aer/debug/AerAnalyticsConsoleSettingsFragment\n*L\n26#1:150,3\n52#1:153,16\n52#1:169,3\n78#1:172,16\n78#1:188,3\n106#1:191,2\n120#1:193,2\n112#1:195,2\n116#1:197,2\n*E\n"})
/* loaded from: classes4.dex */
public final class AerAnalyticsConsoleSettingsFragment extends Fragment {

    /* renamed from: t0, reason: from kotlin metadata */
    public final InterfaceC3469f binding;

    /* renamed from: v0 */
    public static final /* synthetic */ KProperty[] f17203v0 = {Reflection.property1(new PropertyReference1Impl(AerAnalyticsConsoleSettingsFragment.class, "binding", "getBinding()Lcom/aliexpress/aer/core/analytics/network/databinding/FragmentAerAnalyticsConsoleSettingsBinding;", 0))};

    /* renamed from: u0, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: com.aliexpress.aer.core.analytics.network.aer.debug.AerAnalyticsConsoleSettingsFragment$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final AerAnalyticsConsoleSettingsFragment m20036a(String str, String str2) {
            AerAnalyticsConsoleSettingsFragment aerAnalyticsConsoleSettingsFragment = new AerAnalyticsConsoleSettingsFragment();
            aerAnalyticsConsoleSettingsFragment.m9642z4(AbstractC1586d.m7068b(TuplesKt.m57998to(Constants.KEY_HOST, str), TuplesKt.m57998to("consoleId", str2)));
            return aerAnalyticsConsoleSettingsFragment;
        }

        public Companion() {
        }
    }

    /* renamed from: com.aliexpress.aer.core.analytics.network.aer.debug.AerAnalyticsConsoleSettingsFragment$b */
    public static final class C4789b implements TextWatcher {

        /* renamed from: a */
        public final /* synthetic */ Ref.ObjectRef f17205a;

        /* renamed from: b */
        public final /* synthetic */ AerAnalyticsConsoleSettingsFragment f17206b;

        public C4789b(Ref.ObjectRef objectRef, AerAnalyticsConsoleSettingsFragment aerAnalyticsConsoleSettingsFragment) {
            this.f17205a = objectRef;
            this.f17206b = aerAnalyticsConsoleSettingsFragment;
        }

        /* JADX WARN: Type inference failed for: r10v1, types: [T, kotlinx.coroutines.v1] */
        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            InterfaceC18512v1 interfaceC18512v1 = (InterfaceC18512v1) this.f17205a.element;
            if (interfaceC18512v1 != null) {
                InterfaceC18512v1.a.m59396a(interfaceC18512v1, null, 1, null);
            }
            this.f17205a.element = AbstractC18431j.m59116d(AbstractC2180w.m10425a(this.f17206b), null, null, new AerAnalyticsConsoleSettingsFragment$onViewCreated$1$1$1(this.f17206b, editable, null), 3, null);
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }
    }

    /* renamed from: com.aliexpress.aer.core.analytics.network.aer.debug.AerAnalyticsConsoleSettingsFragment$c */
    public static final class C4790c implements TextWatcher {

        /* renamed from: a */
        public final /* synthetic */ Ref.ObjectRef f17207a;

        /* renamed from: b */
        public final /* synthetic */ AerAnalyticsConsoleSettingsFragment f17208b;

        public C4790c(Ref.ObjectRef objectRef, AerAnalyticsConsoleSettingsFragment aerAnalyticsConsoleSettingsFragment) {
            this.f17207a = objectRef;
            this.f17208b = aerAnalyticsConsoleSettingsFragment;
        }

        /* JADX WARN: Type inference failed for: r10v1, types: [T, kotlinx.coroutines.v1] */
        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            InterfaceC18512v1 interfaceC18512v1 = (InterfaceC18512v1) this.f17207a.element;
            if (interfaceC18512v1 != null) {
                InterfaceC18512v1.a.m59396a(interfaceC18512v1, null, 1, null);
            }
            this.f17207a.element = AbstractC18431j.m59116d(AbstractC2180w.m10425a(this.f17208b), null, null, new AerAnalyticsConsoleSettingsFragment$onViewCreated$4$1$1(this.f17208b, editable, null), 3, null);
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }
    }

    public AerAnalyticsConsoleSettingsFragment() {
        super(AbstractC22738b.f67580c);
        this.binding = AbstractC3468e.m15365a(this, new Function1<AerAnalyticsConsoleSettingsFragment, C0205a>() { // from class: com.aliexpress.aer.core.analytics.network.aer.debug.AerAnalyticsConsoleSettingsFragment$special$$inlined$viewBindingFragment$default$1
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final C0205a invoke(@NotNull AerAnalyticsConsoleSettingsFragment fragment) {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                return C0205a.m674a(fragment.m9628u4());
            }
        });
        AerAnalyticsConsoleSender aerAnalyticsConsoleSender = AerAnalyticsConsoleSender.f17184a;
        AnalyticsCounter analyticsCounter = AnalyticsCounter.f16998a;
    }

    /* renamed from: d5 */
    public static final void m20016d5(AerAnalyticsConsoleSettingsFragment aerAnalyticsConsoleSettingsFragment, CompoundButton compoundButton, boolean z11) {
        aerAnalyticsConsoleSettingsFragment.m20035m5(z11);
        TextView analyticsCounterResult = aerAnalyticsConsoleSettingsFragment.m20022U4().f483b;
        Intrinsics.checkNotNullExpressionValue(analyticsCounterResult, "analyticsCounterResult");
        analyticsCounterResult.setVisibility(z11 ? 0 : 8);
        aerAnalyticsConsoleSettingsFragment.m20022U4().f483b.setText("All event tracked count is " + aerAnalyticsConsoleSettingsFragment.m20029b5() + "\nTracker event sent count is " + aerAnalyticsConsoleSettingsFragment.m20030c5());
        TextView analyticsDuplicatesCount = aerAnalyticsConsoleSettingsFragment.m20022U4().f484c;
        Intrinsics.checkNotNullExpressionValue(analyticsDuplicatesCount, "analyticsDuplicatesCount");
        analyticsDuplicatesCount.setVisibility(z11 ? 0 : 8);
        aerAnalyticsConsoleSettingsFragment.m20022U4().f484c.setText("Duplicates count = " + aerAnalyticsConsoleSettingsFragment.m20027Z4());
    }

    /* renamed from: e5 */
    public static final void m20017e5(AerAnalyticsConsoleSettingsFragment aerAnalyticsConsoleSettingsFragment, View view) {
        aerAnalyticsConsoleSettingsFragment.m20022U4().f488g.setText("127.0.0.1");
    }

    /* renamed from: f5 */
    public static final void m20018f5(AerAnalyticsConsoleSettingsFragment aerAnalyticsConsoleSettingsFragment, View view) {
        aerAnalyticsConsoleSettingsFragment.m20022U4().f488g.setText("https://mobile-analyticsconsoleservice-master.dev.aliexpress.ru");
    }

    /* renamed from: g5 */
    public static final void m20019g5(AerAnalyticsConsoleSettingsFragment aerAnalyticsConsoleSettingsFragment, CompoundButton compoundButton, boolean z11) {
        aerAnalyticsConsoleSettingsFragment.m20031i5(z11);
    }

    /* renamed from: h5 */
    public static final void m20020h5(AerAnalyticsConsoleSettingsFragment aerAnalyticsConsoleSettingsFragment, CompoundButton compoundButton, boolean z11) {
        aerAnalyticsConsoleSettingsFragment.m20032j5(z11);
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: M3 */
    public void mo9538M3(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        EditText editText = m20022U4().f488g;
        editText.setText(m20025X4());
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Intrinsics.checkNotNull(editText);
        editText.addTextChangedListener(new C4789b(objectRef, this));
        m20022U4().f490i.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.core.analytics.network.aer.debug.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                AerAnalyticsConsoleSettingsFragment.m20017e5(this.f17211a, view2);
            }
        });
        m20022U4().f485d.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.core.analytics.network.aer.debug.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                AerAnalyticsConsoleSettingsFragment.m20018f5(this.f17212a, view2);
            }
        });
        EditText editText2 = m20022U4().f489h;
        editText2.setText(m20026Y4());
        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        Intrinsics.checkNotNull(editText2);
        editText2.addTextChangedListener(new C4790c(objectRef2, this));
        Switch r72 = m20022U4().f487f;
        r72.setChecked(m20023V4());
        r72.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.aliexpress.aer.core.analytics.network.aer.debug.h
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
                AerAnalyticsConsoleSettingsFragment.m20019g5(this.f17213a, compoundButton, z11);
            }
        });
        Switch r73 = m20022U4().f486e;
        r73.setChecked(m20024W4());
        r73.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.aliexpress.aer.core.analytics.network.aer.debug.i
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
                AerAnalyticsConsoleSettingsFragment.m20020h5(this.f17214a, compoundButton, z11);
            }
        });
        Switch r74 = m20022U4().f491j;
        r74.setChecked(m20028a5());
        TextView analyticsCounterResult = m20022U4().f483b;
        Intrinsics.checkNotNullExpressionValue(analyticsCounterResult, "analyticsCounterResult");
        analyticsCounterResult.setVisibility(m20028a5() ? 0 : 8);
        m20022U4().f483b.setText("All event tracked count is " + m20029b5() + "\nTracker event sent count is " + m20030c5());
        r74.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.aliexpress.aer.core.analytics.network.aer.debug.j
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
                AerAnalyticsConsoleSettingsFragment.m20016d5(this.f17215a, compoundButton, z11);
            }
        });
        TextView analyticsDuplicatesCount = m20022U4().f484c;
        Intrinsics.checkNotNullExpressionValue(analyticsDuplicatesCount, "analyticsDuplicatesCount");
        analyticsDuplicatesCount.setVisibility(m20028a5() ? 0 : 8);
        m20022U4().f484c.setText("Duplicates count = " + m20027Z4());
    }

    /* renamed from: T4 */
    public final void m20021T4() {
        String string;
        String string2;
        Bundle bundleM9588h2 = m9588h2();
        if (bundleM9588h2 == null || (string = bundleM9588h2.getString(Constants.KEY_HOST)) == null) {
            return;
        }
        m20031i5(true);
        m20033k5(string);
        Bundle bundleM9588h22 = m9588h2();
        if (bundleM9588h22 == null || (string2 = bundleM9588h22.getString("consoleId")) == null) {
            return;
        }
        m20034l5(string2);
    }

    /* renamed from: U4 */
    public final C0205a m20022U4() {
        return (C0205a) this.binding.getValue(this, f17203v0[0]);
    }

    /* renamed from: V4 */
    public final boolean m20023V4() {
        return AerAnalyticsConsoleSender.f17184a.isEnabled();
    }

    /* renamed from: W4 */
    public final boolean m20024W4() {
        return AerAnalyticsConsoleSender.f17184a.m19991l();
    }

    /* renamed from: X4 */
    public final String m20025X4() {
        return AerAnalyticsConsoleSender.f17184a.mo19989b();
    }

    /* renamed from: Y4 */
    public final String m20026Y4() {
        return AerAnalyticsConsoleSender.f17184a.mo19988a();
    }

    /* renamed from: Z4 */
    public final int m20027Z4() {
        return AnalyticsCounter.f16998a.m19691b();
    }

    /* renamed from: a5 */
    public final boolean m20028a5() {
        return AnalyticsCounter.f16998a.m19695f();
    }

    /* renamed from: b5 */
    public final int m20029b5() {
        return AnalyticsCounter.f16998a.m19692c();
    }

    /* renamed from: c5 */
    public final int m20030c5() {
        return AnalyticsCounter.f16998a.m19690a();
    }

    /* renamed from: i5 */
    public final void m20031i5(boolean z11) {
        AerAnalyticsConsoleSender.f17184a.m19996s(z11);
    }

    /* renamed from: j5 */
    public final void m20032j5(boolean z11) {
        AerAnalyticsConsoleSender.f17184a.m19993p(z11);
    }

    /* renamed from: k5 */
    public final void m20033k5(String str) {
        AerAnalyticsConsoleSender.f17184a.m19994q(str);
    }

    /* renamed from: l5 */
    public final void m20034l5(String str) {
        AerAnalyticsConsoleSender.f17184a.m19995r(str);
    }

    /* renamed from: m5 */
    public final void m20035m5(boolean z11) {
        AnalyticsCounter.f16998a.m19696g(z11);
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: o3 */
    public void mo791o3(Bundle savedInstanceState) {
        super.mo791o3(savedInstanceState);
        if (savedInstanceState == null) {
            m20021T4();
        }
    }
}
