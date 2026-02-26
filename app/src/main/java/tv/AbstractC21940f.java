package tv;

/* renamed from: tv.f */
/* loaded from: classes.dex */
public abstract class AbstractC21940f {

    /* renamed from: tv.f$a */
    public class a implements b {

        /* renamed from: a */
        public volatile Object f65320a;

        /* renamed from: b */
        public final /* synthetic */ b f65321b;

        public a(b bVar) {
            this.f65321b = bVar;
        }

        @Override // tv.AbstractC21940f.b
        public Object get() {
            if (this.f65320a == null) {
                synchronized (this) {
                    try {
                        if (this.f65320a == null) {
                            this.f65320a = AbstractC21945k.m70053d(this.f65321b.get());
                        }
                    } finally {
                    }
                }
            }
            return this.f65320a;
        }
    }

    /* renamed from: tv.f$b */
    public interface b {
        Object get();
    }

    /* renamed from: a */
    public static b m70043a(b bVar) {
        return new a(bVar);
    }
}
