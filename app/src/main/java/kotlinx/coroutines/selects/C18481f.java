package kotlinx.coroutines.selects;

import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* renamed from: kotlinx.coroutines.selects.f */
/* loaded from: classes3.dex */
public final class C18481f implements InterfaceC18480e {

    /* renamed from: a */
    public final Object f53726a;

    /* renamed from: b */
    public final Function3 f53727b;

    /* renamed from: c */
    public final Function3 f53728c;

    /* renamed from: d */
    public final Function3 f53729d;

    public C18481f(Object obj, Function3 function3, Function3 function32) {
        this.f53726a = obj;
        this.f53727b = function3;
        this.f53728c = function32;
        this.f53729d = AbstractC18487l.f53734a;
    }

    @Override // kotlinx.coroutines.selects.InterfaceC18484i
    /* renamed from: a */
    public Function3 mo59302a() {
        return this.f53727b;
    }

    @Override // kotlinx.coroutines.selects.InterfaceC18484i
    /* renamed from: b */
    public Function3 mo59303b() {
        return this.f53728c;
    }

    @Override // kotlinx.coroutines.selects.InterfaceC18484i
    /* renamed from: c */
    public Function3 mo59304c() {
        return this.f53729d;
    }

    @Override // kotlinx.coroutines.selects.InterfaceC18484i
    /* renamed from: d */
    public Object mo59305d() {
        return this.f53726a;
    }

    public /* synthetic */ C18481f(Object obj, Function3 function3, Function3 function32, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(obj, function3, (i11 & 4) != 0 ? null : function32);
    }
}
