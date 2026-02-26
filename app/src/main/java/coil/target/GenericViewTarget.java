package coil.target;

import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.view.AbstractC2150h;
import androidx.view.InterfaceC2152i;
import androidx.view.InterfaceC2178v;
import com.p125uc.webview.export.internal.interfaces.IWaStat;
import com.p125uc.webview.export.media.MessageID;
import kotlin.Metadata;
import p410m6.InterfaceC19042b;
import p425n6.InterfaceC19393c;

@Metadata(m57990d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0006\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u00032\u00020\u00042\u00020\u0005B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000e\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000e\u0010\fJ\u0017\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0010\u0010\fJ\u0017\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0015\u0010\u0014J\u0019\u0010\u0017\u001a\u00020\n2\b\u0010\u0016\u001a\u0004\u0018\u00010\bH\u0004¢\u0006\u0004\b\u0017\u0010\fJ\u000f\u0010\u0018\u001a\u00020\nH\u0004¢\u0006\u0004\b\u0018\u0010\u0007R\u0016\u0010\u001b\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u001aR\u001e\u0010\u0016\u001a\u0004\u0018\u00010\b8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\f¨\u0006\u001f"}, m57991d2 = {"Lcoil/target/GenericViewTarget;", "Landroid/view/View;", "T", "Lm6/b;", "Ln6/c;", "Landroidx/lifecycle/i;", "<init>", "()V", "Landroid/graphics/drawable/Drawable;", "placeholder", "", "c", "(Landroid/graphics/drawable/Drawable;)V", "error", "d", IWaStat.KEY_VERIFY_RESULT, "a", "Landroidx/lifecycle/v;", "owner", "onStart", "(Landroidx/lifecycle/v;)V", MessageID.onStop, "drawable", "i", "h", "", "Z", "isStarted", "e", "()Landroid/graphics/drawable/Drawable;", "f", "coil-base_release"}, m57992k = 1, m57993mv = {1, 7, 1}, m57995xi = 48)
/* loaded from: classes3.dex */
public abstract class GenericViewTarget<T extends View> implements InterfaceC19042b, InterfaceC19393c, InterfaceC2152i {

    /* renamed from: a, reason: from kotlin metadata */
    public boolean isStarted;

    @Override // p410m6.InterfaceC19041a
    /* renamed from: a */
    public void mo16495a(Drawable result) {
        m16501i(result);
    }

    @Override // androidx.view.InterfaceC2152i
    /* renamed from: b */
    public /* synthetic */ void mo9208b(InterfaceC2178v interfaceC2178v) {
        AbstractC2150h.m10350a(this, interfaceC2178v);
    }

    @Override // p410m6.InterfaceC19041a
    /* renamed from: c */
    public void mo16496c(Drawable placeholder) {
        m16501i(placeholder);
    }

    @Override // p410m6.InterfaceC19041a
    /* renamed from: d */
    public void mo16497d(Drawable error) {
        m16501i(error);
    }

    /* renamed from: e */
    public abstract Drawable mo16498e();

    /* renamed from: f */
    public abstract void mo16499f(Drawable drawable);

    /* renamed from: h */
    public final void m16500h() {
        Object objMo16498e = mo16498e();
        Animatable animatable = objMo16498e instanceof Animatable ? (Animatable) objMo16498e : null;
        if (animatable == null) {
            return;
        }
        if (this.isStarted) {
            animatable.start();
        } else {
            animatable.stop();
        }
    }

    /* renamed from: i */
    public final void m16501i(Drawable drawable) {
        Object objMo16498e = mo16498e();
        Animatable animatable = objMo16498e instanceof Animatable ? (Animatable) objMo16498e : null;
        if (animatable != null) {
            animatable.stop();
        }
        mo16499f(drawable);
        m16500h();
    }

    @Override // androidx.view.InterfaceC2152i
    public /* synthetic */ void onDestroy(InterfaceC2178v interfaceC2178v) {
        AbstractC2150h.m10351b(this, interfaceC2178v);
    }

    @Override // androidx.view.InterfaceC2152i
    public /* synthetic */ void onPause(InterfaceC2178v interfaceC2178v) {
        AbstractC2150h.m10352c(this, interfaceC2178v);
    }

    @Override // androidx.view.InterfaceC2152i
    public /* synthetic */ void onResume(InterfaceC2178v interfaceC2178v) {
        AbstractC2150h.m10353d(this, interfaceC2178v);
    }

    @Override // androidx.view.InterfaceC2152i
    public void onStart(InterfaceC2178v owner) {
        this.isStarted = true;
        m16500h();
    }

    @Override // androidx.view.InterfaceC2152i
    public void onStop(InterfaceC2178v owner) {
        this.isStarted = false;
        m16500h();
    }
}
