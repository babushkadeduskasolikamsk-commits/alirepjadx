package kotlinx.datetime.internal.format.parser;

import com.aliexpress.service.utils.concurrent.FixedSizeBlockingDeque;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: kotlinx.datetime.internal.format.parser.l */
/* loaded from: classes6.dex */
public final class C18642l {

    /* renamed from: a */
    public final List f54123a;

    /* renamed from: b */
    public final List f54124b;

    public C18642l(List operations, List followedBy) {
        Intrinsics.checkNotNullParameter(operations, "operations");
        Intrinsics.checkNotNullParameter(followedBy, "followedBy");
        this.f54123a = operations;
        this.f54124b = followedBy;
    }

    /* renamed from: a */
    public final List m59916a() {
        return this.f54124b;
    }

    /* renamed from: b */
    public final List m59917b() {
        return this.f54123a;
    }

    public String toString() {
        return CollectionsKt.joinToString$default(this.f54123a, AVFSCacheConstants.COMMA_SEP, null, null, 0, null, null, 62, null) + '(' + CollectionsKt.joinToString$default(this.f54124b, FixedSizeBlockingDeque.SEPERATOR_1, null, null, 0, null, null, 62, null) + ')';
    }
}
