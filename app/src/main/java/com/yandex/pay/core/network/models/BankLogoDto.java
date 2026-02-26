package com.yandex.pay.core.network.models;

import com.yandex.pay.core.network.models.BankLogoItemDto;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.Serializable;
import org.jetbrains.annotations.NotNull;
import qa0.InterfaceC20417b;
import sa0.InterfaceC21492f;
import ta0.InterfaceC21830d;
import ua0.AbstractC22159q2;

@Metadata(m57990d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u0000 $2\u00020\u0001:\u0002\u0011$B/\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ'\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\"\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0011\u0010\u001c\u0012\u0004\b\u001f\u0010 \u001a\u0004\b\u001d\u0010\u001eR\"\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b!\u0010\u001c\u0012\u0004\b#\u0010 \u001a\u0004\b\"\u0010\u001e¨\u0006%"}, m57991d2 = {"Lcom/yandex/pay/core/network/models/BankLogoDto;", "", "", "seen0", "Lcom/yandex/pay/core/network/models/BankLogoItemDto;", "shortLogo", "circleLogo", "Lua0/q2;", "serializationConstructorMarker", "<init>", "(ILcom/yandex/pay/core/network/models/BankLogoItemDto;Lcom/yandex/pay/core/network/models/BankLogoItemDto;Lua0/q2;)V", "self", "Lta0/d;", "output", "Lsa0/f;", "serialDesc", "", "a", "(Lcom/yandex/pay/core/network/models/BankLogoDto;Lta0/d;Lsa0/f;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/yandex/pay/core/network/models/BankLogoItemDto;", "getShortLogo", "()Lcom/yandex/pay/core/network/models/BankLogoItemDto;", "getShortLogo$annotations", "()V", "b", "getCircleLogo", "getCircleLogo$annotations", "Companion", "core-network_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
@Serializable
/* loaded from: classes4.dex */
public final /* data */ class BankLogoDto {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final BankLogoItemDto shortLogo;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final BankLogoItemDto circleLogo;

    @Metadata(m57990d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m57991d2 = {"Lcom/yandex/pay/core/network/models/BankLogoDto$Companion;", "", "<init>", "()V", "Lqa0/b;", "Lcom/yandex/pay/core/network/models/BankLogoDto;", "serializer", "()Lqa0/b;", "core-network_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
    public static final class Companion {
        public Companion() {
        }

        @NotNull
        public final InterfaceC20417b serializer() {
            return C13540a.f40209a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ BankLogoDto(int i11, BankLogoItemDto bankLogoItemDto, BankLogoItemDto bankLogoItemDto2, AbstractC22159q2 abstractC22159q2) {
        if ((i11 & 1) == 0) {
            this.shortLogo = null;
        } else {
            this.shortLogo = bankLogoItemDto;
        }
        if ((i11 & 2) == 0) {
            this.circleLogo = null;
        } else {
            this.circleLogo = bankLogoItemDto2;
        }
    }

    /* renamed from: a */
    public static final /* synthetic */ void m48066a(BankLogoDto self, InterfaceC21830d output, InterfaceC21492f serialDesc) {
        if (output.mo60133u(serialDesc, 0) || self.shortLogo != null) {
            output.mo60156D(serialDesc, 0, BankLogoItemDto.C13541a.f40211a, self.shortLogo);
        }
        if (!output.mo60133u(serialDesc, 1) && self.circleLogo == null) {
            return;
        }
        output.mo60156D(serialDesc, 1, BankLogoItemDto.C13541a.f40211a, self.circleLogo);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BankLogoDto)) {
            return false;
        }
        BankLogoDto bankLogoDto = (BankLogoDto) other;
        return Intrinsics.areEqual(this.shortLogo, bankLogoDto.shortLogo) && Intrinsics.areEqual(this.circleLogo, bankLogoDto.circleLogo);
    }

    public int hashCode() {
        BankLogoItemDto bankLogoItemDto = this.shortLogo;
        int iHashCode = (bankLogoItemDto == null ? 0 : bankLogoItemDto.hashCode()) * 31;
        BankLogoItemDto bankLogoItemDto2 = this.circleLogo;
        return iHashCode + (bankLogoItemDto2 != null ? bankLogoItemDto2.hashCode() : 0);
    }

    public String toString() {
        return "BankLogoDto(shortLogo=" + this.shortLogo + ", circleLogo=" + this.circleLogo + ")";
    }
}
