package coil;

import android.content.Context;
import coil.InterfaceC3730b;
import coil.disk.InterfaceC3761a;
import coil.memory.MemoryCache;
import coil.request.C3789a;
import coil.request.C3795g;
import coil.request.InterfaceC3791c;
import coil.util.AbstractC3824h;
import coil.util.C3831o;
import coil.util.C3835s;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import okhttp3.C19769x;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes3.dex */
public interface ImageLoader {

    public static final class Builder {

        /* renamed from: a */
        public final Context f12704a;

        /* renamed from: b */
        public C3789a f12705b = AbstractC3824h.m16524b();

        /* renamed from: c */
        public Lazy f12706c = null;

        /* renamed from: d */
        public Lazy f12707d = null;

        /* renamed from: e */
        public Lazy f12708e = null;

        /* renamed from: f */
        public InterfaceC3730b.d f12709f = null;

        /* renamed from: g */
        public C3729a f12710g = null;

        /* renamed from: h */
        public C3831o f12711h = new C3831o(false, false, false, 0, null, 31, null);

        public Builder(Context context) {
            this.f12704a = context.getApplicationContext();
        }

        /* renamed from: b */
        public final ImageLoader m16064b() {
            Context context = this.f12704a;
            C3789a c3789a = this.f12705b;
            Lazy lazy = this.f12706c;
            if (lazy == null) {
                lazy = LazyKt.lazy(new Function0<MemoryCache>() { // from class: coil.ImageLoader$Builder$build$1
                    {
                        super(0);
                    }

                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // kotlin.jvm.functions.Function0
                    @NotNull
                    public final MemoryCache invoke() {
                        return new MemoryCache.C3782a(this.this$0.f12704a).m16317a();
                    }
                });
            }
            Lazy lazy2 = this.f12707d;
            if (lazy2 == null) {
                lazy2 = LazyKt.lazy(new Function0<InterfaceC3761a>() { // from class: coil.ImageLoader$Builder$build$2
                    {
                        super(0);
                    }

                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // kotlin.jvm.functions.Function0
                    @NotNull
                    public final InterfaceC3761a invoke() {
                        return C3835s.f13131a.m16570a(this.this$0.f12704a);
                    }
                });
            }
            Lazy lazy3 = this.f12708e;
            if (lazy3 == null) {
                lazy3 = LazyKt.lazy(new Function0<C19769x>() { // from class: coil.ImageLoader$Builder$build$3
                    @Override // kotlin.jvm.functions.Function0
                    @NotNull
                    public final C19769x invoke() {
                        return new C19769x();
                    }
                });
            }
            InterfaceC3730b.d dVar = this.f12709f;
            if (dVar == null) {
                dVar = InterfaceC3730b.d.f12744b;
            }
            C3729a c3729a = this.f12710g;
            if (c3729a == null) {
                c3729a = new C3729a();
            }
            return new RealImageLoader(context, c3789a, lazy, lazy2, lazy3, dVar, c3729a, this.f12711h, null);
        }

        /* renamed from: c */
        public final Builder m16065c(C3729a c3729a) {
            this.f12710g = c3729a;
            return this;
        }
    }

    /* renamed from: a */
    InterfaceC3791c mo16060a(C3795g c3795g);

    /* renamed from: b */
    Object mo16061b(C3795g c3795g, Continuation continuation);

    /* renamed from: c */
    MemoryCache mo16062c();

    C3729a getComponents();
}
