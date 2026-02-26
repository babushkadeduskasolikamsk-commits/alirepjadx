package coil.request;

import androidx.view.InterfaceC2176u;
import androidx.view.InterfaceC2178v;
import androidx.view.Lifecycle;
import coil.ImageLoader;
import coil.util.AbstractC3826j;
import coil.util.Lifecycles;
import com.taobao.process.interaction.utils.MonitorContants;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlinx.coroutines.InterfaceC18512v1;
import p410m6.InterfaceC19042b;

@Metadata(m57990d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0000\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0012\u0010\u0010J\u000f\u0010\u0013\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0013\u0010\u0010J\u0017\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0018R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0018\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u001dR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u001e¨\u0006\u001f"}, m57991d2 = {"Lcoil/request/ViewTargetRequestDelegate;", "Lcoil/request/RequestDelegate;", "Lcoil/ImageLoader;", "imageLoader", "Lcoil/request/g;", "initialRequest", "Lm6/b;", "target", "Landroidx/lifecycle/Lifecycle;", MonitorContants.IpcTypeLifeCycle, "Lkotlinx/coroutines/v1;", "job", "<init>", "(Lcoil/ImageLoader;Lcoil/request/g;Lm6/b;Landroidx/lifecycle/Lifecycle;Lkotlinx/coroutines/v1;)V", "", "f", "()V", "a", "d", "e", "Landroidx/lifecycle/v;", "owner", "onDestroy", "(Landroidx/lifecycle/v;)V", "Lcoil/ImageLoader;", "b", "Lcoil/request/g;", "c", "Lm6/b;", "Landroidx/lifecycle/Lifecycle;", "Lkotlinx/coroutines/v1;", "coil-base_release"}, m57992k = 1, m57993mv = {1, 7, 1}, m57995xi = 48)
/* loaded from: classes3.dex */
public final class ViewTargetRequestDelegate extends RequestDelegate {

    /* renamed from: a, reason: from kotlin metadata */
    public final ImageLoader imageLoader;

    /* renamed from: b, reason: from kotlin metadata */
    public final C3795g initialRequest;

    /* renamed from: c, reason: from kotlin metadata */
    public final InterfaceC19042b target;

    /* renamed from: d, reason: from kotlin metadata */
    public final Lifecycle lifecycle;

    /* renamed from: e, reason: from kotlin metadata */
    public final InterfaceC18512v1 job;

    public ViewTargetRequestDelegate(ImageLoader imageLoader, C3795g c3795g, InterfaceC19042b interfaceC19042b, Lifecycle lifecycle, InterfaceC18512v1 interfaceC18512v1) {
        super(null);
        this.imageLoader = imageLoader;
        this.initialRequest = c3795g;
        this.target = interfaceC19042b;
        this.lifecycle = lifecycle;
        this.job = interfaceC18512v1;
    }

    @Override // coil.request.RequestDelegate
    /* renamed from: a */
    public void mo16347a() {
        if (this.target.getView().isAttachedToWindow()) {
            return;
        }
        AbstractC3826j.m16540k(this.target.getView()).m16352c(this);
        throw new CancellationException("'ViewTarget.view' must be attached to a window.");
    }

    @Override // coil.request.RequestDelegate
    /* renamed from: d */
    public void mo16345d() {
        this.lifecycle.mo10257a(this);
        InterfaceC19042b interfaceC19042b = this.target;
        if (interfaceC19042b instanceof InterfaceC2176u) {
            Lifecycles.m16504b(this.lifecycle, (InterfaceC2176u) interfaceC19042b);
        }
        AbstractC3826j.m16540k(this.target.getView()).m16352c(this);
    }

    /* renamed from: e */
    public void m16348e() {
        InterfaceC18512v1.a.m59396a(this.job, null, 1, null);
        InterfaceC19042b interfaceC19042b = this.target;
        if (interfaceC19042b instanceof InterfaceC2176u) {
            this.lifecycle.mo10260d((InterfaceC2176u) interfaceC19042b);
        }
        this.lifecycle.mo10260d(this);
    }

    /* renamed from: f */
    public final void m16349f() {
        this.imageLoader.mo16060a(this.initialRequest);
    }

    @Override // coil.request.RequestDelegate, androidx.view.InterfaceC2152i
    public void onDestroy(InterfaceC2178v owner) {
        AbstractC3826j.m16540k(this.target.getView()).m16350a();
    }
}
