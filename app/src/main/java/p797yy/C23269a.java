package p797yy;

import com.google.android.datatransport.Priority;

/* renamed from: yy.a */
/* loaded from: classes.dex */
public final class C23269a extends AbstractC23272d {

    /* renamed from: a */
    public final Integer f69277a;

    /* renamed from: b */
    public final Object f69278b;

    /* renamed from: c */
    public final Priority f69279c;

    /* renamed from: d */
    public final AbstractC23274f f69280d;

    public C23269a(Integer num, Object obj, Priority priority, AbstractC23274f abstractC23274f, AbstractC23273e abstractC23273e) {
        this.f69277a = num;
        if (obj == null) {
            throw new NullPointerException("Null payload");
        }
        this.f69278b = obj;
        if (priority == null) {
            throw new NullPointerException("Null priority");
        }
        this.f69279c = priority;
        this.f69280d = abstractC23274f;
    }

    @Override // p797yy.AbstractC23272d
    /* renamed from: a */
    public Integer mo73644a() {
        return this.f69277a;
    }

    @Override // p797yy.AbstractC23272d
    /* renamed from: b */
    public AbstractC23273e mo73645b() {
        return null;
    }

    @Override // p797yy.AbstractC23272d
    /* renamed from: c */
    public Object mo73646c() {
        return this.f69278b;
    }

    @Override // p797yy.AbstractC23272d
    /* renamed from: d */
    public Priority mo73647d() {
        return this.f69279c;
    }

    @Override // p797yy.AbstractC23272d
    /* renamed from: e */
    public AbstractC23274f mo73648e() {
        return this.f69280d;
    }

    public boolean equals(Object obj) {
        AbstractC23274f abstractC23274f;
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC23272d) {
            AbstractC23272d abstractC23272d = (AbstractC23272d) obj;
            Integer num = this.f69277a;
            if (num != null ? num.equals(abstractC23272d.mo73644a()) : abstractC23272d.mo73644a() == null) {
                if (this.f69278b.equals(abstractC23272d.mo73646c()) && this.f69279c.equals(abstractC23272d.mo73647d()) && ((abstractC23274f = this.f69280d) != null ? abstractC23274f.equals(abstractC23272d.mo73648e()) : abstractC23272d.mo73648e() == null)) {
                    abstractC23272d.mo73645b();
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        Integer num = this.f69277a;
        int iHashCode = ((((((num == null ? 0 : num.hashCode()) ^ 1000003) * 1000003) ^ this.f69278b.hashCode()) * 1000003) ^ this.f69279c.hashCode()) * 1000003;
        AbstractC23274f abstractC23274f = this.f69280d;
        return (iHashCode ^ (abstractC23274f != null ? abstractC23274f.hashCode() : 0)) * 1000003;
    }

    public String toString() {
        return "Event{code=" + this.f69277a + ", payload=" + this.f69278b + ", priority=" + this.f69279c + ", productData=" + this.f69280d + ", eventContext=" + ((Object) null) + "}";
    }
}
