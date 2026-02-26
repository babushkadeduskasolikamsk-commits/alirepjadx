package kotlinx.datetime.format;

import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes6.dex */
public final class DayOfWeekNames {

    /* renamed from: b */
    public static final C18552a f53880b = new C18552a(null);

    /* renamed from: c */
    public static final DayOfWeekNames f53881c = new DayOfWeekNames(CollectionsKt.listOf((Object[]) new String[]{"Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday", "Sunday"}));

    /* renamed from: d */
    public static final DayOfWeekNames f53882d = new DayOfWeekNames(CollectionsKt.listOf((Object[]) new String[]{"Mon", "Tue", "Wed", "Thu", "Fri", "Sat", "Sun"}));

    /* renamed from: a */
    public final List f53883a;

    /* renamed from: kotlinx.datetime.format.DayOfWeekNames$a */
    public static final class C18552a {
        public /* synthetic */ C18552a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final DayOfWeekNames m59584a() {
            return DayOfWeekNames.f53882d;
        }

        public C18552a() {
        }
    }

    @Metadata(m57992k = 3, m57993mv = {1, 9, 0}, m57995xi = 48)
    /* renamed from: kotlinx.datetime.format.DayOfWeekNames$toString$1 */
    public /* synthetic */ class C185531 extends FunctionReferenceImpl implements Function1<String, String> {
        public static final C185531 INSTANCE = new C185531();

        public C185531() {
            super(1, String.class, "toString", "toString()Ljava/lang/String;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        public final String invoke(@NotNull String p02) {
            Intrinsics.checkNotNullParameter(p02, "p0");
            return p02.toString();
        }
    }

    public DayOfWeekNames(List names) {
        Intrinsics.checkNotNullParameter(names, "names");
        this.f53883a = names;
        if (names.size() != 7) {
            throw new IllegalArgumentException("Day of week names must contain exactly 7 elements");
        }
        Iterator<Integer> it = CollectionsKt.getIndices(names).iterator();
        while (it.hasNext()) {
            int iNextInt = ((IntIterator) it).nextInt();
            if (((CharSequence) this.f53883a.get(iNextInt)).length() <= 0) {
                throw new IllegalArgumentException("A day-of-week name can not be empty");
            }
            for (int i11 = 0; i11 < iNextInt; i11++) {
                if (Intrinsics.areEqual(this.f53883a.get(iNextInt), this.f53883a.get(i11))) {
                    throw new IllegalArgumentException(("Day-of-week names must be unique, but '" + ((String) this.f53883a.get(iNextInt)) + "' was repeated").toString());
                }
            }
        }
    }

    /* renamed from: b */
    public final List m59583b() {
        return this.f53883a;
    }

    public boolean equals(Object obj) {
        return (obj instanceof DayOfWeekNames) && Intrinsics.areEqual(this.f53883a, ((DayOfWeekNames) obj).f53883a);
    }

    public int hashCode() {
        return this.f53883a.hashCode();
    }

    public String toString() {
        return CollectionsKt.joinToString$default(this.f53883a, AVFSCacheConstants.COMMA_SEP, "DayOfWeekNames(", ")", 0, null, C185531.INSTANCE, 24, null);
    }
}
