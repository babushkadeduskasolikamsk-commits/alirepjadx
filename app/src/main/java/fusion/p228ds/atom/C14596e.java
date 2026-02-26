package fusion.p228ds.atom;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.drawable.LayerDrawable;
import android.view.View;
import androidx.swiperefreshlayout.widget.CircularProgressDrawable;
import com.fusion.engine.utils.AbstractC8661e;
import fusion.p228ds.parser.node.old.C14632a;
import kotlin.jvm.internal.Intrinsics;
import uy.AbstractC22301e;

/* renamed from: fusion.ds.atom.e */
/* loaded from: classes3.dex */
public final class C14596e extends View {

    /* renamed from: a */
    public final CircularProgressDrawable f43126a;

    /* renamed from: b */
    public final CircularProgressDrawable f43127b;

    /* renamed from: c */
    public final LayerDrawable f43128c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C14596e(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        CircularProgressDrawable circularProgressDrawable = new CircularProgressDrawable(context);
        this.f43126a = circularProgressDrawable;
        CircularProgressDrawable circularProgressDrawable2 = new CircularProgressDrawable(context);
        this.f43127b = circularProgressDrawable2;
        this.f43128c = new LayerDrawable(new CircularProgressDrawable[]{circularProgressDrawable2, circularProgressDrawable});
    }

    /* renamed from: a */
    public final void m51277a() {
        this.f43127b.m13184e(0.0f, 1.0f);
        m51279c();
        setBackground(this.f43128c);
    }

    /* renamed from: b */
    public final void m51278b(C14632a c14632a) {
        int iM32805g;
        AbstractC22301e abstractC22301eM33368s = c14632a.m33368s();
        int iM32804f = 0;
        if (abstractC22301eM33368s != null) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            iM32805g = AbstractC8661e.m32805g(abstractC22301eM33368s, context);
        } else {
            iM32805g = 0;
        }
        AbstractC22301e.b bVar = (AbstractC22301e.b) c14632a.m51523D().getValue();
        if (bVar != null) {
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            iM32804f = AbstractC8661e.m32804f(bVar, context2);
        }
        float f11 = (iM32805g / 2) - iM32804f;
        this.f43126a.setCenterRadius(f11);
        float f12 = iM32804f;
        this.f43126a.setStrokeWidth(f12);
        this.f43127b.setCenterRadius(f11);
        this.f43127b.setStrokeWidth(f12);
    }

    /* renamed from: c */
    public final void m51279c() {
        if (getVisibility() == 0 && isAttachedToWindow()) {
            if (this.f43126a.isRunning()) {
                return;
            }
            this.f43126a.start();
        } else if (this.f43126a.isRunning()) {
            this.f43126a.stop();
        }
    }

    /* renamed from: d */
    public final void m51280d(C14632a node) {
        boolean z11;
        Intrinsics.checkNotNullParameter(node, "node");
        boolean z12 = true;
        if (node.mo33037j().m33379e().mo33159c() || node.m51523D().mo33159c()) {
            m51278b(node);
            z11 = true;
        } else {
            z11 = false;
        }
        if (node.m51522C().mo33159c()) {
            Long l11 = (Long) node.m51522C().getValue();
            this.f43126a.setColorSchemeColors(l11 != null ? (int) l11.longValue() : 0);
            z11 = true;
        }
        if (node.m51521B().mo33159c()) {
            Long l12 = (Long) node.m51521B().getValue();
            int iLongValue = l12 != null ? (int) l12.longValue() : 0;
            this.f43127b.setColorSchemeColors(iLongValue);
            this.f43127b.setAlpha(Color.alpha(iLongValue));
            z11 = true;
        }
        if (node.m51524E().mo33159c()) {
            Object value = node.m51524E().getValue();
            Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.Boolean");
            this.f43126a.setStrokeCap(((Boolean) value).booleanValue() ? Paint.Cap.ROUND : Paint.Cap.SQUARE);
        } else {
            z12 = z11;
        }
        if (z12) {
            m51277a();
        }
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        m51279c();
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m51279c();
    }

    @Override // android.view.View
    public void setVisibility(int i11) {
        super.setVisibility(i11);
        m51279c();
    }
}
