package ru.aliexpress.aer.module.aer.pdp.redesign.util;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.UnknownFieldException;
import org.jetbrains.annotations.NotNull;
import qa0.InterfaceC20417b;
import ra0.AbstractC20722a;
import sa0.InterfaceC21492f;
import ta0.InterfaceC21829c;
import ta0.InterfaceC21830d;
import ta0.InterfaceC21831e;
import ta0.InterfaceC21832f;
import ua0.AbstractC22084b2;
import ua0.AbstractC22159q2;
import ua0.C22082b0;
import ua0.C22109g2;
import ua0.C22180v2;
import ua0.InterfaceC22137m0;

@Metadata(m57990d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0087\b\u0018\u0000 ,2\u00020\u0001:\u0002\u0016,B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\t\u0010\nBM\b\u0010\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\t\u0010\u000fJ'\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010 \u001a\u0004\b!\u0010\u0019R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010 \u001a\u0004\b#\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b$\u0010 \u001a\u0004\b%\u0010\u0019R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b*\u0010 \u001a\u0004\b+\u0010\u0019¨\u0006-"}, m57991d2 = {"Lru/aliexpress/aer/module/aer/pdp/redesign/util/Media;", "", "", "mediaType", "mediaUrl", "thumbnailUrl", "", "currentPlaybackTime", "customIndicatorUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;)V", "", "seen0", "Lua0/q2;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;Lua0/q2;)V", "self", "Lta0/d;", "output", "Lsa0/f;", "serialDesc", "", "a", "(Lru/aliexpress/aer/module/aer/pdp/redesign/util/Media;Lta0/d;Lsa0/f;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getMediaType", "b", "getMediaUrl", "c", "getThumbnailUrl", "d", "Ljava/lang/Double;", "getCurrentPlaybackTime", "()Ljava/lang/Double;", "e", "getCustomIndicatorUrl", "Companion", "module-aer-pdp-redesign_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@Serializable
/* loaded from: classes6.dex */
public final /* data */ class Media {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String mediaType;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String mediaUrl;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final String thumbnailUrl;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final Double currentPlaybackTime;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String customIndicatorUrl;

    @Metadata(m57990d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m57991d2 = {"Lru/aliexpress/aer/module/aer/pdp/redesign/util/Media$Companion;", "", "<init>", "()V", "Lqa0/b;", "Lru/aliexpress/aer/module/aer/pdp/redesign/util/Media;", "serializer", "()Lqa0/b;", "module-aer-pdp-redesign_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final class Companion {
        public Companion() {
        }

        @NotNull
        public final InterfaceC20417b serializer() {
            return C20876a.f61851a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* renamed from: ru.aliexpress.aer.module.aer.pdp.redesign.util.Media$a */
    public /* synthetic */ class C20876a implements InterfaceC22137m0 {

        /* renamed from: a */
        public static final C20876a f61851a;

        @NotNull
        private static final InterfaceC21492f descriptor;

        static {
            C20876a c20876a = new C20876a();
            f61851a = c20876a;
            C22109g2 c22109g2 = new C22109g2("ru.aliexpress.aer.module.aer.pdp.redesign.util.Media", c20876a, 5);
            c22109g2.m70506o("mediaType", false);
            c22109g2.m70506o("mediaUrl", false);
            c22109g2.m70506o("thumbnailUrl", false);
            c22109g2.m70506o("currentPlaybackTime", true);
            c22109g2.m70506o("customIndicatorUrl", true);
            descriptor = c22109g2;
        }

        @Override // qa0.InterfaceC20416a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Media deserialize(InterfaceC21831e decoder) {
            int i11;
            String str;
            String str2;
            String str3;
            Double d11;
            String str4;
            Intrinsics.checkNotNullParameter(decoder, "decoder");
            InterfaceC21492f interfaceC21492f = descriptor;
            InterfaceC21829c interfaceC21829cMo60071b = decoder.mo60071b(interfaceC21492f);
            String strMo60357D = null;
            if (interfaceC21829cMo60071b.mo60364n()) {
                String strMo60357D2 = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 0);
                String strMo60357D3 = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 1);
                String strMo60357D4 = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 2);
                str = strMo60357D2;
                d11 = (Double) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 3, C22082b0.f65661a, null);
                str4 = (String) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 4, C22180v2.f65818a, null);
                str3 = strMo60357D4;
                str2 = strMo60357D3;
                i11 = 31;
            } else {
                String strMo60357D5 = null;
                String strMo60357D6 = null;
                Double d12 = null;
                String str5 = null;
                int i12 = 0;
                boolean z11 = true;
                while (z11) {
                    int iMo60093w = interfaceC21829cMo60071b.mo60093w(interfaceC21492f);
                    if (iMo60093w == -1) {
                        z11 = false;
                    } else if (iMo60093w == 0) {
                        strMo60357D = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 0);
                        i12 |= 1;
                    } else if (iMo60093w == 1) {
                        strMo60357D5 = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 1);
                        i12 |= 2;
                    } else if (iMo60093w == 2) {
                        strMo60357D6 = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 2);
                        i12 |= 4;
                    } else if (iMo60093w == 3) {
                        d12 = (Double) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 3, C22082b0.f65661a, d12);
                        i12 |= 8;
                    } else {
                        if (iMo60093w != 4) {
                            throw new UnknownFieldException(iMo60093w);
                        }
                        str5 = (String) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 4, C22180v2.f65818a, str5);
                        i12 |= 16;
                    }
                }
                i11 = i12;
                str = strMo60357D;
                str2 = strMo60357D5;
                str3 = strMo60357D6;
                d11 = d12;
                str4 = str5;
            }
            interfaceC21829cMo60071b.mo60072c(interfaceC21492f);
            return new Media(i11, str, str2, str3, d11, str4, (AbstractC22159q2) null);
        }

        @Override // qa0.InterfaceC20427l
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final void serialize(InterfaceC21832f encoder, Media value) {
            Intrinsics.checkNotNullParameter(encoder, "encoder");
            Intrinsics.checkNotNullParameter(value, "value");
            InterfaceC21492f interfaceC21492f = descriptor;
            InterfaceC21830d interfaceC21830dMo60114b = encoder.mo60114b(interfaceC21492f);
            Media.m66806a(value, interfaceC21830dMo60114b, interfaceC21492f);
            interfaceC21830dMo60114b.mo60221c(interfaceC21492f);
        }

        @Override // ua0.InterfaceC22137m0
        public final InterfaceC20417b[] childSerializers() {
            C22180v2 c22180v2 = C22180v2.f65818a;
            return new InterfaceC20417b[]{c22180v2, c22180v2, c22180v2, AbstractC20722a.m66310u(C22082b0.f65661a), AbstractC20722a.m66310u(c22180v2)};
        }

        @Override // qa0.InterfaceC20417b, qa0.InterfaceC20427l, qa0.InterfaceC20416a
        public final InterfaceC21492f getDescriptor() {
            return descriptor;
        }

        @Override // ua0.InterfaceC22137m0
        public InterfaceC20417b[] typeParametersSerializers() {
            return InterfaceC22137m0.a.m70582a(this);
        }
    }

    public /* synthetic */ Media(int i11, String str, String str2, String str3, Double d11, String str4, AbstractC22159q2 abstractC22159q2) {
        if (7 != (i11 & 7)) {
            AbstractC22084b2.m70440a(i11, 7, C20876a.f61851a.getDescriptor());
        }
        this.mediaType = str;
        this.mediaUrl = str2;
        this.thumbnailUrl = str3;
        if ((i11 & 8) == 0) {
            this.currentPlaybackTime = null;
        } else {
            this.currentPlaybackTime = d11;
        }
        if ((i11 & 16) == 0) {
            this.customIndicatorUrl = null;
        } else {
            this.customIndicatorUrl = str4;
        }
    }

    /* renamed from: a */
    public static final /* synthetic */ void m66806a(Media self, InterfaceC21830d output, InterfaceC21492f serialDesc) {
        output.mo69759s(serialDesc, 0, self.mediaType);
        output.mo69759s(serialDesc, 1, self.mediaUrl);
        output.mo69759s(serialDesc, 2, self.thumbnailUrl);
        if (output.mo60133u(serialDesc, 3) || self.currentPlaybackTime != null) {
            output.mo60156D(serialDesc, 3, C22082b0.f65661a, self.currentPlaybackTime);
        }
        if (!output.mo60133u(serialDesc, 4) && self.customIndicatorUrl == null) {
            return;
        }
        output.mo60156D(serialDesc, 4, C22180v2.f65818a, self.customIndicatorUrl);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Media)) {
            return false;
        }
        Media media = (Media) other;
        return Intrinsics.areEqual(this.mediaType, media.mediaType) && Intrinsics.areEqual(this.mediaUrl, media.mediaUrl) && Intrinsics.areEqual(this.thumbnailUrl, media.thumbnailUrl) && Intrinsics.areEqual((Object) this.currentPlaybackTime, (Object) media.currentPlaybackTime) && Intrinsics.areEqual(this.customIndicatorUrl, media.customIndicatorUrl);
    }

    public int hashCode() {
        int iHashCode = ((((this.mediaType.hashCode() * 31) + this.mediaUrl.hashCode()) * 31) + this.thumbnailUrl.hashCode()) * 31;
        Double d11 = this.currentPlaybackTime;
        int iHashCode2 = (iHashCode + (d11 == null ? 0 : d11.hashCode())) * 31;
        String str = this.customIndicatorUrl;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return "Media(mediaType=" + this.mediaType + ", mediaUrl=" + this.mediaUrl + ", thumbnailUrl=" + this.thumbnailUrl + ", currentPlaybackTime=" + this.currentPlaybackTime + ", customIndicatorUrl=" + this.customIndicatorUrl + ")";
    }

    public Media(String mediaType, String mediaUrl, String thumbnailUrl, Double d11, String str) {
        Intrinsics.checkNotNullParameter(mediaType, "mediaType");
        Intrinsics.checkNotNullParameter(mediaUrl, "mediaUrl");
        Intrinsics.checkNotNullParameter(thumbnailUrl, "thumbnailUrl");
        this.mediaType = mediaType;
        this.mediaUrl = mediaUrl;
        this.thumbnailUrl = thumbnailUrl;
        this.currentPlaybackTime = d11;
        this.customIndicatorUrl = str;
    }

    public /* synthetic */ Media(String str, String str2, String str3, Double d11, String str4, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, (i11 & 8) != 0 ? null : d11, (i11 & 16) != 0 ? null : str4);
    }
}
