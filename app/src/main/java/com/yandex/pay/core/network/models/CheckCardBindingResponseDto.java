package com.yandex.pay.core.network.models;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.Serializable;
import org.jetbrains.annotations.NotNull;
import qa0.InterfaceC20417b;
import sa0.InterfaceC21492f;
import ta0.InterfaceC21830d;
import ua0.AbstractC22159q2;
import ua0.C22180v2;

@Metadata(m57990d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u0000 *2\u00020\u0001:\u0002\u0013*BC\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u0013\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\"\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0013\u0010\u001d\u0012\u0004\b\u001f\u0010 \u001a\u0004\b\u001e\u0010\u0016R\"\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b!\u0010\u001d\u0012\u0004\b#\u0010 \u001a\u0004\b\"\u0010\u0016R\"\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b$\u0010\u001d\u0012\u0004\b&\u0010 \u001a\u0004\b%\u0010\u0016R\"\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b'\u0010\u001d\u0012\u0004\b)\u0010 \u001a\u0004\b(\u0010\u0016¨\u0006+"}, m57991d2 = {"Lcom/yandex/pay/core/network/models/CheckCardBindingResponseDto;", "", "", "seen0", "", "status", "cardId", "status3ds", "redirectUrl", "Lua0/q2;", "serializationConstructorMarker", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lua0/q2;)V", "self", "Lta0/d;", "output", "Lsa0/f;", "serialDesc", "", "a", "(Lcom/yandex/pay/core/network/models/CheckCardBindingResponseDto;Lta0/d;Lsa0/f;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getStatus", "getStatus$annotations", "()V", "b", "getCardId", "getCardId$annotations", "c", "getStatus3ds", "getStatus3ds$annotations", "d", "getRedirectUrl", "getRedirectUrl$annotations", "Companion", "core-network_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
@Serializable
/* loaded from: classes4.dex */
public final /* data */ class CheckCardBindingResponseDto {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String status;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String cardId;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final String status3ds;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String redirectUrl;

    @Metadata(m57990d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m57991d2 = {"Lcom/yandex/pay/core/network/models/CheckCardBindingResponseDto$Companion;", "", "<init>", "()V", "Lqa0/b;", "Lcom/yandex/pay/core/network/models/CheckCardBindingResponseDto;", "serializer", "()Lqa0/b;", "core-network_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
    public static final class Companion {
        public Companion() {
        }

        @NotNull
        public final InterfaceC20417b serializer() {
            return C13551a.f40262a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ CheckCardBindingResponseDto(int i11, String str, String str2, String str3, String str4, AbstractC22159q2 abstractC22159q2) {
        if ((i11 & 1) == 0) {
            this.status = null;
        } else {
            this.status = str;
        }
        if ((i11 & 2) == 0) {
            this.cardId = null;
        } else {
            this.cardId = str2;
        }
        if ((i11 & 4) == 0) {
            this.status3ds = null;
        } else {
            this.status3ds = str3;
        }
        if ((i11 & 8) == 0) {
            this.redirectUrl = null;
        } else {
            this.redirectUrl = str4;
        }
    }

    /* renamed from: a */
    public static final /* synthetic */ void m48102a(CheckCardBindingResponseDto self, InterfaceC21830d output, InterfaceC21492f serialDesc) {
        if (output.mo60133u(serialDesc, 0) || self.status != null) {
            output.mo60156D(serialDesc, 0, C22180v2.f65818a, self.status);
        }
        if (output.mo60133u(serialDesc, 1) || self.cardId != null) {
            output.mo60156D(serialDesc, 1, C22180v2.f65818a, self.cardId);
        }
        if (output.mo60133u(serialDesc, 2) || self.status3ds != null) {
            output.mo60156D(serialDesc, 2, C22180v2.f65818a, self.status3ds);
        }
        if (!output.mo60133u(serialDesc, 3) && self.redirectUrl == null) {
            return;
        }
        output.mo60156D(serialDesc, 3, C22180v2.f65818a, self.redirectUrl);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CheckCardBindingResponseDto)) {
            return false;
        }
        CheckCardBindingResponseDto checkCardBindingResponseDto = (CheckCardBindingResponseDto) other;
        return Intrinsics.areEqual(this.status, checkCardBindingResponseDto.status) && Intrinsics.areEqual(this.cardId, checkCardBindingResponseDto.cardId) && Intrinsics.areEqual(this.status3ds, checkCardBindingResponseDto.status3ds) && Intrinsics.areEqual(this.redirectUrl, checkCardBindingResponseDto.redirectUrl);
    }

    public int hashCode() {
        String str = this.status;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.cardId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.status3ds;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.redirectUrl;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        return "CheckCardBindingResponseDto(status=" + this.status + ", cardId=" + this.cardId + ", status3ds=" + this.status3ds + ", redirectUrl=" + this.redirectUrl + ")";
    }
}
