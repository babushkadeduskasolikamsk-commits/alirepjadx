package p315j$.util.function;

import java.util.function.Predicate;
import p315j$.com.android.tools.p316r8.AbstractC16906a;

/* renamed from: j$.util.function.f */
/* loaded from: classes2.dex */
public final /* synthetic */ class C17085f implements Predicate {

    /* renamed from: a */
    public final /* synthetic */ int f49865a;

    /* renamed from: b */
    public final /* synthetic */ Predicate f49866b;

    /* renamed from: c */
    public final /* synthetic */ Predicate f49867c;

    public /* synthetic */ C17085f(Predicate predicate, Predicate predicate2, int i11) {
        this.f49865a = i11;
        this.f49866b = predicate;
        this.f49867c = predicate2;
    }

    public final /* synthetic */ Predicate and(Predicate predicate) {
        switch (this.f49865a) {
        }
        return AbstractC16906a.m55945b(this, predicate);
    }

    /* renamed from: or */
    public final /* synthetic */ Predicate m56326or(Predicate predicate) {
        switch (this.f49865a) {
        }
        return AbstractC16906a.m55964u(this, predicate);
    }

    public final Predicate negate() {
        switch (this.f49865a) {
        }
        return new C17086g(this, 0);
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        switch (this.f49865a) {
            case 0:
                return this.f49866b.test(obj) && this.f49867c.test(obj);
            default:
                return this.f49866b.test(obj) || this.f49867c.test(obj);
        }
    }
}
