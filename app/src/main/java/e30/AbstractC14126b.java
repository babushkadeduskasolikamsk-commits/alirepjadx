package e30;

import l30.C18849a;
import x20.AbstractC22883f;
import x20.C22896s;

/* renamed from: e30.b */
/* loaded from: classes.dex */
public abstract class AbstractC14126b {

    /* renamed from: a */
    public final C18849a f41776a;

    /* renamed from: b */
    public final Class f41777b;

    /* renamed from: e30.b$a */
    public class a extends AbstractC14126b {

        /* renamed from: c */
        public final /* synthetic */ b f41778c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C18849a c18849a, Class cls, b bVar) {
            super(c18849a, cls, null);
            this.f41778c = bVar;
        }

        @Override // e30.AbstractC14126b
        /* renamed from: d */
        public AbstractC22883f mo50003d(InterfaceC14138n interfaceC14138n, C22896s c22896s) {
            return this.f41778c.mo50004a(interfaceC14138n, c22896s);
        }
    }

    /* renamed from: e30.b$b */
    public interface b {
        /* renamed from: a */
        AbstractC22883f mo50004a(InterfaceC14138n interfaceC14138n, C22896s c22896s);
    }

    public /* synthetic */ AbstractC14126b(C18849a c18849a, Class cls, a aVar) {
        this(c18849a, cls);
    }

    /* renamed from: a */
    public static AbstractC14126b m50000a(b bVar, C18849a c18849a, Class cls) {
        return new a(c18849a, cls, bVar);
    }

    /* renamed from: b */
    public final C18849a m50001b() {
        return this.f41776a;
    }

    /* renamed from: c */
    public final Class m50002c() {
        return this.f41777b;
    }

    /* renamed from: d */
    public abstract AbstractC22883f mo50003d(InterfaceC14138n interfaceC14138n, C22896s c22896s);

    public AbstractC14126b(C18849a c18849a, Class cls) {
        this.f41776a = c18849a;
        this.f41777b = cls;
    }
}
