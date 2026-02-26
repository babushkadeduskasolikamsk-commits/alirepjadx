package androidx.camera.core.processing;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import androidx.camera.core.AbstractC0967c1;
import androidx.camera.core.ProcessingException;
import androidx.camera.core.SurfaceOutput;
import androidx.camera.core.SurfaceRequest;
import androidx.camera.core.impl.CameraInternal;
import androidx.camera.core.impl.utils.AbstractC1116o;
import androidx.camera.core.impl.utils.AbstractC1117p;
import androidx.camera.core.impl.utils.executor.AbstractC1101a;
import androidx.camera.core.processing.SurfaceProcessorNode;
import androidx.core.util.AbstractC1614i;
import androidx.core.util.InterfaceC1607b;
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
import p481p1.AbstractC20006e;

/* loaded from: classes3.dex */
public class SurfaceProcessorNode {

    /* renamed from: a */
    public final InterfaceC19321p0 f4029a;

    /* renamed from: b */
    public final CameraInternal f4030b;

    /* renamed from: c */
    public Out f4031c;

    /* renamed from: d */
    public AbstractC1163b f4032d;

    public static class Out extends HashMap<AbstractC20006e, C19311k0> {
    }

    /* renamed from: androidx.camera.core.processing.SurfaceProcessorNode$a */
    public class C1162a implements InterfaceC14991c {

        /* renamed from: a */
        public final /* synthetic */ C19311k0 f4033a;

        public C1162a(C19311k0 c19311k0) {
            this.f4033a = c19311k0;
        }

        @Override // p254h1.InterfaceC14991c
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(SurfaceOutput surfaceOutput) {
            AbstractC1614i.m7168g(surfaceOutput);
            try {
                SurfaceProcessorNode.this.f4029a.mo4705d(surfaceOutput);
            } catch (ProcessingException e11) {
                AbstractC0967c1.m3809d("SurfaceProcessorNode", "Failed to send SurfaceOutput to SurfaceProcessor.", e11);
            }
        }

        @Override // p254h1.InterfaceC14991c
        public void onFailure(Throwable th2) {
            if (this.f4033a.m61986t() == 2 && (th2 instanceof CancellationException)) {
                AbstractC0967c1.m3806a("SurfaceProcessorNode", "Downstream VideoCapture failed to provide Surface.");
                return;
            }
            AbstractC0967c1.m3818m("SurfaceProcessorNode", "Downstream node failed to provide Surface. Target: " + AbstractC19329t0.m62030a(this.f4033a.m61986t()), th2);
        }
    }

    /* renamed from: androidx.camera.core.processing.SurfaceProcessorNode$b */
    public static abstract class AbstractC1163b {
        /* renamed from: c */
        public static AbstractC1163b m4629c(C19311k0 c19311k0, List list) {
            return new C1164a(c19311k0, list);
        }

        /* renamed from: a */
        public abstract List mo4630a();

        /* renamed from: b */
        public abstract C19311k0 mo4631b();
    }

    public SurfaceProcessorNode(CameraInternal cameraInternal, InterfaceC19321p0 interfaceC19321p0) {
        this.f4030b = cameraInternal;
        this.f4029a = interfaceC19321p0;
    }

    /* renamed from: b */
    public static /* synthetic */ void m4618b(Map map, SurfaceRequest.AbstractC0953f abstractC0953f) {
        for (Map.Entry entry : map.entrySet()) {
            int iMo3727b = abstractC0953f.mo3727b() - ((AbstractC20006e) entry.getKey()).mo64281c();
            if (((AbstractC20006e) entry.getKey()).mo64285g()) {
                iMo3727b = -iMo3727b;
            }
            ((C19311k0) entry.getValue()).m61992z(AbstractC1117p.m4426v(iMo3727b), -1);
        }
    }

    /* renamed from: c */
    public static /* synthetic */ void m4619c(SurfaceProcessorNode surfaceProcessorNode) {
        Out out = surfaceProcessorNode.f4031c;
        if (out != null) {
            Iterator<C19311k0> it = out.values().iterator();
            while (it.hasNext()) {
                it.next().m61975i();
            }
        }
    }

    /* renamed from: d */
    public final void m4620d(C19311k0 c19311k0, Map.Entry entry) {
        C19311k0 c19311k02 = (C19311k0) entry.getValue();
        AbstractC15002n.m52414j(c19311k02.m61976j(((AbstractC20006e) entry.getKey()).mo64280b(), SurfaceOutput.AbstractC0947a.m3687f(c19311k0.m61985s().mo4149e(), ((AbstractC20006e) entry.getKey()).mo64279a(), c19311k0.m61987u() ? this.f4030b : null, ((AbstractC20006e) entry.getKey()).mo64281c(), ((AbstractC20006e) entry.getKey()).mo64285g()), null), new C1162a(c19311k02), AbstractC1101a.m4333d());
    }

    /* renamed from: e */
    public InterfaceC19321p0 m4621e() {
        return this.f4029a;
    }

    /* renamed from: f */
    public void m4622f() {
        this.f4029a.mo62005a();
        AbstractC1116o.m4404d(new Runnable() { // from class: n1.s0
            @Override // java.lang.Runnable
            public final void run() {
                SurfaceProcessorNode.m4619c(this.f56620a);
            }
        });
    }

    /* renamed from: g */
    public final void m4623g(final C19311k0 c19311k0, Map map) {
        for (final Map.Entry entry : map.entrySet()) {
            m4620d(c19311k0, entry);
            ((C19311k0) entry.getValue()).m61971e(new Runnable() { // from class: n1.q0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f56604a.m4620d(c19311k0, entry);
                }
            });
        }
    }

    /* renamed from: h */
    public final void m4624h(C19311k0 c19311k0) {
        try {
            this.f4029a.mo4704b(c19311k0.m61977k(this.f4030b));
        } catch (ProcessingException e11) {
            AbstractC0967c1.m3809d("SurfaceProcessorNode", "Failed to send SurfaceRequest to SurfaceProcessor.", e11);
        }
    }

    /* renamed from: i */
    public void m4625i(C19311k0 c19311k0, final Map map) {
        c19311k0.m61972f(new InterfaceC1607b() { // from class: n1.r0
            @Override // androidx.core.util.InterfaceC1607b
            public final void accept(Object obj) {
                SurfaceProcessorNode.m4618b(map, (SurfaceRequest.AbstractC0953f) obj);
            }
        });
    }

    /* renamed from: j */
    public Out m4626j(AbstractC1163b abstractC1163b) {
        AbstractC1116o.m4401a();
        this.f4032d = abstractC1163b;
        this.f4031c = new Out();
        C19311k0 c19311k0Mo4631b = abstractC1163b.mo4631b();
        for (AbstractC20006e abstractC20006e : abstractC1163b.mo4630a()) {
            this.f4031c.put(abstractC20006e, m4627k(c19311k0Mo4631b, abstractC20006e));
        }
        m4624h(c19311k0Mo4631b);
        m4623g(c19311k0Mo4631b, this.f4031c);
        m4625i(c19311k0Mo4631b, this.f4031c);
        return this.f4031c;
    }

    /* renamed from: k */
    public final C19311k0 m4627k(C19311k0 c19311k0, AbstractC20006e abstractC20006e) {
        Rect rectM4421q;
        Rect rectMo64279a = abstractC20006e.mo64279a();
        int iMo64281c = abstractC20006e.mo64281c();
        boolean zMo64285g = abstractC20006e.mo64285g();
        Matrix matrix = new Matrix(c19311k0.m61984r());
        Matrix matrixM4409e = AbstractC1117p.m4409e(new RectF(rectMo64279a), AbstractC1117p.m4423s(abstractC20006e.mo64282d()), iMo64281c, zMo64285g);
        matrix.postConcat(matrixM4409e);
        AbstractC1614i.m7162a(AbstractC1117p.m4414j(AbstractC1117p.m4410f(rectMo64279a, iMo64281c), abstractC20006e.mo64282d()));
        if (abstractC20006e.mo64286k()) {
            AbstractC1614i.m7163b(abstractC20006e.mo64279a().contains(c19311k0.m61980n()), String.format("Output crop rect %s must contain input crop rect %s", abstractC20006e.mo64279a(), c19311k0.m61980n()));
            rectM4421q = new Rect();
            RectF rectF = new RectF(c19311k0.m61980n());
            matrixM4409e.mapRect(rectF);
            rectF.round(rectM4421q);
        } else {
            rectM4421q = AbstractC1117p.m4421q(abstractC20006e.mo64282d());
        }
        Rect rect = rectM4421q;
        return new C19311k0(abstractC20006e.mo64283e(), abstractC20006e.mo64280b(), c19311k0.m61985s().mo4151g().mo4156e(abstractC20006e.mo64282d()).mo4152a(), matrix, false, rect, c19311k0.m61983q() - iMo64281c, -1, c19311k0.m61989w() != zMo64285g);
    }
}
