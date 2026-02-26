package kotlinx.serialization.json.internal;

import com.p125uc.webview.export.internal.interfaces.IWaStat;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.serialization.json.JsonElement;
import qa0.InterfaceC20427l;
import sa0.AbstractC21491e;
import sa0.AbstractC21500n;
import sa0.InterfaceC21492f;
import va0.AbstractC22443a;

/* renamed from: kotlinx.serialization.json.internal.x0 */
/* loaded from: classes3.dex */
public abstract class AbstractC18716x0 {
    /* renamed from: c */
    public static final boolean m60246c(InterfaceC21492f interfaceC21492f) {
        return (interfaceC21492f.getKind() instanceof AbstractC21491e) || interfaceC21492f.getKind() == AbstractC21500n.b.f63756a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: d */
    public static final JsonElement m60247d(AbstractC22443a json, Object obj, InterfaceC20427l serializer) {
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        new C18684h0(json, new Function1() { // from class: kotlinx.serialization.json.internal.w0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return AbstractC18716x0.m60248e(objectRef, (JsonElement) obj2);
            }
        }).mo60126o(serializer, obj);
        T t11 = objectRef.element;
        if (t11 != 0) {
            return (JsonElement) t11;
        }
        Intrinsics.throwUninitializedPropertyAccessException(IWaStat.KEY_VERIFY_RESULT);
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: e */
    public static final Unit m60248e(Ref.ObjectRef objectRef, JsonElement it) {
        Intrinsics.checkNotNullParameter(it, "it");
        objectRef.element = it;
        return Unit.INSTANCE;
    }
}
