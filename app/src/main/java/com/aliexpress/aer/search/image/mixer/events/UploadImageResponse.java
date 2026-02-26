package com.aliexpress.aer.search.image.mixer.events;

import androidx.annotation.Keep;
import com.aliexpress.aer.search.image.mixer.events.UploadImageResponse;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.UnknownFieldException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import qa0.InterfaceC20416a;
import qa0.InterfaceC20417b;
import sa0.InterfaceC21492f;
import ta0.InterfaceC21829c;
import ta0.InterfaceC21830d;
import ta0.InterfaceC21831e;
import ta0.InterfaceC21832f;
import ua0.AbstractC22084b2;
import ua0.AbstractC22159q2;
import ua0.C22101f;
import ua0.C22109g2;
import ua0.C22178v0;
import ua0.InterfaceC22137m0;

@Keep
@Metadata(m57990d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u0000 )2\u00020\u0001:\u0003*+)B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B5\b\u0010\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0004\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0006\u0010\fJ'\u0010\u0015\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0016\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J*\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\u001cHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010#\u001a\u00020\"2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b#\u0010$R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010%\u001a\u0004\b&\u0010\u0017R\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010'\u001a\u0004\b(\u0010\u0019¨\u0006,"}, m57991d2 = {"Lcom/aliexpress/aer/search/image/mixer/events/UploadImageResponse;", "", "Lcom/aliexpress/aer/search/image/mixer/events/UploadImageResponse$Region;", "pictureRegion", "", "allRegions", "<init>", "(Lcom/aliexpress/aer/search/image/mixer/events/UploadImageResponse$Region;Ljava/util/List;)V", "", "seen0", "Lua0/q2;", "serializationConstructorMarker", "(ILcom/aliexpress/aer/search/image/mixer/events/UploadImageResponse$Region;Ljava/util/List;Lua0/q2;)V", "self", "Lta0/d;", "output", "Lsa0/f;", "serialDesc", "", "write$Self$module_aer_search_image_release", "(Lcom/aliexpress/aer/search/image/mixer/events/UploadImageResponse;Lta0/d;Lsa0/f;)V", "write$Self", "component1", "()Lcom/aliexpress/aer/search/image/mixer/events/UploadImageResponse$Region;", "component2", "()Ljava/util/List;", "copy", "(Lcom/aliexpress/aer/search/image/mixer/events/UploadImageResponse$Region;Ljava/util/List;)Lcom/aliexpress/aer/search/image/mixer/events/UploadImageResponse;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/aliexpress/aer/search/image/mixer/events/UploadImageResponse$Region;", "getPictureRegion", "Ljava/util/List;", "getAllRegions", "Companion", "Region", "a", "module-aer-search-image_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@Serializable
/* loaded from: classes4.dex */
public final /* data */ class UploadImageResponse {

    @NotNull
    private final List<Region> allRegions;

    @NotNull
    private final Region pictureRegion;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @JvmField
    @NotNull
    private static final Lazy<InterfaceC20417b>[] $childSerializers = {null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: on.b
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return UploadImageResponse._childSerializers$_anonymous_();
        }
    })};

    @Metadata(m57990d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m57991d2 = {"Lcom/aliexpress/aer/search/image/mixer/events/UploadImageResponse$Companion;", "", "<init>", "()V", "Lqa0/b;", "Lcom/aliexpress/aer/search/image/mixer/events/UploadImageResponse;", "serializer", "()Lqa0/b;", "module-aer-search-image_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final class Companion {
        public Companion() {
        }

        @NotNull
        public final InterfaceC20417b serializer() {
            return C7429a.f23157a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Keep
    @Metadata(m57990d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u0000 *2\u00020\u0001:\u0002+*B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bB;\b\u0010\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0007\u0010\fJ'\u0010\u0015\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0017J\u0010\u0010\u001a\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0017J8\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001e\u001a\u00020\u001dHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b \u0010\u0017J\u001a\u0010#\u001a\u00020\"2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b#\u0010$R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010%\u001a\u0004\b&\u0010\u0017R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010%\u001a\u0004\b'\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010%\u001a\u0004\b(\u0010\u0017R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010%\u001a\u0004\b)\u0010\u0017¨\u0006,"}, m57991d2 = {"Lcom/aliexpress/aer/search/image/mixer/events/UploadImageResponse$Region;", "", "", "topLeftX", "topLeftY", "bottomRightX", "bottomRightY", "<init>", "(IIII)V", "seen0", "Lua0/q2;", "serializationConstructorMarker", "(IIIIILua0/q2;)V", "self", "Lta0/d;", "output", "Lsa0/f;", "serialDesc", "", "write$Self$module_aer_search_image_release", "(Lcom/aliexpress/aer/search/image/mixer/events/UploadImageResponse$Region;Lta0/d;Lsa0/f;)V", "write$Self", "component1", "()I", "component2", "component3", "component4", "copy", "(IIII)Lcom/aliexpress/aer/search/image/mixer/events/UploadImageResponse$Region;", "", "toString", "()Ljava/lang/String;", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "getTopLeftX", "getTopLeftY", "getBottomRightX", "getBottomRightY", "Companion", "a", "module-aer-search-image_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    @Serializable
    public static final /* data */ class Region {

        /* renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);
        private final int bottomRightX;
        private final int bottomRightY;
        private final int topLeftX;
        private final int topLeftY;

        @Metadata(m57990d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m57991d2 = {"Lcom/aliexpress/aer/search/image/mixer/events/UploadImageResponse$Region$Companion;", "", "<init>", "()V", "Lqa0/b;", "Lcom/aliexpress/aer/search/image/mixer/events/UploadImageResponse$Region;", "serializer", "()Lqa0/b;", "module-aer-search-image_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
        public static final class Companion {
            public Companion() {
            }

            @NotNull
            public final InterfaceC20417b serializer() {
                return C7428a.f23156a;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        /* renamed from: com.aliexpress.aer.search.image.mixer.events.UploadImageResponse$Region$a */
        public /* synthetic */ class C7428a implements InterfaceC22137m0 {

            /* renamed from: a */
            public static final C7428a f23156a;

            @NotNull
            private static final InterfaceC21492f descriptor;

            static {
                C7428a c7428a = new C7428a();
                f23156a = c7428a;
                C22109g2 c22109g2 = new C22109g2("com.aliexpress.aer.search.image.mixer.events.UploadImageResponse.Region", c7428a, 4);
                c22109g2.m70506o("topLeftX", false);
                c22109g2.m70506o("topLeftY", false);
                c22109g2.m70506o("bottomRightX", false);
                c22109g2.m70506o("bottomRightY", false);
                descriptor = c22109g2;
            }

            @Override // qa0.InterfaceC20416a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Region deserialize(InterfaceC21831e decoder) {
                int iMo60356C;
                int iMo60356C2;
                int i11;
                int i12;
                int i13;
                Intrinsics.checkNotNullParameter(decoder, "decoder");
                InterfaceC21492f interfaceC21492f = descriptor;
                InterfaceC21829c interfaceC21829cMo60071b = decoder.mo60071b(interfaceC21492f);
                if (interfaceC21829cMo60071b.mo60364n()) {
                    iMo60356C = interfaceC21829cMo60071b.mo60356C(interfaceC21492f, 0);
                    int iMo60356C3 = interfaceC21829cMo60071b.mo60356C(interfaceC21492f, 1);
                    int iMo60356C4 = interfaceC21829cMo60071b.mo60356C(interfaceC21492f, 2);
                    iMo60356C2 = interfaceC21829cMo60071b.mo60356C(interfaceC21492f, 3);
                    i11 = iMo60356C4;
                    i12 = iMo60356C3;
                    i13 = 15;
                } else {
                    iMo60356C = 0;
                    int iMo60356C5 = 0;
                    int iMo60356C6 = 0;
                    int iMo60356C7 = 0;
                    int i14 = 0;
                    boolean z11 = true;
                    while (z11) {
                        int iMo60093w = interfaceC21829cMo60071b.mo60093w(interfaceC21492f);
                        if (iMo60093w == -1) {
                            z11 = false;
                        } else if (iMo60093w == 0) {
                            iMo60356C = interfaceC21829cMo60071b.mo60356C(interfaceC21492f, 0);
                            i14 |= 1;
                        } else if (iMo60093w == 1) {
                            iMo60356C7 = interfaceC21829cMo60071b.mo60356C(interfaceC21492f, 1);
                            i14 |= 2;
                        } else if (iMo60093w == 2) {
                            iMo60356C6 = interfaceC21829cMo60071b.mo60356C(interfaceC21492f, 2);
                            i14 |= 4;
                        } else {
                            if (iMo60093w != 3) {
                                throw new UnknownFieldException(iMo60093w);
                            }
                            iMo60356C5 = interfaceC21829cMo60071b.mo60356C(interfaceC21492f, 3);
                            i14 |= 8;
                        }
                    }
                    iMo60356C2 = iMo60356C5;
                    i11 = iMo60356C6;
                    i12 = iMo60356C7;
                    i13 = i14;
                }
                int i15 = iMo60356C;
                interfaceC21829cMo60071b.mo60072c(interfaceC21492f);
                return new Region(i13, i15, i12, i11, iMo60356C2, null);
            }

            @Override // qa0.InterfaceC20427l
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public final void serialize(InterfaceC21832f encoder, Region value) {
                Intrinsics.checkNotNullParameter(encoder, "encoder");
                Intrinsics.checkNotNullParameter(value, "value");
                InterfaceC21492f interfaceC21492f = descriptor;
                InterfaceC21830d interfaceC21830dMo60114b = encoder.mo60114b(interfaceC21492f);
                Region.write$Self$module_aer_search_image_release(value, interfaceC21830dMo60114b, interfaceC21492f);
                interfaceC21830dMo60114b.mo60221c(interfaceC21492f);
            }

            @Override // ua0.InterfaceC22137m0
            public final InterfaceC20417b[] childSerializers() {
                C22178v0 c22178v0 = C22178v0.f65814a;
                return new InterfaceC20417b[]{c22178v0, c22178v0, c22178v0, c22178v0};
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

        public /* synthetic */ Region(int i11, int i12, int i13, int i14, int i15, AbstractC22159q2 abstractC22159q2) {
            if (15 != (i11 & 15)) {
                AbstractC22084b2.m70440a(i11, 15, C7428a.f23156a.getDescriptor());
            }
            this.topLeftX = i12;
            this.topLeftY = i13;
            this.bottomRightX = i14;
            this.bottomRightY = i15;
        }

        public static /* synthetic */ Region copy$default(Region region, int i11, int i12, int i13, int i14, int i15, Object obj) {
            if ((i15 & 1) != 0) {
                i11 = region.topLeftX;
            }
            if ((i15 & 2) != 0) {
                i12 = region.topLeftY;
            }
            if ((i15 & 4) != 0) {
                i13 = region.bottomRightX;
            }
            if ((i15 & 8) != 0) {
                i14 = region.bottomRightY;
            }
            return region.copy(i11, i12, i13, i14);
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$module_aer_search_image_release(Region self, InterfaceC21830d output, InterfaceC21492f serialDesc) {
            output.mo69757m(serialDesc, 0, self.topLeftX);
            output.mo69757m(serialDesc, 1, self.topLeftY);
            output.mo69757m(serialDesc, 2, self.bottomRightX);
            output.mo69757m(serialDesc, 3, self.bottomRightY);
        }

        /* renamed from: component1, reason: from getter */
        public final int getTopLeftX() {
            return this.topLeftX;
        }

        /* renamed from: component2, reason: from getter */
        public final int getTopLeftY() {
            return this.topLeftY;
        }

        /* renamed from: component3, reason: from getter */
        public final int getBottomRightX() {
            return this.bottomRightX;
        }

        /* renamed from: component4, reason: from getter */
        public final int getBottomRightY() {
            return this.bottomRightY;
        }

        @NotNull
        public final Region copy(int topLeftX, int topLeftY, int bottomRightX, int bottomRightY) {
            return new Region(topLeftX, topLeftY, bottomRightX, bottomRightY);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Region)) {
                return false;
            }
            Region region = (Region) other;
            return this.topLeftX == region.topLeftX && this.topLeftY == region.topLeftY && this.bottomRightX == region.bottomRightX && this.bottomRightY == region.bottomRightY;
        }

        public final int getBottomRightX() {
            return this.bottomRightX;
        }

        public final int getBottomRightY() {
            return this.bottomRightY;
        }

        public final int getTopLeftX() {
            return this.topLeftX;
        }

        public final int getTopLeftY() {
            return this.topLeftY;
        }

        public int hashCode() {
            return (((((this.topLeftX * 31) + this.topLeftY) * 31) + this.bottomRightX) * 31) + this.bottomRightY;
        }

        @NotNull
        public String toString() {
            return "Region(topLeftX=" + this.topLeftX + ", topLeftY=" + this.topLeftY + ", bottomRightX=" + this.bottomRightX + ", bottomRightY=" + this.bottomRightY + ")";
        }

        public Region(int i11, int i12, int i13, int i14) {
            this.topLeftX = i11;
            this.topLeftY = i12;
            this.bottomRightX = i13;
            this.bottomRightY = i14;
        }
    }

    /* renamed from: com.aliexpress.aer.search.image.mixer.events.UploadImageResponse$a */
    public /* synthetic */ class C7429a implements InterfaceC22137m0 {

        /* renamed from: a */
        public static final C7429a f23157a;

        @NotNull
        private static final InterfaceC21492f descriptor;

        static {
            C7429a c7429a = new C7429a();
            f23157a = c7429a;
            C22109g2 c22109g2 = new C22109g2("com.aliexpress.aer.search.image.mixer.events.UploadImageResponse", c7429a, 2);
            c22109g2.m70506o("pictureRegion", false);
            c22109g2.m70506o("allRegions", false);
            descriptor = c22109g2;
        }

        @Override // qa0.InterfaceC20416a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final UploadImageResponse deserialize(InterfaceC21831e decoder) {
            List list;
            Region region;
            int i11;
            Intrinsics.checkNotNullParameter(decoder, "decoder");
            InterfaceC21492f interfaceC21492f = descriptor;
            InterfaceC21829c interfaceC21829cMo60071b = decoder.mo60071b(interfaceC21492f);
            Lazy[] lazyArr = UploadImageResponse.$childSerializers;
            AbstractC22159q2 abstractC22159q2 = null;
            if (interfaceC21829cMo60071b.mo60364n()) {
                region = (Region) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 0, Region.C7428a.f23156a, null);
                list = (List) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 1, (InterfaceC20416a) lazyArr[1].getValue(), null);
                i11 = 3;
            } else {
                List list2 = null;
                Region region2 = null;
                int i12 = 0;
                boolean z11 = true;
                while (z11) {
                    int iMo60093w = interfaceC21829cMo60071b.mo60093w(interfaceC21492f);
                    if (iMo60093w == -1) {
                        z11 = false;
                    } else if (iMo60093w == 0) {
                        region2 = (Region) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 0, Region.C7428a.f23156a, region2);
                        i12 |= 1;
                    } else {
                        if (iMo60093w != 1) {
                            throw new UnknownFieldException(iMo60093w);
                        }
                        list2 = (List) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 1, (InterfaceC20416a) lazyArr[1].getValue(), list2);
                        i12 |= 2;
                    }
                }
                list = list2;
                region = region2;
                i11 = i12;
            }
            interfaceC21829cMo60071b.mo60072c(interfaceC21492f);
            return new UploadImageResponse(i11, region, list, abstractC22159q2);
        }

        @Override // qa0.InterfaceC20427l
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final void serialize(InterfaceC21832f encoder, UploadImageResponse value) {
            Intrinsics.checkNotNullParameter(encoder, "encoder");
            Intrinsics.checkNotNullParameter(value, "value");
            InterfaceC21492f interfaceC21492f = descriptor;
            InterfaceC21830d interfaceC21830dMo60114b = encoder.mo60114b(interfaceC21492f);
            UploadImageResponse.write$Self$module_aer_search_image_release(value, interfaceC21830dMo60114b, interfaceC21492f);
            interfaceC21830dMo60114b.mo60221c(interfaceC21492f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // ua0.InterfaceC22137m0
        public final InterfaceC20417b[] childSerializers() {
            return new InterfaceC20417b[]{Region.C7428a.f23156a, UploadImageResponse.$childSerializers[1].getValue()};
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

    public /* synthetic */ UploadImageResponse(int i11, Region region, List list, AbstractC22159q2 abstractC22159q2) {
        if (3 != (i11 & 3)) {
            AbstractC22084b2.m70440a(i11, 3, C7429a.f23157a.getDescriptor());
        }
        this.pictureRegion = region;
        this.allRegions = list;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ InterfaceC20417b _childSerializers$_anonymous_() {
        return new C22101f(Region.C7428a.f23156a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ UploadImageResponse copy$default(UploadImageResponse uploadImageResponse, Region region, List list, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            region = uploadImageResponse.pictureRegion;
        }
        if ((i11 & 2) != 0) {
            list = uploadImageResponse.allRegions;
        }
        return uploadImageResponse.copy(region, list);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$module_aer_search_image_release(UploadImageResponse self, InterfaceC21830d output, InterfaceC21492f serialDesc) {
        Lazy<InterfaceC20417b>[] lazyArr = $childSerializers;
        output.mo69755k(serialDesc, 0, Region.C7428a.f23156a, self.pictureRegion);
        output.mo69755k(serialDesc, 1, lazyArr[1].getValue(), self.allRegions);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final Region getPictureRegion() {
        return this.pictureRegion;
    }

    @NotNull
    public final List<Region> component2() {
        return this.allRegions;
    }

    @NotNull
    public final UploadImageResponse copy(@NotNull Region pictureRegion, @NotNull List<Region> allRegions) {
        Intrinsics.checkNotNullParameter(pictureRegion, "pictureRegion");
        Intrinsics.checkNotNullParameter(allRegions, "allRegions");
        return new UploadImageResponse(pictureRegion, allRegions);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UploadImageResponse)) {
            return false;
        }
        UploadImageResponse uploadImageResponse = (UploadImageResponse) other;
        return Intrinsics.areEqual(this.pictureRegion, uploadImageResponse.pictureRegion) && Intrinsics.areEqual(this.allRegions, uploadImageResponse.allRegions);
    }

    @NotNull
    public final List<Region> getAllRegions() {
        return this.allRegions;
    }

    @NotNull
    public final Region getPictureRegion() {
        return this.pictureRegion;
    }

    public int hashCode() {
        return (this.pictureRegion.hashCode() * 31) + this.allRegions.hashCode();
    }

    @NotNull
    public String toString() {
        return "UploadImageResponse(pictureRegion=" + this.pictureRegion + ", allRegions=" + this.allRegions + ")";
    }

    public UploadImageResponse(@NotNull Region pictureRegion, @NotNull List<Region> allRegions) {
        Intrinsics.checkNotNullParameter(pictureRegion, "pictureRegion");
        Intrinsics.checkNotNullParameter(allRegions, "allRegions");
        this.pictureRegion = pictureRegion;
        this.allRegions = allRegions;
    }
}
