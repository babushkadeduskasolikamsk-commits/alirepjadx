package com.aliexpress.aer.inappupdate.data;

import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.UnknownFieldException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import qa0.InterfaceC20417b;
import sa0.InterfaceC21492f;
import ta0.InterfaceC21829c;
import ta0.InterfaceC21830d;
import ta0.InterfaceC21831e;
import ta0.InterfaceC21832f;
import ua0.AbstractC22084b2;
import ua0.AbstractC22159q2;
import ua0.C22109g2;
import ua0.C22178v0;
import ua0.InterfaceC22137m0;

@Keep
@Metadata(m57990d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\b\b\u0081\b\u0018\u0000 $2\u00020\u0001:\u0002%$B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006B+\b\u0010\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0005\u0010\nJ'\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0015J$\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u0015J\u001a\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001f\u0010 R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010!\u001a\u0004\b\"\u0010\u0015R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010!\u001a\u0004\b#\u0010\u0015¨\u0006&"}, m57991d2 = {"Lcom/aliexpress/aer/inappupdate/data/Version;", "", "", "recommended", "required", "<init>", "(II)V", "seen0", "Lua0/q2;", "serializationConstructorMarker", "(IIILua0/q2;)V", "self", "Lta0/d;", "output", "Lsa0/f;", "serialDesc", "", "write$Self$module_inapp_update_release", "(Lcom/aliexpress/aer/inappupdate/data/Version;Lta0/d;Lsa0/f;)V", "write$Self", "component1", "()I", "component2", "copy", "(II)Lcom/aliexpress/aer/inappupdate/data/Version;", "", "toString", "()Ljava/lang/String;", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "getRecommended", "getRequired", "Companion", "a", "module-inapp-update_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@Serializable
/* loaded from: classes.dex */
public final /* data */ class Version {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private final int recommended;
    private final int required;

    @Metadata(m57990d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m57991d2 = {"Lcom/aliexpress/aer/inappupdate/data/Version$Companion;", "", "<init>", "()V", "Lqa0/b;", "Lcom/aliexpress/aer/inappupdate/data/Version;", "serializer", "()Lqa0/b;", "module-inapp-update_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final class Companion {
        public Companion() {
        }

        @NotNull
        public final InterfaceC20417b serializer() {
            return C5553a.f18987a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* renamed from: com.aliexpress.aer.inappupdate.data.Version$a */
    public /* synthetic */ class C5553a implements InterfaceC22137m0 {

        /* renamed from: a */
        public static final C5553a f18987a;

        @NotNull
        private static final InterfaceC21492f descriptor;

        static {
            C5553a c5553a = new C5553a();
            f18987a = c5553a;
            C22109g2 c22109g2 = new C22109g2("com.aliexpress.aer.inappupdate.data.Version", c5553a, 2);
            c22109g2.m70506o("recommended", false);
            c22109g2.m70506o("required", false);
            descriptor = c22109g2;
        }

        @Override // qa0.InterfaceC20416a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Version deserialize(InterfaceC21831e decoder) {
            int iMo60356C;
            int iMo60356C2;
            int i11;
            Intrinsics.checkNotNullParameter(decoder, "decoder");
            InterfaceC21492f interfaceC21492f = descriptor;
            InterfaceC21829c interfaceC21829cMo60071b = decoder.mo60071b(interfaceC21492f);
            if (interfaceC21829cMo60071b.mo60364n()) {
                iMo60356C = interfaceC21829cMo60071b.mo60356C(interfaceC21492f, 0);
                iMo60356C2 = interfaceC21829cMo60071b.mo60356C(interfaceC21492f, 1);
                i11 = 3;
            } else {
                iMo60356C = 0;
                int iMo60356C3 = 0;
                int i12 = 0;
                boolean z11 = true;
                while (z11) {
                    int iMo60093w = interfaceC21829cMo60071b.mo60093w(interfaceC21492f);
                    if (iMo60093w == -1) {
                        z11 = false;
                    } else if (iMo60093w == 0) {
                        iMo60356C = interfaceC21829cMo60071b.mo60356C(interfaceC21492f, 0);
                        i12 |= 1;
                    } else {
                        if (iMo60093w != 1) {
                            throw new UnknownFieldException(iMo60093w);
                        }
                        iMo60356C3 = interfaceC21829cMo60071b.mo60356C(interfaceC21492f, 1);
                        i12 |= 2;
                    }
                }
                iMo60356C2 = iMo60356C3;
                i11 = i12;
            }
            interfaceC21829cMo60071b.mo60072c(interfaceC21492f);
            return new Version(i11, iMo60356C, iMo60356C2, null);
        }

        @Override // qa0.InterfaceC20427l
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final void serialize(InterfaceC21832f encoder, Version value) {
            Intrinsics.checkNotNullParameter(encoder, "encoder");
            Intrinsics.checkNotNullParameter(value, "value");
            InterfaceC21492f interfaceC21492f = descriptor;
            InterfaceC21830d interfaceC21830dMo60114b = encoder.mo60114b(interfaceC21492f);
            Version.write$Self$module_inapp_update_release(value, interfaceC21830dMo60114b, interfaceC21492f);
            interfaceC21830dMo60114b.mo60221c(interfaceC21492f);
        }

        @Override // ua0.InterfaceC22137m0
        public final InterfaceC20417b[] childSerializers() {
            C22178v0 c22178v0 = C22178v0.f65814a;
            return new InterfaceC20417b[]{c22178v0, c22178v0};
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

    public /* synthetic */ Version(int i11, int i12, int i13, AbstractC22159q2 abstractC22159q2) {
        if (3 != (i11 & 3)) {
            AbstractC22084b2.m70440a(i11, 3, C5553a.f18987a.getDescriptor());
        }
        this.recommended = i12;
        this.required = i13;
    }

    public static /* synthetic */ Version copy$default(Version version, int i11, int i12, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            i11 = version.recommended;
        }
        if ((i13 & 2) != 0) {
            i12 = version.required;
        }
        return version.copy(i11, i12);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$module_inapp_update_release(Version self, InterfaceC21830d output, InterfaceC21492f serialDesc) {
        output.mo69757m(serialDesc, 0, self.recommended);
        output.mo69757m(serialDesc, 1, self.required);
    }

    /* renamed from: component1, reason: from getter */
    public final int getRecommended() {
        return this.recommended;
    }

    /* renamed from: component2, reason: from getter */
    public final int getRequired() {
        return this.required;
    }

    @NotNull
    public final Version copy(int recommended, int required) {
        return new Version(recommended, required);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Version)) {
            return false;
        }
        Version version = (Version) other;
        return this.recommended == version.recommended && this.required == version.required;
    }

    public final int getRecommended() {
        return this.recommended;
    }

    public final int getRequired() {
        return this.required;
    }

    public int hashCode() {
        return (this.recommended * 31) + this.required;
    }

    @NotNull
    public String toString() {
        return "Version(recommended=" + this.recommended + ", required=" + this.required + ")";
    }

    public Version(int i11, int i12) {
        this.recommended = i11;
        this.required = i12;
    }
}
