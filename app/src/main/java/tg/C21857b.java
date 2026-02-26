package tg;

import com.aliexpress.aer.core.navigation.presenter.InterfaceC5178m;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import sg.InterfaceC21536c;

/* renamed from: tg.b */
/* loaded from: classes4.dex */
public final class C21857b extends InterfaceC21536c.a {

    /* renamed from: a */
    public final List f64915a;

    public C21857b(List callbacks) {
        Intrinsics.checkNotNullParameter(callbacks, "callbacks");
        this.f64915a = callbacks;
    }

    @Override // sg.InterfaceC21536c.a
    /* renamed from: b */
    public List mo69130b() {
        return this.f64915a;
    }

    @Override // sg.InterfaceC21536c.a
    /* renamed from: c */
    public InterfaceC21536c.a mo69131c(InterfaceC5178m callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        List listCreateListBuilder = CollectionsKt.createListBuilder(mo69130b().size() + 1);
        listCreateListBuilder.add(callback);
        listCreateListBuilder.addAll(mo69130b());
        return new C21857b(CollectionsKt.build(listCreateListBuilder));
    }
}
