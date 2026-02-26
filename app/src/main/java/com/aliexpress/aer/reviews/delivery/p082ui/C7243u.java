package com.aliexpress.aer.reviews.delivery.p082ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatTextView;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p651um.AbstractC22266d;
import p651um.AbstractC22267e;

/* renamed from: com.aliexpress.aer.reviews.delivery.ui.u */
/* loaded from: classes4.dex */
public final class C7243u extends FrameLayout {

    /* renamed from: a */
    public final Lazy f22700a;

    public /* synthetic */ C7243u(Context context, AttributeSet attributeSet, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet);
    }

    /* renamed from: b */
    public static final AppCompatTextView m27565b(C7243u c7243u) {
        return (AppCompatTextView) c7243u.findViewById(AbstractC22266d.f66075p);
    }

    private final AppCompatTextView getHeader() {
        return (AppCompatTextView) this.f22700a.getValue();
    }

    /* renamed from: c */
    public final void m27566c(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        if (getId() == -1) {
            setId(View.generateViewId());
        }
        setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
        getHeader().setText(text);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7243u(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f22700a = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.reviews.delivery.ui.t
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C7243u.m27565b(this.f22699a);
            }
        });
        View.inflate(context, AbstractC22267e.f66091f, this);
    }
}
