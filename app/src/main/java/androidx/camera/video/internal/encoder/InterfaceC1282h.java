package androidx.camera.video.internal.encoder;

import android.view.Surface;
import com.google.common.util.concurrent.InterfaceFutureC11769o;
import java.util.concurrent.Executor;

/* renamed from: androidx.camera.video.internal.encoder.h */
/* loaded from: classes3.dex */
public interface InterfaceC1282h {

    /* renamed from: androidx.camera.video.internal.encoder.h$a */
    public interface a {
    }

    /* renamed from: androidx.camera.video.internal.encoder.h$b */
    public interface b extends a {

        /* renamed from: androidx.camera.video.internal.encoder.h$b$a */
        public interface a {
            /* renamed from: a */
            void mo5183a(Surface surface);
        }

        /* renamed from: a */
        void mo5138a(Executor executor, a aVar);
    }

    /* renamed from: a */
    void mo5102a();

    /* renamed from: b */
    a mo5103b();

    /* renamed from: c */
    void mo5104c(InterfaceC1288j interfaceC1288j, Executor executor);

    /* renamed from: d */
    void mo5105d(long j11);

    /* renamed from: e */
    InterfaceC1317w0 mo5106e();

    /* renamed from: f */
    InterfaceFutureC11769o mo5107f();

    /* renamed from: g */
    void mo5108g();

    /* renamed from: h */
    int mo5109h();

    void pause();

    void start();
}
