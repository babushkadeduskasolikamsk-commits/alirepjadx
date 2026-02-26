package com.aliexpress.framework.pojo;

import java.io.Serializable;

/* loaded from: classes4.dex */
public class AddressCity {

    public static class Pair implements Serializable {
        public String key;
        public String value;

        public Pair(String str, String str2) {
            this.key = str;
            this.value = str2;
        }

        public String toString() {
            return this.value;
        }

        public Pair() {
        }
    }

    public static class DisplayPair {
        public String engvalue;
        public String key;
        public String locvalue;

        public DisplayPair(String str, String str2, String str3) {
            this.key = str;
            this.engvalue = str2;
            this.locvalue = str3;
        }

        public String toString() {
            return this.engvalue;
        }

        public DisplayPair() {
        }
    }
}
