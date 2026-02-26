package androidx.camera.camera2.internal.compat.params;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.params.InputConfiguration;
import android.hardware.camera2.params.SessionConfiguration;
import android.os.Build;
import androidx.annotation.RestrictTo;
import androidx.camera.camera2.internal.C0896u2;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import p005a1.C0049i;
import p005a1.C0050j;
import p315j$.util.Objects;

/* loaded from: classes3.dex */
public final class SessionConfigurationCompat {

    /* renamed from: a */
    public final InterfaceC0760c f2760a;

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface SessionMode {
    }

    /* renamed from: androidx.camera.camera2.internal.compat.params.SessionConfigurationCompat$b */
    public static final class C0759b implements InterfaceC0760c {

        /* renamed from: a */
        public final List f2763a;

        /* renamed from: b */
        public final CameraCaptureSession.StateCallback f2764b;

        /* renamed from: c */
        public final Executor f2765c;

        /* renamed from: d */
        public final int f2766d;

        /* renamed from: e */
        public C0049i f2767e = null;

        /* renamed from: f */
        public CaptureRequest f2768f = null;

        public C0759b(int i11, List list, Executor executor, CameraCaptureSession.StateCallback stateCallback) {
            this.f2766d = i11;
            this.f2763a = Collections.unmodifiableList(new ArrayList(list));
            this.f2764b = stateCallback;
            this.f2765c = executor;
        }

        @Override // androidx.camera.camera2.internal.compat.params.SessionConfigurationCompat.InterfaceC0760c
        /* renamed from: a */
        public C0049i mo2855a() {
            return this.f2767e;
        }

        @Override // androidx.camera.camera2.internal.compat.params.SessionConfigurationCompat.InterfaceC0760c
        /* renamed from: b */
        public Executor mo2856b() {
            return this.f2765c;
        }

        @Override // androidx.camera.camera2.internal.compat.params.SessionConfigurationCompat.InterfaceC0760c
        /* renamed from: c */
        public CameraCaptureSession.StateCallback mo2857c() {
            return this.f2764b;
        }

        @Override // androidx.camera.camera2.internal.compat.params.SessionConfigurationCompat.InterfaceC0760c
        /* renamed from: d */
        public List mo2858d() {
            return this.f2763a;
        }

        @Override // androidx.camera.camera2.internal.compat.params.SessionConfigurationCompat.InterfaceC0760c
        /* renamed from: e */
        public Object mo2859e() {
            return null;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof C0759b) {
                C0759b c0759b = (C0759b) obj;
                if (Objects.equals(this.f2767e, c0759b.f2767e) && this.f2766d == c0759b.f2766d && this.f2763a.size() == c0759b.f2763a.size()) {
                    for (int i11 = 0; i11 < this.f2763a.size(); i11++) {
                        if (!((C0050j) this.f2763a.get(i11)).equals(c0759b.f2763a.get(i11))) {
                            return false;
                        }
                    }
                    return true;
                }
            }
            return false;
        }

        @Override // androidx.camera.camera2.internal.compat.params.SessionConfigurationCompat.InterfaceC0760c
        /* renamed from: f */
        public void mo2860f(C0049i c0049i) {
            if (this.f2766d == 1) {
                throw new UnsupportedOperationException("Method not supported for high speed session types");
            }
            this.f2767e = c0049i;
        }

        @Override // androidx.camera.camera2.internal.compat.params.SessionConfigurationCompat.InterfaceC0760c
        /* renamed from: g */
        public int mo2861g() {
            return this.f2766d;
        }

        @Override // androidx.camera.camera2.internal.compat.params.SessionConfigurationCompat.InterfaceC0760c
        /* renamed from: h */
        public void mo2862h(CaptureRequest captureRequest) {
            this.f2768f = captureRequest;
        }

        public int hashCode() {
            int iHashCode = this.f2763a.hashCode() ^ 31;
            int i11 = (iHashCode << 5) - iHashCode;
            C0049i c0049i = this.f2767e;
            int iHashCode2 = (c0049i == null ? 0 : c0049i.hashCode()) ^ i11;
            return this.f2766d ^ ((iHashCode2 << 5) - iHashCode2);
        }
    }

    /* renamed from: androidx.camera.camera2.internal.compat.params.SessionConfigurationCompat$c */
    public interface InterfaceC0760c {
        /* renamed from: a */
        C0049i mo2855a();

        /* renamed from: b */
        Executor mo2856b();

        /* renamed from: c */
        CameraCaptureSession.StateCallback mo2857c();

        /* renamed from: d */
        List mo2858d();

        /* renamed from: e */
        Object mo2859e();

        /* renamed from: f */
        void mo2860f(C0049i c0049i);

        /* renamed from: g */
        int mo2861g();

        /* renamed from: h */
        void mo2862h(CaptureRequest captureRequest);
    }

    public SessionConfigurationCompat(int i11, List list, Executor executor, CameraCaptureSession.StateCallback stateCallback) {
        if (Build.VERSION.SDK_INT < 28) {
            this.f2760a = new C0759b(i11, list, executor, stateCallback);
        } else {
            this.f2760a = new C0758a(i11, list, executor, stateCallback);
        }
    }

    /* renamed from: h */
    public static List m2845h(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(C0896u2.m3283a(((C0050j) it.next()).m117i()));
        }
        return arrayList;
    }

    /* renamed from: i */
    public static List m2846i(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(C0050j.m108j(C0896u2.m3283a(it.next())));
        }
        return arrayList;
    }

    /* renamed from: a */
    public Executor m2847a() {
        return this.f2760a.mo2856b();
    }

    /* renamed from: b */
    public C0049i m2848b() {
        return this.f2760a.mo2855a();
    }

    /* renamed from: c */
    public List m2849c() {
        return this.f2760a.mo2858d();
    }

    /* renamed from: d */
    public int m2850d() {
        return this.f2760a.mo2861g();
    }

    /* renamed from: e */
    public CameraCaptureSession.StateCallback m2851e() {
        return this.f2760a.mo2857c();
    }

    public boolean equals(Object obj) {
        if (obj instanceof SessionConfigurationCompat) {
            return this.f2760a.equals(((SessionConfigurationCompat) obj).f2760a);
        }
        return false;
    }

    /* renamed from: f */
    public void m2852f(C0049i c0049i) {
        this.f2760a.mo2860f(c0049i);
    }

    /* renamed from: g */
    public void m2853g(CaptureRequest captureRequest) {
        this.f2760a.mo2862h(captureRequest);
    }

    public int hashCode() {
        return this.f2760a.hashCode();
    }

    /* renamed from: j */
    public Object m2854j() {
        return this.f2760a.mo2859e();
    }

    /* renamed from: androidx.camera.camera2.internal.compat.params.SessionConfigurationCompat$a */
    public static final class C0758a implements InterfaceC0760c {

        /* renamed from: a */
        public final SessionConfiguration f2761a;

        /* renamed from: b */
        public final List f2762b;

        public C0758a(Object obj) {
            SessionConfiguration sessionConfiguration = (SessionConfiguration) obj;
            this.f2761a = sessionConfiguration;
            this.f2762b = Collections.unmodifiableList(SessionConfigurationCompat.m2846i(sessionConfiguration.getOutputConfigurations()));
        }

        @Override // androidx.camera.camera2.internal.compat.params.SessionConfigurationCompat.InterfaceC0760c
        /* renamed from: a */
        public C0049i mo2855a() {
            return C0049i.m105b(this.f2761a.getInputConfiguration());
        }

        @Override // androidx.camera.camera2.internal.compat.params.SessionConfigurationCompat.InterfaceC0760c
        /* renamed from: b */
        public Executor mo2856b() {
            return this.f2761a.getExecutor();
        }

        @Override // androidx.camera.camera2.internal.compat.params.SessionConfigurationCompat.InterfaceC0760c
        /* renamed from: c */
        public CameraCaptureSession.StateCallback mo2857c() {
            return this.f2761a.getStateCallback();
        }

        @Override // androidx.camera.camera2.internal.compat.params.SessionConfigurationCompat.InterfaceC0760c
        /* renamed from: d */
        public List mo2858d() {
            return this.f2762b;
        }

        @Override // androidx.camera.camera2.internal.compat.params.SessionConfigurationCompat.InterfaceC0760c
        /* renamed from: e */
        public Object mo2859e() {
            return this.f2761a;
        }

        public boolean equals(Object obj) {
            if (obj instanceof C0758a) {
                return Objects.equals(this.f2761a, ((C0758a) obj).f2761a);
            }
            return false;
        }

        @Override // androidx.camera.camera2.internal.compat.params.SessionConfigurationCompat.InterfaceC0760c
        /* renamed from: f */
        public void mo2860f(C0049i c0049i) {
            this.f2761a.setInputConfiguration((InputConfiguration) c0049i.m106a());
        }

        @Override // androidx.camera.camera2.internal.compat.params.SessionConfigurationCompat.InterfaceC0760c
        /* renamed from: g */
        public int mo2861g() {
            return this.f2761a.getSessionType();
        }

        @Override // androidx.camera.camera2.internal.compat.params.SessionConfigurationCompat.InterfaceC0760c
        /* renamed from: h */
        public void mo2862h(CaptureRequest captureRequest) {
            this.f2761a.setSessionParameters(captureRequest);
        }

        public int hashCode() {
            return this.f2761a.hashCode();
        }

        public C0758a(int i11, List list, Executor executor, CameraCaptureSession.StateCallback stateCallback) {
            this(new SessionConfiguration(i11, SessionConfigurationCompat.m2845h(list), executor, stateCallback));
        }
    }
}
