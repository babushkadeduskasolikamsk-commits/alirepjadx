package p750xm;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: xm.a */
/* loaded from: classes4.dex */
public abstract class AbstractC23018a {

    /* renamed from: xm.a$a */
    public static final class a extends AbstractC23018a {

        /* renamed from: a */
        public final Exception f68319a;

        public a(Exception exc) {
            super(null);
            this.f68319a = exc;
        }

        /* renamed from: a */
        public final Exception m72905a() {
            return this.f68319a;
        }
    }

    /* renamed from: xm.a$b */
    public static final class b extends AbstractC23018a {

        /* renamed from: a */
        public final int f68320a;

        public /* synthetic */ b(long j11, long j12, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
            this(j11, j12, (i12 & 4) != 0 ? (int) ((j11 / j12) * 100) : i11);
        }

        /* renamed from: a */
        public final int m72906a() {
            return this.f68320a;
        }

        public b(long j11, long j12, int i11) {
            super(null);
            this.f68320a = i11;
        }
    }

    /* renamed from: xm.a$c */
    public static final class c extends AbstractC23018a {

        /* renamed from: a */
        public final String f68321a;

        /* renamed from: b */
        public final String f68322b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String filename, String url) {
            super(null);
            Intrinsics.checkNotNullParameter(filename, "filename");
            Intrinsics.checkNotNullParameter(url, "url");
            this.f68321a = filename;
            this.f68322b = url;
        }

        /* renamed from: a */
        public final String m72907a() {
            return this.f68321a;
        }

        /* renamed from: b */
        public final String m72908b() {
            return this.f68322b;
        }
    }

    public /* synthetic */ AbstractC23018a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public AbstractC23018a() {
    }
}
