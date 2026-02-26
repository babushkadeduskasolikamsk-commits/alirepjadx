package com.aliexpress.aer.login.p077ui.snsList;

import android.content.Context;
import android.util.AttributeSet;
import android.util.Log;
import android.widget.FrameLayout;
import ck.AbstractC3706a;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import summer.C21609c;
import summer.InterfaceC21610d;

@Metadata(m57990d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b&\u0018\u0000 \u00162\u00020\u0001:\u0001\u000fB'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0014¢\u0006\u0004\b\r\u0010\fR\u0016\u0010\u0011\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0015\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00128&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0017"}, m57991d2 = {"Lcom/aliexpress/aer/login/ui/snsList/SummerFrameLayout;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "onAttachedToWindow", "()V", "onDetachedFromWindow", "", "a", "Z", "isViewCreated", "Lck/a;", "getViewModel", "()Lck/a;", "viewModel", "b", "module-login_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public abstract class SummerFrameLayout extends FrameLayout {

    /* renamed from: b, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata */
    public boolean isViewCreated;

    /* renamed from: com.aliexpress.aer.login.ui.snsList.SummerFrameLayout$a, reason: from kotlin metadata */
    public static final class Companion implements InterfaceC21610d {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public C21609c m25773a(Function1 function1) {
            return InterfaceC21610d.a.m69333a(this, function1);
        }

        public Companion() {
        }
    }

    /* renamed from: com.aliexpress.aer.login.ui.snsList.SummerFrameLayout$b */
    public static final class C6675b implements Function0 {

        /* renamed from: a */
        public static final C6675b f21429a = new C6675b();

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Void invoke() {
            return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SummerFrameLayout(@NotNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* renamed from: r */
    public static final Object m25772r(SummerFrameLayout summerFrameLayout) {
        return summerFrameLayout;
    }

    @Nullable
    public abstract AbstractC3706a getViewModel();

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        try {
            AbstractC3706a viewModel = getViewModel();
            if (viewModel != null) {
                viewModel.m69328Z(new Function0() { // from class: com.aliexpress.aer.login.ui.snsList.p
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SummerFrameLayout.m25772r(this.f21443a);
                    }
                });
            }
            if (!this.isViewCreated) {
                AbstractC3706a viewModel2 = getViewModel();
                if (viewModel2 != null) {
                    viewModel2.mo19573w();
                }
                this.isViewCreated = true;
            }
            AbstractC3706a viewModel3 = getViewModel();
            if (viewModel3 != null) {
                viewModel3.mo69297H();
            }
        } catch (Throwable th2) {
            Log.e("Summer", "Cannot initialize viewmodel", th2);
            throw th2;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        AbstractC3706a viewModel = getViewModel();
        if (viewModel != null) {
            viewModel.mo69311v();
        }
        AbstractC3706a viewModel2 = getViewModel();
        if (viewModel2 != null) {
            viewModel2.mo69304g(C6675b.f21429a);
        }
    }
}
