package e30;

/* renamed from: e30.c */
/* loaded from: classes.dex */
public abstract class AbstractC14127c {

    /* renamed from: a */
    public final Class f41779a;

    /* renamed from: b */
    public final Class f41780b;

    /* renamed from: e30.c$a */
    public class a extends AbstractC14127c {

        /* renamed from: c */
        public final /* synthetic */ b f41781c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Class cls, Class cls2, b bVar) {
            super(cls, cls2, null);
            this.f41781c = bVar;
        }
    }

    /* renamed from: e30.c$b */
    public interface b {
    }

    public /* synthetic */ AbstractC14127c(Class cls, Class cls2, a aVar) {
        this(cls, cls2);
    }

    /* renamed from: a */
    public static AbstractC14127c m50005a(b bVar, Class cls, Class cls2) {
        return new a(cls, cls2, bVar);
    }

    /* renamed from: b */
    public Class m50006b() {
        return this.f41779a;
    }

    /* renamed from: c */
    public Class m50007c() {
        return this.f41780b;
    }

    public AbstractC14127c(Class cls, Class cls2) {
        this.f41779a = cls;
        this.f41780b = cls2;
    }
}
