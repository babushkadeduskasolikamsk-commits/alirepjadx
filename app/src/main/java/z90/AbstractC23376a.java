package z90;

import com.alibaba.aliexpress.tile.bricks.core.pojo.Section;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p592rx.AbstractC21312c;
import p592rx.C21313d;
import p592rx.C21316g;

/* renamed from: z90.a */
/* loaded from: classes3.dex */
public abstract class AbstractC23376a extends AbstractC21312c {

    /* renamed from: g */
    public static final a f69643g = new a(null);

    /* renamed from: f */
    public final C21313d f69644f;

    /* renamed from: z90.a$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public AbstractC23376a(C21313d typeId) {
        Intrinsics.checkNotNullParameter(typeId, "typeId");
        this.f69644f = typeId;
    }

    /* renamed from: j */
    public final String m73996j(C21316g palette, Object key) {
        Intrinsics.checkNotNullParameter(palette, "palette");
        Intrinsics.checkNotNullParameter(key, "key");
        String strM73997k = key instanceof C21316g ? m73997k((C21316g) key) : key.toString();
        return m73997k(palette) + Section.SPLIT + strM73997k;
    }

    /* renamed from: k */
    public final String m73997k(C21316g c21316g) {
        return c21316g.m68541a() + "-" + c21316g.m68542b();
    }
}
