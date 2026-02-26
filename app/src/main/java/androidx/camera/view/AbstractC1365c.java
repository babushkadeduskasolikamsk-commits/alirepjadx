package androidx.camera.view;

import android.graphics.Bitmap;
import android.util.Size;
import android.view.View;
import android.widget.FrameLayout;
import androidx.camera.core.SurfaceRequest;
import com.google.common.util.concurrent.InterfaceFutureC11769o;

/* renamed from: androidx.camera.view.c */
/* loaded from: classes3.dex */
public abstract class AbstractC1365c {

    /* renamed from: a */
    public Size f4715a;

    /* renamed from: b */
    public FrameLayout f4716b;

    /* renamed from: c */
    public final C1364b f4717c;

    /* renamed from: d */
    public boolean f4718d = false;

    /* renamed from: androidx.camera.view.c$a */
    public interface a {
        /* renamed from: a */
        void mo5397a();
    }

    public AbstractC1365c(FrameLayout frameLayout, C1364b c1364b) {
        this.f4716b = frameLayout;
        this.f4717c = c1364b;
    }

    /* renamed from: a */
    public Bitmap m5388a() {
        Bitmap bitmapMo5390c = mo5390c();
        if (bitmapMo5390c == null) {
            return null;
        }
        return this.f4717c.m5371a(bitmapMo5390c, new Size(this.f4716b.getWidth(), this.f4716b.getHeight()), this.f4716b.getLayoutDirection());
    }

    /* renamed from: b */
    public abstract View mo5389b();

    /* renamed from: c */
    public abstract Bitmap mo5390c();

    /* renamed from: d */
    public abstract void mo5391d();

    /* renamed from: e */
    public abstract void mo5392e();

    /* renamed from: f */
    public void m5393f() {
        this.f4718d = true;
        m5395h();
    }

    /* renamed from: g */
    public abstract void mo5394g(SurfaceRequest surfaceRequest, a aVar);

    /* renamed from: h */
    public void m5395h() {
        View viewMo5389b = mo5389b();
        if (viewMo5389b == null || !this.f4718d) {
            return;
        }
        this.f4717c.m5387s(new Size(this.f4716b.getWidth(), this.f4716b.getHeight()), this.f4716b.getLayoutDirection(), viewMo5389b);
    }

    /* renamed from: i */
    public abstract InterfaceFutureC11769o mo5396i();
}
