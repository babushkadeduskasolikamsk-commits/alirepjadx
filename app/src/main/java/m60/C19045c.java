package m60;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p321j4.InterfaceC17429a;

/* renamed from: m60.c */
/* loaded from: classes4.dex */
public final class C19045c extends RecyclerView.AbstractC2584z {

    /* renamed from: u */
    public final InterfaceC17429a f55489u;

    /* renamed from: v */
    public Object f55490v;

    /* renamed from: w */
    public final Context f55491w;

    /* renamed from: x */
    public Function1 f55492x;

    /* renamed from: m60.c$a */
    public static final class a {

        /* renamed from: a */
        public static final a f55493a = new a();
    }

    public /* synthetic */ C19045c(InterfaceC17429a interfaceC17429a, View view, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC17429a, (i11 & 2) != 0 ? interfaceC17429a.getRoot() : view);
    }

    /* renamed from: P */
    public final void m61056P(Function1 bindingBlock) {
        Intrinsics.checkNotNullParameter(bindingBlock, "bindingBlock");
        if (this.f55492x != null) {
            throw new IllegalStateException("bind { ... } is already defined. Only one bind { ... } is allowed.");
        }
        this.f55492x = bindingBlock;
    }

    /* renamed from: Q */
    public final InterfaceC17429a m61057Q() {
        return this.f55489u;
    }

    /* renamed from: R */
    public final Object m61058R() {
        Object obj = this.f55490v;
        if (obj != a.f55493a) {
            return obj;
        }
        throw new IllegalArgumentException("Item has not been set yet. That is an internal issue. Please report at https://github.com/sockeqwe/AdapterDelegates");
    }

    /* renamed from: S */
    public final String m61059S(int i11) {
        String string = this.f55491w.getString(i11);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    /* renamed from: T */
    public final Function1 m61060T() {
        return this.f55492x;
    }

    /* renamed from: U */
    public final void m61061U(Object obj) {
        Intrinsics.checkNotNullParameter(obj, "<set-?>");
        this.f55490v = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19045c(InterfaceC17429a binding, View view) {
        super(view);
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(view, "view");
        this.f55489u = binding;
        this.f55490v = a.f55493a;
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.f55491w = context;
    }
}
