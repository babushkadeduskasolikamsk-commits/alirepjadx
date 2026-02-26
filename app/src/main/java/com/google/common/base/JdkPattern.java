package com.google.common.base;

import com.google.common.annotations.GwtIncompatible;
import java.io.Serializable;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@GwtIncompatible
@ElementTypesAreNonnullByDefault
/* loaded from: classes5.dex */
final class JdkPattern extends AbstractC11257e implements Serializable {
    private static final long serialVersionUID = 0;
    private final Pattern pattern;

    /* renamed from: com.google.common.base.JdkPattern$a */
    public static final class C11245a extends AbstractC11256d {

        /* renamed from: a */
        public final Matcher f34924a;

        public C11245a(Matcher matcher) {
            this.f34924a = (Matcher) AbstractC11267o.m40615p(matcher);
        }

        @Override // com.google.common.base.AbstractC11256d
        /* renamed from: a */
        public boolean mo40540a() {
            return this.f34924a.find();
        }
    }

    public JdkPattern(Pattern pattern) {
        this.pattern = (Pattern) AbstractC11267o.m40615p(pattern);
    }

    @Override // com.google.common.base.AbstractC11257e
    public int flags() {
        return this.pattern.flags();
    }

    @Override // com.google.common.base.AbstractC11257e
    public AbstractC11256d matcher(CharSequence charSequence) {
        return new C11245a(this.pattern.matcher(charSequence));
    }

    @Override // com.google.common.base.AbstractC11257e
    public String pattern() {
        return this.pattern.pattern();
    }

    public String toString() {
        return this.pattern.toString();
    }
}
