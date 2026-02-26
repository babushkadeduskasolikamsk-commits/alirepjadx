package androidx.privacysandbox.ads.adservices.adselection;

import android.adservices.adselection.AdSelectionOutcome;
import android.net.Uri;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p005a1.AbstractC0051k;

/* renamed from: androidx.privacysandbox.ads.adservices.adselection.h */
/* loaded from: classes3.dex */
public final class C2463h {

    /* renamed from: c */
    public static final a f8919c = new a(null);

    /* renamed from: d */
    public static final C2463h f8920d;

    /* renamed from: a */
    public final long f8921a;

    /* renamed from: b */
    public final Uri f8922b;

    /* renamed from: androidx.privacysandbox.ads.adservices.adselection.h$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    static {
        Uri EMPTY = Uri.EMPTY;
        Intrinsics.checkNotNullExpressionValue(EMPTY, "EMPTY");
        f8920d = new C2463h(0L, EMPTY);
    }

    public C2463h(long j11, Uri renderUri) {
        Intrinsics.checkNotNullParameter(renderUri, "renderUri");
        this.f8921a = j11;
        this.f8922b = renderUri;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2463h)) {
            return false;
        }
        C2463h c2463h = (C2463h) obj;
        return this.f8921a == c2463h.f8921a && Intrinsics.areEqual(this.f8922b, c2463h.f8922b);
    }

    public int hashCode() {
        return (AbstractC0051k.m126a(this.f8921a) * 31) + this.f8922b.hashCode();
    }

    public String toString() {
        return "AdSelectionOutcome: adSelectionId=" + this.f8921a + ", renderUri=" + this.f8922b;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C2463h(AdSelectionOutcome response) {
        Intrinsics.checkNotNullParameter(response, "response");
        long adSelectionId = response.getAdSelectionId();
        Uri renderUri = response.getRenderUri();
        Intrinsics.checkNotNullExpressionValue(renderUri, "response.renderUri");
        this(adSelectionId, renderUri);
    }
}
