package com.yandex.pay.core.network.models.transaction;

import com.p125uc.webview.export.extension.UCCore;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

@Metadata(m57990d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0005\u0006\u0007B\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u0082\u0001\u0003\b\t\n¨\u0006\u000b"}, m57991d2 = {"Lcom/yandex/pay/core/network/models/transaction/TransactionErrorDto;", "", UCCore.EVENT_EXCEPTION, "<init>", "(Ljava/lang/Throwable;)V", "ErrorReasonCode", "ErrorNetworkConnection", "Other", "Lcom/yandex/pay/core/network/models/transaction/TransactionErrorDto$ErrorNetworkConnection;", "Lcom/yandex/pay/core/network/models/transaction/TransactionErrorDto$ErrorReasonCode;", "Lcom/yandex/pay/core/network/models/transaction/TransactionErrorDto$Other;", "core-network_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public abstract class TransactionErrorDto extends Throwable {

    @Metadata(m57990d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m57991d2 = {"Lcom/yandex/pay/core/network/models/transaction/TransactionErrorDto$ErrorNetworkConnection;", "Lcom/yandex/pay/core/network/models/transaction/TransactionErrorDto;", UCCore.EVENT_EXCEPTION, "", "<init>", "(Ljava/lang/Throwable;)V", "getException", "()Ljava/lang/Throwable;", "core-network_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
    public static final class ErrorNetworkConnection extends TransactionErrorDto {

        @NotNull
        private final Throwable exception;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ErrorNetworkConnection(@NotNull Throwable exception) {
            super(exception, null);
            Intrinsics.checkNotNullParameter(exception, "exception");
            this.exception = exception;
        }

        @NotNull
        public final Throwable getException() {
            return this.exception;
        }
    }

    @Metadata(m57990d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001:\u0001\fB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, m57991d2 = {"Lcom/yandex/pay/core/network/models/transaction/TransactionErrorDto$ErrorReasonCode;", "Lcom/yandex/pay/core/network/models/transaction/TransactionErrorDto;", UCCore.EVENT_EXCEPTION, "", "reasonCode", "Lcom/yandex/pay/core/network/models/transaction/TransactionErrorDto$ErrorReasonCode$Code;", "<init>", "(Ljava/lang/Throwable;Lcom/yandex/pay/core/network/models/transaction/TransactionErrorDto$ErrorReasonCode$Code;)V", "getException", "()Ljava/lang/Throwable;", "getReasonCode", "()Lcom/yandex/pay/core/network/models/transaction/TransactionErrorDto$ErrorReasonCode$Code;", "Code", "core-network_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
    public static final class ErrorReasonCode extends TransactionErrorDto {

        @NotNull
        private final Throwable exception;

        @NotNull
        private final Code reasonCode;

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        @Metadata(m57990d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0018\b\u0086\u0081\u0002\u0018\u0000 \u00072\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0006j\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019¨\u0006\u001a"}, m57991d2 = {"Lcom/yandex/pay/core/network/models/transaction/TransactionErrorDto$ErrorReasonCode$Code;", "", "", "reasonCodeText", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "Companion", "a", "ORDER_EXPIRED_ERROR", "ORDER_TTL_REACHED", "ORDER_NOT_FOUND_ERROR", Code.STATUS_REFUNDED, Code.STATUS_PARTIALLY_REFUNDED, "NOT_ENOUGH_FUNDS", "CARD_LIMIT_EXCEEDED", "CARD_EXPIRED", "CARD_OPERATION_NOT_AVAILABLE", "TRANSACTION_ACQUIRING_ERROR", "INVALID_CONFIRMATION_CODE", "AUTHORIZATION_REJECT", "THREEDS_ERROR", "PAYMENT_TIMEOUT", "PROCESSING_TIMEOUT", "INVALID_AMOUNT", "RECEIPT_ERROR", "core-network_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
        @SourceDebugExtension({"SMAP\nTransactionStateDto.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TransactionStateDto.kt\ncom/yandex/pay/core/network/models/transaction/TransactionErrorDto$ErrorReasonCode$Code\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,80:1\n1216#2,2:81\n1246#2,4:83\n*S KotlinDebug\n*F\n+ 1 TransactionStateDto.kt\ncom/yandex/pay/core/network/models/transaction/TransactionErrorDto$ErrorReasonCode$Code\n*L\n57#1:81,2\n57#1:83,4\n*E\n"})
        public static final class Code {
            private static final /* synthetic */ EnumEntries $ENTRIES;
            private static final /* synthetic */ Code[] $VALUES;

            @NotNull
            private static final Map<String, Code> reasonCodeMap;

            @NotNull
            private final String reasonCodeText;
            public static final Code ORDER_EXPIRED_ERROR = new Code("ORDER_EXPIRED_ERROR", 0, "ORDER_EXPIRED_ERROR");
            public static final Code ORDER_TTL_REACHED = new Code("ORDER_TTL_REACHED", 1, "ORDER_TTL_REACHED");
            public static final Code ORDER_NOT_FOUND_ERROR = new Code("ORDER_NOT_FOUND_ERROR", 2, "ORDER_NOT_FOUND_ERROR");

            @NotNull
            private static final String STATUS_REFUNDED = "REFUNDED";
            public static final Code REFUNDED = new Code(STATUS_REFUNDED, 3, STATUS_REFUNDED);

            @NotNull
            private static final String STATUS_PARTIALLY_REFUNDED = "PARTIALLY_REFUNDED";
            public static final Code PARTIALLY_REFUNDED = new Code(STATUS_PARTIALLY_REFUNDED, 4, STATUS_PARTIALLY_REFUNDED);
            public static final Code NOT_ENOUGH_FUNDS = new Code("NOT_ENOUGH_FUNDS", 5, "NOT_ENOUGH_FUNDS");
            public static final Code CARD_LIMIT_EXCEEDED = new Code("CARD_LIMIT_EXCEEDED", 6, "CARD_LIMIT_EXCEEDED");
            public static final Code CARD_EXPIRED = new Code("CARD_EXPIRED", 7, "CARD_EXPIRED");
            public static final Code CARD_OPERATION_NOT_AVAILABLE = new Code("CARD_OPERATION_NOT_AVAILABLE", 8, "CARD_OPERATION_NOT_AVAILABLE");
            public static final Code TRANSACTION_ACQUIRING_ERROR = new Code("TRANSACTION_ACQUIRING_ERROR", 9, "TRANSACTION_ACQUIRING_ERROR");
            public static final Code INVALID_CONFIRMATION_CODE = new Code("INVALID_CONFIRMATION_CODE", 10, "INVALID_CONFIRMATION_CODE");
            public static final Code AUTHORIZATION_REJECT = new Code("AUTHORIZATION_REJECT", 11, "AUTHORIZATION_REJECT");
            public static final Code THREEDS_ERROR = new Code("THREEDS_ERROR", 12, "THREEDS_ERROR");
            public static final Code PAYMENT_TIMEOUT = new Code("PAYMENT_TIMEOUT", 13, "PAYMENT_TIMEOUT");
            public static final Code PROCESSING_TIMEOUT = new Code("PROCESSING_TIMEOUT", 14, "PROCESSING_TIMEOUT");
            public static final Code INVALID_AMOUNT = new Code("INVALID_AMOUNT", 15, "INVALID_AMOUNT");
            public static final Code RECEIPT_ERROR = new Code("RECEIPT_ERROR", 16, "RECEIPT_ERROR");

            private static final /* synthetic */ Code[] $values() {
                return new Code[]{ORDER_EXPIRED_ERROR, ORDER_TTL_REACHED, ORDER_NOT_FOUND_ERROR, REFUNDED, PARTIALLY_REFUNDED, NOT_ENOUGH_FUNDS, CARD_LIMIT_EXCEEDED, CARD_EXPIRED, CARD_OPERATION_NOT_AVAILABLE, TRANSACTION_ACQUIRING_ERROR, INVALID_CONFIRMATION_CODE, AUTHORIZATION_REJECT, THREEDS_ERROR, PAYMENT_TIMEOUT, PROCESSING_TIMEOUT, INVALID_AMOUNT, RECEIPT_ERROR};
            }

            static {
                Code[] codeArr$values = $values();
                $VALUES = codeArr$values;
                $ENTRIES = EnumEntriesKt.enumEntries(codeArr$values);
                INSTANCE = new Companion(null);
                EnumEntries<Code> entries = getEntries();
                LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(entries, 10)), 16));
                for (Code code : entries) {
                    linkedHashMap.put(code.reasonCodeText, code);
                }
                reasonCodeMap = linkedHashMap;
            }

            private Code(String str, int i11, String str2) {
                this.reasonCodeText = str2;
            }

            @NotNull
            public static EnumEntries<Code> getEntries() {
                return $ENTRIES;
            }

            public static Code valueOf(String str) {
                return (Code) Enum.valueOf(Code.class, str);
            }

            public static Code[] values() {
                return (Code[]) $VALUES.clone();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ErrorReasonCode(@NotNull Throwable exception, @NotNull Code reasonCode) {
            super(exception, null);
            Intrinsics.checkNotNullParameter(exception, "exception");
            Intrinsics.checkNotNullParameter(reasonCode, "reasonCode");
            this.exception = exception;
            this.reasonCode = reasonCode;
        }

        @NotNull
        public final Throwable getException() {
            return this.exception;
        }

        @NotNull
        public final Code getReasonCode() {
            return this.reasonCode;
        }
    }

    @Metadata(m57990d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m57991d2 = {"Lcom/yandex/pay/core/network/models/transaction/TransactionErrorDto$Other;", "Lcom/yandex/pay/core/network/models/transaction/TransactionErrorDto;", UCCore.EVENT_EXCEPTION, "", "<init>", "(Ljava/lang/Throwable;)V", "getException", "()Ljava/lang/Throwable;", "core-network_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
    public static final class Other extends TransactionErrorDto {

        @NotNull
        private final Throwable exception;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Other(@NotNull Throwable exception) {
            super(exception, null);
            Intrinsics.checkNotNullParameter(exception, "exception");
            this.exception = exception;
        }

        @NotNull
        public final Throwable getException() {
            return this.exception;
        }
    }

    public /* synthetic */ TransactionErrorDto(Throwable th2, DefaultConstructorMarker defaultConstructorMarker) {
        this(th2);
    }

    private TransactionErrorDto(Throwable th2) {
        super(th2.getMessage(), th2.getCause());
    }
}
