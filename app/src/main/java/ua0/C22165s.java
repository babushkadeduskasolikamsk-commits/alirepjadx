package ua0;

import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import qa0.InterfaceC20417b;

/* renamed from: ua0.s */
/* loaded from: classes3.dex */
public final class C22165s implements InterfaceC22164r2 {

    /* renamed from: a */
    public final Function1 f65792a;

    /* renamed from: b */
    public final C22173u f65793b;

    /* renamed from: ua0.s$a */
    public static final class a implements Function0 {

        /* renamed from: b */
        public final /* synthetic */ KClass f65795b;

        public a(KClass kClass) {
            this.f65795b = kClass;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return new C22136m((InterfaceC20417b) C22165s.this.m70645b().invoke(this.f65795b));
        }
    }

    public C22165s(Function1 compute) {
        Intrinsics.checkNotNullParameter(compute, "compute");
        this.f65792a = compute;
        this.f65793b = new C22173u();
    }

    @Override // ua0.InterfaceC22164r2
    /* renamed from: a */
    public InterfaceC20417b mo70644a(KClass key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Object obj = this.f65793b.get(JvmClassMappingKt.getJavaClass(key));
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        C22133l1 c22133l1 = (C22133l1) obj;
        Object objM70574a = c22133l1.f65752a.get();
        if (objM70574a == null) {
            objM70574a = c22133l1.m70574a(new a(key));
        }
        return ((C22136m) objM70574a).f65756a;
    }

    /* renamed from: b */
    public final Function1 m70645b() {
        return this.f65792a;
    }
}
