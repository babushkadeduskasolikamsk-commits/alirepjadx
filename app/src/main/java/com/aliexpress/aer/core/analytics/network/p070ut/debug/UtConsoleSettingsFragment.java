package com.aliexpress.aer.core.analytics.network.p070ut.debug;

import af.C0206b;
import android.net.Uri;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.Switch;
import android.widget.Toast;
import androidx.core.os.AbstractC1586d;
import androidx.fragment.app.Fragment;
import androidx.view.AbstractC2180w;
import androidx.view.InterfaceC2178v;
import by.kirich1409.viewbindingdelegate.AbstractC3468e;
import by.kirich1409.viewbindingdelegate.InterfaceC3469f;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference0Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KMutableProperty0;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.AbstractC18431j;
import kotlinx.coroutines.InterfaceC18512v1;
import org.jetbrains.annotations.NotNull;
import p707we.AbstractC22738b;

@Metadata(m57990d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b \b\u0000\u0018\u0000 92\u00020\u0001:\u0001:B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\u0003J!\u0010\u0012\u001a\u00020\u0006*\u00020\u000e2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0014\u0010\u0003R\u001b\u0010\u001a\u001a\u00020\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001e\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR+\u0010&\u001a\u00020\u00102\u0006\u0010\u001f\u001a\u00020\u00108B@BX\u0082\u008e\u0002¢\u0006\u0012\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#*\u0004\b$\u0010%R+\u0010*\u001a\u00020\u00102\u0006\u0010\u001f\u001a\u00020\u00108B@BX\u0082\u008e\u0002¢\u0006\u0012\u001a\u0004\b'\u0010!\"\u0004\b(\u0010#*\u0004\b)\u0010%R+\u0010.\u001a\u00020\u00102\u0006\u0010\u001f\u001a\u00020\u00108B@BX\u0082\u008e\u0002¢\u0006\u0012\u001a\u0004\b+\u0010!\"\u0004\b,\u0010#*\u0004\b-\u0010%R+\u00104\u001a\u00020\u001b2\u0006\u0010\u001f\u001a\u00020\u001b8B@BX\u0082\u008e\u0002¢\u0006\u0012\u001a\u0004\b/\u00100\"\u0004\b1\u00102*\u0004\b3\u0010%R+\u00108\u001a\u00020\u001b2\u0006\u0010\u001f\u001a\u00020\u001b8B@BX\u0082\u008e\u0002¢\u0006\u0012\u001a\u0004\b5\u00100\"\u0004\b6\u00102*\u0004\b7\u0010%¨\u0006;"}, m57991d2 = {"Lcom/aliexpress/aer/core/analytics/network/ut/debug/UtConsoleSettingsFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "o3", "(Landroid/os/Bundle;)V", "Landroid/view/View;", "view", "M3", "(Landroid/view/View;Landroid/os/Bundle;)V", "Z4", "Landroid/widget/EditText;", "Lkotlin/reflect/KMutableProperty0;", "", "property", "q5", "(Landroid/widget/EditText;Lkotlin/reflect/KMutableProperty0;)V", "a5", "Laf/b;", "t0", "Lby/kirich1409/viewbindingdelegate/f;", "b5", "()Laf/b;", "binding", "", "u0", "Z", "shouldApplyRightNow", "<set-?>", "c5", "()Ljava/lang/String;", "l5", "(Ljava/lang/String;)V", "getConsoleDebugHost$delegate", "(Lcom/aliexpress/aer/core/analytics/network/ut/debug/UtConsoleSettingsFragment;)Ljava/lang/Object;", "consoleDebugHost", "f5", "o5", "getConsoleLogHost$delegate", "consoleLogHost", "g5", "p5", "getDebugId$delegate", "debugId", "e5", "()Z", "n5", "(Z)V", "getConsoleEnabledOnStart$delegate", "consoleEnabledOnStart", "d5", "m5", "getConsoleEnabled$delegate", "consoleEnabled", "v0", "a", "network_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nUtConsoleSettingsFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UtConsoleSettingsFragment.kt\ncom/aliexpress/aer/core/analytics/network/ut/debug/UtConsoleSettingsFragment\n+ 2 FragmentViewBindings.kt\nby/kirich1409/viewbindingdelegate/FragmentViewBindings\n+ 3 TextView.kt\nandroidx/core/widget/TextViewKt\n*L\n1#1,161:1\n68#2,3:162\n65#3,16:165\n93#3,3:181\n*S KotlinDebug\n*F\n+ 1 UtConsoleSettingsFragment.kt\ncom/aliexpress/aer/core/analytics/network/ut/debug/UtConsoleSettingsFragment\n*L\n27#1:162,3\n99#1:165,16\n99#1:181,3\n*E\n"})
/* loaded from: classes4.dex */
public final class UtConsoleSettingsFragment extends Fragment {

    /* renamed from: t0, reason: from kotlin metadata */
    public final InterfaceC3469f binding;

    /* renamed from: u0, reason: from kotlin metadata */
    public boolean shouldApplyRightNow;

    /* renamed from: w0 */
    public static final /* synthetic */ KProperty[] f17258w0 = {Reflection.property1(new PropertyReference1Impl(UtConsoleSettingsFragment.class, "binding", "getBinding()Lcom/aliexpress/aer/core/analytics/network/databinding/FragmentUtAnalyticsConsoleSettingsBinding;", 0))};

    /* renamed from: v0, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: com.aliexpress.aer.core.analytics.network.ut.debug.UtConsoleSettingsFragment$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final UtConsoleSettingsFragment m20095a(String str, String str2) {
            UtConsoleSettingsFragment utConsoleSettingsFragment = new UtConsoleSettingsFragment();
            utConsoleSettingsFragment.m9642z4(AbstractC1586d.m7068b(TuplesKt.m57998to("logHost", str), TuplesKt.m57998to("debugId", str2)));
            return utConsoleSettingsFragment;
        }

        public Companion() {
        }
    }

    /* renamed from: com.aliexpress.aer.core.analytics.network.ut.debug.UtConsoleSettingsFragment$b */
    public static final class C4813b implements TextWatcher {

        /* renamed from: a */
        public final /* synthetic */ Ref.ObjectRef f17261a;

        /* renamed from: b */
        public final /* synthetic */ UtConsoleSettingsFragment f17262b;

        /* renamed from: c */
        public final /* synthetic */ KMutableProperty0 f17263c;

        public C4813b(Ref.ObjectRef objectRef, UtConsoleSettingsFragment utConsoleSettingsFragment, KMutableProperty0 kMutableProperty0) {
            this.f17261a = objectRef;
            this.f17262b = utConsoleSettingsFragment;
            this.f17263c = kMutableProperty0;
        }

        /* JADX WARN: Type inference failed for: r10v1, types: [T, kotlinx.coroutines.v1] */
        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            InterfaceC18512v1 interfaceC18512v1 = (InterfaceC18512v1) this.f17261a.element;
            if (interfaceC18512v1 != null) {
                InterfaceC18512v1.a.m59396a(interfaceC18512v1, null, 1, null);
            }
            if (this.f17262b.shouldApplyRightNow) {
                this.f17263c.set(UtConsoleSettingsFragment.m20085r5(editable));
            } else {
                this.f17261a.element = AbstractC18431j.m59116d(AbstractC2180w.m10425a(this.f17262b), null, null, new UtConsoleSettingsFragment$setupWithDataSync$1$1(this.f17263c, editable, null), 3, null);
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }
    }

    public UtConsoleSettingsFragment() {
        super(AbstractC22738b.f67581d);
        this.binding = AbstractC3468e.m15365a(this, new Function1<UtConsoleSettingsFragment, C0206b>() { // from class: com.aliexpress.aer.core.analytics.network.ut.debug.UtConsoleSettingsFragment$special$$inlined$viewBindingFragment$default$1
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final C0206b invoke(@NotNull UtConsoleSettingsFragment fragment) {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                return C0206b.m676a(fragment.m9628u4());
            }
        });
        C4819e c4819e = C4819e.f17265a;
    }

    /* renamed from: Z4 */
    private final void m20076Z4() {
        String string;
        String string2;
        Bundle bundleM9588h2 = m9588h2();
        if (bundleM9588h2 == null || (string = bundleM9588h2.getString("logHost")) == null) {
            return;
        }
        m20092o5(string);
        Bundle bundleM9588h22 = m9588h2();
        if (bundleM9588h22 != null && (string2 = bundleM9588h22.getString("debugId")) != null) {
            m20093p5(string2);
        }
        m20083m5(false);
        m20083m5(true);
    }

    /* renamed from: d5 */
    private final boolean m20077d5() {
        return C4819e.f17265a.m20115m();
    }

    /* renamed from: e5 */
    private final boolean m20078e5() {
        return C4819e.f17265a.m20110h();
    }

    /* renamed from: h5 */
    public static final void m20079h5(UtConsoleSettingsFragment utConsoleSettingsFragment, View view) {
        utConsoleSettingsFragment.m20087b5().f500i.setText("https://service-usertrack.alibaba-inc.com/upload_records_from_client");
        utConsoleSettingsFragment.m20087b5().f498g.setText("https://log.alibaba-inc.com");
    }

    /* renamed from: i5 */
    public static final void m20080i5(UtConsoleSettingsFragment utConsoleSettingsFragment, View view) {
        utConsoleSettingsFragment.m20086a5();
    }

    /* renamed from: j5 */
    public static final void m20081j5(UtConsoleSettingsFragment utConsoleSettingsFragment, CompoundButton compoundButton, boolean z11) {
        utConsoleSettingsFragment.m20083m5(z11);
    }

    /* renamed from: k5 */
    public static final void m20082k5(UtConsoleSettingsFragment utConsoleSettingsFragment, CompoundButton compoundButton, boolean z11) {
        utConsoleSettingsFragment.m20084n5(z11);
    }

    /* renamed from: m5 */
    private final void m20083m5(boolean z11) {
        C4819e.f17265a.m20123w(z11);
    }

    /* renamed from: n5 */
    private final void m20084n5(boolean z11) {
        C4819e.f17265a.m20120t(z11);
    }

    /* renamed from: r5 */
    public static final String m20085r5(Editable editable) {
        String string;
        return (editable == null || (string = editable.toString()) == null) ? "" : string;
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: M3 */
    public void mo9538M3(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        EditText serviceHostEditText = m20087b5().f500i;
        Intrinsics.checkNotNullExpressionValue(serviceHostEditText, "serviceHostEditText");
        m20094q5(serviceHostEditText, new MutablePropertyReference0Impl(this) { // from class: com.aliexpress.aer.core.analytics.network.ut.debug.UtConsoleSettingsFragment$onViewCreated$1
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((UtConsoleSettingsFragment) this.receiver).m20088c5();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((UtConsoleSettingsFragment) this.receiver).m20091l5((String) obj);
            }
        });
        EditText logHostEditText = m20087b5().f498g;
        Intrinsics.checkNotNullExpressionValue(logHostEditText, "logHostEditText");
        m20094q5(logHostEditText, new MutablePropertyReference0Impl(this) { // from class: com.aliexpress.aer.core.analytics.network.ut.debug.UtConsoleSettingsFragment$onViewCreated$2
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((UtConsoleSettingsFragment) this.receiver).m20089f5();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((UtConsoleSettingsFragment) this.receiver).m20092o5((String) obj);
            }
        });
        m20087b5().f493b.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.core.analytics.network.ut.debug.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                UtConsoleSettingsFragment.m20079h5(this.f17283a, view2);
            }
        });
        EditText debugIdEditText = m20087b5().f496e;
        Intrinsics.checkNotNullExpressionValue(debugIdEditText, "debugIdEditText");
        m20094q5(debugIdEditText, new MutablePropertyReference0Impl(this) { // from class: com.aliexpress.aer.core.analytics.network.ut.debug.UtConsoleSettingsFragment$onViewCreated$4
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((UtConsoleSettingsFragment) this.receiver).m20090g5();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((UtConsoleSettingsFragment) this.receiver).m20093p5((String) obj);
            }
        });
        m20087b5().f497f.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.core.analytics.network.ut.debug.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                UtConsoleSettingsFragment.m20080i5(this.f17284a, view2);
            }
        });
        Switch r72 = m20087b5().f495d;
        r72.setChecked(m20077d5());
        r72.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.aliexpress.aer.core.analytics.network.ut.debug.h
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
                UtConsoleSettingsFragment.m20081j5(this.f17285a, compoundButton, z11);
            }
        });
        InterfaceC2178v interfaceC2178vM9551T2 = m9551T2();
        Intrinsics.checkNotNullExpressionValue(interfaceC2178vM9551T2, "getViewLifecycleOwner(...)");
        AbstractC18431j.m59116d(AbstractC2180w.m10425a(interfaceC2178vM9551T2), null, null, new UtConsoleSettingsFragment$onViewCreated$7(this, null), 3, null);
        Switch r73 = m20087b5().f494c;
        r73.setChecked(m20078e5());
        r73.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.aliexpress.aer.core.analytics.network.ut.debug.i
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
                UtConsoleSettingsFragment.m20082k5(this.f17286a, compoundButton, z11);
            }
        });
    }

    /* renamed from: a5 */
    public final void m20086a5() {
        try {
            Uri uri = Uri.parse(m20087b5().f499h.getText().toString());
            String queryParameter = uri.getQueryParameter("logHost");
            String queryParameter2 = uri.getQueryParameter("aplus_track_debug_id");
            m20087b5().f499h.setText("");
            this.shouldApplyRightNow = true;
            if (queryParameter != null) {
                m20087b5().f498g.setText(queryParameter);
            }
            if (queryParameter2 != null) {
                m20087b5().f496e.setText(queryParameter2);
            }
            this.shouldApplyRightNow = false;
            m20087b5().f495d.setChecked(false);
            m20087b5().f495d.setChecked(true);
        } catch (Exception e11) {
            e11.printStackTrace();
            Toast.makeText(m9619r4(), e11.getMessage(), 0).show();
        }
    }

    /* renamed from: b5 */
    public final C0206b m20087b5() {
        return (C0206b) this.binding.getValue(this, f17258w0[0]);
    }

    /* renamed from: c5 */
    public final String m20088c5() {
        return C4819e.f17265a.m20109g();
    }

    /* renamed from: f5 */
    public final String m20089f5() {
        return C4819e.f17265a.m20111i();
    }

    /* renamed from: g5 */
    public final String m20090g5() {
        return C4819e.f17265a.m20112j();
    }

    /* renamed from: l5 */
    public final void m20091l5(String str) {
        C4819e.f17265a.m20119s(str);
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: o3 */
    public void mo791o3(Bundle savedInstanceState) {
        super.mo791o3(savedInstanceState);
        if (savedInstanceState == null) {
            m20076Z4();
        }
    }

    /* renamed from: o5 */
    public final void m20092o5(String str) {
        C4819e.f17265a.m20121u(str);
    }

    /* renamed from: p5 */
    public final void m20093p5(String str) {
        C4819e.f17265a.m20122v(str);
    }

    /* renamed from: q5 */
    public final void m20094q5(EditText editText, KMutableProperty0 kMutableProperty0) {
        editText.setText((CharSequence) kMutableProperty0.get());
        editText.addTextChangedListener(new C4813b(new Ref.ObjectRef(), this, kMutableProperty0));
    }
}
