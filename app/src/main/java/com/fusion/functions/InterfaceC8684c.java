package com.fusion.functions;

import com.fusion.C8775g;
import com.fusion.InterfaceC8554b;
import com.fusion.functions.FusionFunction;
import com.fusion.nodes.FusionScope;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kw.AbstractC18803m;
import kw.InterfaceC18801k;

/* renamed from: com.fusion.functions.c */
/* loaded from: classes.dex */
public interface InterfaceC8684c {

    /* renamed from: com.fusion.functions.c$a */
    public static final class a {

        /* renamed from: a */
        public final FusionFunction.Args f26836a;

        /* renamed from: b */
        public final InterfaceC8554b f26837b;

        /* renamed from: c */
        public final FusionScope f26838c;

        public a(FusionFunction.Args args, InterfaceC8554b context, FusionScope fusionScope) {
            Intrinsics.checkNotNullParameter(args, "args");
            Intrinsics.checkNotNullParameter(context, "context");
            this.f26836a = args;
            this.f26837b = context;
            this.f26838c = fusionScope;
        }

        /* renamed from: c */
        public final InterfaceC18801k m32884c(int i11) {
            C8775g c8775gM32936b = C8775g.f27107e.m32936b(false);
            try {
                Object objM32868b = this.f26836a.m32868b(i11, this.f26838c);
                InterfaceC18801k interfaceC18801kM60500a = objM32868b != null ? AbstractC18803m.m60500a(objM32868b) : null;
                c8775gM32936b.m32932f();
                c8775gM32936b.m32930a();
                return interfaceC18801kM60500a;
            } catch (Throwable th2) {
                c8775gM32936b.m32930a();
                throw th2;
            }
        }

        /* renamed from: d */
        public final InterfaceC18801k m32885d(int i11, InterfaceC18801k interfaceC18801k) {
            C8775g c8775gM32936b = C8775g.f27107e.m32936b(false);
            try {
                Object objM32868b = this.f26836a.m32868b(i11, FusionScope.f27302j.m33138b(this.f26838c, interfaceC18801k != null ? interfaceC18801k.mo60471b() : null));
                InterfaceC18801k interfaceC18801kM60500a = objM32868b != null ? AbstractC18803m.m60500a(objM32868b) : null;
                c8775gM32936b.m32932f();
                c8775gM32936b.m32930a();
                return interfaceC18801kM60500a;
            } catch (Throwable th2) {
                c8775gM32936b.m32930a();
                throw th2;
            }
        }

        /* renamed from: e */
        public final InterfaceC18801k m32886e(int i11) {
            Object objM32868b = this.f26836a.m32868b(i11, this.f26838c);
            if (objM32868b != null) {
                return AbstractC18803m.m60500a(objM32868b);
            }
            return null;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.areEqual(this.f26836a, aVar.f26836a) && Intrinsics.areEqual(this.f26837b, aVar.f26837b) && Intrinsics.areEqual(this.f26838c, aVar.f26838c);
        }

        /* renamed from: f */
        public final void m32887f(Function0 callback) {
            Intrinsics.checkNotNullParameter(callback, "callback");
            this.f26837b.mo32427s(callback);
        }

        public int hashCode() {
            int iHashCode = ((this.f26836a.hashCode() * 31) + this.f26837b.hashCode()) * 31;
            FusionScope fusionScope = this.f26838c;
            return iHashCode + (fusionScope == null ? 0 : fusionScope.hashCode());
        }

        public String toString() {
            return "Args(args=" + this.f26836a + ", context=" + this.f26837b + ", scope=" + this.f26838c + ")";
        }
    }

    /* renamed from: com.fusion.functions.c$b */
    public static final class b {
        /* renamed from: a */
        public final void m32888a() {
        }
    }

    /* renamed from: a */
    InterfaceC18801k mo20860a(a aVar, b bVar);

    String getName();
}
