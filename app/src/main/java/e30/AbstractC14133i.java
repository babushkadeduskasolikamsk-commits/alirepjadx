package e30;

import l30.C18849a;

/* renamed from: e30.i */
/* loaded from: classes.dex */
public abstract class AbstractC14133i {

    /* renamed from: a */
    public final C18849a f41800a;

    /* renamed from: b */
    public final Class f41801b;

    /* renamed from: e30.i$a */
    public class a extends AbstractC14133i {

        /* renamed from: c */
        public final /* synthetic */ b f41802c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C18849a c18849a, Class cls, b bVar) {
            super(c18849a, cls, null);
            this.f41802c = bVar;
        }
    }

    /* renamed from: e30.i$b */
    public interface b {
    }

    public /* synthetic */ AbstractC14133i(C18849a c18849a, Class cls, a aVar) {
        this(c18849a, cls);
    }

    /* renamed from: a */
    public static AbstractC14133i m50031a(b bVar, C18849a c18849a, Class cls) {
        return new a(c18849a, cls, bVar);
    }

    /* renamed from: b */
    public final C18849a m50032b() {
        return this.f41800a;
    }

    /* renamed from: c */
    public final Class m50033c() {
        return this.f41801b;
    }

    public AbstractC14133i(C18849a c18849a, Class cls) {
        this.f41800a = c18849a;
        this.f41801b = cls;
    }
}
