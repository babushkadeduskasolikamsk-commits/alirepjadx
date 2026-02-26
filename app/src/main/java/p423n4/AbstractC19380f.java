package p423n4;

import java.util.HashSet;
import java.util.Set;

/* renamed from: n4.f */
/* loaded from: classes3.dex */
public abstract class AbstractC19380f {

    /* renamed from: c */
    public static final Set f56786c = new HashSet();

    /* renamed from: a */
    public final String f56787a;

    /* renamed from: b */
    public final String f56788b;

    /* renamed from: n4.f$a */
    public static class a extends AbstractC19380f {
        public a(String str, String str2) {
            super(str, str2);
        }
    }

    /* renamed from: n4.f$b */
    public static class b extends AbstractC19380f {
        public b(String str, String str2) {
            super(str, str2);
        }
    }

    public AbstractC19380f(String str, String str2) {
        this.f56787a = str;
        this.f56788b = str2;
        f56786c.add(this);
    }
}
