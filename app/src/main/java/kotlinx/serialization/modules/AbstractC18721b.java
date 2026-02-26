package kotlinx.serialization.modules;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.reflect.KClass;
import qa0.InterfaceC20416a;
import qa0.InterfaceC20417b;
import qa0.InterfaceC20427l;

/* renamed from: kotlinx.serialization.modules.b */
/* loaded from: classes3.dex */
public abstract class AbstractC18721b {
    public /* synthetic */ AbstractC18721b(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* renamed from: c */
    public static /* synthetic */ InterfaceC20417b m60269c(AbstractC18721b abstractC18721b, KClass kClass, List list, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getContextual");
        }
        if ((i11 & 2) != 0) {
            list = CollectionsKt.emptyList();
        }
        return abstractC18721b.mo60265b(kClass, list);
    }

    /* renamed from: a */
    public abstract void mo60264a(InterfaceC18723d interfaceC18723d);

    /* renamed from: b */
    public abstract InterfaceC20417b mo60265b(KClass kClass, List list);

    /* renamed from: d */
    public abstract boolean mo60266d();

    /* renamed from: e */
    public abstract InterfaceC20416a mo60267e(KClass kClass, String str);

    /* renamed from: f */
    public abstract InterfaceC20427l mo60268f(KClass kClass, Object obj);

    public AbstractC18721b() {
    }
}
