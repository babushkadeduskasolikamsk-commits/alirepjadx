package kotlinx.serialization.protobuf.internal;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m57990d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m57991d2 = {"kotlinx/serialization/protobuf/internal/ProtobufTaggedEncoder$NullableMode", "", "Lkotlinx/serialization/protobuf/internal/ProtobufTaggedEncoder$NullableMode;", "<init>", "(Ljava/lang/String;I)V", "ACCEPTABLE", "OPTIONAL", "COLLECTION", "NOT_NULL", "kotlinx-serialization-protobuf"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
/* loaded from: classes6.dex */
final class ProtobufTaggedEncoder$NullableMode {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ProtobufTaggedEncoder$NullableMode[] $VALUES;
    public static final ProtobufTaggedEncoder$NullableMode ACCEPTABLE = new ProtobufTaggedEncoder$NullableMode("ACCEPTABLE", 0);
    public static final ProtobufTaggedEncoder$NullableMode OPTIONAL = new ProtobufTaggedEncoder$NullableMode("OPTIONAL", 1);
    public static final ProtobufTaggedEncoder$NullableMode COLLECTION = new ProtobufTaggedEncoder$NullableMode("COLLECTION", 2);
    public static final ProtobufTaggedEncoder$NullableMode NOT_NULL = new ProtobufTaggedEncoder$NullableMode("NOT_NULL", 3);

    private static final /* synthetic */ ProtobufTaggedEncoder$NullableMode[] $values() {
        return new ProtobufTaggedEncoder$NullableMode[]{ACCEPTABLE, OPTIONAL, COLLECTION, NOT_NULL};
    }

    static {
        ProtobufTaggedEncoder$NullableMode[] protobufTaggedEncoder$NullableModeArr$values = $values();
        $VALUES = protobufTaggedEncoder$NullableModeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(protobufTaggedEncoder$NullableModeArr$values);
    }

    private ProtobufTaggedEncoder$NullableMode(String str, int i11) {
    }

    @NotNull
    public static EnumEntries<ProtobufTaggedEncoder$NullableMode> getEntries() {
        return $ENTRIES;
    }

    public static ProtobufTaggedEncoder$NullableMode valueOf(String str) {
        return (ProtobufTaggedEncoder$NullableMode) Enum.valueOf(ProtobufTaggedEncoder$NullableMode.class, str);
    }

    public static ProtobufTaggedEncoder$NullableMode[] values() {
        return (ProtobufTaggedEncoder$NullableMode[]) $VALUES.clone();
    }
}
