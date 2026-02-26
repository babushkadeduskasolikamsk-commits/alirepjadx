package df0;

import java.util.Set;

/* renamed from: df0.j */
/* loaded from: classes6.dex */
public class C14034j implements InterfaceC14026b {

    /* renamed from: e */
    public static final C14034j f41568e;

    /* renamed from: f */
    public static final C14034j f41569f;

    /* renamed from: g */
    public static final C14034j f41570g;

    /* renamed from: h */
    public static final C14034j f41571h;

    /* renamed from: i */
    public static final C14034j f41572i;

    /* renamed from: j */
    public static final InterfaceC14026b f41573j;

    /* renamed from: k */
    public static final C14034j f41574k;

    /* renamed from: a */
    public String f41575a;

    /* renamed from: b */
    public Set f41576b;

    /* renamed from: c */
    public C14033i f41577c;

    /* renamed from: d */
    public boolean f41578d;

    /* renamed from: df0.j$a */
    public class a implements InterfaceC14026b {
    }

    static {
        Set set = AbstractC14029e.f41558a;
        f41568e = new C14034j("com.android.chrome", set, true, C14033i.m49630a(AbstractC14029e.f41559b));
        C14033i c14033i = C14033i.f41565c;
        f41569f = new C14034j("com.android.chrome", set, false, c14033i);
        Set set2 = AbstractC14030f.f41560a;
        f41570g = new C14034j("org.mozilla.firefox", set2, true, C14033i.m49630a(AbstractC14030f.f41561b));
        f41571h = new C14034j("org.mozilla.firefox", set2, false, c14033i);
        Set set3 = AbstractC14031g.f41562a;
        f41572i = new C14034j("com.sec.android.app.sbrowser", set3, false, c14033i);
        f41573j = new a();
        f41574k = new C14034j("com.sec.android.app.sbrowser", set3, true, C14033i.m49630a(AbstractC14031g.f41563b));
    }

    public C14034j(String str, Set set, boolean z11, C14033i c14033i) {
        this.f41575a = str;
        this.f41576b = set;
        this.f41578d = z11;
        this.f41577c = c14033i;
    }

    /* renamed from: a */
    public boolean m49633a(C14025a c14025a) {
        return this.f41575a.equals(c14025a.f41550a) && this.f41578d == c14025a.f41553d.booleanValue() && this.f41577c.m49632c(c14025a.f41552c) && this.f41576b.equals(c14025a.f41551b);
    }
}
