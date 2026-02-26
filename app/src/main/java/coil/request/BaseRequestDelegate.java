package coil.request;

import androidx.view.InterfaceC2178v;
import androidx.view.Lifecycle;
import com.taobao.process.interaction.utils.MonitorContants;
import kotlin.Metadata;
import kotlinx.coroutines.InterfaceC18512v1;

@Metadata(m57990d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\f\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\nJ\u0017\u0010\u000f\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m57991d2 = {"Lcoil/request/BaseRequestDelegate;", "Lcoil/request/RequestDelegate;", "Landroidx/lifecycle/Lifecycle;", MonitorContants.IpcTypeLifeCycle, "Lkotlinx/coroutines/v1;", "job", "<init>", "(Landroidx/lifecycle/Lifecycle;Lkotlinx/coroutines/v1;)V", "", "d", "()V", "c", "e", "Landroidx/lifecycle/v;", "owner", "onDestroy", "(Landroidx/lifecycle/v;)V", "a", "Landroidx/lifecycle/Lifecycle;", "b", "Lkotlinx/coroutines/v1;", "coil-base_release"}, m57992k = 1, m57993mv = {1, 7, 1}, m57995xi = 48)
/* loaded from: classes3.dex */
public final class BaseRequestDelegate extends RequestDelegate {

    /* renamed from: a, reason: from kotlin metadata */
    public final Lifecycle lifecycle;

    /* renamed from: b, reason: from kotlin metadata */
    public final InterfaceC18512v1 job;

    public BaseRequestDelegate(Lifecycle lifecycle, InterfaceC18512v1 interfaceC18512v1) {
        super(null);
        this.lifecycle = lifecycle;
        this.job = interfaceC18512v1;
    }

    @Override // coil.request.RequestDelegate
    /* renamed from: c */
    public void mo16344c() {
        this.lifecycle.mo10260d(this);
    }

    @Override // coil.request.RequestDelegate
    /* renamed from: d */
    public void mo16345d() {
        this.lifecycle.mo10257a(this);
    }

    /* renamed from: e */
    public void m16346e() {
        InterfaceC18512v1.a.m59396a(this.job, null, 1, null);
    }

    @Override // coil.request.RequestDelegate, androidx.view.InterfaceC2152i
    public void onDestroy(InterfaceC2178v owner) {
        m16346e();
    }
}
