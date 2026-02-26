package androidx.view.result;

import kotlin.jvm.internal.Intrinsics;
import p350k0.C17622e;

/* renamed from: androidx.activity.result.f */
/* loaded from: classes3.dex */
public final class C0469f {

    /* renamed from: a */
    public C17622e.d f1250a = C17622e.b.f50815a;

    /* renamed from: androidx.activity.result.f$a */
    public static final class a {

        /* renamed from: a */
        public C17622e.d f1251a = C17622e.b.f50815a;

        /* renamed from: a */
        public final C0469f m1259a() {
            C0469f c0469f = new C0469f();
            c0469f.m1258b(this.f1251a);
            return c0469f;
        }

        /* renamed from: b */
        public final a m1260b(C17622e.d mediaType) {
            Intrinsics.checkNotNullParameter(mediaType, "mediaType");
            this.f1251a = mediaType;
            return this;
        }
    }

    /* renamed from: a */
    public final C17622e.d m1257a() {
        return this.f1250a;
    }

    /* renamed from: b */
    public final void m1258b(C17622e.d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "<set-?>");
        this.f1250a = dVar;
    }
}
