package qa0;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import kotlin.reflect.KClassifier;
import kotlin.reflect.KType;
import kotlinx.serialization.modules.AbstractC18722c;
import ra0.AbstractC20722a;
import ua0.AbstractC22146o;
import ua0.AbstractC22195z1;
import ua0.InterfaceC22164r2;
import ua0.InterfaceC22191y1;

/* renamed from: qa0.s */
/* loaded from: classes3.dex */
public abstract class AbstractC20434s {

    /* renamed from: a */
    public static final InterfaceC22164r2 f60144a = AbstractC22146o.m70602a(new Function1() { // from class: qa0.m
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return AbstractC20434s.m65366k((KClass) obj);
        }
    });

    /* renamed from: b */
    public static final InterfaceC22164r2 f60145b = AbstractC22146o.m70602a(new Function1() { // from class: qa0.n
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return AbstractC20434s.m65367l((KClass) obj);
        }
    });

    /* renamed from: c */
    public static final InterfaceC22191y1 f60146c = AbstractC22146o.m70603b(new Function2() { // from class: qa0.o
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return AbstractC20434s.m65362g((KClass) obj, (List) obj2);
        }
    });

    /* renamed from: d */
    public static final InterfaceC22191y1 f60147d = AbstractC22146o.m70603b(new Function2() { // from class: qa0.p
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return AbstractC20434s.m65364i((KClass) obj, (List) obj2);
        }
    });

    /* renamed from: g */
    public static final InterfaceC20417b m65362g(KClass clazz, final List types) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(types, "types");
        List listM65375f = AbstractC20435t.m65375f(AbstractC18722c.m60270a(), types, true);
        Intrinsics.checkNotNull(listM65375f);
        return AbstractC20435t.m65370a(clazz, listM65375f, new Function0() { // from class: qa0.q
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AbstractC20434s.m65363h(types);
            }
        });
    }

    /* renamed from: h */
    public static final KClassifier m65363h(List list) {
        return ((KType) list.get(0)).getClassifier();
    }

    /* renamed from: i */
    public static final InterfaceC20417b m65364i(KClass clazz, final List types) {
        InterfaceC20417b interfaceC20417bM66310u;
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(types, "types");
        List listM65375f = AbstractC20435t.m65375f(AbstractC18722c.m60270a(), types, true);
        Intrinsics.checkNotNull(listM65375f);
        InterfaceC20417b interfaceC20417bM65370a = AbstractC20435t.m65370a(clazz, listM65375f, new Function0() { // from class: qa0.r
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AbstractC20434s.m65365j(types);
            }
        });
        if (interfaceC20417bM65370a == null || (interfaceC20417bM66310u = AbstractC20722a.m66310u(interfaceC20417bM65370a)) == null) {
            return null;
        }
        return interfaceC20417bM66310u;
    }

    /* renamed from: j */
    public static final KClassifier m65365j(List list) {
        return ((KType) list.get(0)).getClassifier();
    }

    /* renamed from: k */
    public static final InterfaceC20417b m65366k(KClass it) {
        Intrinsics.checkNotNullParameter(it, "it");
        InterfaceC20417b interfaceC20417bM65373d = AbstractC20435t.m65373d(it);
        if (interfaceC20417bM65373d != null) {
            return interfaceC20417bM65373d;
        }
        if (AbstractC22195z1.m70708l(it)) {
            return new C20420e(it);
        }
        return null;
    }

    /* renamed from: l */
    public static final InterfaceC20417b m65367l(KClass it) {
        InterfaceC20417b interfaceC20417bM66310u;
        Intrinsics.checkNotNullParameter(it, "it");
        InterfaceC20417b interfaceC20417bM65373d = AbstractC20435t.m65373d(it);
        if (interfaceC20417bM65373d == null) {
            interfaceC20417bM65373d = AbstractC22195z1.m70708l(it) ? new C20420e(it) : null;
        }
        if (interfaceC20417bM65373d == null || (interfaceC20417bM66310u = AbstractC20722a.m66310u(interfaceC20417bM65373d)) == null) {
            return null;
        }
        return interfaceC20417bM66310u;
    }

    /* renamed from: m */
    public static final InterfaceC20417b m65368m(KClass clazz, boolean z11) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        if (z11) {
            return f60145b.mo70644a(clazz);
        }
        InterfaceC20417b interfaceC20417bMo70644a = f60144a.mo70644a(clazz);
        if (interfaceC20417bMo70644a != null) {
            return interfaceC20417bMo70644a;
        }
        return null;
    }

    /* renamed from: n */
    public static final Object m65369n(KClass clazz, List types, boolean z11) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(types, "types");
        return !z11 ? f60146c.mo70649a(clazz, types) : f60147d.mo70649a(clazz, types);
    }
}
