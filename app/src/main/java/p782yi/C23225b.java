package p782yi;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.flow.AbstractC18300f;
import kotlinx.coroutines.flow.AbstractC18311i1;
import kotlinx.coroutines.flow.InterfaceC18308h1;
import kotlinx.coroutines.flow.InterfaceC18369w0;

/* renamed from: yi.b */
/* loaded from: classes4.dex */
public final class C23225b implements InterfaceC23224a, InterfaceC23227d {

    /* renamed from: c */
    public static final a f69202c = new a(null);

    /* renamed from: a */
    public final InterfaceC18369w0 f69203a;

    /* renamed from: b */
    public final InterfaceC18308h1 f69204b;

    /* renamed from: yi.b$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public C23225b() {
        InterfaceC18369w0 interfaceC18369w0M58842a = AbstractC18311i1.m58842a(new C23226c(12.0f));
        this.f69203a = interfaceC18369w0M58842a;
        this.f69204b = AbstractC18300f.m58811e(interfaceC18369w0M58842a);
    }

    @Override // p782yi.InterfaceC23224a
    /* renamed from: a */
    public void mo73576a(float f11) {
        InterfaceC18369w0 interfaceC18369w0 = this.f69203a;
        interfaceC18369w0.setValue(((C23226c) interfaceC18369w0.getValue()).m73580a(m73579d(f11)));
    }

    @Override // p782yi.InterfaceC23224a
    /* renamed from: b */
    public void mo73577b() {
        mo73576a(17.0f);
    }

    @Override // p782yi.InterfaceC23224a
    /* renamed from: c */
    public void mo73578c() {
        mo73576a(12.0f);
    }

    /* renamed from: d */
    public final float m73579d(float f11) {
        return RangesKt.coerceIn(f11, 2.0f, 20.0f);
    }

    @Override // p782yi.InterfaceC23227d
    public InterfaceC18308h1 getState() {
        return this.f69204b;
    }

    @Override // p782yi.InterfaceC23224a
    public void zoomIn() {
        mo73576a(((C23226c) this.f69203a.getValue()).m73581b() + 1.0f);
    }

    @Override // p782yi.InterfaceC23224a
    public void zoomOut() {
        mo73576a(((C23226c) this.f69203a.getValue()).m73581b() - 1.0f);
    }
}
