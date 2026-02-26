package com.airbnb.lottie.model;

import androidx.annotation.CheckResult;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes3.dex */
public class KeyPath {
    public static final KeyPath COMPOSITION = new KeyPath("COMPOSITION");
    private final List<String> keys;

    @Nullable
    private KeyPathElement resolvedElement;

    public KeyPath(String... strArr) {
        this.keys = Arrays.asList(strArr);
    }

    private boolean endsWithGlobstar() {
        return this.keys.get(r0.size() - 1).equals("**");
    }

    private boolean isContainer(String str) {
        return "__container".equals(str);
    }

    @CheckResult
    @RestrictTo
    public KeyPath addKey(String str) {
        KeyPath keyPath = new KeyPath(this);
        keyPath.keys.add(str);
        return keyPath;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            KeyPath keyPath = (KeyPath) obj;
            if (!this.keys.equals(keyPath.keys)) {
                return false;
            }
            KeyPathElement keyPathElement = this.resolvedElement;
            KeyPathElement keyPathElement2 = keyPath.resolvedElement;
            if (keyPathElement != null) {
                return keyPathElement.equals(keyPathElement2);
            }
            if (keyPathElement2 == null) {
                return true;
            }
        }
        return false;
    }

    @RestrictTo
    public boolean fullyResolvesTo(String str, int i11) {
        if (i11 >= this.keys.size()) {
            return false;
        }
        boolean z11 = i11 == this.keys.size() - 1;
        String str2 = this.keys.get(i11);
        if (!str2.equals("**")) {
            return (z11 || (i11 == this.keys.size() + (-2) && endsWithGlobstar())) && (str2.equals(str) || str2.equals("*"));
        }
        if (!z11 && this.keys.get(i11 + 1).equals(str)) {
            return i11 == this.keys.size() + (-2) || (i11 == this.keys.size() + (-3) && endsWithGlobstar());
        }
        if (z11) {
            return true;
        }
        int i12 = i11 + 1;
        if (i12 < this.keys.size() - 1) {
            return false;
        }
        return this.keys.get(i12).equals(str);
    }

    @Nullable
    @RestrictTo
    public KeyPathElement getResolvedElement() {
        return this.resolvedElement;
    }

    public int hashCode() {
        int iHashCode = this.keys.hashCode() * 31;
        KeyPathElement keyPathElement = this.resolvedElement;
        return iHashCode + (keyPathElement != null ? keyPathElement.hashCode() : 0);
    }

    @RestrictTo
    public int incrementDepthBy(String str, int i11) {
        if (isContainer(str)) {
            return 0;
        }
        if (this.keys.get(i11).equals("**")) {
            return (i11 != this.keys.size() - 1 && this.keys.get(i11 + 1).equals(str)) ? 2 : 0;
        }
        return 1;
    }

    public String keysToString() {
        return this.keys.toString();
    }

    @RestrictTo
    public boolean matches(String str, int i11) {
        if (isContainer(str)) {
            return true;
        }
        if (i11 >= this.keys.size()) {
            return false;
        }
        return this.keys.get(i11).equals(str) || this.keys.get(i11).equals("**") || this.keys.get(i11).equals("*");
    }

    @RestrictTo
    public boolean propagateToChildren(String str, int i11) {
        return "__container".equals(str) || i11 < this.keys.size() - 1 || this.keys.get(i11).equals("**");
    }

    @RestrictTo
    public KeyPath resolve(KeyPathElement keyPathElement) {
        KeyPath keyPath = new KeyPath(this);
        keyPath.resolvedElement = keyPathElement;
        return keyPath;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("KeyPath{keys=");
        sb2.append(this.keys);
        sb2.append(",resolved=");
        sb2.append(this.resolvedElement != null);
        sb2.append('}');
        return sb2.toString();
    }

    private KeyPath(KeyPath keyPath) {
        this.keys = new ArrayList(keyPath.keys);
        this.resolvedElement = keyPath.resolvedElement;
    }
}
