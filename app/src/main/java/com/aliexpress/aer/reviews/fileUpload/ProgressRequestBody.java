package com.aliexpress.aer.reviews.fileUpload;

import androidx.annotation.Keep;
import com.aliexpress.aer.reviews.product.data.InterfaceC7271c;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.AbstractC19771z;
import okhttp3.C19767v;
import okio.AbstractC19805m;
import okio.AbstractC19818x;
import okio.C19781e;
import okio.InterfaceC19783f;
import okio.InterfaceC19790i0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
@Metadata(m57990d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001:\u0001\u0014B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0002\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0002\u0010\u0012R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0013¨\u0006\u0015"}, m57991d2 = {"Lcom/aliexpress/aer/reviews/fileUpload/ProgressRequestBody;", "Lokhttp3/z;", "delegate", "Lcom/aliexpress/aer/reviews/product/data/c;", "callback", "<init>", "(Lokhttp3/z;Lcom/aliexpress/aer/reviews/product/data/c;)V", "Lokhttp3/v;", "contentType", "()Lokhttp3/v;", "", "contentLength", "()J", "Lokio/f;", "sink", "", "writeTo", "(Lokio/f;)V", "Lokhttp3/z;", "Lcom/aliexpress/aer/reviews/product/data/c;", "a", "module-reviews_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class ProgressRequestBody extends AbstractC19771z {

    @Nullable
    private final InterfaceC7271c callback;

    @NotNull
    private final AbstractC19771z delegate;

    /* renamed from: com.aliexpress.aer.reviews.fileUpload.ProgressRequestBody$a */
    public final class C7249a extends AbstractC19805m {

        /* renamed from: b */
        public final long f22704b;

        /* renamed from: c */
        public long f22705c;

        /* renamed from: d */
        public final /* synthetic */ ProgressRequestBody f22706d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C7249a(ProgressRequestBody progressRequestBody, InterfaceC19790i0 delegate) {
            super(delegate);
            Intrinsics.checkNotNullParameter(delegate, "delegate");
            this.f22706d = progressRequestBody;
            this.f22704b = progressRequestBody.contentLength();
        }

        @Override // okio.AbstractC19805m, okio.InterfaceC19790i0
        /* renamed from: l0 */
        public void mo16242l0(C19781e source, long j11) {
            Intrinsics.checkNotNullParameter(source, "source");
            super.mo16242l0(source, j11);
            this.f22705c += j11;
            ProgressRequestBody.access$getCallback$p(this.f22706d);
        }
    }

    public /* synthetic */ ProgressRequestBody(AbstractC19771z abstractC19771z, InterfaceC7271c interfaceC7271c, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(abstractC19771z, (i11 & 2) != 0 ? null : interfaceC7271c);
    }

    public static final /* synthetic */ InterfaceC7271c access$getCallback$p(ProgressRequestBody progressRequestBody) {
        progressRequestBody.getClass();
        return null;
    }

    @Override // okhttp3.AbstractC19771z
    public long contentLength() {
        return this.delegate.contentLength();
    }

    @Override // okhttp3.AbstractC19771z
    @Nullable
    public C19767v contentType() {
        return this.delegate.contentType();
    }

    @Override // okhttp3.AbstractC19771z
    public void writeTo(@NotNull InterfaceC19783f sink) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        InterfaceC19783f interfaceC19783fM64008c = AbstractC19818x.m64008c(new C7249a(this, sink));
        this.delegate.writeTo(interfaceC19783fM64008c);
        interfaceC19783fM64008c.flush();
    }

    public ProgressRequestBody(@NotNull AbstractC19771z delegate, @Nullable InterfaceC7271c interfaceC7271c) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.delegate = delegate;
    }
}
