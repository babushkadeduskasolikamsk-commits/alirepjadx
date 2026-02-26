package androidx.work;

/* renamed from: androidx.work.j */
/* loaded from: classes.dex */
public abstract class AbstractC2992j {

    /* renamed from: androidx.work.j$a */
    public class a extends AbstractC2992j {
        @Override // androidx.work.AbstractC2992j
        /* renamed from: a */
        public AbstractC2930i mo14039a(String str) {
            return null;
        }
    }

    /* renamed from: c */
    public static AbstractC2992j m14038c() {
        return new a();
    }

    /* renamed from: a */
    public abstract AbstractC2930i mo14039a(String str);

    /* renamed from: b */
    public final AbstractC2930i m14040b(String str) {
        AbstractC2930i abstractC2930iMo14039a = mo14039a(str);
        return abstractC2930iMo14039a == null ? AbstractC2930i.m13796a(str) : abstractC2930iMo14039a;
    }
}
