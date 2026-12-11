package androidx.work;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
@Metadata(d1 = {"��\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0018\n��\n\u0002\u0010\u0005\n��\n\u0002\u0010\u0012\n��\n\u0002\u0010\u0006\n��\n\u0002\u0010\u0013\n��\n\u0002\u0010\u0007\n��\n\u0002\u0010\u0014\n��\n\u0002\u0010\b\n��\n\u0002\u0010\u0015\n��\n\u0002\u0010\t\n��\n\u0002\u0010\u0016\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018�� A2\u00020\u0001:\u0002@AB\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020��¢\u0006\u0002\u0010\u0003B\u0019\b\u0010\u0012\u0010\u0010\u0004\u001a\f\u0012\u0004\u0012\u00020\u0006\u0012\u0002\b\u00030\u0005¢\u0006\u0002\u0010\u0007J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\u0016\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\fJ\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u000e\u001a\u00020\u0006J\u0016\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0013J\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u000e\u001a\u00020\u0006J\u0016\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0017J\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u000e\u001a\u00020\u0006J\u0016\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u001bJ\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u000e\u001a\u00020\u0006J\u0016\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u001fJ\u0010\u0010 \u001a\u0004\u0018\u00010!2\u0006\u0010\u000e\u001a\u00020\u0006J\u0016\u0010\"\u001a\u00020#2\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020#J\u0010\u0010$\u001a\u0004\u0018\u00010%2\u0006\u0010\u000e\u001a\u00020\u0006J*\u0010&\u001a\u0002H'\"\n\b��\u0010'\u0018\u0001*\u00020\u00012\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u0002H'H\u0082\b¢\u0006\u0002\u0010(J\u0010\u0010)\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u000e\u001a\u00020\u0006J\u001b\u0010*\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010+2\u0006\u0010\u000e\u001a\u00020\u0006¢\u0006\u0002\u0010,J}\u0010-\u001a\u0004\u0018\u0001H.\"\n\b��\u0010'\u0018\u0001*\u00020\u0001\"\u0004\b\u0001\u0010.2\u0006\u0010\u000e\u001a\u00020\u00062Q\u0010/\u001aM\u0012\u0013\u0012\u00110\u001f¢\u0006\f\b1\u0012\b\b2\u0012\u0004\b\b(3\u0012.\u0012,\u0012\u0013\u0012\u00110\u001f¢\u0006\f\b1\u0012\b\b2\u0012\u0004\b\b(5\u0012\u0004\u0012\u0002H'04¢\u0006\f\b1\u0012\b\b2\u0012\u0004\b\b(6\u0012\u0004\u0012\u0002H.00H\u0082\b¢\u0006\u0002\u00107J\u001e\u00108\u001a\u00020\f\"\u0006\b��\u0010'\u0018\u00012\u0006\u0010\u000e\u001a\u00020\u0006H\u0080\b¢\u0006\u0002\b9J\"\u0010:\u001a\u00020\f\"\u0004\b��\u0010'2\u0006\u0010\u000e\u001a\u00020\u00062\f\u0010;\u001a\b\u0012\u0004\u0012\u0002H'0<J\b\u0010=\u001a\u00020\u001fH\u0016J\b\u00103\u001a\u00020\u001fH\u0007J\u0006\u0010>\u001a\u00020\u0015J\b\u0010?\u001a\u00020\u0006H\u0016R\u001f\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00058F¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u001c\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0005X\u0082\u0004¢\u0006\u0002\n��¨\u0006B"}, d2 = {"Landroidx/work/Data;", "", "other", "(Landroidx/work/Data;)V", "values", "", "", "(Ljava/util/Map;)V", "keyValueMap", "getKeyValueMap", "()Ljava/util/Map;", "equals", "", "getBoolean", "key", "defaultValue", "getBooleanArray", "", "getByte", "", "getByteArray", "", "getDouble", "", "getDoubleArray", "", "getFloat", "", "getFloatArray", "", "getInt", "", "getIntArray", "", "getLong", "", "getLongArray", "", "getOrDefault", "T", "(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/Object;", "getString", "getStringArray", "", "(Ljava/lang/String;)[Ljava/lang/String;", "getTypedArray", "TArray", "constructor", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "size", "Lkotlin/Function1;", "index", "init", "(Ljava/lang/String;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;", "hasKey", "hasKey$work_runtime_release", "hasKeyWithValueOfType", "klass", "Ljava/lang/Class;", "hashCode", "toByteArray", "toString", "Builder", "Companion", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes.jar:androidx/work/Data.class */
public final class Data {
    public static final Companion Companion = new Companion(null);
    public static final Data EMPTY = new Builder().build();
    public static final int MAX_DATA_BYTES = 10240;
    private static final String NULL_STRING_V1 = "androidx.work.Data-95ed6082-b8e9-46e8-a73f-ff56f00f5d9d";
    private static final short STREAM_MAGIC = -21521;
    private static final short STREAM_VERSION = 1;
    private static final byte TYPE_BOOLEAN = 1;
    private static final byte TYPE_BOOLEAN_ARRAY = 8;
    private static final byte TYPE_BYTE = 2;
    private static final byte TYPE_BYTE_ARRAY = 9;
    private static final byte TYPE_DOUBLE = 6;
    private static final byte TYPE_DOUBLE_ARRAY = 13;
    private static final byte TYPE_FLOAT = 5;
    private static final byte TYPE_FLOAT_ARRAY = 12;
    private static final byte TYPE_INTEGER = 3;
    private static final byte TYPE_INTEGER_ARRAY = 10;
    private static final byte TYPE_LONG = 4;
    private static final byte TYPE_LONG_ARRAY = 11;
    private static final byte TYPE_NULL = 0;
    private static final byte TYPE_STRING = 7;
    private static final byte TYPE_STRING_ARRAY = 14;
    private final Map<String, Object> values;

    @Metadata(d1 = {"��x\n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n��\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n��\n\u0002\u0010\u000b\n��\n\u0002\u0010\u0018\n��\n\u0002\u0010\u0005\n��\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\u0006\n��\n\u0002\u0010\u0013\n��\n\u0002\u0010\u0007\n��\n\u0002\u0010\u0014\n��\n\u0002\u0010\b\n��\n\u0002\u0010\u0015\n��\n\u0002\u0010\t\n��\n\u0002\u0010\u0016\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002\u0018��2\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0006\u001a\u00020\u0007J\u001a\u0010\b\u001a\u00020��2\u0006\u0010\t\u001a\u00020\u00052\b\u0010\n\u001a\u0004\u0018\u00010\u0001H\u0007J\u000e\u0010\u000b\u001a\u00020��2\u0006\u0010\f\u001a\u00020\u0007J\u001c\u0010\u000b\u001a\u00020��2\u0014\u0010\u0003\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010\rJ\u0016\u0010\u000e\u001a\u00020��2\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000fJ\u0016\u0010\u0010\u001a\u00020��2\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0011J\u0016\u0010\u0012\u001a\u00020��2\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0013J\u0016\u0010\u0014\u001a\u00020��2\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0015J\u001a\u0010\u0016\u001a\u00020��2\u0006\u0010\t\u001a\u00020\u00052\b\u0010\n\u001a\u0004\u0018\u00010\u0001H\u0002J\u0016\u0010\u0017\u001a\u00020��2\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0018J\u0016\u0010\u0019\u001a\u00020��2\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u001aJ\u0016\u0010\u001b\u001a\u00020��2\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u001cJ\u0016\u0010\u001d\u001a\u00020��2\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u001eJ\u0016\u0010\u001f\u001a\u00020��2\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020 J\u0016\u0010!\u001a\u00020��2\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\"J\u0016\u0010#\u001a\u00020��2\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020$J\u0016\u0010%\u001a\u00020��2\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020&J\u0018\u0010'\u001a\u00020��2\u0006\u0010\t\u001a\u00020\u00052\b\u0010\n\u001a\u0004\u0018\u00010\u0005J#\u0010(\u001a\u00020��2\u0006\u0010\t\u001a\u00020\u00052\u000e\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050)¢\u0006\u0002\u0010*R\u001c\u0010\u0003\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0004X\u0082\u0004¢\u0006\u0002\n��¨\u0006+"}, d2 = {"Landroidx/work/Data$Builder;", "", "()V", "values", "", "", "build", "Landroidx/work/Data;", "put", "key", "value", "putAll", "data", "", "putBoolean", "", "putBooleanArray", "", "putByte", "", "putByteArray", "", "putDirect", "putDouble", "", "putDoubleArray", "", "putFloat", "", "putFloatArray", "", "putInt", "", "putIntArray", "", "putLong", "", "putLongArray", "", "putString", "putStringArray", "", "(Ljava/lang/String;[Ljava/lang/String;)Landroidx/work/Data$Builder;", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes.jar:androidx/work/Data$Builder.class */
    public static final class Builder {
        private final Map<String, Object> values = new LinkedHashMap();

        private final Builder putDirect(String str, Object obj) {
            this.values.put(str, obj);
            return this;
        }

        public final Data build() {
            Data data = new Data(this.values);
            Data.Companion.toByteArrayInternalV1(data);
            return data;
        }

        public final Builder put(String key, Object obj) {
            Double[] convertPrimitiveArray;
            Float[] convertPrimitiveArray2;
            Long[] convertPrimitiveArray3;
            Integer[] convertPrimitiveArray4;
            Byte[] convertPrimitiveArray5;
            Boolean[] convertPrimitiveArray6;
            Intrinsics.checkNotNullParameter(key, "key");
            Map<String, Object> map = this.values;
            if (obj == null) {
                obj = null;
            } else {
                KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(obj.getClass());
                if (!(Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Boolean.TYPE)) ? true : Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Byte.TYPE)) ? true : Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Integer.TYPE)) ? true : Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Long.TYPE)) ? true : Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Float.TYPE)) ? true : Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Double.TYPE)) ? true : Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(String.class)) ? true : Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Boolean[].class)) ? true : Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Byte[].class)) ? true : Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Integer[].class)) ? true : Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Long[].class)) ? true : Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Float[].class)) ? true : Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Double[].class)) ? true : Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(String[].class)))) {
                    if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(boolean[].class))) {
                        convertPrimitiveArray6 = Data_Kt.convertPrimitiveArray((boolean[]) obj);
                        obj = convertPrimitiveArray6;
                    } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(byte[].class))) {
                        convertPrimitiveArray5 = Data_Kt.convertPrimitiveArray((byte[]) obj);
                        obj = convertPrimitiveArray5;
                    } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(int[].class))) {
                        convertPrimitiveArray4 = Data_Kt.convertPrimitiveArray((int[]) obj);
                        obj = convertPrimitiveArray4;
                    } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(long[].class))) {
                        convertPrimitiveArray3 = Data_Kt.convertPrimitiveArray((long[]) obj);
                        obj = convertPrimitiveArray3;
                    } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(float[].class))) {
                        convertPrimitiveArray2 = Data_Kt.convertPrimitiveArray((float[]) obj);
                        obj = convertPrimitiveArray2;
                    } else if (!Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(double[].class))) {
                        throw new IllegalArgumentException("Key " + key + " has invalid type " + orCreateKotlinClass);
                    } else {
                        convertPrimitiveArray = Data_Kt.convertPrimitiveArray((double[]) obj);
                        obj = convertPrimitiveArray;
                    }
                }
            }
            map.put(key, obj);
            return this;
        }

        public final Builder putAll(Data data) {
            Intrinsics.checkNotNullParameter(data, "data");
            putAll(data.values);
            return this;
        }

        public final Builder putAll(Map<String, ? extends Object> values) {
            Intrinsics.checkNotNullParameter(values, "values");
            for (Map.Entry<String, ? extends Object> entry : values.entrySet()) {
                put(entry.getKey(), entry.getValue());
            }
            return this;
        }

        public final Builder putBoolean(String key, boolean z) {
            Intrinsics.checkNotNullParameter(key, "key");
            return putDirect(key, Boolean.valueOf(z));
        }

        public final Builder putBooleanArray(String key, boolean[] value) {
            Boolean[] convertPrimitiveArray;
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(value, "value");
            Map<String, Object> map = this.values;
            convertPrimitiveArray = Data_Kt.convertPrimitiveArray(value);
            map.put(key, convertPrimitiveArray);
            return this;
        }

        public final Builder putByte(String key, byte b) {
            Intrinsics.checkNotNullParameter(key, "key");
            return putDirect(key, Byte.valueOf(b));
        }

        public final Builder putByteArray(String key, byte[] value) {
            Byte[] convertPrimitiveArray;
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(value, "value");
            Map<String, Object> map = this.values;
            convertPrimitiveArray = Data_Kt.convertPrimitiveArray(value);
            map.put(key, convertPrimitiveArray);
            return this;
        }

        public final Builder putDouble(String key, double d) {
            Intrinsics.checkNotNullParameter(key, "key");
            return putDirect(key, Double.valueOf(d));
        }

        public final Builder putDoubleArray(String key, double[] value) {
            Double[] convertPrimitiveArray;
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(value, "value");
            Map<String, Object> map = this.values;
            convertPrimitiveArray = Data_Kt.convertPrimitiveArray(value);
            map.put(key, convertPrimitiveArray);
            return this;
        }

        public final Builder putFloat(String key, float f) {
            Intrinsics.checkNotNullParameter(key, "key");
            return putDirect(key, Float.valueOf(f));
        }

        public final Builder putFloatArray(String key, float[] value) {
            Float[] convertPrimitiveArray;
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(value, "value");
            Map<String, Object> map = this.values;
            convertPrimitiveArray = Data_Kt.convertPrimitiveArray(value);
            map.put(key, convertPrimitiveArray);
            return this;
        }

        public final Builder putInt(String key, int i) {
            Intrinsics.checkNotNullParameter(key, "key");
            return putDirect(key, Integer.valueOf(i));
        }

        public final Builder putIntArray(String key, int[] value) {
            Integer[] convertPrimitiveArray;
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(value, "value");
            Map<String, Object> map = this.values;
            convertPrimitiveArray = Data_Kt.convertPrimitiveArray(value);
            map.put(key, convertPrimitiveArray);
            return this;
        }

        public final Builder putLong(String key, long j) {
            Intrinsics.checkNotNullParameter(key, "key");
            return putDirect(key, Long.valueOf(j));
        }

        public final Builder putLongArray(String key, long[] value) {
            Long[] convertPrimitiveArray;
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(value, "value");
            Map<String, Object> map = this.values;
            convertPrimitiveArray = Data_Kt.convertPrimitiveArray(value);
            map.put(key, convertPrimitiveArray);
            return this;
        }

        public final Builder putString(String key, String str) {
            Intrinsics.checkNotNullParameter(key, "key");
            return putDirect(key, str);
        }

        public final Builder putStringArray(String key, String[] value) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(value, "value");
            return putDirect(key, value);
        }
    }

    @Metadata(d1 = {"��6\n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0010\b\n��\n\u0002\u0010\u000e\n��\n\u0002\u0010\n\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0002\b\u0010\n\u0002\u0010\u0012\n\u0002\b\u0004\b\u0086\u0003\u0018��2\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u001eH\u0007J\u0010\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u0004H\u0007J\u0010\u0010!\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u0004H\u0007R\u0010\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0002\n��R\u0010\u0010\u0005\u001a\u00020\u00068\u0006X\u0087T¢\u0006\u0002\n��R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n��R\u000e\u0010\t\u001a\u00020\nX\u0082T¢\u0006\u0002\n��R\u000e\u0010\u000b\u001a\u00020\nX\u0082T¢\u0006\u0002\n��R\u000e\u0010\f\u001a\u00020\rX\u0082T¢\u0006\u0002\n��R\u000e\u0010\u000e\u001a\u00020\rX\u0082T¢\u0006\u0002\n��R\u000e\u0010\u000f\u001a\u00020\rX\u0082T¢\u0006\u0002\n��R\u000e\u0010\u0010\u001a\u00020\rX\u0082T¢\u0006\u0002\n��R\u000e\u0010\u0011\u001a\u00020\rX\u0082T¢\u0006\u0002\n��R\u000e\u0010\u0012\u001a\u00020\rX\u0082T¢\u0006\u0002\n��R\u000e\u0010\u0013\u001a\u00020\rX\u0082T¢\u0006\u0002\n��R\u000e\u0010\u0014\u001a\u00020\rX\u0082T¢\u0006\u0002\n��R\u000e\u0010\u0015\u001a\u00020\rX\u0082T¢\u0006\u0002\n��R\u000e\u0010\u0016\u001a\u00020\rX\u0082T¢\u0006\u0002\n��R\u000e\u0010\u0017\u001a\u00020\rX\u0082T¢\u0006\u0002\n��R\u000e\u0010\u0018\u001a\u00020\rX\u0082T¢\u0006\u0002\n��R\u000e\u0010\u0019\u001a\u00020\rX\u0082T¢\u0006\u0002\n��R\u000e\u0010\u001a\u001a\u00020\rX\u0082T¢\u0006\u0002\n��R\u000e\u0010\u001b\u001a\u00020\rX\u0082T¢\u0006\u0002\n��¨\u0006\""}, d2 = {"Landroidx/work/Data$Companion;", "", "()V", "EMPTY", "Landroidx/work/Data;", "MAX_DATA_BYTES", "", "NULL_STRING_V1", "", "STREAM_MAGIC", "", "STREAM_VERSION", "TYPE_BOOLEAN", "", "TYPE_BOOLEAN_ARRAY", "TYPE_BYTE", "TYPE_BYTE_ARRAY", "TYPE_DOUBLE", "TYPE_DOUBLE_ARRAY", "TYPE_FLOAT", "TYPE_FLOAT_ARRAY", "TYPE_INTEGER", "TYPE_INTEGER_ARRAY", "TYPE_LONG", "TYPE_LONG_ARRAY", "TYPE_NULL", "TYPE_STRING", "TYPE_STRING_ARRAY", "fromByteArray", "bytes", "", "toByteArrayInternalV0", "data", "toByteArrayInternalV1", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes.jar:androidx/work/Data$Companion.class */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private static final boolean fromByteArray$isObjectStream(ByteArrayInputStream byteArrayInputStream) {
            byte[] bArr = new byte[2];
            byteArrayInputStream.read(bArr);
            byte b = (byte) (-21267);
            boolean z = false;
            if (bArr[0] == ((byte) 16777132)) {
                z = false;
                if (bArr[1] == b) {
                    z = true;
                }
            }
            byteArrayInputStream.reset();
            return z;
        }

        private static final void fromByteArray$readHeader(DataInputStream dataInputStream) {
            short readShort = dataInputStream.readShort();
            if (readShort != Data.STREAM_MAGIC) {
                throw new IllegalStateException(("Magic number doesn't match: " + ((int) readShort)).toString());
            }
            short readShort2 = dataInputStream.readShort();
            if (readShort2 == 1) {
                return;
            }
            throw new IllegalStateException(("Unsupported version number: " + ((int) readShort2)).toString());
        }

        private static final Object fromByteArray$readValue(DataInputStream dataInputStream, byte b) {
            Boolean bool;
            if (b == 0) {
                bool = null;
            } else if (b == 1) {
                bool = Boolean.valueOf(dataInputStream.readBoolean());
            } else if (b == 2) {
                bool = Byte.valueOf(dataInputStream.readByte());
            } else if (b == 3) {
                bool = Integer.valueOf(dataInputStream.readInt());
            } else if (b == 4) {
                bool = Long.valueOf(dataInputStream.readLong());
            } else if (b == 5) {
                bool = Float.valueOf(dataInputStream.readFloat());
            } else if (b == 6) {
                bool = Double.valueOf(dataInputStream.readDouble());
            } else if (b == 7) {
                bool = dataInputStream.readUTF();
            } else if (b == 8) {
                int readInt = dataInputStream.readInt();
                Boolean[] boolArr = new Boolean[readInt];
                for (int i = 0; i < readInt; i++) {
                    boolArr[i] = Boolean.valueOf(dataInputStream.readBoolean());
                }
                bool = (Serializable) boolArr;
            } else if (b == 9) {
                int readInt2 = dataInputStream.readInt();
                Byte[] bArr = new Byte[readInt2];
                for (int i2 = 0; i2 < readInt2; i2++) {
                    bArr[i2] = Byte.valueOf(dataInputStream.readByte());
                }
                bool = (Serializable) bArr;
            } else if (b == 10) {
                int readInt3 = dataInputStream.readInt();
                Integer[] numArr = new Integer[readInt3];
                for (int i3 = 0; i3 < readInt3; i3++) {
                    numArr[i3] = Integer.valueOf(dataInputStream.readInt());
                }
                bool = (Serializable) numArr;
            } else if (b == 11) {
                int readInt4 = dataInputStream.readInt();
                Long[] lArr = new Long[readInt4];
                for (int i4 = 0; i4 < readInt4; i4++) {
                    lArr[i4] = Long.valueOf(dataInputStream.readLong());
                }
                bool = (Serializable) lArr;
            } else if (b == 12) {
                int readInt5 = dataInputStream.readInt();
                Float[] fArr = new Float[readInt5];
                for (int i5 = 0; i5 < readInt5; i5++) {
                    fArr[i5] = Float.valueOf(dataInputStream.readFloat());
                }
                bool = (Serializable) fArr;
            } else if (b == 13) {
                int readInt6 = dataInputStream.readInt();
                Double[] dArr = new Double[readInt6];
                for (int i6 = 0; i6 < readInt6; i6++) {
                    dArr[i6] = Double.valueOf(dataInputStream.readDouble());
                }
                bool = (Serializable) dArr;
            } else if (b != 14) {
                throw new IllegalStateException("Unsupported type " + ((int) b));
            } else {
                int readInt7 = dataInputStream.readInt();
                String[] strArr = new String[readInt7];
                for (int i7 = 0; i7 < readInt7; i7++) {
                    String readUTF = dataInputStream.readUTF();
                    String str = readUTF;
                    if (Intrinsics.areEqual(readUTF, Data.NULL_STRING_V1)) {
                        str = null;
                    }
                    strArr[i7] = str;
                }
                bool = (Serializable) strArr;
            }
            return bool;
        }

        private static final void toByteArrayInternalV1$writeArray(DataOutputStream dataOutputStream, Object[] objArr) {
            int i;
            KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(objArr.getClass());
            if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Boolean[].class))) {
                i = 8;
            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Byte[].class))) {
                i = 9;
            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Integer[].class))) {
                i = 10;
            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Long[].class))) {
                i = 11;
            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Float[].class))) {
                i = 12;
            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Double[].class))) {
                i = 13;
            } else if (!Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(String[].class))) {
                throw new IllegalArgumentException("Unsupported value type " + Reflection.getOrCreateKotlinClass(objArr.getClass()).getQualifiedName());
            } else {
                i = 14;
            }
            dataOutputStream.writeByte(i);
            dataOutputStream.writeInt(objArr.length);
            for (Object obj : objArr) {
                if (i == 8) {
                    Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
                    dataOutputStream.writeBoolean(bool != null ? bool.booleanValue() : false);
                } else if (i == 9) {
                    Byte b = obj instanceof Byte ? (Byte) obj : null;
                    dataOutputStream.writeByte(b != null ? b.byteValue() : (byte) 0);
                } else if (i == 10) {
                    Integer num = obj instanceof Integer ? (Integer) obj : null;
                    dataOutputStream.writeInt(num != null ? num.intValue() : 0);
                } else if (i == 11) {
                    Long l = obj instanceof Long ? (Long) obj : null;
                    dataOutputStream.writeLong(l != null ? l.longValue() : 0L);
                } else if (i == 12) {
                    Float f = obj instanceof Float ? (Float) obj : null;
                    dataOutputStream.writeFloat(f != null ? f.floatValue() : 0.0f);
                } else if (i == 13) {
                    Double d = obj instanceof Double ? (Double) obj : null;
                    dataOutputStream.writeDouble(d != null ? d.doubleValue() : 0.0d);
                } else if (i == 14) {
                    String str = obj instanceof String ? (String) obj : null;
                    String str2 = str;
                    if (str == null) {
                        str2 = Data.NULL_STRING_V1;
                    }
                    dataOutputStream.writeUTF(str2);
                }
            }
        }

        private static final void toByteArrayInternalV1$writeEntry(DataOutputStream dataOutputStream, String str, Object obj) {
            if (obj == null) {
                dataOutputStream.writeByte(0);
            } else if (obj instanceof Boolean) {
                dataOutputStream.writeByte(1);
                dataOutputStream.writeBoolean(((Boolean) obj).booleanValue());
            } else if (obj instanceof Byte) {
                dataOutputStream.writeByte(2);
                dataOutputStream.writeByte(((Number) obj).byteValue());
            } else if (obj instanceof Integer) {
                dataOutputStream.writeByte(3);
                dataOutputStream.writeInt(((Number) obj).intValue());
            } else if (obj instanceof Long) {
                dataOutputStream.writeByte(4);
                dataOutputStream.writeLong(((Number) obj).longValue());
            } else if (obj instanceof Float) {
                dataOutputStream.writeByte(5);
                dataOutputStream.writeFloat(((Number) obj).floatValue());
            } else if (obj instanceof Double) {
                dataOutputStream.writeByte(6);
                dataOutputStream.writeDouble(((Number) obj).doubleValue());
            } else if (obj instanceof String) {
                dataOutputStream.writeByte(7);
                dataOutputStream.writeUTF((String) obj);
            } else if (!(obj instanceof Object[])) {
                throw new IllegalArgumentException("Unsupported value type " + Reflection.getOrCreateKotlinClass(obj.getClass()).getSimpleName());
            } else {
                toByteArrayInternalV1$writeArray(dataOutputStream, (Object[]) obj);
            }
            dataOutputStream.writeUTF(str);
        }

        private static final void toByteArrayInternalV1$writeHeader(DataOutputStream dataOutputStream) {
            dataOutputStream.writeShort(Data.STREAM_MAGIC);
            dataOutputStream.writeShort(1);
        }

        @JvmStatic
        public final Data fromByteArray(byte[] bytes) {
            String str;
            String str2;
            DataInputStream dataInputStream;
            Intrinsics.checkNotNullParameter(bytes, "bytes");
            if (bytes.length <= 10240) {
                if (bytes.length == 0) {
                    return Data.EMPTY;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                try {
                    ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bytes);
                    if (fromByteArray$isObjectStream(byteArrayInputStream)) {
                        dataInputStream = new ObjectInputStream(byteArrayInputStream);
                        try {
                            ObjectInputStream objectInputStream = dataInputStream;
                            int readInt = objectInputStream.readInt();
                            for (int i = 0; i < readInt; i++) {
                                String readUTF = objectInputStream.readUTF();
                                Intrinsics.checkNotNullExpressionValue(readUTF, "readUTF()");
                                linkedHashMap.put(readUTF, objectInputStream.readObject());
                            }
                            CloseableKt.closeFinally(dataInputStream, null);
                        } finally {
                        }
                    } else {
                        dataInputStream = new DataInputStream(byteArrayInputStream);
                        try {
                            DataInputStream dataInputStream2 = dataInputStream;
                            fromByteArray$readHeader(dataInputStream2);
                            int readInt2 = dataInputStream2.readInt();
                            for (int i2 = 0; i2 < readInt2; i2++) {
                                Object fromByteArray$readValue = fromByteArray$readValue(dataInputStream2, dataInputStream2.readByte());
                                String key = dataInputStream2.readUTF();
                                Intrinsics.checkNotNullExpressionValue(key, "key");
                                linkedHashMap.put(key, fromByteArray$readValue);
                            }
                            CloseableKt.closeFinally(dataInputStream, null);
                        } finally {
                            try {
                                throw th;
                            } finally {
                            }
                        }
                    }
                } catch (IOException e) {
                    str2 = Data_Kt.TAG;
                    Logger.get().error(str2, "Error in Data#fromByteArray: ", e);
                } catch (ClassNotFoundException e2) {
                    str = Data_Kt.TAG;
                    Logger.get().error(str, "Error in Data#fromByteArray: ", e2);
                }
                return new Data(linkedHashMap);
            }
            throw new IllegalStateException("Data cannot occupy more than 10240 bytes when serialized".toString());
        }

        @Deprecated(message = "This is kept for testing migration", replaceWith = @ReplaceWith(expression = "toByteArrayInternalV1", imports = {}))
        @JvmStatic
        public final byte[] toByteArrayInternalV0(Data data) {
            String str;
            byte[] bArr;
            ByteArrayOutputStream byteArrayOutputStream;
            Intrinsics.checkNotNullParameter(data, "data");
            try {
                ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                byteArrayOutputStream = byteArrayOutputStream2;
                ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
                try {
                    ObjectOutputStream objectOutputStream2 = objectOutputStream;
                    objectOutputStream2.writeInt(data.size());
                    for (Map.Entry entry : data.values.entrySet()) {
                        String str2 = (String) entry.getKey();
                        Object value = entry.getValue();
                        objectOutputStream2.writeUTF(str2);
                        objectOutputStream2.writeObject(value);
                    }
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(objectOutputStream, null);
                    CloseableKt.closeFinally(byteArrayOutputStream2, null);
                } finally {
                }
            } catch (IOException e) {
                str = Data_Kt.TAG;
                Logger.get().error(str, "Error in Data#toByteArray: ", e);
                bArr = new byte[0];
            }
            if (byteArrayOutputStream.size() <= 10240) {
                bArr = byteArrayOutputStream.toByteArray();
                Intrinsics.checkNotNullExpressionValue(bArr, "{\n                val st…ByteArray()\n            }");
                return bArr;
            }
            throw new IllegalStateException("Data cannot occupy more than 10240 bytes when serialized");
        }

        @JvmStatic
        public final byte[] toByteArrayInternalV1(Data data) {
            String str;
            byte[] bArr;
            ByteArrayOutputStream byteArrayOutputStream;
            DataOutputStream dataOutputStream;
            DataOutputStream dataOutputStream2;
            Intrinsics.checkNotNullParameter(data, "data");
            try {
                byteArrayOutputStream = new ByteArrayOutputStream();
                dataOutputStream = new DataOutputStream(byteArrayOutputStream);
                dataOutputStream2 = dataOutputStream;
                toByteArrayInternalV1$writeHeader(dataOutputStream2);
                dataOutputStream2.writeInt(data.size());
                for (Map.Entry entry : data.values.entrySet()) {
                    toByteArrayInternalV1$writeEntry(dataOutputStream2, (String) entry.getKey(), entry.getValue());
                }
                dataOutputStream2.flush();
            } catch (IOException e) {
                str = Data_Kt.TAG;
                Logger.get().error(str, "Error in Data#toByteArray: ", e);
                bArr = new byte[0];
            }
            if (dataOutputStream2.size() <= 10240) {
                bArr = byteArrayOutputStream.toByteArray();
                CloseableKt.closeFinally(dataOutputStream, null);
                Intrinsics.checkNotNullExpressionValue(bArr, "{\n                ByteAr…          }\n            }");
                return bArr;
            }
            throw new IllegalStateException("Data cannot occupy more than 10240 bytes when serialized".toString());
        }
    }

    public Data(Data other) {
        Intrinsics.checkNotNullParameter(other, "other");
        this.values = new HashMap(other.values);
    }

    public Data(Map<String, ?> values) {
        Intrinsics.checkNotNullParameter(values, "values");
        this.values = new HashMap(values);
    }

    @JvmStatic
    public static final Data fromByteArray(byte[] bArr) {
        return Companion.fromByteArray(bArr);
    }

    private final /* synthetic */ <T> T getOrDefault(String str, T t) {
        Object obj = this.values.get(str);
        Intrinsics.reifiedOperationMarker(3, "T");
        if (obj instanceof Object) {
            t = obj;
        }
        return t;
    }

    private final /* synthetic */ <T, TArray> TArray getTypedArray(String str, Function2<? super Integer, ? super Function1<? super Integer, ? extends T>, ? extends TArray> function2) {
        TArray tarray;
        final Object obj = this.values.get(str);
        if (obj instanceof Object[]) {
            Object[] objArr = (Object[]) obj;
            if (objArr instanceof Object[]) {
                int length = objArr.length;
                Intrinsics.needClassReification();
                tarray = function2.invoke(Integer.valueOf(length), new Function1<Integer, T>(obj) { // from class: androidx.work.Data$getTypedArray$1
                    final Object $value;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                        this.$value = obj;
                    }

                    public final T invoke(int i) {
                        T t = (T) ((Object[]) this.$value)[i];
                        Intrinsics.reifiedOperationMarker(1, "T");
                        return t;
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                        return invoke(num.intValue());
                    }
                });
                return tarray;
            }
        }
        tarray = null;
        return tarray;
    }

    @Deprecated(message = "This is kept for testing migration", replaceWith = @ReplaceWith(expression = "toByteArrayInternalV1", imports = {}))
    @JvmStatic
    public static final byte[] toByteArrayInternalV0(Data data) {
        return Companion.toByteArrayInternalV0(data);
    }

    @JvmStatic
    public static final byte[] toByteArrayInternalV1(Data data) {
        return Companion.toByteArrayInternalV1(data);
    }

    public boolean equals(Object obj) {
        boolean z;
        if (this == obj) {
            return true;
        }
        if (obj == null || !Intrinsics.areEqual(getClass(), obj.getClass())) {
            return false;
        }
        Data data = (Data) obj;
        Set<String> keySet = this.values.keySet();
        if (Intrinsics.areEqual(keySet, data.values.keySet())) {
            for (String str : keySet) {
                Object obj2 = this.values.get(str);
                Object obj3 = data.values.get(str);
                if (obj2 == null || obj3 == null) {
                    z = obj2 == obj3;
                } else {
                    if (obj2 instanceof Object[]) {
                        Object[] objArr = (Object[]) obj2;
                        if ((objArr instanceof Object[]) && (obj3 instanceof Object[])) {
                            Object[] objArr2 = (Object[]) obj3;
                            if (objArr2 instanceof Object[]) {
                                z = ArraysKt.contentDeepEquals(objArr, objArr2);
                            }
                        }
                    }
                    z = Intrinsics.areEqual(obj2, obj3);
                }
                if (!z) {
                    return false;
                }
            }
            return true;
        }
        return false;
    }

    public final boolean getBoolean(String key, boolean z) {
        Intrinsics.checkNotNullParameter(key, "key");
        Boolean valueOf = Boolean.valueOf(z);
        Object obj = this.values.get(key);
        Boolean bool = valueOf;
        if (obj instanceof Boolean) {
            bool = obj;
        }
        return bool.booleanValue();
    }

    public final boolean[] getBooleanArray(String key) {
        boolean[] zArr;
        Intrinsics.checkNotNullParameter(key, "key");
        final Object obj = this.values.get(key);
        if (obj instanceof Object[]) {
            Object[] objArr = (Object[]) obj;
            if (objArr instanceof Object[]) {
                int length = objArr.length;
                Function1<Integer, Boolean> function1 = new Function1<Integer, Boolean>(obj) { // from class: androidx.work.Data$getBooleanArray$$inlined$getTypedArray$1
                    final Object $value;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                        this.$value = obj;
                    }

                    public final Boolean invoke(int i) {
                        Object obj2 = ((Object[]) this.$value)[i];
                        if (obj2 != null) {
                            return (Boolean) obj2;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                    }

                    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Boolean, java.lang.Object] */
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Boolean invoke(Integer num) {
                        return invoke(num.intValue());
                    }
                };
                boolean[] zArr2 = new boolean[length];
                int i = 0;
                while (true) {
                    zArr = zArr2;
                    if (i >= length) {
                        break;
                    }
                    zArr2[i] = function1.invoke(Integer.valueOf(i)).booleanValue();
                    i++;
                }
                return zArr;
            }
        }
        zArr = null;
        return zArr;
    }

    public final byte getByte(String key, byte b) {
        Intrinsics.checkNotNullParameter(key, "key");
        Byte valueOf = Byte.valueOf(b);
        Object obj = this.values.get(key);
        Byte b2 = valueOf;
        if (obj instanceof Byte) {
            b2 = obj;
        }
        return b2.byteValue();
    }

    public final byte[] getByteArray(String key) {
        byte[] bArr;
        Intrinsics.checkNotNullParameter(key, "key");
        final Object obj = this.values.get(key);
        if (obj instanceof Object[]) {
            Object[] objArr = (Object[]) obj;
            if (objArr instanceof Object[]) {
                int length = objArr.length;
                Function1<Integer, Byte> function1 = new Function1<Integer, Byte>(obj) { // from class: androidx.work.Data$getByteArray$$inlined$getTypedArray$1
                    final Object $value;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                        this.$value = obj;
                    }

                    public final Byte invoke(int i) {
                        Object obj2 = ((Object[]) this.$value)[i];
                        if (obj2 != null) {
                            return (Byte) obj2;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Byte");
                    }

                    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.lang.Byte] */
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Byte invoke(Integer num) {
                        return invoke(num.intValue());
                    }
                };
                byte[] bArr2 = new byte[length];
                int i = 0;
                while (true) {
                    bArr = bArr2;
                    if (i >= length) {
                        break;
                    }
                    bArr2[i] = function1.invoke(Integer.valueOf(i)).byteValue();
                    i++;
                }
                return bArr;
            }
        }
        bArr = null;
        return bArr;
    }

    public final double getDouble(String key, double d) {
        Intrinsics.checkNotNullParameter(key, "key");
        Double valueOf = Double.valueOf(d);
        Object obj = this.values.get(key);
        Double d2 = valueOf;
        if (obj instanceof Double) {
            d2 = obj;
        }
        return d2.doubleValue();
    }

    public final double[] getDoubleArray(String key) {
        double[] dArr;
        Intrinsics.checkNotNullParameter(key, "key");
        final Object obj = this.values.get(key);
        if (obj instanceof Object[]) {
            Object[] objArr = (Object[]) obj;
            if (objArr instanceof Object[]) {
                int length = objArr.length;
                Function1<Integer, Double> function1 = new Function1<Integer, Double>(obj) { // from class: androidx.work.Data$getDoubleArray$$inlined$getTypedArray$1
                    final Object $value;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                        this.$value = obj;
                    }

                    public final Double invoke(int i) {
                        Object obj2 = ((Object[]) this.$value)[i];
                        if (obj2 != null) {
                            return (Double) obj2;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Double");
                    }

                    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Double, java.lang.Object] */
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Double invoke(Integer num) {
                        return invoke(num.intValue());
                    }
                };
                double[] dArr2 = new double[length];
                int i = 0;
                while (true) {
                    dArr = dArr2;
                    if (i >= length) {
                        break;
                    }
                    dArr2[i] = function1.invoke(Integer.valueOf(i)).doubleValue();
                    i++;
                }
                return dArr;
            }
        }
        dArr = null;
        return dArr;
    }

    public final float getFloat(String key, float f) {
        Intrinsics.checkNotNullParameter(key, "key");
        Float valueOf = Float.valueOf(f);
        Object obj = this.values.get(key);
        Float f2 = valueOf;
        if (obj instanceof Float) {
            f2 = obj;
        }
        return f2.floatValue();
    }

    public final float[] getFloatArray(String key) {
        float[] fArr;
        Intrinsics.checkNotNullParameter(key, "key");
        final Object obj = this.values.get(key);
        if (obj instanceof Object[]) {
            Object[] objArr = (Object[]) obj;
            if (objArr instanceof Object[]) {
                int length = objArr.length;
                Function1<Integer, Float> function1 = new Function1<Integer, Float>(obj) { // from class: androidx.work.Data$getFloatArray$$inlined$getTypedArray$1
                    final Object $value;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                        this.$value = obj;
                    }

                    public final Float invoke(int i) {
                        Object obj2 = ((Object[]) this.$value)[i];
                        if (obj2 != null) {
                            return (Float) obj2;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Float");
                    }

                    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Float, java.lang.Object] */
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Float invoke(Integer num) {
                        return invoke(num.intValue());
                    }
                };
                float[] fArr2 = new float[length];
                int i = 0;
                while (true) {
                    fArr = fArr2;
                    if (i >= length) {
                        break;
                    }
                    fArr2[i] = function1.invoke(Integer.valueOf(i)).floatValue();
                    i++;
                }
                return fArr;
            }
        }
        fArr = null;
        return fArr;
    }

    public final int getInt(String key, int i) {
        Intrinsics.checkNotNullParameter(key, "key");
        Integer valueOf = Integer.valueOf(i);
        Object obj = this.values.get(key);
        Integer num = valueOf;
        if (obj instanceof Integer) {
            num = obj;
        }
        return num.intValue();
    }

    public final int[] getIntArray(String key) {
        int[] iArr;
        Intrinsics.checkNotNullParameter(key, "key");
        final Object obj = this.values.get(key);
        if (obj instanceof Object[]) {
            Object[] objArr = (Object[]) obj;
            if (objArr instanceof Object[]) {
                int length = objArr.length;
                Function1<Integer, Integer> function1 = new Function1<Integer, Integer>(obj) { // from class: androidx.work.Data$getIntArray$$inlined$getTypedArray$1
                    final Object $value;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                        this.$value = obj;
                    }

                    public final Integer invoke(int i) {
                        Object obj2 = ((Object[]) this.$value)[i];
                        if (obj2 != null) {
                            return (Integer) obj2;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
                    }

                    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.lang.Integer] */
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Integer invoke(Integer num) {
                        return invoke(num.intValue());
                    }
                };
                int[] iArr2 = new int[length];
                int i = 0;
                while (true) {
                    iArr = iArr2;
                    if (i >= length) {
                        break;
                    }
                    iArr2[i] = function1.invoke(Integer.valueOf(i)).intValue();
                    i++;
                }
                return iArr;
            }
        }
        iArr = null;
        return iArr;
    }

    public final Map<String, Object> getKeyValueMap() {
        Map<String, Object> unmodifiableMap = Collections.unmodifiableMap(this.values);
        Intrinsics.checkNotNullExpressionValue(unmodifiableMap, "unmodifiableMap(values)");
        return unmodifiableMap;
    }

    public final long getLong(String key, long j) {
        Intrinsics.checkNotNullParameter(key, "key");
        Long valueOf = Long.valueOf(j);
        Object obj = this.values.get(key);
        Long l = valueOf;
        if (obj instanceof Long) {
            l = obj;
        }
        return l.longValue();
    }

    public final long[] getLongArray(String key) {
        long[] jArr;
        Intrinsics.checkNotNullParameter(key, "key");
        final Object obj = this.values.get(key);
        if (obj instanceof Object[]) {
            Object[] objArr = (Object[]) obj;
            if (objArr instanceof Object[]) {
                int length = objArr.length;
                Function1<Integer, Long> function1 = new Function1<Integer, Long>(obj) { // from class: androidx.work.Data$getLongArray$$inlined$getTypedArray$1
                    final Object $value;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                        this.$value = obj;
                    }

                    public final Long invoke(int i) {
                        Object obj2 = ((Object[]) this.$value)[i];
                        if (obj2 != null) {
                            return (Long) obj2;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Long");
                    }

                    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Long, java.lang.Object] */
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Long invoke(Integer num) {
                        return invoke(num.intValue());
                    }
                };
                long[] jArr2 = new long[length];
                int i = 0;
                while (true) {
                    jArr = jArr2;
                    if (i >= length) {
                        break;
                    }
                    jArr2[i] = function1.invoke(Integer.valueOf(i)).longValue();
                    i++;
                }
                return jArr;
            }
        }
        jArr = null;
        return jArr;
    }

    public final String getString(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Object obj = this.values.get(key);
        return obj instanceof String ? (String) obj : null;
    }

    public final String[] getStringArray(String key) {
        String[] strArr;
        Intrinsics.checkNotNullParameter(key, "key");
        final Object obj = this.values.get(key);
        if (obj instanceof Object[]) {
            Object[] objArr = (Object[]) obj;
            if (objArr instanceof Object[]) {
                int length = objArr.length;
                Function1<Integer, String> function1 = new Function1<Integer, String>(obj) { // from class: androidx.work.Data$getStringArray$$inlined$getTypedArray$1
                    final Object $value;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                        this.$value = obj;
                    }

                    public final String invoke(int i) {
                        Object obj2 = ((Object[]) this.$value)[i];
                        if (obj2 != null) {
                            return (String) obj2;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                    }

                    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.lang.String] */
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ String invoke(Integer num) {
                        return invoke(num.intValue());
                    }
                };
                String[] strArr2 = new String[length];
                int i = 0;
                while (true) {
                    strArr = strArr2;
                    if (i >= length) {
                        break;
                    }
                    strArr2[i] = function1.invoke(Integer.valueOf(i));
                    i++;
                }
                return strArr;
            }
        }
        strArr = null;
        return strArr;
    }

    public final /* synthetic */ <T> boolean hasKey$work_runtime_release(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.reifiedOperationMarker(4, "T");
        return hasKeyWithValueOfType(key, Object.class);
    }

    public final <T> boolean hasKeyWithValueOfType(String key, Class<T> klass) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(klass, "klass");
        Object obj = this.values.get(key);
        return obj != null && klass.isAssignableFrom(obj.getClass());
    }

    public int hashCode() {
        Iterator<Map.Entry<String, Object>> it = this.values.entrySet().iterator();
        int i = 0;
        while (true) {
            int i2 = i;
            if (!it.hasNext()) {
                return i2 * 31;
            }
            Map.Entry<String, Object> next = it.next();
            Object value = next.getValue();
            i = i2 + (value instanceof Object[] ? Objects.hashCode(next.getKey()) ^ ArraysKt.contentDeepHashCode((Object[]) value) : next.hashCode());
        }
    }

    public final int size() {
        return this.values.size();
    }

    public final byte[] toByteArray() {
        return Companion.toByteArrayInternalV1(this);
    }

    public String toString() {
        String str = "Data {" + CollectionsKt.joinToString$default(this.values.entrySet(), null, null, null, 0, null, new Function1<Map.Entry<? extends String, ? extends Object>, CharSequence>() { // from class: androidx.work.Data$toString$1$content$1
            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            public final CharSequence invoke2(Map.Entry<String, ? extends Object> entry) {
                Intrinsics.checkNotNullParameter(entry, "<name for destructuring parameter 0>");
                String key = entry.getKey();
                Object value = entry.getValue();
                StringBuilder sb = new StringBuilder();
                sb.append(key);
                sb.append(" : ");
                String str2 = value;
                if (value instanceof Object[]) {
                    str2 = Arrays.toString((Object[]) value);
                    Intrinsics.checkNotNullExpressionValue(str2, "toString(this)");
                }
                sb.append(str2);
                return sb.toString();
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ CharSequence invoke(Map.Entry<? extends String, ? extends Object> entry) {
                return invoke2((Map.Entry<String, ? extends Object>) entry);
            }
        }, 31, null) + "}";
        Intrinsics.checkNotNullExpressionValue(str, "StringBuilder().apply(builderAction).toString()");
        return str;
    }
}
