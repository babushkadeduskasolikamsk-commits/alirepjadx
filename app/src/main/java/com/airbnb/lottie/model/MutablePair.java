package com.airbnb.lottie.model;

import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.util.C1610e;

@RestrictTo
/* loaded from: classes3.dex */
public class MutablePair<T> {

    @Nullable
    T first;

    @Nullable
    T second;

    private static boolean objectsEqual(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C1610e)) {
            return false;
        }
        C1610e c1610e = (C1610e) obj;
        return objectsEqual(c1610e.f6275a, this.first) && objectsEqual(c1610e.f6276b, this.second);
    }

    public int hashCode() {
        T t11 = this.first;
        int iHashCode = t11 == null ? 0 : t11.hashCode();
        T t12 = this.second;
        return iHashCode ^ (t12 != null ? t12.hashCode() : 0);
    }

    public void set(T t11, T t12) {
        this.first = t11;
        this.second = t12;
    }

    public String toString() {
        return "Pair{" + this.first + " " + this.second + "}";
    }
}
