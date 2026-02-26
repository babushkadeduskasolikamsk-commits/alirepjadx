package kotlinx.coroutines;

import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: kotlinx.coroutines.m0 */
/* loaded from: classes6.dex */
public final class C18444m0 extends AbstractCoroutineContextElement {

    /* renamed from: b */
    public static final a f53664b = new a(null);

    /* renamed from: a */
    public final String f53665a;

    /* renamed from: kotlinx.coroutines.m0$a */
    public static final class a implements CoroutineContext.Key {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public C18444m0(String str) {
        super(f53664b);
        this.f53665a = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C18444m0) && Intrinsics.areEqual(this.f53665a, ((C18444m0) obj).f53665a);
    }

    public int hashCode() {
        return this.f53665a.hashCode();
    }

    /* renamed from: i0 */
    public final String m59137i0() {
        return this.f53665a;
    }

    public String toString() {
        return "CoroutineName(" + this.f53665a + ')';
    }
}
