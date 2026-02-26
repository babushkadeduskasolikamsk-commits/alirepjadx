package androidx.camera.core.processing.concurrent;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Size;
import androidx.camera.core.AbstractC0967c1;
import androidx.camera.core.ProcessingException;
import androidx.camera.core.SurfaceOutput;
import androidx.camera.core.impl.CameraInternal;
import androidx.camera.core.impl.utils.AbstractC1116o;
import androidx.camera.core.impl.utils.AbstractC1117p;
import androidx.camera.core.impl.utils.executor.AbstractC1101a;
import androidx.camera.core.processing.concurrent.DualSurfaceProcessorNode;
import androidx.core.util.AbstractC1614i;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import p254h1.AbstractC15002n;
import p254h1.InterfaceC14991c;
import p420n1.AbstractC19329t0;
import p420n1.C19311k0;
import p420n1.InterfaceC19321p0;
import p445o1.AbstractC19541c;
import p481p1.AbstractC20006e;

/* loaded from: classes3.dex */
public class DualSurfaceProcessorNode {

    /* renamed from: a */
    public final InterfaceC19321p0 f4037a;

    /* renamed from: b */
    public final CameraInternal f4038b;

    /* renamed from: c */
    public final CameraInternal f4039c;

    /* renamed from: d */
    public Out f4040d;

    /* renamed from: e */
    public AbstractC1166b f4041e;

    public static class Out extends HashMap<AbstractC19541c, C19311k0> {
    }

    /* renamed from: androidx.camera.core.processing.concurrent.DualSurfaceProcessorNode$a */
    public class C1165a implements InterfaceC14991c {

        /* renamed from: a */
        public final /* synthetic */ C19311k0 f4042a;

        public C1165a(C19311k0 c19311k0) {
            this.f4042a = c19311k0;
        }

        @Override // p254h1.InterfaceC14991c
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(SurfaceOutput surfaceOutput) {
            AbstractC1614i.m7168g(surfaceOutput);
            try {
                DualSurfaceProcessorNode.this.f4037a.mo4705d(surfaceOutput);
            } catch (ProcessingException e11) {
                AbstractC0967c1.m3809d("DualSurfaceProcessorNode", "Failed to send SurfaceOutput to SurfaceProcessor.", e11);
            }
        }

        @Override // p254h1.InterfaceC14991c
        public void onFailure(Throwable th2) {
            if (this.f4042a.m61986t() == 2 && (th2 instanceof CancellationException)) {
                AbstractC0967c1.m3806a("DualSurfaceProcessorNode", "Downstream VideoCapture failed to provide Surface.");
                return;
            }
            AbstractC0967c1.m3818m("DualSurfaceProcessorNode", "Downstream node failed to provide Surface. Target: " + AbstractC19329t0.m62030a(this.f4042a.m61986t()), th2);
        }
    }

    /* renamed from: androidx.camera.core.processing.concurrent.DualSurfaceProcessorNode$b */
    public static abstract class AbstractC1166b {
        /* renamed from: d */
        public static AbstractC1166b m4641d(C19311k0 c19311k0, C19311k0 c19311k02, List list) {
            return new C1167a(c19311k0, c19311k02, list);
        }

        /* renamed from: a */
        public abstract List mo4642a();

        /* renamed from: b */
        public abstract C19311k0 mo4643b();

        /* renamed from: c */
        public abstract C19311k0 mo4644c();
    }

    public DualSurfaceProcessorNode(CameraInternal cameraInternal, CameraInternal cameraInternal2, InterfaceC19321p0 interfaceC19321p0) {
        this.f4038b = cameraInternal;
        this.f4039c = cameraInternal2;
        this.f4037a = interfaceC19321p0;
    }

    /* renamed from: a */
    public static /* synthetic */ void m4632a(DualSurfaceProcessorNode dualSurfaceProcessorNode) {
        Out out = dualSurfaceProcessorNode.f4040d;
        if (out != null) {
            Iterator<C19311k0> it = out.values().iterator();
            while (it.hasNext()) {
                it.next().m61975i();
            }
        }
    }

    /* renamed from: c */
    public final void m4634c(CameraInternal cameraInternal, CameraInternal cameraInternal2, C19311k0 c19311k0, C19311k0 c19311k02, Map.Entry entry) {
        C19311k0 c19311k03 = (C19311k0) entry.getValue();
        Size sizeMo4149e = c19311k0.m61985s().mo4149e();
        Rect rectMo64279a = ((AbstractC19541c) entry.getKey()).mo62568a().mo64279a();
        if (!c19311k0.m61987u()) {
            cameraInternal = null;
        }
        SurfaceOutput.AbstractC0947a abstractC0947aM3687f = SurfaceOutput.AbstractC0947a.m3687f(sizeMo4149e, rectMo64279a, cameraInternal, ((AbstractC19541c) entry.getKey()).mo62568a().mo64281c(), ((AbstractC19541c) entry.getKey()).mo62568a().mo64285g());
        Size sizeMo4149e2 = c19311k02.m61985s().mo4149e();
        Rect rectMo64279a2 = ((AbstractC19541c) entry.getKey()).mo62569b().mo64279a();
        if (!c19311k02.m61987u()) {
            cameraInternal2 = null;
        }
        AbstractC15002n.m52414j(c19311k03.m61976j(((AbstractC19541c) entry.getKey()).mo62568a().mo64280b(), abstractC0947aM3687f, SurfaceOutput.AbstractC0947a.m3687f(sizeMo4149e2, rectMo64279a2, cameraInternal2, ((AbstractC19541c) entry.getKey()).mo62569b().mo64281c(), ((AbstractC19541c) entry.getKey()).mo62569b().mo64285g())), new C1165a(c19311k03), AbstractC1101a.m4333d());
    }

    /* renamed from: d */
    public void m4635d() {
        this.f4037a.mo62005a();
        AbstractC1116o.m4404d(new Runnable() { // from class: o1.o
            @Override // java.lang.Runnable
            public final void run() {
                DualSurfaceProcessorNode.m4632a(this.f57448a);
            }
        });
    }

    /* renamed from: e */
    public final void m4636e(CameraInternal cameraInternal, CameraInternal cameraInternal2, C19311k0 c19311k0, C19311k0 c19311k02, Map map) {
        for (final Map.Entry entry : map.entrySet()) {
            final CameraInternal cameraInternal3 = cameraInternal;
            final CameraInternal cameraInternal4 = cameraInternal2;
            final C19311k0 c19311k03 = c19311k0;
            final C19311k0 c19311k04 = c19311k02;
            m4634c(cameraInternal3, cameraInternal4, c19311k03, c19311k04, entry);
            ((C19311k0) entry.getValue()).m61971e(new Runnable() { // from class: o1.p
                @Override // java.lang.Runnable
                public final void run() {
                    this.f57449a.m4634c(cameraInternal3, cameraInternal4, c19311k03, c19311k04, entry);
                }
            });
            cameraInternal = cameraInternal3;
            cameraInternal2 = cameraInternal4;
            c19311k0 = c19311k03;
            c19311k02 = c19311k04;
        }
    }

    /* renamed from: f */
    public final void m4637f(CameraInternal cameraInternal, C19311k0 c19311k0, Map map, boolean z11) {
        try {
            this.f4037a.mo4704b(c19311k0.m61978l(cameraInternal, z11));
        } catch (ProcessingException e11) {
            AbstractC0967c1.m3809d("DualSurfaceProcessorNode", "Failed to send SurfaceRequest to SurfaceProcessor.", e11);
        }
    }

    /* renamed from: g */
    public Out m4638g(AbstractC1166b abstractC1166b) {
        AbstractC1116o.m4401a();
        this.f4041e = abstractC1166b;
        this.f4040d = new Out();
        C19311k0 c19311k0Mo4643b = this.f4041e.mo4643b();
        C19311k0 c19311k0Mo4644c = this.f4041e.mo4644c();
        for (AbstractC19541c abstractC19541c : this.f4041e.mo4642a()) {
            this.f4040d.put(abstractC19541c, m4639h(c19311k0Mo4643b, abstractC19541c.mo62568a()));
        }
        m4637f(this.f4038b, c19311k0Mo4643b, this.f4040d, true);
        m4637f(this.f4039c, c19311k0Mo4644c, this.f4040d, false);
        m4636e(this.f4038b, this.f4039c, c19311k0Mo4643b, c19311k0Mo4644c, this.f4040d);
        return this.f4040d;
    }

    /* renamed from: h */
    public final C19311k0 m4639h(C19311k0 c19311k0, AbstractC20006e abstractC20006e) {
        Rect rectMo64279a = abstractC20006e.mo64279a();
        int iMo64281c = abstractC20006e.mo64281c();
        boolean zMo64285g = abstractC20006e.mo64285g();
        Matrix matrix = new Matrix();
        AbstractC1614i.m7162a(AbstractC1117p.m4414j(AbstractC1117p.m4410f(rectMo64279a, iMo64281c), abstractC20006e.mo64282d()));
        Rect rectM4421q = AbstractC1117p.m4421q(abstractC20006e.mo64282d());
        return new C19311k0(abstractC20006e.mo64283e(), abstractC20006e.mo64280b(), c19311k0.m61985s().mo4151g().mo4156e(abstractC20006e.mo64282d()).mo4152a(), matrix, false, rectM4421q, c19311k0.m61983q() - iMo64281c, -1, c19311k0.m61989w() != zMo64285g);
    }
}
