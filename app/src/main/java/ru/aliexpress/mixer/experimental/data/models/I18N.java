package ru.aliexpress.mixer.experimental.data.models;

import java.util.Map;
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
import ua0.AbstractC22159q2;
import ua0.C22078a1;
import ua0.C22109g2;
import ua0.C22180v2;
import ua0.InterfaceC22137m0;

@Metadata(m57990d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u0000 %2\u00020\u0001:\u0002\u001c%BA\b\u0011\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0018\b\u0001\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ(\u0010\u0012\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fHÁ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\"\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u0012\u0004\b\u001f\u0010 \u001a\u0004\b\u001e\u0010\u0015R0\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001e\u0010!\u0012\u0004\b$\u0010 \u001a\u0004\b\"\u0010#¨\u0006&"}, m57991d2 = {"Lru/aliexpress/mixer/experimental/data/models/I18N;", "", "", "seen1", "", "lang", "", "translates", "Lua0/q2;", "serializationConstructorMarker", "<init>", "(ILjava/lang/String;Ljava/util/Map;Lua0/q2;)V", "self", "Lta0/d;", "output", "Lsa0/f;", "serialDesc", "", "d", "(Lru/aliexpress/mixer/experimental/data/models/I18N;Lta0/d;Lsa0/f;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "getLang$annotations", "()V", "Ljava/util/Map;", "c", "()Ljava/util/Map;", "getTranslates$annotations", "Companion", "mixer_release"}, m57992k = 1, m57993mv = {1, 9, 0}, m57995xi = 48)
@Serializable
/* loaded from: classes3.dex */
public final /* data */ class I18N {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: c */
    public static final InterfaceC20417b[] f62076c;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String lang;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final Map translates;

    @Metadata(m57990d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m57991d2 = {"Lru/aliexpress/mixer/experimental/data/models/I18N$Companion;", "", "<init>", "()V", "Lqa0/b;", "Lru/aliexpress/mixer/experimental/data/models/I18N;", "serializer", "()Lqa0/b;", "mixer_release"}, m57992k = 1, m57993mv = {1, 9, 0}, m57995xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final InterfaceC20417b serializer() {
            return C20926a.f62079a;
        }

        public Companion() {
        }
    }

    /* renamed from: ru.aliexpress.mixer.experimental.data.models.I18N$a */
    public static final class C20926a implements InterfaceC22137m0 {

        /* renamed from: a */
        public static final C20926a f62079a;
        private static final /* synthetic */ C22109g2 descriptor;

        static {
            C20926a c20926a = new C20926a();
            f62079a = c20926a;
            C22109g2 c22109g2 = new C22109g2("ru.aliexpress.mixer.experimental.data.models.I18N", c20926a, 2);
            c22109g2.m70506o("lang", true);
            c22109g2.m70506o("translates", true);
            descriptor = c22109g2;
        }

        @Override // qa0.InterfaceC20416a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public I18N deserialize(InterfaceC21831e decoder) {
            Map map;
            String str;
            int i11;
            Intrinsics.checkNotNullParameter(decoder, "decoder");
            InterfaceC21492f descriptor2 = getDescriptor();
            InterfaceC21829c interfaceC21829cMo60071b = decoder.mo60071b(descriptor2);
            InterfaceC20417b[] interfaceC20417bArr = I18N.f62076c;
            AbstractC22159q2 abstractC22159q2 = null;
            if (interfaceC21829cMo60071b.mo60364n()) {
                str = (String) interfaceC21829cMo60071b.mo60363l(descriptor2, 0, C22180v2.f65818a, null);
                map = (Map) interfaceC21829cMo60071b.mo60363l(descriptor2, 1, interfaceC20417bArr[1], null);
                i11 = 3;
            } else {
                Map map2 = null;
                String str2 = null;
                int i12 = 0;
                boolean z11 = true;
                while (z11) {
                    int iMo60093w = interfaceC21829cMo60071b.mo60093w(descriptor2);
                    if (iMo60093w == -1) {
                        z11 = false;
                    } else if (iMo60093w == 0) {
                        str2 = (String) interfaceC21829cMo60071b.mo60363l(descriptor2, 0, C22180v2.f65818a, str2);
                        i12 |= 1;
                    } else {
                        if (iMo60093w != 1) {
                            throw new UnknownFieldException(iMo60093w);
                        }
                        map2 = (Map) interfaceC21829cMo60071b.mo60363l(descriptor2, 1, interfaceC20417bArr[1], map2);
                        i12 |= 2;
                    }
                }
                map = map2;
                str = str2;
                i11 = i12;
            }
            interfaceC21829cMo60071b.mo60072c(descriptor2);
            return new I18N(i11, str, map, abstractC22159q2);
        }

        @Override // qa0.InterfaceC20427l
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void serialize(InterfaceC21832f encoder, I18N value) {
            Intrinsics.checkNotNullParameter(encoder, "encoder");
            Intrinsics.checkNotNullParameter(value, "value");
            InterfaceC21492f descriptor2 = getDescriptor();
            InterfaceC21830d interfaceC21830dMo60114b = encoder.mo60114b(descriptor2);
            I18N.m67050d(value, interfaceC21830dMo60114b, descriptor2);
            interfaceC21830dMo60114b.mo60221c(descriptor2);
        }

        @Override // ua0.InterfaceC22137m0
        public InterfaceC20417b[] childSerializers() {
            return new InterfaceC20417b[]{AbstractC20722a.m66310u(C22180v2.f65818a), AbstractC20722a.m66310u(I18N.f62076c[1])};
        }

        @Override // qa0.InterfaceC20417b, qa0.InterfaceC20427l, qa0.InterfaceC20416a
        public InterfaceC21492f getDescriptor() {
            return descriptor;
        }

        @Override // ua0.InterfaceC22137m0
        public InterfaceC20417b[] typeParametersSerializers() {
            return InterfaceC22137m0.a.m70582a(this);
        }
    }

    static {
        C22180v2 c22180v2 = C22180v2.f65818a;
        f62076c = new InterfaceC20417b[]{null, new C22078a1(c22180v2, AbstractC20722a.m66310u(c22180v2))};
    }

    public /* synthetic */ I18N(int i11, String str, Map map, AbstractC22159q2 abstractC22159q2) {
        if ((i11 & 1) == 0) {
            this.lang = null;
        } else {
            this.lang = str;
        }
        if ((i11 & 2) == 0) {
            this.translates = null;
        } else {
            this.translates = map;
        }
    }

    /* renamed from: d */
    public static final /* synthetic */ void m67050d(I18N self, InterfaceC21830d output, InterfaceC21492f serialDesc) {
        InterfaceC20417b[] interfaceC20417bArr = f62076c;
        if (output.mo60133u(serialDesc, 0) || self.lang != null) {
            output.mo60156D(serialDesc, 0, C22180v2.f65818a, self.lang);
        }
        if (!output.mo60133u(serialDesc, 1) && self.translates == null) {
            return;
        }
        output.mo60156D(serialDesc, 1, interfaceC20417bArr[1], self.translates);
    }

    /* renamed from: b, reason: from getter */
    public final String getLang() {
        return this.lang;
    }

    /* renamed from: c, reason: from getter */
    public final Map getTranslates() {
        return this.translates;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof I18N)) {
            return false;
        }
        I18N i18n = (I18N) other;
        return Intrinsics.areEqual(this.lang, i18n.lang) && Intrinsics.areEqual(this.translates, i18n.translates);
    }

    public int hashCode() {
        String str = this.lang;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Map map = this.translates;
        return iHashCode + (map != null ? map.hashCode() : 0);
    }

    public String toString() {
        return "I18N(lang=" + this.lang + ", translates=" + this.translates + ")";
    }
}
