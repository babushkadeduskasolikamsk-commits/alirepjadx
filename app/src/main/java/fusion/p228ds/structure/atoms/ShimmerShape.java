package fusion.p228ds.structure.atoms;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m57990d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, m57991d2 = {"Lfusion/ds/structure/atoms/ShimmerShape;", "", "value", "", "(Ljava/lang/String;IJ)V", "getValue", "()J", "Block", "Circle", "Parent", "ds-structure"}, m57992k = 1, m57993mv = {1, 9, 0}, m57995xi = 48)
/* loaded from: classes3.dex */
public final class ShimmerShape {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ShimmerShape[] $VALUES;
    public static final ShimmerShape Block = new ShimmerShape("Block", 0, 0);
    public static final ShimmerShape Circle = new ShimmerShape("Circle", 1, 1);
    public static final ShimmerShape Parent = new ShimmerShape("Parent", 2, 2);
    private final long value;

    private static final /* synthetic */ ShimmerShape[] $values() {
        return new ShimmerShape[]{Block, Circle, Parent};
    }

    static {
        ShimmerShape[] shimmerShapeArr$values = $values();
        $VALUES = shimmerShapeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(shimmerShapeArr$values);
    }

    private ShimmerShape(String str, int i11, long j11) {
        this.value = j11;
    }

    @NotNull
    public static EnumEntries<ShimmerShape> getEntries() {
        return $ENTRIES;
    }

    public static ShimmerShape valueOf(String str) {
        return (ShimmerShape) Enum.valueOf(ShimmerShape.class, str);
    }

    public static ShimmerShape[] values() {
        return (ShimmerShape[]) $VALUES.clone();
    }

    public final long getValue() {
        return this.value;
    }
}
