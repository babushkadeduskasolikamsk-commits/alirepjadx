package com.yandex.pay.core.network.models;

import com.yandex.pay.core.network.models.AvatarDto;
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
import ua0.C22109g2;
import ua0.C22116i;
import ua0.C22180v2;
import ua0.InterfaceC22137m0;

@Metadata(m57990d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u001c\b\u0087\b\u0018\u0000 /2\u00020\u0001:\u0002\u0015/BC\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001c\u001a\u00020\t2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0015\u0010\u001e\u0012\u0004\b \u0010!\u001a\u0004\b\u001f\u0010\u0018R \u0010\u0006\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\"\u0010\u001e\u0012\u0004\b$\u0010!\u001a\u0004\b#\u0010\u0018R\"\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b%\u0010&\u0012\u0004\b)\u0010!\u001a\u0004\b'\u0010(R\"\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b*\u0010+\u0012\u0004\b.\u0010!\u001a\u0004\b,\u0010-¨\u00060"}, m57991d2 = {"Lcom/yandex/pay/core/network/models/UserInfoDto;", "", "", "seen0", "", "name", "uid", "Lcom/yandex/pay/core/network/models/AvatarDto;", "avatar", "", "hasPhone", "Lua0/q2;", "serializationConstructorMarker", "<init>", "(ILjava/lang/String;Ljava/lang/String;Lcom/yandex/pay/core/network/models/AvatarDto;Ljava/lang/Boolean;Lua0/q2;)V", "self", "Lta0/d;", "output", "Lsa0/f;", "serialDesc", "", "a", "(Lcom/yandex/pay/core/network/models/UserInfoDto;Lta0/d;Lsa0/f;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getName", "getName$annotations", "()V", "b", "getUid", "getUid$annotations", "c", "Lcom/yandex/pay/core/network/models/AvatarDto;", "getAvatar", "()Lcom/yandex/pay/core/network/models/AvatarDto;", "getAvatar$annotations", "d", "Ljava/lang/Boolean;", "getHasPhone", "()Ljava/lang/Boolean;", "getHasPhone$annotations", "Companion", "core-network_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
@Serializable
/* loaded from: classes4.dex */
public final /* data */ class UserInfoDto {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String name;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String uid;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final AvatarDto avatar;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final Boolean hasPhone;

    @Metadata(m57990d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m57991d2 = {"Lcom/yandex/pay/core/network/models/UserInfoDto$Companion;", "", "<init>", "()V", "Lqa0/b;", "Lcom/yandex/pay/core/network/models/UserInfoDto;", "serializer", "()Lqa0/b;", "core-network_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
    public static final class Companion {
        public Companion() {
        }

        @NotNull
        public final InterfaceC20417b serializer() {
            return C13604a.f40501a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* renamed from: com.yandex.pay.core.network.models.UserInfoDto$a */
    public /* synthetic */ class C13604a implements InterfaceC22137m0 {

        /* renamed from: a */
        public static final C13604a f40501a;

        @NotNull
        private static final InterfaceC21492f descriptor;

        static {
            C13604a c13604a = new C13604a();
            f40501a = c13604a;
            C22109g2 c22109g2 = new C22109g2("com.yandex.pay.core.network.models.UserInfoDto", c13604a, 4);
            c22109g2.m70506o("name", false);
            c22109g2.m70506o("uid", false);
            c22109g2.m70506o("avatar", true);
            c22109g2.m70506o("has_phone", true);
            descriptor = c22109g2;
        }

        @Override // qa0.InterfaceC20416a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final UserInfoDto deserialize(InterfaceC21831e decoder) {
            int i11;
            String str;
            String str2;
            AvatarDto avatarDto;
            Boolean bool;
            Intrinsics.checkNotNullParameter(decoder, "decoder");
            InterfaceC21492f interfaceC21492f = descriptor;
            InterfaceC21829c interfaceC21829cMo60071b = decoder.mo60071b(interfaceC21492f);
            String strMo60357D = null;
            if (interfaceC21829cMo60071b.mo60364n()) {
                String strMo60357D2 = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 0);
                String strMo60357D3 = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 1);
                AvatarDto avatarDto2 = (AvatarDto) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 2, AvatarDto.C13539a.f40206a, null);
                str = strMo60357D2;
                bool = (Boolean) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 3, C22116i.f65724a, null);
                avatarDto = avatarDto2;
                str2 = strMo60357D3;
                i11 = 15;
            } else {
                String strMo60357D4 = null;
                AvatarDto avatarDto3 = null;
                Boolean bool2 = null;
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
                        strMo60357D4 = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 1);
                        i12 |= 2;
                    } else if (iMo60093w == 2) {
                        avatarDto3 = (AvatarDto) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 2, AvatarDto.C13539a.f40206a, avatarDto3);
                        i12 |= 4;
                    } else {
                        if (iMo60093w != 3) {
                            throw new UnknownFieldException(iMo60093w);
                        }
                        bool2 = (Boolean) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 3, C22116i.f65724a, bool2);
                        i12 |= 8;
                    }
                }
                i11 = i12;
                str = strMo60357D;
                str2 = strMo60357D4;
                avatarDto = avatarDto3;
                bool = bool2;
            }
            interfaceC21829cMo60071b.mo60072c(interfaceC21492f);
            return new UserInfoDto(i11, str, str2, avatarDto, bool, null);
        }

        @Override // qa0.InterfaceC20427l
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final void serialize(InterfaceC21832f encoder, UserInfoDto value) {
            Intrinsics.checkNotNullParameter(encoder, "encoder");
            Intrinsics.checkNotNullParameter(value, "value");
            InterfaceC21492f interfaceC21492f = descriptor;
            InterfaceC21830d interfaceC21830dMo60114b = encoder.mo60114b(interfaceC21492f);
            UserInfoDto.m48286a(value, interfaceC21830dMo60114b, interfaceC21492f);
            interfaceC21830dMo60114b.mo60221c(interfaceC21492f);
        }

        @Override // ua0.InterfaceC22137m0
        public final InterfaceC20417b[] childSerializers() {
            InterfaceC20417b interfaceC20417bM66310u = AbstractC20722a.m66310u(AvatarDto.C13539a.f40206a);
            InterfaceC20417b interfaceC20417bM66310u2 = AbstractC20722a.m66310u(C22116i.f65724a);
            C22180v2 c22180v2 = C22180v2.f65818a;
            return new InterfaceC20417b[]{c22180v2, c22180v2, interfaceC20417bM66310u, interfaceC20417bM66310u2};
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

    public /* synthetic */ UserInfoDto(int i11, String str, String str2, AvatarDto avatarDto, Boolean bool, AbstractC22159q2 abstractC22159q2) {
        if (3 != (i11 & 3)) {
            AbstractC22084b2.m70440a(i11, 3, C13604a.f40501a.getDescriptor());
        }
        this.name = str;
        this.uid = str2;
        if ((i11 & 4) == 0) {
            this.avatar = null;
        } else {
            this.avatar = avatarDto;
        }
        if ((i11 & 8) == 0) {
            this.hasPhone = Boolean.FALSE;
        } else {
            this.hasPhone = bool;
        }
    }

    /* renamed from: a */
    public static final /* synthetic */ void m48286a(UserInfoDto self, InterfaceC21830d output, InterfaceC21492f serialDesc) {
        output.mo69759s(serialDesc, 0, self.name);
        output.mo69759s(serialDesc, 1, self.uid);
        if (output.mo60133u(serialDesc, 2) || self.avatar != null) {
            output.mo60156D(serialDesc, 2, AvatarDto.C13539a.f40206a, self.avatar);
        }
        if (!output.mo60133u(serialDesc, 3) && Intrinsics.areEqual(self.hasPhone, Boolean.FALSE)) {
            return;
        }
        output.mo60156D(serialDesc, 3, C22116i.f65724a, self.hasPhone);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserInfoDto)) {
            return false;
        }
        UserInfoDto userInfoDto = (UserInfoDto) other;
        return Intrinsics.areEqual(this.name, userInfoDto.name) && Intrinsics.areEqual(this.uid, userInfoDto.uid) && Intrinsics.areEqual(this.avatar, userInfoDto.avatar) && Intrinsics.areEqual(this.hasPhone, userInfoDto.hasPhone);
    }

    public int hashCode() {
        int iHashCode = ((this.name.hashCode() * 31) + this.uid.hashCode()) * 31;
        AvatarDto avatarDto = this.avatar;
        int iHashCode2 = (iHashCode + (avatarDto == null ? 0 : avatarDto.hashCode())) * 31;
        Boolean bool = this.hasPhone;
        return iHashCode2 + (bool != null ? bool.hashCode() : 0);
    }

    public String toString() {
        return "UserInfoDto(name=" + this.name + ", uid=" + this.uid + ", avatar=" + this.avatar + ", hasPhone=" + this.hasPhone + ")";
    }
}
