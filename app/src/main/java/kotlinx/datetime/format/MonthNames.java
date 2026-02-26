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
public final class MonthNames {

    /* renamed from: b */
    public static final C18558a f53891b = new C18558a(null);

    /* renamed from: c */
    public static final MonthNames f53892c = new MonthNames(CollectionsKt.listOf((Object[]) new String[]{"January", "February", "March", "April", "May", "June", "July", "August", "September", "October", "November", "December"}));

    /* renamed from: d */
    public static final MonthNames f53893d = new MonthNames(CollectionsKt.listOf((Object[]) new String[]{"Jan", "Feb", "Mar", "Apr", "May", "Jun", "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"}));

    /* renamed from: a */
    public final List f53894a;

    /* renamed from: kotlinx.datetime.format.MonthNames$a */
    public static final class C18558a {
        public /* synthetic */ C18558a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final MonthNames m59597a() {
            return MonthNames.f53893d;
        }

        public C18558a() {
        }
    }

    @Metadata(m57992k = 3, m57993mv = {1, 9, 0}, m57995xi = 48)
    /* renamed from: kotlinx.datetime.format.MonthNames$toString$1 */
    public /* synthetic */ class C185591 extends FunctionReferenceImpl implements Function1<String, String> {
        public static final C185591 INSTANCE = new C185591();

        public C185591() {
            super(1, String.class, "toString", "toString()Ljava/lang/String;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        public final String invoke(@NotNull String p02) {
            Intrinsics.checkNotNullParameter(p02, "p0");
            return p02.toString();
        }
    }

    public MonthNames(List names) {
        Intrinsics.checkNotNullParameter(names, "names");
        this.f53894a = names;
        if (names.size() != 12) {
            throw new IllegalArgumentException("Month names must contain exactly 12 elements");
        }
        Iterator<Integer> it = CollectionsKt.getIndices(names).iterator();
        while (it.hasNext()) {
            int iNextInt = ((IntIterator) it).nextInt();
            if (((CharSequence) this.f53894a.get(iNextInt)).length() <= 0) {
                throw new IllegalArgumentException("A month name can not be empty");
            }
            for (int i11 = 0; i11 < iNextInt; i11++) {
                if (Intrinsics.areEqual(this.f53894a.get(iNextInt), this.f53894a.get(i11))) {
                    throw new IllegalArgumentException(("Month names must be unique, but '" + ((String) this.f53894a.get(iNextInt)) + "' was repeated").toString());
                }
            }
        }
    }

    /* renamed from: b */
    public final List m59596b() {
        return this.f53894a;
    }

    public boolean equals(Object obj) {
        return (obj instanceof MonthNames) && Intrinsics.areEqual(this.f53894a, ((MonthNames) obj).f53894a);
    }

    public int hashCode() {
        return this.f53894a.hashCode();
    }

    public String toString() {
        return CollectionsKt.joinToString$default(this.f53894a, AVFSCacheConstants.COMMA_SEP, "MonthNames(", ")", 0, null, C185591.INSTANCE, 24, null);
    }
}
