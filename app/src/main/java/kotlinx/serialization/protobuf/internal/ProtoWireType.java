package kotlinx.serialization.protobuf.internal;

import java.util.Iterator;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m57990d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\r\b\u0080\u0081\u0002\u0018\u0000 \u000f2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0010B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\f\u001a\u0004\b\r\u0010\u000ej\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015¨\u0006\u0016"}, m57991d2 = {"Lkotlinx/serialization/protobuf/internal/ProtoWireType;", "", "", "typeId", "<init>", "(Ljava/lang/String;II)V", "tag", "wireIntWithTag", "(I)I", "", "toString", "()Ljava/lang/String;", "I", "getTypeId", "()I", "Companion", "a", "INVALID", "VARINT", "i64", "SIZE_DELIMITED", "i32", "kotlinx-serialization-protobuf"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
/* loaded from: classes6.dex */
public final class ProtoWireType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ProtoWireType[] $VALUES;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;
    private final int typeId;
    public static final ProtoWireType INVALID = new ProtoWireType("INVALID", 0, -1);
    public static final ProtoWireType VARINT = new ProtoWireType("VARINT", 1, 0);
    public static final ProtoWireType i64 = new ProtoWireType("i64", 2, 1);
    public static final ProtoWireType SIZE_DELIMITED = new ProtoWireType("SIZE_DELIMITED", 3, 2);
    public static final ProtoWireType i32 = new ProtoWireType("i32", 4, 5);

    /* renamed from: kotlinx.serialization.protobuf.internal.ProtoWireType$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final ProtoWireType m60272a(int i11) {
            ProtoWireType next;
            Iterator<ProtoWireType> it = ProtoWireType.getEntries().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (next.getTypeId() == i11) {
                    break;
                }
            }
            ProtoWireType protoWireType = next;
            return protoWireType == null ? ProtoWireType.INVALID : protoWireType;
        }

        public Companion() {
        }
    }

    private static final /* synthetic */ ProtoWireType[] $values() {
        return new ProtoWireType[]{INVALID, VARINT, i64, SIZE_DELIMITED, i32};
    }

    static {
        ProtoWireType[] protoWireTypeArr$values = $values();
        $VALUES = protoWireTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(protoWireTypeArr$values);
        INSTANCE = new Companion(null);
    }

    private ProtoWireType(String str, int i11, int i12) {
        this.typeId = i12;
    }

    @NotNull
    public static EnumEntries<ProtoWireType> getEntries() {
        return $ENTRIES;
    }

    public static ProtoWireType valueOf(String str) {
        return (ProtoWireType) Enum.valueOf(ProtoWireType.class, str);
    }

    public static ProtoWireType[] values() {
        return (ProtoWireType[]) $VALUES.clone();
    }

    public final int getTypeId() {
        return this.typeId;
    }

    @Override // java.lang.Enum
    @NotNull
    public String toString() {
        return name() + '(' + this.typeId + ')';
    }

    public final int wireIntWithTag(int tag) {
        return (tag << 3) | this.typeId;
    }
}
