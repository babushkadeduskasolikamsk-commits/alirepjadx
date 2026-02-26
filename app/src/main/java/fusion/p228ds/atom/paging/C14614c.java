package fusion.p228ds.atom.paging;

import android.content.Context;
import androidx.recyclerview.widget.AbstractC2617x;
import androidx.recyclerview.widget.C2613t;
import com.fusion.engine.atom.lazylist.AbstractC8615e;
import com.fusion.engine.atom.lazylist.LazyListLayoutManager;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p044bx.C3459a;

/* renamed from: fusion.ds.atom.paging.c */
/* loaded from: classes3.dex */
public final class C14614c extends AbstractC8615e {
    public /* synthetic */ C14614c(Context context, AbstractC2617x abstractC2617x, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? new C2613t() : abstractC2617x);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C14614c(Context context, AbstractC2617x snapHelper) {
        super(context, false);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(snapHelper, "snapHelper");
        setLayoutManager(new LazyListLayoutManager(this, context, 0, false, false, 16, null));
        snapHelper.mo12503b(this);
        m11829h(new C3459a(0, 0, 3, null));
    }
}
