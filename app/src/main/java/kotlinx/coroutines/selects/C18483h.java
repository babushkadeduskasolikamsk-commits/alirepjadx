package kotlinx.coroutines.selects;

import kotlin.jvm.functions.Function3;

/* renamed from: kotlinx.coroutines.selects.h */
/* loaded from: classes3.dex */
public final class C18483h implements InterfaceC18482g {

    /* renamed from: a */
    public final Object f53730a;

    /* renamed from: b */
    public final Function3 f53731b;

    /* renamed from: c */
    public final Function3 f53732c;

    /* renamed from: d */
    public final Function3 f53733d;

    public C18483h(Object obj, Function3 function3, Function3 function32, Function3 function33) {
        this.f53730a = obj;
        this.f53731b = function3;
        this.f53732c = function32;
        this.f53733d = function33;
    }

    @Override // kotlinx.coroutines.selects.InterfaceC18484i
    /* renamed from: a */
    public Function3 mo59302a() {
        return this.f53731b;
    }

    @Override // kotlinx.coroutines.selects.InterfaceC18484i
    /* renamed from: b */
    public Function3 mo59303b() {
        return this.f53733d;
    }

    @Override // kotlinx.coroutines.selects.InterfaceC18484i
    /* renamed from: c */
    public Function3 mo59304c() {
        return this.f53732c;
    }

    @Override // kotlinx.coroutines.selects.InterfaceC18484i
    /* renamed from: d */
    public Object mo59305d() {
        return this.f53730a;
    }
}
