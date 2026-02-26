package p315j$.util.stream;

import java.util.concurrent.CountedCompleter;

/* renamed from: j$.util.stream.s1 */
/* loaded from: classes2.dex */
public class C17322s1 extends CountedCompleter {

    /* renamed from: a */
    public final InterfaceC17121E0 f50247a;

    /* renamed from: b */
    public final int f50248b;

    /* renamed from: c */
    public final /* synthetic */ int f50249c;

    /* renamed from: d */
    public final Object f50250d;

    public C17322s1(InterfaceC17121E0 interfaceC17121E0, Object obj, int i11) {
        this.f50249c = i11;
        this.f50247a = interfaceC17121E0;
        this.f50248b = 0;
        this.f50250d = obj;
    }

    public C17322s1(C17322s1 c17322s1, InterfaceC17121E0 interfaceC17121E0, int i11, byte b11) {
        super(c17322s1);
        this.f50247a = interfaceC17121E0;
        this.f50248b = i11;
    }

    @Override // java.util.concurrent.CountedCompleter
    public final void compute() {
        C17322s1 c17322s1M56489a = this;
        while (c17322s1M56489a.f50247a.mo56371o() != 0) {
            c17322s1M56489a.setPendingCount(c17322s1M56489a.f50247a.mo56371o() - 1);
            int i11 = 0;
            int iCount = 0;
            while (i11 < c17322s1M56489a.f50247a.mo56371o() - 1) {
                C17322s1 c17322s1M56489a2 = c17322s1M56489a.m56489a(i11, c17322s1M56489a.f50248b + iCount);
                iCount = (int) (c17322s1M56489a2.f50247a.count() + iCount);
                c17322s1M56489a2.fork();
                i11++;
            }
            c17322s1M56489a = c17322s1M56489a.m56489a(i11, c17322s1M56489a.f50248b + iCount);
        }
        switch (c17322s1M56489a.f50249c) {
            case 0:
                ((InterfaceC17116D0) c17322s1M56489a.f50247a).mo56362f(c17322s1M56489a.f50250d, c17322s1M56489a.f50248b);
                break;
            default:
                c17322s1M56489a.f50247a.mo56369k((Object[]) c17322s1M56489a.f50250d, c17322s1M56489a.f50248b);
                break;
        }
        c17322s1M56489a.propagateCompletion();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C17322s1(C17322s1 c17322s1, InterfaceC17121E0 interfaceC17121E0, int i11) {
        this(c17322s1, interfaceC17121E0, i11, (byte) 0);
        this.f50249c = 1;
        this.f50250d = (Object[]) c17322s1.f50250d;
    }

    /* renamed from: a */
    public final C17322s1 m56489a(int i11, int i12) {
        switch (this.f50249c) {
            case 0:
                return new C17322s1(this, ((InterfaceC17116D0) this.f50247a).mo56360a(i11), i12);
            default:
                return new C17322s1(this, this.f50247a.mo56360a(i11), i12);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C17322s1(C17322s1 c17322s1, InterfaceC17116D0 interfaceC17116D0, int i11) {
        this(c17322s1, interfaceC17116D0, i11, (byte) 0);
        this.f50249c = 0;
        this.f50250d = c17322s1.f50250d;
    }
}
