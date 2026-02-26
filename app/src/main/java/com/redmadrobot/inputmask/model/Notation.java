package com.redmadrobot.inputmask.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\f\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0007HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\r¨\u0006\u0017"}, m57991d2 = {"Lcom/redmadrobot/inputmask/model/Notation;", "", "character", "", "characterSet", "", "isOptional", "", "(CLjava/lang/String;Z)V", "getCharacter", "()C", "getCharacterSet", "()Ljava/lang/String;", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "input-mask-android_release"}, m57992k = 1, m57993mv = {1, 5, 1}, m57995xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class Notation {
    private final char character;

    @NotNull
    private final String characterSet;
    private final boolean isOptional;

    public Notation(char c11, @NotNull String characterSet, boolean z11) {
        Intrinsics.checkNotNullParameter(characterSet, "characterSet");
        this.character = c11;
        this.characterSet = characterSet;
        this.isOptional = z11;
    }

    public static /* synthetic */ Notation copy$default(Notation notation, char c11, String str, boolean z11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            c11 = notation.character;
        }
        if ((i11 & 2) != 0) {
            str = notation.characterSet;
        }
        if ((i11 & 4) != 0) {
            z11 = notation.isOptional;
        }
        return notation.copy(c11, str, z11);
    }

    /* renamed from: component1, reason: from getter */
    public final char getCharacter() {
        return this.character;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getCharacterSet() {
        return this.characterSet;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getIsOptional() {
        return this.isOptional;
    }

    @NotNull
    public final Notation copy(char character, @NotNull String characterSet, boolean isOptional) {
        Intrinsics.checkNotNullParameter(characterSet, "characterSet");
        return new Notation(character, characterSet, isOptional);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Notation)) {
            return false;
        }
        Notation notation = (Notation) other;
        return this.character == notation.character && Intrinsics.areEqual(this.characterSet, notation.characterSet) && this.isOptional == notation.isOptional;
    }

    public final char getCharacter() {
        return this.character;
    }

    @NotNull
    public final String getCharacterSet() {
        return this.characterSet;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int iHashCode = ((this.character * 31) + this.characterSet.hashCode()) * 31;
        boolean z11 = this.isOptional;
        int i11 = z11;
        if (z11 != 0) {
            i11 = 1;
        }
        return iHashCode + i11;
    }

    public final boolean isOptional() {
        return this.isOptional;
    }

    @NotNull
    public String toString() {
        return "Notation(character=" + this.character + ", characterSet=" + this.characterSet + ", isOptional=" + this.isOptional + ')';
    }
}
