package com.redmadrobot.inputmask.model.state;

import com.aliexpress.aer.webview.data.pojo.AerWebViewHeaders;
import com.redmadrobot.inputmask.model.Next;
import com.redmadrobot.inputmask.model.State;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\f\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0015B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0019\b\u0016\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0001\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\u0012\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\b\u0010\u0012\u001a\u00020\u0001H\u0016J\b\u0010\u0013\u001a\u00020\u0014H\u0016R\u0011\u0010\b\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\b\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, m57991d2 = {"Lcom/redmadrobot/inputmask/model/state/ValueState;", "Lcom/redmadrobot/inputmask/model/State;", "inheritedType", "Lcom/redmadrobot/inputmask/model/state/ValueState$StateType;", "(Lcom/redmadrobot/inputmask/model/state/ValueState$StateType;)V", "child", "type", "(Lcom/redmadrobot/inputmask/model/State;Lcom/redmadrobot/inputmask/model/state/ValueState$StateType;)V", "isElliptical", "", "()Z", "getType", "()Lcom/redmadrobot/inputmask/model/state/ValueState$StateType;", AerWebViewHeaders.HEADER_KEY_ACCEPT, "Lcom/redmadrobot/inputmask/model/Next;", "character", "", "accepts", "nextState", "toString", "", "StateType", "input-mask-android_release"}, m57992k = 1, m57993mv = {1, 5, 1}, m57995xi = 48)
/* loaded from: classes5.dex */
public final class ValueState extends State {

    @NotNull
    private final StateType type;

    @Metadata(m57990d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0005\u0003\u0004\u0005\u0006\u0007B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0005\b\t\n\u000b\f¨\u0006\r"}, m57991d2 = {"Lcom/redmadrobot/inputmask/model/state/ValueState$StateType;", "", "()V", "AlphaNumeric", "Custom", "Ellipsis", "Literal", "Numeric", "Lcom/redmadrobot/inputmask/model/state/ValueState$StateType$Numeric;", "Lcom/redmadrobot/inputmask/model/state/ValueState$StateType$Literal;", "Lcom/redmadrobot/inputmask/model/state/ValueState$StateType$AlphaNumeric;", "Lcom/redmadrobot/inputmask/model/state/ValueState$StateType$Ellipsis;", "Lcom/redmadrobot/inputmask/model/state/ValueState$StateType$Custom;", "input-mask-android_release"}, m57992k = 1, m57993mv = {1, 5, 1}, m57995xi = 48)
    public static abstract class StateType {

        @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, m57991d2 = {"Lcom/redmadrobot/inputmask/model/state/ValueState$StateType$AlphaNumeric;", "Lcom/redmadrobot/inputmask/model/state/ValueState$StateType;", "()V", "input-mask-android_release"}, m57992k = 1, m57993mv = {1, 5, 1}, m57995xi = 48)
        public static final class AlphaNumeric extends StateType {
            public AlphaNumeric() {
                super(null);
            }
        }

        @Metadata(m57990d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\f\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, m57991d2 = {"Lcom/redmadrobot/inputmask/model/state/ValueState$StateType$Custom;", "Lcom/redmadrobot/inputmask/model/state/ValueState$StateType;", "character", "", "characterSet", "", "(CLjava/lang/String;)V", "getCharacter", "()C", "getCharacterSet", "()Ljava/lang/String;", "input-mask-android_release"}, m57992k = 1, m57993mv = {1, 5, 1}, m57995xi = 48)
        public static final class Custom extends StateType {
            private final char character;

            @NotNull
            private final String characterSet;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Custom(char c11, @NotNull String characterSet) {
                super(null);
                Intrinsics.checkNotNullParameter(characterSet, "characterSet");
                this.character = c11;
                this.characterSet = characterSet;
            }

            public final char getCharacter() {
                return this.character;
            }

            @NotNull
            public final String getCharacterSet() {
                return this.characterSet;
            }
        }

        @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0002\u0010\u0003R\u0011\u0010\u0002\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m57991d2 = {"Lcom/redmadrobot/inputmask/model/state/ValueState$StateType$Ellipsis;", "Lcom/redmadrobot/inputmask/model/state/ValueState$StateType;", "inheritedType", "(Lcom/redmadrobot/inputmask/model/state/ValueState$StateType;)V", "getInheritedType", "()Lcom/redmadrobot/inputmask/model/state/ValueState$StateType;", "input-mask-android_release"}, m57992k = 1, m57993mv = {1, 5, 1}, m57995xi = 48)
        public static final class Ellipsis extends StateType {

            @NotNull
            private final StateType inheritedType;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Ellipsis(@NotNull StateType inheritedType) {
                super(null);
                Intrinsics.checkNotNullParameter(inheritedType, "inheritedType");
                this.inheritedType = inheritedType;
            }

            @NotNull
            public final StateType getInheritedType() {
                return this.inheritedType;
            }
        }

        @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, m57991d2 = {"Lcom/redmadrobot/inputmask/model/state/ValueState$StateType$Literal;", "Lcom/redmadrobot/inputmask/model/state/ValueState$StateType;", "()V", "input-mask-android_release"}, m57992k = 1, m57993mv = {1, 5, 1}, m57995xi = 48)
        public static final class Literal extends StateType {
            public Literal() {
                super(null);
            }
        }

        @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, m57991d2 = {"Lcom/redmadrobot/inputmask/model/state/ValueState$StateType$Numeric;", "Lcom/redmadrobot/inputmask/model/state/ValueState$StateType;", "()V", "input-mask-android_release"}, m57992k = 1, m57993mv = {1, 5, 1}, m57995xi = 48)
        public static final class Numeric extends StateType {
            public Numeric() {
                super(null);
            }
        }

        public /* synthetic */ StateType(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private StateType() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ValueState(@NotNull StateType inheritedType) {
        super(null);
        Intrinsics.checkNotNullParameter(inheritedType, "inheritedType");
        this.type = new StateType.Ellipsis(inheritedType);
    }

    private final boolean accepts(char character) {
        StateType stateType = this.type;
        if (stateType instanceof StateType.Numeric) {
            return Character.isDigit(character);
        }
        if (stateType instanceof StateType.Literal) {
            return Character.isLetter(character);
        }
        if (stateType instanceof StateType.AlphaNumeric) {
            return Character.isLetterOrDigit(character);
        }
        if (!(stateType instanceof StateType.Ellipsis)) {
            if (stateType instanceof StateType.Custom) {
                return StringsKt.contains$default((CharSequence) ((StateType.Custom) stateType).getCharacterSet(), character, false, 2, (Object) null);
            }
            throw new NoWhenBranchMatchedException();
        }
        StateType inheritedType = ((StateType.Ellipsis) stateType).getInheritedType();
        if (inheritedType instanceof StateType.Numeric) {
            return Character.isDigit(character);
        }
        if (inheritedType instanceof StateType.Literal) {
            return Character.isLetter(character);
        }
        if (inheritedType instanceof StateType.AlphaNumeric) {
            return Character.isLetterOrDigit(character);
        }
        if (inheritedType instanceof StateType.Custom) {
            return StringsKt.contains$default((CharSequence) ((StateType.Custom) ((StateType.Ellipsis) this.type).getInheritedType()).getCharacterSet(), character, false, 2, (Object) null);
        }
        return false;
    }

    @Override // com.redmadrobot.inputmask.model.State
    @Nullable
    public Next accept(char character) {
        if (accepts(character)) {
            return new Next(nextState(), Character.valueOf(character), true, Character.valueOf(character));
        }
        return null;
    }

    @NotNull
    public final StateType getType() {
        return this.type;
    }

    public final boolean isElliptical() {
        return this.type instanceof StateType.Ellipsis;
    }

    @Override // com.redmadrobot.inputmask.model.State
    @NotNull
    public State nextState() {
        return this.type instanceof StateType.Ellipsis ? this : super.nextState();
    }

    @Override // com.redmadrobot.inputmask.model.State
    @NotNull
    public String toString() {
        StateType stateType = this.type;
        if (stateType instanceof StateType.Literal) {
            return Intrinsics.stringPlus("[A] -> ", getChild() != null ? getChild().toString() : "null");
        }
        if (stateType instanceof StateType.Numeric) {
            return Intrinsics.stringPlus("[0] -> ", getChild() != null ? getChild().toString() : "null");
        }
        if (stateType instanceof StateType.AlphaNumeric) {
            return Intrinsics.stringPlus("[_] -> ", getChild() != null ? getChild().toString() : "null");
        }
        if (stateType instanceof StateType.Ellipsis) {
            return Intrinsics.stringPlus("[…] -> ", getChild() != null ? getChild().toString() : "null");
        }
        if (!(stateType instanceof StateType.Custom)) {
            throw new NoWhenBranchMatchedException();
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append('[');
        sb2.append(((StateType.Custom) this.type).getCharacter());
        sb2.append("] -> ");
        sb2.append(getChild() != null ? getChild().toString() : "null");
        return sb2.toString();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ValueState(@Nullable State state, @NotNull StateType type) {
        super(state);
        Intrinsics.checkNotNullParameter(type, "type");
        this.type = type;
    }
}
