package com.aliexpress.aer.reviews.delivery.p082ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatCheckBox;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p649uj.AbstractC22253e;
import p651um.AbstractC22266d;
import p651um.AbstractC22267e;

/* renamed from: com.aliexpress.aer.reviews.delivery.ui.s */
/* loaded from: classes4.dex */
public final class C7241s extends FrameLayout {

    /* renamed from: a */
    public final Lazy f22695a;

    /* renamed from: b */
    public final int f22696b;

    /* renamed from: c */
    public final int f22697c;

    /* renamed from: d */
    public final int f22698d;

    public /* synthetic */ C7241s(Context context, AttributeSet attributeSet, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet);
    }

    /* renamed from: c */
    public static final AppCompatCheckBox m27559c(C7241s c7241s) {
        return (AppCompatCheckBox) c7241s.findViewById(AbstractC22266d.f66074o);
    }

    /* renamed from: f */
    public static final void m27560f(InterfaceC7214a interfaceC7214a, String str, CompoundButton compoundButton, boolean z11) {
        if (z11) {
            interfaceC7214a.mo27410B(str);
        } else {
            interfaceC7214a.mo27423y(str);
        }
    }

    private final AppCompatCheckBox getCheckbox() {
        return (AppCompatCheckBox) this.f22695a.getValue();
    }

    /* renamed from: d */
    public final void m27561d() {
        getCheckbox().setEnabled(false);
    }

    /* renamed from: e */
    public final void m27562e() {
        getCheckbox().setEnabled(true);
    }

    /* renamed from: g */
    public final void m27563g(String text, final String stringId, final InterfaceC7214a listener, boolean z11) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(stringId, "stringId");
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (getId() == -1) {
            setId(View.generateViewId());
        }
        setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
        if (z11) {
            ViewGroup.LayoutParams layoutParams = getCheckbox().getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            ((FrameLayout.LayoutParams) layoutParams).setMargins(this.f22698d, this.f22696b, 0, this.f22697c);
        }
        getCheckbox().setText(text);
        getCheckbox().setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.aliexpress.aer.reviews.delivery.ui.r
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z12) {
                C7241s.m27560f(listener, stringId, compoundButton, z12);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7241s(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f22695a = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.reviews.delivery.ui.q
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C7241s.m27559c(this.f22692a);
            }
        });
        this.f22696b = AbstractC22253e.m70898d(12);
        this.f22697c = AbstractC22253e.m70898d(8);
        this.f22698d = AbstractC22253e.m70898d(8);
        View.inflate(context, AbstractC22267e.f66088c, this);
    }
}
