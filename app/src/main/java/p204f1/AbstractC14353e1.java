package p204f1;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Rect;
import androidx.camera.core.ImageCapture;
import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.InterfaceC1197x0;
import androidx.camera.core.impl.utils.AbstractC1116o;
import androidx.core.util.AbstractC1614i;
import java.util.List;
import java.util.concurrent.Executor;
import p315j$.util.Objects;
import p379l1.C18828a;

/* renamed from: f1.e1 */
/* loaded from: classes3.dex */
public abstract class AbstractC14353e1 {

    /* renamed from: a */
    public int f42475a = new C18828a().m60525a();

    /* renamed from: f1.e1$a */
    public interface a {
        /* renamed from: b */
        void mo50633b(AbstractC14353e1 abstractC14353e1);
    }

    /* renamed from: a */
    public static /* synthetic */ void m50611a(AbstractC14353e1 abstractC14353e1, ImageCaptureException imageCaptureException) {
        abstractC14353e1.mo50621j();
        if (abstractC14353e1.mo50623l() == null) {
            throw new IllegalStateException("One and only one callback is allowed.");
        }
        ImageCapture.InterfaceC0940f interfaceC0940fMo50623l = abstractC14353e1.mo50623l();
        Objects.requireNonNull(interfaceC0940fMo50623l);
        interfaceC0940fMo50623l.mo3646c(imageCaptureException);
    }

    /* renamed from: b */
    public static /* synthetic */ void m50612b(AbstractC14353e1 abstractC14353e1, ImageCapture.C0942h c0942h) {
        ImageCapture.InterfaceC0940f interfaceC0940fMo50623l = abstractC14353e1.mo50623l();
        Objects.requireNonNull(interfaceC0940fMo50623l);
        Objects.requireNonNull(c0942h);
        interfaceC0940fMo50623l.mo3647d(c0942h);
    }

    /* renamed from: c */
    public static /* synthetic */ void m50613c(AbstractC14353e1 abstractC14353e1, InterfaceC1197x0 interfaceC1197x0) {
        abstractC14353e1.mo50621j();
        throw null;
    }

    /* renamed from: d */
    public static /* synthetic */ void m50614d(AbstractC14353e1 abstractC14353e1, Bitmap bitmap) {
        if (abstractC14353e1.mo50623l() != null) {
            abstractC14353e1.mo50623l().mo3644a(bitmap);
        } else {
            abstractC14353e1.mo50621j();
        }
    }

    /* renamed from: e */
    public static /* synthetic */ void m50615e(AbstractC14353e1 abstractC14353e1, int i11) {
        if (abstractC14353e1.mo50623l() != null) {
            abstractC14353e1.mo50623l().onCaptureProcessProgressed(i11);
        } else {
            abstractC14353e1.mo50621j();
        }
    }

    /* renamed from: q */
    public static AbstractC14353e1 m50616q(Executor executor, ImageCapture.AbstractC0939e abstractC0939e, ImageCapture.InterfaceC0940f interfaceC0940f, ImageCapture.C0941g c0941g, Rect rect, Matrix matrix, int i11, int i12, int i13, List list) {
        AbstractC1614i.m7163b((interfaceC0940f == null) == (c0941g == null), "onDiskCallback and outputFileOptions should be both null or both non-null.");
        AbstractC1614i.m7163b(!(interfaceC0940f == null), "One and only one on-disk or in-memory callback should be present.");
        return new C14358h(executor, abstractC0939e, interfaceC0940f, c0941g, rect, matrix, i11, i12, i13, list);
    }

    /* renamed from: f */
    public boolean m50617f() {
        AbstractC1116o.m4401a();
        int i11 = this.f42475a;
        if (i11 <= 0) {
            return false;
        }
        this.f42475a = i11 - 1;
        return true;
    }

    /* renamed from: g */
    public abstract Executor mo50618g();

    /* renamed from: h */
    public abstract int mo50619h();

    /* renamed from: i */
    public abstract Rect mo50620i();

    /* renamed from: j */
    public abstract ImageCapture.AbstractC0939e mo50621j();

    /* renamed from: k */
    public abstract int mo50622k();

    /* renamed from: l */
    public abstract ImageCapture.InterfaceC0940f mo50623l();

    /* renamed from: m */
    public abstract ImageCapture.C0941g mo50624m();

    /* renamed from: n */
    public abstract int mo50625n();

    /* renamed from: o */
    public abstract Matrix mo50626o();

    /* renamed from: p */
    public abstract List mo50627p();

    /* renamed from: r */
    public void m50628r(final int i11) {
        mo50618g().execute(new Runnable() { // from class: f1.a1
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC14353e1.m50615e(this.f42447a, i11);
            }
        });
    }

    /* renamed from: s */
    public void m50629s(final ImageCaptureException imageCaptureException) {
        mo50618g().execute(new Runnable() { // from class: f1.z0
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC14353e1.m50611a(this.f42595a, imageCaptureException);
            }
        });
    }

    /* renamed from: t */
    public void m50630t(final Bitmap bitmap) {
        mo50618g().execute(new Runnable() { // from class: f1.c1
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC14353e1.m50614d(this.f42461a, bitmap);
            }
        });
    }

    /* renamed from: u */
    public void m50631u(final ImageCapture.C0942h c0942h) {
        mo50618g().execute(new Runnable() { // from class: f1.d1
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC14353e1.m50612b(this.f42467a, c0942h);
            }
        });
    }

    /* renamed from: v */
    public void m50632v(final InterfaceC1197x0 interfaceC1197x0) {
        mo50618g().execute(new Runnable() { // from class: f1.b1
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC14353e1.m50613c(this.f42457a, interfaceC1197x0);
            }
        });
    }
}
