package na;

import android.view.Choreographer;
import java.util.concurrent.TimeUnit;

/* renamed from: na.a */
/* loaded from: classes4.dex */
public class ChoreographerFrameCallbackC19411a implements Choreographer.FrameCallback {

    /* renamed from: d */
    public a f56939d;

    /* renamed from: b */
    public long f56937b = 0;

    /* renamed from: c */
    public int f56938c = 0;

    /* renamed from: e */
    public int f56940e = 500;

    /* renamed from: a */
    public Choreographer f56936a = Choreographer.getInstance();

    /* renamed from: na.a$a */
    public interface a {
        /* renamed from: a */
        void mo62200a(double d11);
    }

    /* renamed from: a */
    public void m62196a(int i11) {
        this.f56940e = i11;
    }

    /* renamed from: b */
    public void m62197b(a aVar) {
        this.f56939d = aVar;
    }

    /* renamed from: c */
    public void m62198c() {
        this.f56936a.postFrameCallback(this);
    }

    /* renamed from: d */
    public void m62199d() {
        this.f56937b = 0L;
        this.f56938c = 0;
        this.f56936a.removeFrameCallback(this);
    }

    @Override // android.view.Choreographer.FrameCallback
    public void doFrame(long j11) {
        long millis = TimeUnit.NANOSECONDS.toMillis(j11);
        long j12 = this.f56937b;
        if (j12 > 0) {
            long j13 = millis - j12;
            this.f56938c = this.f56938c + 1;
            if (j13 > this.f56940e) {
                double d11 = (r2 * 1000) / j13;
                this.f56937b = millis;
                this.f56938c = 0;
                a aVar = this.f56939d;
                if (aVar != null) {
                    aVar.mo62200a(d11);
                }
            }
        } else {
            this.f56937b = millis;
        }
        this.f56936a.postFrameCallback(this);
    }
}
