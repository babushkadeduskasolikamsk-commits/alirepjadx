package com.google.common.hash;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.errorprone.annotations.Immutable;
import java.util.zip.Adler32;
import java.util.zip.CRC32;
import java.util.zip.Checksum;

/* loaded from: classes5.dex */
public abstract class Hashing {

    /* renamed from: a */
    public static final int f35584a = (int) System.currentTimeMillis();

    @Immutable
    public enum ChecksumType implements InterfaceC11668g {
        CRC_32("Hashing.crc32()") { // from class: com.google.common.hash.Hashing.ChecksumType.1
            @Override // com.google.common.hash.Hashing.ChecksumType, com.google.common.base.InterfaceC11271s
            public Checksum get() {
                return new CRC32();
            }
        },
        ADLER_32("Hashing.adler32()") { // from class: com.google.common.hash.Hashing.ChecksumType.2
            @Override // com.google.common.hash.Hashing.ChecksumType, com.google.common.base.InterfaceC11271s
            public Checksum get() {
                return new Adler32();
            }
        };

        public final InterfaceC11666e hashFunction;

        @Override // com.google.common.base.InterfaceC11271s
        @CanIgnoreReturnValue
        @com.google.common.base.ParametricNullness
        public abstract /* synthetic */ Object get();

        ChecksumType(String str) {
            this.hashFunction = new ChecksumHashFunction(this, 32, str);
        }
    }

    /* renamed from: a */
    public static InterfaceC11666e m41571a() {
        return Murmur3_128HashFunction.MURMUR3_128;
    }
}
