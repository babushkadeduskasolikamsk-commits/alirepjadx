package kotlinx.coroutines;

import java.io.Closeable;
import java.util.concurrent.Executor;
import kotlin.coroutines.AbstractCoroutineContextKey;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.coroutines.AbstractC18445m1;

/* renamed from: kotlinx.coroutines.m1 */
/* loaded from: classes3.dex */
public abstract class AbstractC18445m1 extends AbstractC18385i0 implements Closeable, AutoCloseable {

    /* renamed from: b */
    public static final a f53666b = new a(null);

    /* renamed from: kotlinx.coroutines.m1$a */
    public static final class a extends AbstractCoroutineContextKey {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: b */
        public static final AbstractC18445m1 m59140b(CoroutineContext.Element element) {
            if (element instanceof AbstractC18445m1) {
                return (AbstractC18445m1) element;
            }
            return null;
        }

        public a() {
            super(AbstractC18385i0.f53588a, new Function1() { // from class: kotlinx.coroutines.l1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return AbstractC18445m1.a.m59140b((CoroutineContext.Element) obj);
                }
            });
        }
    }

    /* renamed from: w0 */
    public abstract Executor mo59138w0();
}
