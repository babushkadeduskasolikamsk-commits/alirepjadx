package a20;

import android.os.Build;
import android.view.View;
import android.window.BackEvent;
import android.window.OnBackAnimationCallback;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.view.BackEventCompat;
import kotlin.time.DurationKt;
import p315j$.util.Objects;

/* renamed from: a20.c */
/* loaded from: classes.dex */
public final class C0072c {

    /* renamed from: a */
    public final d f120a;

    /* renamed from: b */
    public final InterfaceC0071b f121b;

    /* renamed from: c */
    public final View f122c;

    /* renamed from: a20.c$b */
    public static class b implements d {

        /* renamed from: a */
        public OnBackInvokedCallback f123a;

        public b() {
        }

        @Override // a20.C0072c.d
        /* renamed from: a */
        public void mo178a(View view) {
            OnBackInvokedDispatcher onBackInvokedDispatcherFindOnBackInvokedDispatcher = view.findOnBackInvokedDispatcher();
            if (onBackInvokedDispatcherFindOnBackInvokedDispatcher == null) {
                return;
            }
            onBackInvokedDispatcherFindOnBackInvokedDispatcher.unregisterOnBackInvokedCallback(this.f123a);
            this.f123a = null;
        }

        @Override // a20.C0072c.d
        /* renamed from: b */
        public void mo179b(InterfaceC0071b interfaceC0071b, View view, boolean z11) {
            OnBackInvokedDispatcher onBackInvokedDispatcherFindOnBackInvokedDispatcher;
            if (this.f123a == null && (onBackInvokedDispatcherFindOnBackInvokedDispatcher = view.findOnBackInvokedDispatcher()) != null) {
                OnBackInvokedCallback onBackInvokedCallbackMo180c = mo180c(interfaceC0071b);
                this.f123a = onBackInvokedCallbackMo180c;
                onBackInvokedDispatcherFindOnBackInvokedDispatcher.registerOnBackInvokedCallback(z11 ? DurationKt.NANOS_IN_MILLIS : 0, onBackInvokedCallbackMo180c);
            }
        }

        /* renamed from: c */
        public OnBackInvokedCallback mo180c(final InterfaceC0071b interfaceC0071b) {
            Objects.requireNonNull(interfaceC0071b);
            return new OnBackInvokedCallback() { // from class: a20.d
                @Override // android.window.OnBackInvokedCallback
                public final void onBackInvoked() {
                    interfaceC0071b.mo171d();
                }
            };
        }

        /* renamed from: d */
        public boolean m181d() {
            return this.f123a != null;
        }
    }

    /* renamed from: a20.c$c */
    public static class c extends b {

        /* renamed from: a20.c$c$a */
        public class a implements OnBackAnimationCallback {

            /* renamed from: a */
            public final /* synthetic */ InterfaceC0071b f124a;

            public a(InterfaceC0071b interfaceC0071b) {
                this.f124a = interfaceC0071b;
            }

            @Override // android.window.OnBackAnimationCallback
            public void onBackCancelled() {
                if (c.this.m181d()) {
                    this.f124a.mo168a();
                }
            }

            @Override // android.window.OnBackInvokedCallback
            public void onBackInvoked() {
                this.f124a.mo171d();
            }

            @Override // android.window.OnBackAnimationCallback
            public void onBackProgressed(BackEvent backEvent) {
                if (c.this.m181d()) {
                    this.f124a.mo170c(new BackEventCompat(backEvent));
                }
            }

            @Override // android.window.OnBackAnimationCallback
            public void onBackStarted(BackEvent backEvent) {
                if (c.this.m181d()) {
                    this.f124a.mo169b(new BackEventCompat(backEvent));
                }
            }
        }

        public c() {
            super();
        }

        @Override // a20.C0072c.b
        /* renamed from: c */
        public OnBackInvokedCallback mo180c(InterfaceC0071b interfaceC0071b) {
            return new a(interfaceC0071b);
        }
    }

    /* renamed from: a20.c$d */
    public interface d {
        /* renamed from: a */
        void mo178a(View view);

        /* renamed from: b */
        void mo179b(InterfaceC0071b interfaceC0071b, View view, boolean z11);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0072c(View view) {
        this((InterfaceC0071b) view, view);
    }

    /* renamed from: a */
    public static d m172a() {
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 34) {
            return new c();
        }
        if (i11 >= 33) {
            return new b();
        }
        return null;
    }

    /* renamed from: b */
    public boolean m173b() {
        return this.f120a != null;
    }

    /* renamed from: c */
    public void m174c() {
        m175d(false);
    }

    /* renamed from: d */
    public final void m175d(boolean z11) {
        d dVar = this.f120a;
        if (dVar != null) {
            dVar.mo179b(this.f121b, this.f122c, z11);
        }
    }

    /* renamed from: e */
    public void m176e() {
        m175d(true);
    }

    /* renamed from: f */
    public void m177f() {
        d dVar = this.f120a;
        if (dVar != null) {
            dVar.mo178a(this.f122c);
        }
    }

    public C0072c(InterfaceC0071b interfaceC0071b, View view) {
        this.f120a = m172a();
        this.f121b = interfaceC0071b;
        this.f122c = view;
    }
}
