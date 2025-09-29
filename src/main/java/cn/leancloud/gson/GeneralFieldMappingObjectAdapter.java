package cn.leancloud.gson;

import cn.leancloud.utils.StringUtil;
import com.alibaba.idst.nui.FileUtil;
import com.google.gson.FieldNamingPolicy;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.Map;

@Deprecated
/* loaded from: classes.dex */
public class GeneralFieldMappingObjectAdapter<T> extends TypeAdapter<T> {
    private Map<String, Type> canonicalFields = new HashMap();
    private Map<String, Type> displayFields;
    private FieldNamingPolicy fieldNamingPolicy;
    private Class targetClazz;

    public GeneralFieldMappingObjectAdapter(Class cls, Map<String, Type> map, FieldNamingPolicy fieldNamingPolicy) {
        this.targetClazz = cls;
        this.displayFields = map;
        this.fieldNamingPolicy = fieldNamingPolicy;
        if (map != null) {
            for (Map.Entry<String, Type> entry : map.entrySet()) {
                this.canonicalFields.put(toCanonicalName(entry.getKey(), fieldNamingPolicy), entry.getValue());
            }
        }
    }

    private static String toCanonicalName(String str, FieldNamingPolicy fieldNamingPolicy) {
        if (FieldNamingPolicy.IDENTITY == fieldNamingPolicy) {
            return str;
        }
        String str2 = FieldNamingPolicy.LOWER_CASE_WITH_UNDERSCORES == fieldNamingPolicy ? "_" : FieldNamingPolicy.LOWER_CASE_WITH_DASHES == fieldNamingPolicy ? "-" : FieldNamingPolicy.LOWER_CASE_WITH_DOTS == fieldNamingPolicy ? FileUtil.FILE_EXTENSION_SEPARATOR : "";
        if (StringUtil.isEmpty(str) || StringUtil.isEmpty(str2)) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        for (String str3 : str.split(str2)) {
            if (!StringUtil.isEmpty(str3)) {
                if (sb.length() == 0) {
                    sb.append(str3);
                } else {
                    sb.append(str3.substring(0, 1).toUpperCase());
                    sb.append(str3.substring(1).toLowerCase());
                }
            }
        }
        return sb.toString();
    }

    private static String toDisplayName(String str, FieldNamingPolicy fieldNamingPolicy) {
        if (FieldNamingPolicy.IDENTITY == fieldNamingPolicy) {
            return str;
        }
        String str2 = FieldNamingPolicy.LOWER_CASE_WITH_UNDERSCORES == fieldNamingPolicy ? "_" : FieldNamingPolicy.LOWER_CASE_WITH_DASHES == fieldNamingPolicy ? "-" : FieldNamingPolicy.LOWER_CASE_WITH_DOTS == fieldNamingPolicy ? FileUtil.FILE_EXTENSION_SEPARATOR : "";
        if (StringUtil.isEmpty(str) || StringUtil.isEmpty(str2)) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        int i = 0;
        while (i < str.length()) {
            int i2 = i + 1;
            String strSubstring = str.substring(i, i2);
            if (strSubstring.equals(strSubstring.toUpperCase()) && !Character.isDigit(strSubstring.charAt(0))) {
                sb.append(str2);
            }
            sb.append(strSubstring.toLowerCase());
            i = i2;
        }
        return sb.toString();
    }

    @Override // com.google.gson.TypeAdapter
    public T read(JsonReader jsonReader) throws IllegalAccessException, NoSuchFieldException, IOException, SecurityException, IllegalArgumentException {
        try {
            T t = (T) this.targetClazz.newInstance();
            jsonReader.beginObject();
            String strNextName = null;
            while (jsonReader.hasNext()) {
                if (jsonReader.peek().equals(JsonToken.NAME)) {
                    strNextName = jsonReader.nextName();
                }
                Type type = this.displayFields.get(strNextName);
                String canonicalName = toCanonicalName(strNextName, this.fieldNamingPolicy);
                jsonReader.peek();
                try {
                    Field declaredField = t.getClass().getDeclaredField(canonicalName);
                    if (type == null || declaredField == null) {
                        jsonReader.skipValue();
                    } else {
                        declaredField.setAccessible(true);
                        Object objValueOf = type.equals(String.class) ? jsonReader.nextString() : type.equals(Integer.class) ? Integer.valueOf(jsonReader.nextInt()) : type.equals(Boolean.class) ? Boolean.valueOf(jsonReader.nextBoolean()) : type.equals(Character.class) ? jsonReader.nextString() : type.equals(Long.class) ? Long.valueOf(jsonReader.nextLong()) : (type.equals(Float.class) || type.equals(Double.class)) ? Double.valueOf(jsonReader.nextDouble()) : null;
                        declaredField.set(t, objValueOf);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            jsonReader.endObject();
            return t;
        } catch (IllegalAccessException e2) {
            throw new RuntimeException(e2);
        } catch (InstantiationException e3) {
            throw new RuntimeException(e3);
        }
    }

    @Override // com.google.gson.TypeAdapter
    public void write(JsonWriter jsonWriter, T t) throws IllegalAccessException, IOException, SecurityException, IllegalArgumentException {
        jsonWriter.beginObject();
        for (Field field : t.getClass().getDeclaredFields()) {
            field.setAccessible(true);
            String name = field.getName();
            String displayName = toDisplayName(name, this.fieldNamingPolicy);
            Type type = this.canonicalFields.get(name);
            try {
                if (type.equals(Character.class)) {
                    jsonWriter.name(displayName).value(field.getChar(t));
                } else if (type.equals(Boolean.class)) {
                    jsonWriter.name(displayName).value(field.getBoolean(t));
                } else if (type.equals(String.class)) {
                    jsonWriter.name(displayName).value((String) field.get(t));
                } else if (type.equals(Integer.class)) {
                    jsonWriter.name(displayName).value((Integer) field.get(t));
                } else if (type.equals(Long.class)) {
                    jsonWriter.name(displayName).value((Long) field.get(t));
                } else if (type.equals(Float.class)) {
                    jsonWriter.name(displayName).value((Float) field.get(t));
                } else if (type.equals(Double.class)) {
                    jsonWriter.name(displayName).value((Double) field.get(t));
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        jsonWriter.endObject();
        jsonWriter.flush();
    }
}
