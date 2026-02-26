package e30;

/* renamed from: e30.j */
/* loaded from: classes.dex */
public abstract class AbstractC14134j {

    /* renamed from: a */
    public final Class f41803a;

    /* renamed from: b */
    public final Class f41804b;

    /* renamed from: e30.j$a */
    public class a extends AbstractC14134j {

        /* renamed from: c */
        public final /* synthetic */ b f41805c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Class cls, Class cls2, b bVar) {
            super(cls, cls2, null);
            this.f41805c = bVar;
        }
    }

    /* renamed from: e30.j$b */
    public interface b {
    }

    public /* synthetic */ AbstractC14134j(Class cls, Class cls2, a aVar) {
        this(cls, cls2);
    }

    /* renamed from: a */
    public static AbstractC14134j m50034a(b bVar, Class cls, Class cls2) {
        return new a(cls, cls2, bVar);
    }

    /* renamed from: b */
    public Class m50035b() {
        return this.f41803a;
    }

    /* renamed from: c */
    public Class m50036c() {
        return this.f41804b;
    }

    public AbstractC14134j(Class cls, Class cls2) {
        this.f41803a = cls;
        this.f41804b = cls2;
    }
}
