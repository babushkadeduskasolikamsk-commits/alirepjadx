package com.aliexpress.aer.webview.domain.bridge;

import com.aliexpress.aer.webview.data.pojo.Event;
import com.aliexpress.aer.webview.data.pojo.SourceType;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AbstractC18380h;
import kotlinx.coroutines.C18527z0;

/* loaded from: classes4.dex */
public final class OpenBlobFileEventHandler implements InterfaceC7519d {

    /* renamed from: c */
    public static final C7511a f23312c = new C7511a(null);

    /* renamed from: a */
    public final Function4 f23313a;

    /* renamed from: b */
    public final String f23314b;

    /* renamed from: com.aliexpress.aer.webview.domain.bridge.OpenBlobFileEventHandler$a */
    public static final class C7511a {
        public /* synthetic */ C7511a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final Event m28500a(String filePath, String mimeType) {
            Intrinsics.checkNotNullParameter(filePath, "filePath");
            Intrinsics.checkNotNullParameter(mimeType, "mimeType");
            return new Event(0L, "OPEN_BLOB_FILE", MapsKt.mapOf(TuplesKt.m57998to("mimeType", mimeType), TuplesKt.m57998to("filePath", filePath)), SourceType.WEB_VIEW, null);
        }

        public C7511a() {
        }
    }

    public OpenBlobFileEventHandler(Function4 onOpenBlobEventHandler) {
        Intrinsics.checkNotNullParameter(onOpenBlobEventHandler, "onOpenBlobEventHandler");
        this.f23313a = onOpenBlobEventHandler;
        this.f23314b = "OPEN_BLOB_FILE";
    }

    @Override // com.aliexpress.aer.webview.domain.bridge.InterfaceC7519d
    /* renamed from: a */
    public Object mo28497a(Event event, Continuation continuation) {
        return AbstractC18380h.m58946g(C18527z0.m59437b(), new OpenBlobFileEventHandler$handleEvent$2(event, this, null), continuation);
    }
}
