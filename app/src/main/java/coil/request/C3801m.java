package coil.request;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.view.Lifecycle;
import coil.ImageLoader;
import coil.size.AbstractC3809c;
import coil.size.C3813g;
import coil.size.Scale;
import coil.util.AbstractC3817a;
import coil.util.AbstractC3822f;
import coil.util.AbstractC3824h;
import coil.util.AbstractC3826j;
import coil.util.AbstractC3830n;
import coil.util.ComponentCallbacks2C3836t;
import coil.util.InterfaceC3834r;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.InterfaceC18512v1;
import p410m6.InterfaceC19041a;
import p410m6.InterfaceC19042b;

/* renamed from: coil.request.m */
/* loaded from: classes3.dex */
public final class C3801m {

    /* renamed from: a */
    public final ImageLoader f13072a;

    /* renamed from: b */
    public final ComponentCallbacks2C3836t f13073b;

    /* renamed from: c */
    public final AbstractC3830n f13074c;

    public C3801m(ImageLoader imageLoader, ComponentCallbacks2C3836t componentCallbacks2C3836t, InterfaceC3834r interfaceC3834r) {
        this.f13072a = imageLoader;
        this.f13073b = componentCallbacks2C3836t;
        this.f13074c = AbstractC3822f.m16521a(interfaceC3834r);
    }

    /* renamed from: a */
    public final boolean m16464a(C3799k c3799k) {
        return !AbstractC3817a.m16509d(c3799k.m16448f()) || this.f13074c.mo16562b();
    }

    /* renamed from: b */
    public final C3792d m16465b(C3795g c3795g, Throwable th2) {
        Drawable drawableM16425t;
        if (!(th2 instanceof NullRequestDataException) || (drawableM16425t = c3795g.m16426u()) == null) {
            drawableM16425t = c3795g.m16425t();
        }
        return new C3792d(drawableM16425t, c3795g, th2);
    }

    /* renamed from: c */
    public final boolean m16466c(C3795g c3795g, Bitmap.Config config) {
        if (!AbstractC3817a.m16509d(config)) {
            return true;
        }
        if (!c3795g.m16413h()) {
            return false;
        }
        InterfaceC19041a interfaceC19041aM16407M = c3795g.m16407M();
        if (interfaceC19041aM16407M instanceof InterfaceC19042b) {
            View view = ((InterfaceC19042b) interfaceC19041aM16407M).getView();
            if (view.isAttachedToWindow() && !view.isHardwareAccelerated()) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: d */
    public final boolean m16467d(C3795g c3795g, C3813g c3813g) {
        return m16466c(c3795g, c3795g.m16415j()) && this.f13074c.mo16561a(c3813g);
    }

    /* renamed from: e */
    public final boolean m16468e(C3795g c3795g) {
        return c3795g.m16409O().isEmpty() || ArraysKt.contains(AbstractC3826j.m16543n(), c3795g.m16415j());
    }

    /* renamed from: f */
    public final C3799k m16469f(C3795g c3795g, C3813g c3813g) {
        Bitmap.Config configM16415j = (m16468e(c3795g) && m16467d(c3795g, c3813g)) ? c3795g.m16415j() : Bitmap.Config.ARGB_8888;
        CachePolicy cachePolicyM16398D = this.f13073b.m16571b() ? c3795g.m16398D() : CachePolicy.DISABLED;
        boolean z11 = c3795g.m16414i() && c3795g.m16409O().isEmpty() && configM16415j != Bitmap.Config.ALPHA_8;
        AbstractC3809c abstractC3809cM16491d = c3813g.m16491d();
        AbstractC3809c.b bVar = AbstractC3809c.b.f13092a;
        return new C3799k(c3795g.m16417l(), configM16415j, c3795g.m16416k(), c3813g, (Intrinsics.areEqual(abstractC3809cM16491d, bVar) || Intrinsics.areEqual(c3813g.m16490c(), bVar)) ? Scale.FIT : c3795g.m16404J(), AbstractC3824h.m16523a(c3795g), z11, c3795g.m16403I(), c3795g.m16423r(), c3795g.m16429x(), c3795g.m16406L(), c3795g.m16399E(), c3795g.m16397C(), c3795g.m16424s(), cachePolicyM16398D);
    }

    /* renamed from: g */
    public final RequestDelegate m16470g(C3795g c3795g, InterfaceC18512v1 interfaceC18512v1) {
        Lifecycle lifecycleM16431z = c3795g.m16431z();
        InterfaceC19041a interfaceC19041aM16407M = c3795g.m16407M();
        return interfaceC19041aM16407M instanceof InterfaceC19042b ? new ViewTargetRequestDelegate(this.f13072a, c3795g, (InterfaceC19042b) interfaceC19041aM16407M, lifecycleM16431z, interfaceC18512v1) : new BaseRequestDelegate(lifecycleM16431z, interfaceC18512v1);
    }
}
