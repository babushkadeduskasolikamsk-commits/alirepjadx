package com.aliexpress.aer.debug.mixerAbTests;

import android.content.DialogInterface;
import android.os.Bundle;
import android.text.Editable;
import android.text.InputFilter;
import android.text.Spanned;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.DialogInterfaceC0516c;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.recyclerview.widget.RecyclerView;
import androidx.view.AbstractC2180w;
import by.kirich1409.viewbindingdelegate.AbstractC3465b;
import by.kirich1409.viewbindingdelegate.InterfaceC3469f;
import com.aliexpress.aer.kernel.design.buttons.AerButton;
import com.aliexpress.service.utils.AbstractC8182a;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.AbstractC18431j;
import org.jetbrains.annotations.NotNull;
import p259h6.AbstractC15050a;
import p294ia.C15347a;
import p520qi.AbstractC20487b;
import p556ri.C20823a;
import p818zj.C23423c;
import rd0.AbstractC20765e;
import ru.aliexpress.buyer.core.activity.CoreActivity;

@Metadata(m57990d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000b\u0010\nJ\u0017\u0010\f\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\f\u0010\nJ\u000f\u0010\r\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\u0003J\u000f\u0010\u000e\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000e\u0010\u0003J\u0019\u0010\u0011\u001a\u00020\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0014¢\u0006\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0018\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0016\u0010\u001c\u001a\u00020\u00198\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010 \u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\u001d0!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010(\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'¨\u0006)"}, m57991d2 = {"Lcom/aliexpress/aer/debug/mixerAbTests/MixerABTestsActivity;", "Lru/aliexpress/buyer/core/activity/CoreActivity;", "<init>", "()V", "", "H2", "G2", "Lcom/aliexpress/aer/debug/mixerAbTests/MixerAbTest;", "abTest", "U2", "(Lcom/aliexpress/aer/debug/mixerAbTests/MixerAbTest;)V", "Q2", "O2", "B2", "W2", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Lri/a;", "D", "Lby/kirich1409/viewbindingdelegate/f;", "F2", "()Lri/a;", "binding", "Lcom/aliexpress/aer/debug/mixerAbTests/u;", "E", "Lcom/aliexpress/aer/debug/mixerAbTests/u;", "adapter", "Landroid/text/InputFilter;", "F", "Landroid/text/InputFilter;", "numberInputFilter", "", "G", "[Landroid/text/InputFilter;", "singleDigitFilters", "Lcom/aliexpress/aer/debug/mixerAbTests/a0;", "H", "Lcom/aliexpress/aer/debug/mixerAbTests/a0;", "mixerAbTestsRepository", "module-aer-debug_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nMixerABTestsActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MixerABTestsActivity.kt\ncom/aliexpress/aer/debug/mixerAbTests/MixerABTestsActivity\n+ 2 ActivityViewBindings.kt\nby/kirich1409/viewbindingdelegate/ActivityViewBindings\n+ 3 TextView.kt\nandroidx/core/widget/TextViewKt\n+ 4 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 5 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,261:1\n44#2,3:262\n58#3,23:265\n93#3,3:288\n37#4:291\n36#4,3:292\n260#5,4:295\n260#5:299\n260#5:300\n260#5:301\n193#5,3:302\n193#5,3:305\n*S KotlinDebug\n*F\n+ 1 MixerABTestsActivity.kt\ncom/aliexpress/aer/debug/mixerAbTests/MixerABTestsActivity\n*L\n28#1:262,3\n75#1:265,23\n75#1:288,3\n166#1:291\n166#1:292,3\n250#1:295,4\n254#1:299\n255#1:300\n256#1:301\n99#1:302,3\n195#1:305,3\n*E\n"})
/* loaded from: classes4.dex */
public final class MixerABTestsActivity extends CoreActivity {

    /* renamed from: I */
    public static final /* synthetic */ KProperty[] f18377I = {Reflection.property1(new PropertyReference1Impl(MixerABTestsActivity.class, "binding", "getBinding()Lcom/aliexpress/aer/debug/databinding/ActivityMixerAbTestsBinding;", 0))};

    /* renamed from: D, reason: from kotlin metadata */
    public final InterfaceC3469f binding;

    /* renamed from: E, reason: from kotlin metadata */
    public C5352u adapter;

    /* renamed from: F, reason: from kotlin metadata */
    public final InputFilter numberInputFilter;

    /* renamed from: G, reason: from kotlin metadata */
    public final InputFilter[] singleDigitFilters;

    /* renamed from: H, reason: from kotlin metadata */
    public final InterfaceC5323a0 mixerAbTestsRepository;

    /* renamed from: com.aliexpress.aer.debug.mixerAbTests.MixerABTestsActivity$a */
    public static final class C5314a implements TextWatcher {

        /* renamed from: a */
        public final /* synthetic */ C20823a f18383a;

        /* renamed from: b */
        public final /* synthetic */ MixerABTestsActivity f18384b;

        public C5314a(C20823a c20823a, MixerABTestsActivity mixerABTestsActivity) {
            this.f18383a = c20823a;
            this.f18384b = mixerABTestsActivity;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            Group addGroup = this.f18383a.f61591f;
            Intrinsics.checkNotNullExpressionValue(addGroup, "addGroup");
            if (addGroup.getVisibility() == 0) {
                AbstractC18431j.m59116d(AbstractC2180w.m10425a(this.f18384b), null, null, new MixerABTestsActivity$initUI$1$3$2$1(this.f18383a, editable, this.f18384b, null), 3, null);
                boolean zAreEqual = Intrinsics.areEqual(String.valueOf(editable), "CLEAR");
                AerButton clearButton = this.f18383a.f61593h;
                Intrinsics.checkNotNullExpressionValue(clearButton, "clearButton");
                clearButton.setVisibility(zAreEqual ? 0 : 8);
                AerButton addButton = this.f18383a.f61590e;
                Intrinsics.checkNotNullExpressionValue(addButton, "addButton");
                addButton.setVisibility(zAreEqual ? 8 : 0);
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }
    }

    /* renamed from: com.aliexpress.aer.debug.mixerAbTests.MixerABTestsActivity$b */
    public static final class RunnableC5315b implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ RecyclerView f18385a;

        /* renamed from: b */
        public final /* synthetic */ MixerABTestsActivity f18386b;

        /* renamed from: c */
        public final /* synthetic */ MixerAbTest f18387c;

        public RunnableC5315b(RecyclerView recyclerView, MixerABTestsActivity mixerABTestsActivity, MixerAbTest mixerAbTest) {
            this.f18385a = recyclerView;
            this.f18386b = mixerABTestsActivity;
            this.f18387c = mixerAbTest;
        }

        @Override // java.lang.Runnable
        public final void run() {
            RecyclerView recyclerView = this.f18385a;
            C5352u c5352u = this.f18386b.adapter;
            if (c5352u == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                c5352u = null;
            }
            recyclerView.m11860t1(c5352u.m12435J().indexOf(this.f18387c));
        }
    }

    /* renamed from: com.aliexpress.aer.debug.mixerAbTests.MixerABTestsActivity$c */
    public static final class RunnableC5316c implements Runnable {
        public RunnableC5316c() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            MixerABTestsActivity mixerABTestsActivity = MixerABTestsActivity.this;
            AbstractC8182a.m30841t(mixerABTestsActivity, mixerABTestsActivity.m21642F2().getRoot(), true);
        }
    }

    public MixerABTestsActivity() {
        super(0, 1, null);
        this.binding = AbstractC3465b.m15362a(this, new Function1<MixerABTestsActivity, C20823a>() { // from class: com.aliexpress.aer.debug.mixerAbTests.MixerABTestsActivity$special$$inlined$viewBindingActivity$default$1
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final C20823a invoke(@NotNull MixerABTestsActivity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                return C20823a.m66679a(AbstractC15050a.m52595a(activity));
            }
        });
        InputFilter inputFilter = new InputFilter() { // from class: com.aliexpress.aer.debug.mixerAbTests.j
            @Override // android.text.InputFilter
            public final CharSequence filter(CharSequence charSequence, int i11, int i12, Spanned spanned, int i13, int i14) {
                return MixerABTestsActivity.m21616N2(charSequence, i11, i12, spanned, i13, i14);
            }
        };
        this.numberInputFilter = inputFilter;
        this.singleDigitFilters = new InputFilter[]{inputFilter, new InputFilter.LengthFilter(1)};
        this.mixerAbTestsRepository = C5336f0.f18426a.m21723d();
    }

    /* renamed from: C2 */
    public static final void m21608C2(MixerABTestsActivity mixerABTestsActivity, DialogInterface dialogInterface, int i11) {
        AbstractC18431j.m59116d(AbstractC2180w.m10425a(mixerABTestsActivity), null, null, new MixerABTestsActivity$clearCustomTests$1$1(mixerABTestsActivity, null), 3, null);
        C23423c.m74136k(C23423c.f69808a, mixerABTestsActivity, "Custom added tests have been removed..", 0, false, 12, null);
        dialogInterface.dismiss();
    }

    /* renamed from: D2 */
    public static final void m21609D2(DialogInterface dialogInterface, int i11) {
        dialogInterface.dismiss();
    }

    /* renamed from: E2 */
    public static final void m21610E2(MixerABTestsActivity mixerABTestsActivity, DialogInterface dialogInterface) {
        mixerABTestsActivity.m21648W2();
    }

    /* renamed from: I2 */
    public static final void m21611I2(MixerABTestsActivity mixerABTestsActivity, View view) {
        mixerABTestsActivity.finish();
    }

    /* renamed from: J2 */
    public static final void m21612J2(MixerABTestsActivity mixerABTestsActivity, View view) {
        mixerABTestsActivity.m21648W2();
    }

    /* renamed from: K2 */
    public static final CharSequence m21613K2(CharSequence charSequence, int i11, int i12, Spanned spanned, int i13, int i14) {
        if (!Intrinsics.areEqual(charSequence, "")) {
            if (!new Regex("^[\\da-zA-Z]+$").matches(charSequence.toString())) {
                return "";
            }
        }
        return charSequence;
    }

    /* renamed from: L2 */
    public static final void m21614L2(C20823a c20823a, MixerABTestsActivity mixerABTestsActivity, View view) {
        String string = c20823a.f61587b.getText().toString();
        Integer intOrNull = StringsKt.toIntOrNull(c20823a.f61588c.getText().toString());
        int iIntValue = intOrNull != null ? intOrNull.intValue() : 1;
        if (StringsKt.isBlank(string)) {
            return;
        }
        MixerAbTest mixerAbTest = new MixerAbTest(string, null, iIntValue, false, 10, null);
        AbstractC18431j.m59116d(AbstractC2180w.m10425a(mixerABTestsActivity), null, null, new MixerABTestsActivity$initUI$1$4$1(mixerABTestsActivity, mixerAbTest, null), 3, null);
        mixerABTestsActivity.m21648W2();
        RecyclerView recyclerView = c20823a.f61589d;
        Intrinsics.checkNotNull(recyclerView);
        recyclerView.postDelayed(new RunnableC5315b(recyclerView, mixerABTestsActivity, mixerAbTest), 150L);
    }

    /* renamed from: M2 */
    public static final void m21615M2(MixerABTestsActivity mixerABTestsActivity, View view) {
        mixerABTestsActivity.m21641B2();
    }

    /* renamed from: N2 */
    public static final CharSequence m21616N2(CharSequence charSequence, int i11, int i12, Spanned spanned, int i13, int i14) {
        if (!Intrinsics.areEqual(charSequence, "")) {
            if (!new Regex("^[1-9]$").matches(charSequence.toString())) {
                return "";
            }
        }
        return charSequence;
    }

    /* renamed from: P2 */
    public static final void m21617P2(EditText editText, MixerAbTest mixerAbTest, MixerABTestsActivity mixerABTestsActivity, DialogInterface dialogInterface, int i11) {
        String string = editText.getText().toString();
        if (!StringsKt.isBlank(string) && !Intrinsics.areEqual(string, mixerAbTest.getAlias())) {
            AbstractC18431j.m59116d(AbstractC2180w.m10425a(mixerABTestsActivity), null, null, new MixerABTestsActivity$showEditAbTest$1$1$1(mixerABTestsActivity, string, null), 3, null);
        }
        dialogInterface.dismiss();
    }

    /* renamed from: R2 */
    public static final void m21618R2(EditText editText, MixerAbTest mixerAbTest, MixerABTestsActivity mixerABTestsActivity, DialogInterface dialogInterface, int i11) {
        int iIntValue;
        Integer intOrNull = StringsKt.toIntOrNull(editText.getText().toString());
        if (intOrNull != null && (iIntValue = intOrNull.intValue()) != mixerAbTest.getVariant()) {
            AbstractC18431j.m59116d(AbstractC2180w.m10425a(mixerABTestsActivity), null, null, new MixerABTestsActivity$showVariantsInput$dialog$1$1$1(mixerABTestsActivity, mixerAbTest, iIntValue, null), 3, null);
        }
        dialogInterface.dismiss();
    }

    /* renamed from: S2 */
    public static final void m21619S2(MixerABTestsActivity mixerABTestsActivity, DialogInterface dialogInterface) {
        ConstraintLayout root = mixerABTestsActivity.m21642F2().getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        root.postDelayed(mixerABTestsActivity.new RunnableC5316c(), 150L);
    }

    /* renamed from: T2 */
    public static final boolean m21620T2(DialogInterfaceC0516c dialogInterfaceC0516c, TextView textView, int i11, KeyEvent keyEvent) {
        if (i11 != 6) {
            return false;
        }
        dialogInterfaceC0516c.m1513k(-1).performClick();
        return true;
    }

    /* renamed from: V2 */
    public static final void m21621V2(MixerABTestsActivity mixerABTestsActivity, MixerAbTest mixerAbTest, DialogInterface dialogInterface, int i11) {
        AbstractC18431j.m59116d(AbstractC2180w.m10425a(mixerABTestsActivity), null, null, new MixerABTestsActivity$showVariantsSelector$1$1(mixerABTestsActivity, mixerAbTest, i11, null), 3, null);
        if (dialogInterface != null) {
            dialogInterface.dismiss();
        }
    }

    /* renamed from: B2 */
    public final void m21641B2() {
        new DialogInterfaceC0516c.a(this).m1518d(false).m1534t("Clear ALL custom added tests?").m1531q("CLEAR", new DialogInterface.OnClickListener() { // from class: com.aliexpress.aer.debug.mixerAbTests.k
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                MixerABTestsActivity.m21608C2(this.f18439a, dialogInterface, i11);
            }
        }).m1527m("Cancel", new DialogInterface.OnClickListener() { // from class: com.aliexpress.aer.debug.mixerAbTests.l
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                MixerABTestsActivity.m21609D2(dialogInterface, i11);
            }
        }).m1528n(new DialogInterface.OnDismissListener() { // from class: com.aliexpress.aer.debug.mixerAbTests.m
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                MixerABTestsActivity.m21610E2(this.f18440a, dialogInterface);
            }
        }).m1536v();
    }

    /* renamed from: F2 */
    public final C20823a m21642F2() {
        return (C20823a) this.binding.getValue(this, f18377I[0]);
    }

    /* renamed from: G2 */
    public final void m21643G2() {
        this.adapter = new C5352u(new MixerABTestsActivity$initAbTestsList$listener$1(this));
        RecyclerView recyclerView = m21642F2().f61589d;
        C5352u c5352u = this.adapter;
        if (c5352u == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            c5352u = null;
        }
        recyclerView.setAdapter(c5352u);
        recyclerView.m11829h(new C15347a(recyclerView.getContext(), 1));
    }

    /* renamed from: H2 */
    public final void m21644H2() {
        m21643G2();
        final C20823a c20823aM21642F2 = m21642F2();
        c20823aM21642F2.f61595j.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.debug.mixerAbTests.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MixerABTestsActivity.m21611I2(this.f18406a, view);
            }
        });
        c20823aM21642F2.f61594i.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.debug.mixerAbTests.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MixerABTestsActivity.m21612J2(this.f18425a, view);
            }
        });
        c20823aM21642F2.f61588c.getEditText().setFilters(this.singleDigitFilters);
        EditText editText = c20823aM21642F2.f61587b.getEditText();
        editText.setFilters(new InputFilter[]{new InputFilter() { // from class: com.aliexpress.aer.debug.mixerAbTests.g
            @Override // android.text.InputFilter
            public final CharSequence filter(CharSequence charSequence, int i11, int i12, Spanned spanned, int i13, int i14) {
                return MixerABTestsActivity.m21613K2(charSequence, i11, i12, spanned, i13, i14);
            }
        }});
        editText.addTextChangedListener(new C5314a(c20823aM21642F2, this));
        c20823aM21642F2.f61590e.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.debug.mixerAbTests.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MixerABTestsActivity.m21614L2(c20823aM21642F2, this, view);
            }
        });
        c20823aM21642F2.f61593h.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.debug.mixerAbTests.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MixerABTestsActivity.m21615M2(this.f18438a, view);
            }
        });
        AbstractC2180w.m10425a(this).m10268f(new MixerABTestsActivity$initUI$2(this, null));
        ConstraintLayout root = m21642F2().getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        AbstractC20765e.m66493b(root, m21642F2().f61595j, m21642F2().f61589d);
    }

    /* renamed from: O2 */
    public final void m21645O2(final MixerAbTest abTest) {
        final EditText editText = new EditText(this);
        editText.setInputType(1);
        editText.setText(abTest.getAlias());
        new DialogInterfaceC0516c.a(this).m1534t("Copy AB-test " + abTest.getAlias()).m1535u(editText).m1531q("Save", new DialogInterface.OnClickListener() { // from class: com.aliexpress.aer.debug.mixerAbTests.n
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                MixerABTestsActivity.m21617P2(editText, abTest, this, dialogInterface, i11);
            }
        }).m1536v();
    }

    /* renamed from: Q2 */
    public final void m21646Q2(final MixerAbTest abTest) {
        final EditText editText = new EditText(this);
        editText.setInputType(2);
        editText.setFilters(this.singleDigitFilters);
        editText.setText(String.valueOf(abTest.getVariant()));
        final DialogInterfaceC0516c dialogInterfaceC0516cM1536v = new DialogInterfaceC0516c.a(this).m1534t("Set up bucket number for " + abTest.getAlias()).m1535u(editText).m1531q("Save", new DialogInterface.OnClickListener() { // from class: com.aliexpress.aer.debug.mixerAbTests.c
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                MixerABTestsActivity.m21618R2(editText, abTest, this, dialogInterface, i11);
            }
        }).m1528n(new DialogInterface.OnDismissListener() { // from class: com.aliexpress.aer.debug.mixerAbTests.d
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                MixerABTestsActivity.m21619S2(this.f18414a, dialogInterface);
            }
        }).m1536v();
        editText.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.aliexpress.aer.debug.mixerAbTests.e
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i11, KeyEvent keyEvent) {
                return MixerABTestsActivity.m21620T2(dialogInterfaceC0516cM1536v, textView, i11, keyEvent);
            }
        });
        editText.requestFocus();
        AbstractC8182a.m30841t(this, editText, false);
    }

    /* renamed from: U2 */
    public final void m21647U2(final MixerAbTest abTest) {
        new DialogInterfaceC0516c.a(this).m1534t("Choose AB variant for " + abTest.getAlias() + StringUtils.PROCESS_POSTFIX_DELIMITER).m1522h((CharSequence[]) abTest.variantsWithNumbersList().toArray(new String[0]), new DialogInterface.OnClickListener() { // from class: com.aliexpress.aer.debug.mixerAbTests.b
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                MixerABTestsActivity.m21621V2(this.f18407a, abTest, dialogInterface, i11);
            }
        }).m1536v();
    }

    /* renamed from: W2 */
    public final void m21648W2() {
        C20823a c20823aM21642F2 = m21642F2();
        Group addGroup = c20823aM21642F2.f61591f;
        Intrinsics.checkNotNullExpressionValue(addGroup, "addGroup");
        Group addGroup2 = c20823aM21642F2.f61591f;
        Intrinsics.checkNotNullExpressionValue(addGroup2, "addGroup");
        addGroup.setVisibility(!(addGroup2.getVisibility() == 0) ? 0 : 8);
        c20823aM21642F2.f61587b.setText("");
        c20823aM21642F2.f61588c.setText("");
        ImageView imageView = c20823aM21642F2.f61594i;
        Group addGroup3 = c20823aM21642F2.f61591f;
        Intrinsics.checkNotNullExpressionValue(addGroup3, "addGroup");
        imageView.setRotation(addGroup3.getVisibility() == 0 ? 45.0f : 0.0f);
        EditText editText = c20823aM21642F2.f61587b.getEditText();
        Group addGroup4 = c20823aM21642F2.f61591f;
        Intrinsics.checkNotNullExpressionValue(addGroup4, "addGroup");
        AbstractC8182a.m30841t(this, editText, !(addGroup4.getVisibility() == 0));
        Group addGroup5 = c20823aM21642F2.f61591f;
        Intrinsics.checkNotNullExpressionValue(addGroup5, "addGroup");
        if (addGroup5.getVisibility() == 0) {
            c20823aM21642F2.f61587b.getEditText().requestFocus();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(AbstractC20487b.f60240a);
        m21644H2();
    }
}
