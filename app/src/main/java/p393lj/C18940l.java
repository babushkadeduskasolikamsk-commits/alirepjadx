package p393lj;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.DrawableRes;
import androidx.annotation.StyleRes;
import androidx.core.widget.TextViewCompat;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.aliexpress.aer.kernel.design.bar.TopBarView;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p365kj.AbstractC17782f;
import p365kj.AbstractC17783g;

/* renamed from: lj.l */
/* loaded from: classes4.dex */
public final class C18940l extends TopBarView {

    /* renamed from: a */
    public final Lazy f55274a;

    /* renamed from: b */
    public final Lazy f55275b;

    /* renamed from: c */
    public final Lazy f55276c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C18940l(Context context) {
        super(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f55274a = LazyKt.lazy(new Function0() { // from class: lj.h
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C18940l.m60836j(this.f55270a);
            }
        });
        this.f55275b = LazyKt.lazy(new Function0() { // from class: lj.i
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C18940l.m60832f(this.f55271a);
            }
        });
        this.f55276c = LazyKt.lazy(new Function0() { // from class: lj.j
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C18940l.m60833g(this.f55272a);
            }
        });
        setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        View.inflate(context, AbstractC17783g.f52948a, this);
    }

    /* renamed from: f */
    public static final RemoteImageView m60832f(C18940l c18940l) {
        return (RemoteImageView) c18940l.findViewById(AbstractC17782f.f52894b0);
    }

    /* renamed from: g */
    public static final RemoteImageView m60833g(C18940l c18940l) {
        return (RemoteImageView) c18940l.findViewById(AbstractC17782f.f52936w0);
    }

    private final RemoteImageView getLeftNavigationBtn() {
        Object value = this.f55275b.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (RemoteImageView) value;
    }

    private final RemoteImageView getRightNavigationBtn() {
        Object value = this.f55276c.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (RemoteImageView) value;
    }

    private final TextView getTitleView() {
        Object value = this.f55274a.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    /* renamed from: h */
    public static final void m60834h(Function0 function0, View view) {
        function0.invoke();
    }

    /* renamed from: i */
    public static final void m60835i(Function0 function0, View view) {
        function0.invoke();
    }

    /* renamed from: j */
    public static final TextView m60836j(C18940l c18940l) {
        return (TextView) c18940l.findViewById(AbstractC17782f.f52876M0);
    }

    public final void setLeftNavigationIcon(@DrawableRes int i11) {
        getLeftNavigationBtn().setImageResource(i11);
    }

    public final void setOnLeftNavigationClick(@NotNull final Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        getLeftNavigationBtn().setOnClickListener(new View.OnClickListener() { // from class: lj.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C18940l.m60834h(listener, view);
            }
        });
    }

    public final void setOnRightNavigationClick(@NotNull final Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        getRightNavigationBtn().setOnClickListener(new View.OnClickListener() { // from class: lj.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C18940l.m60835i(listener, view);
            }
        });
    }

    public final void setRightNavigationIcon(@DrawableRes int i11) {
        getRightNavigationBtn().setImageResource(i11);
    }

    public final void setTitle(@NotNull String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        getTitleView().setText(title);
    }

    public final void setTitleStyle(@StyleRes int i11) {
        TextViewCompat.m7799q(getTitleView(), i11);
    }
}
