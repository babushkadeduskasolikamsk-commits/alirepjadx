package p591rv;

import com.bumptech.glide.load.DataSource;

/* renamed from: rv.a */
/* loaded from: classes4.dex */
public class C21302a implements InterfaceC21306e {

    /* renamed from: a */
    public final int f63237a;

    /* renamed from: b */
    public final boolean f63238b;

    /* renamed from: c */
    public C21303b f63239c;

    /* renamed from: rv.a$a */
    public static class a {

        /* renamed from: a */
        public final int f63240a;

        /* renamed from: b */
        public boolean f63241b;

        public a() {
            this(300);
        }

        /* renamed from: a */
        public C21302a m68506a() {
            return new C21302a(this.f63240a, this.f63241b);
        }

        public a(int i11) {
            this.f63240a = i11;
        }
    }

    public C21302a(int i11, boolean z11) {
        this.f63237a = i11;
        this.f63238b = z11;
    }

    @Override // p591rv.InterfaceC21306e
    /* renamed from: a */
    public InterfaceC21305d mo32749a(DataSource dataSource, boolean z11) {
        return dataSource == DataSource.MEMORY_CACHE ? C21304c.m68508b() : m68505b();
    }

    /* renamed from: b */
    public final InterfaceC21305d m68505b() {
        if (this.f63239c == null) {
            this.f63239c = new C21303b(this.f63237a, this.f63238b);
        }
        return this.f63239c;
    }
}
