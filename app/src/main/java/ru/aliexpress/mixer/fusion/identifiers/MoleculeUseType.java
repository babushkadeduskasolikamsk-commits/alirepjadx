package ru.aliexpress.mixer.fusion.identifiers;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m57990d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, m57991d2 = {"Lru/aliexpress/mixer/fusion/identifiers/MoleculeUseType;", "", "", "type", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "getType", "()Ljava/lang/String;", "Companion", "a", "Standalone", "Inline", "Template", "mixer-identifiers_release"}, m57992k = 1, m57993mv = {1, 9, 0}, m57995xi = 48)
/* loaded from: classes6.dex */
public final class MoleculeUseType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ MoleculeUseType[] $VALUES;

    @NotNull
    public static final String HEADER = "Use-Type";

    @NotNull
    public static final String TARGET_FUSION = "1.72.0";

    @NotNull
    private final String type;
    public static final MoleculeUseType Standalone = new MoleculeUseType("Standalone", 0, "standalone");
    public static final MoleculeUseType Inline = new MoleculeUseType("Inline", 1, "inline");
    public static final MoleculeUseType Template = new MoleculeUseType("Template", 2, "template");

    private static final /* synthetic */ MoleculeUseType[] $values() {
        return new MoleculeUseType[]{Standalone, Inline, Template};
    }

    static {
        MoleculeUseType[] moleculeUseTypeArr$values = $values();
        $VALUES = moleculeUseTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(moleculeUseTypeArr$values);
        INSTANCE = new Companion(null);
    }

    private MoleculeUseType(String str, int i11, String str2) {
        this.type = str2;
    }

    @NotNull
    public static EnumEntries<MoleculeUseType> getEntries() {
        return $ENTRIES;
    }

    public static MoleculeUseType valueOf(String str) {
        return (MoleculeUseType) Enum.valueOf(MoleculeUseType.class, str);
    }

    public static MoleculeUseType[] values() {
        return (MoleculeUseType[]) $VALUES.clone();
    }

    @NotNull
    public final String getType() {
        return this.type;
    }
}
