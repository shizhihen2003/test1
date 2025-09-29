package cn.leancloud.ops;

import cn.leancloud.LCFile;
import cn.leancloud.LCObject;
import cn.leancloud.LCRelation;
import cn.leancloud.Transformer;
import cn.leancloud.codec.Base64;
import cn.leancloud.gson.ObjectDeserializer;
import cn.leancloud.json.JSONObject;
import cn.leancloud.types.LCGeoPoint;
import cn.leancloud.utils.StringUtil;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public class Utils {
    private static final String typeTag = "__type";

    public static Map<String, Object> createArrayOpMap(String str, String str2, Collection<?> collection) {
        HashMap map = new HashMap();
        map.put("__op", str2);
        ArrayList arrayList = new ArrayList();
        Iterator<?> it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(getParsedObject(it.next()));
        }
        map.put("objects", arrayList);
        HashMap map2 = new HashMap();
        map2.put(str, map);
        return map2;
    }

    public static Map<String, Object> createPointerArrayOpMap(String str, String str2, Collection<LCObject> collection) {
        HashMap map = new HashMap();
        map.put("__op", str2);
        ArrayList arrayList = new ArrayList();
        Iterator<LCObject> it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(mapFromPointerObject(it.next()));
        }
        map.put("objects", arrayList);
        HashMap map2 = new HashMap();
        map2.put(str, map);
        return map2;
    }

    public static byte[] dataFromMap(Map<String, Object> map) {
        return Base64.decode((String) map.get("base64"), 2);
    }

    public static Date dateFromMap(Map<String, Object> map) {
        return StringUtil.dateFromString((String) map.get("iso"));
    }

    public static LCFile fileFromMap(Map<String, Object> map) {
        LCFile lCFile = new LCFile("", "");
        lCFile.resetServerData(map);
        Object obj = map.get("metaData");
        if (obj != null && (obj instanceof Map)) {
            lCFile.getMetaData().putAll((Map) obj);
        }
        return lCFile;
    }

    public static LCGeoPoint geoPointFromMap(Map<String, Object> map) {
        return new LCGeoPoint(((Number) map.get("latitude")).doubleValue(), ((Number) map.get("longitude")).doubleValue());
    }

    public static List getObjectFrom(Collection collection) {
        ArrayList arrayList = new ArrayList();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(getObjectFrom(it.next()));
        }
        return arrayList;
    }

    public static List getParsedList(Collection collection) {
        ArrayList arrayList = new ArrayList(collection.size());
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(getParsedObject(it.next()));
        }
        return arrayList;
    }

    public static Map<String, Object> getParsedMap(Map<String, Object> map) {
        return getParsedMap(map, false);
    }

    public static Object getParsedObject(Object obj) {
        return getParsedObject(obj, false);
    }

    public static Map<String, Object> makeCompletedRequest(String str, String str2, String str3, Map<String, Object> map) {
        if (map == null || StringUtil.isEmpty(str2) || StringUtil.isEmpty(str3)) {
            return null;
        }
        map.put(BaseOperation.KEY_INTERNAL_ID, str);
        HashMap map2 = new HashMap();
        map2.put(BaseOperation.KEY_BODY, map);
        map2.put(BaseOperation.KEY_PATH, str2);
        map2.put(BaseOperation.KEY_HTTP_METHOD, str3);
        return map2;
    }

    public static Map<String, Object> mapFromAVObject(LCObject lCObject, boolean z) {
        HashMap map = new HashMap();
        map.put(LCObject.KEY_CLASSNAME, lCObject.internalClassName());
        if (!StringUtil.isEmpty(lCObject.getObjectId())) {
            map.put("objectId", lCObject.getObjectId());
        }
        if (z) {
            map.put(typeTag, "Object");
            Map<String, Object> parsedMap = getParsedMap(lCObject.getServerData(), false);
            if (parsedMap != null && !parsedMap.isEmpty()) {
                map.putAll(parsedMap);
            }
        } else {
            map.put(typeTag, "Pointer");
        }
        return map;
    }

    public static Map<String, Object> mapFromByteArray(byte[] bArr) {
        HashMap map = new HashMap();
        map.put(typeTag, "Bytes");
        map.put("base64", Base64.encodeToString(bArr, 2));
        return map;
    }

    public static Map<String, Object> mapFromDate(Date date) {
        HashMap map = new HashMap();
        map.put(typeTag, "Date");
        map.put("iso", StringUtil.stringFromDate(date));
        return map;
    }

    public static Map<String, Object> mapFromFile(LCFile lCFile) {
        HashMap map = new HashMap();
        map.put(typeTag, LCFile.CLASS_NAME);
        map.put("metaData", lCFile.getMetaData());
        map.put("id", lCFile.getName());
        return map;
    }

    public static Map<String, Object> mapFromGeoPoint(LCGeoPoint lCGeoPoint) {
        HashMap map = new HashMap();
        map.put(typeTag, "GeoPoint");
        map.put("latitude", Double.valueOf(lCGeoPoint.getLatitude()));
        map.put("longitude", Double.valueOf(lCGeoPoint.getLongitude()));
        return map;
    }

    public static Map<String, Object> mapFromPointerObject(LCObject lCObject) {
        return mapFromAVObject(lCObject, false);
    }

    public static LCRelation objectFromRelationMap(Map<String, Object> map) {
        return new LCRelation((String) map.get(LCObject.KEY_CLASSNAME));
    }

    public static LCObject parseObjectFromMap(Map<String, Object> map) {
        LCObject lCObjectObjectFromClassName = Transformer.objectFromClassName((String) map.get(LCObject.KEY_CLASSNAME));
        map.remove(typeTag);
        lCObjectObjectFromClassName.resetServerData(map);
        return lCObjectObjectFromClassName;
    }

    public static Map<String, Object> getParsedMap(Map<String, Object> map, boolean z) {
        HashMap map2 = new HashMap(map.size());
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            map2.put(entry.getKey(), getParsedObject(entry.getValue(), z));
        }
        return map2;
    }

    public static Object getParsedObject(Object obj, boolean z) {
        if (obj == null) {
            return null;
        }
        return obj instanceof Map ? getParsedMap((Map) obj, z) : obj instanceof Collection ? getParsedList((Collection) obj, z) : obj instanceof LCObject ? !z ? mapFromPointerObject((LCObject) obj) : mapFromAVObject((LCObject) obj, true) : obj instanceof LCGeoPoint ? mapFromGeoPoint((LCGeoPoint) obj) : obj instanceof Date ? mapFromDate((Date) obj) : obj instanceof byte[] ? mapFromByteArray((byte[]) obj) : obj instanceof LCFile ? mapFromFile((LCFile) obj) : obj;
    }

    public static Object getObjectFrom(Map<String, Object> map) {
        String str;
        Object obj = map.get(typeTag);
        if (obj != null && (obj instanceof String)) {
            map.remove(typeTag);
            if (!obj.equals("Pointer") && !obj.equals("Object")) {
                if (obj.equals("GeoPoint")) {
                    return geoPointFromMap(map);
                }
                if (obj.equals("Bytes")) {
                    return dataFromMap(map);
                }
                if (obj.equals("Date")) {
                    return dateFromMap(map);
                }
                if (obj.equals("Relation")) {
                    return objectFromRelationMap(map);
                }
                return obj.equals("File") ? fileFromMap(map) : map;
            }
            LCObject lCObjectObjectFromClassName = Transformer.objectFromClassName((String) map.get(LCObject.KEY_CLASSNAME));
            map.remove(LCObject.KEY_CLASSNAME);
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                if (!(value instanceof String) && !(value instanceof Number) && !(value instanceof Boolean) && !(value instanceof Byte) && !(value instanceof Character)) {
                    if (!(value instanceof Map) && !(value instanceof JSONObject)) {
                        if (value instanceof Collection) {
                            lCObjectObjectFromClassName.getServerData().put(key, getObjectFrom(value));
                        } else if (value != null) {
                            lCObjectObjectFromClassName.getServerData().put(key, value);
                        }
                    } else {
                        lCObjectObjectFromClassName.getServerData().put(key, getObjectFrom(value));
                    }
                } else {
                    lCObjectObjectFromClassName.getServerData().put(key, value);
                }
            }
            return lCObjectObjectFromClassName;
        }
        if (map.containsKey(LCObject.KEY_CLASSNAME) && map.containsKey(ObjectDeserializer.KEY_SERVERDATA)) {
            LCObject lCObjectObjectFromClassName2 = Transformer.objectFromClassName((String) (map.containsKey(LCObject.KEY_CLASSNAME) ? map.get(LCObject.KEY_CLASSNAME) : map.get("@type")));
            Map map2 = (Map) map.get(ObjectDeserializer.KEY_SERVERDATA);
            if (map2.containsKey(LCObject.KEY_CLASSNAME)) {
                map2.remove(LCObject.KEY_CLASSNAME);
            }
            HashMap map3 = new HashMap();
            for (Map.Entry entry2 : map2.entrySet()) {
                String str2 = (String) entry2.getKey();
                Object value2 = entry2.getValue();
                if (!(value2 instanceof String) && !(value2 instanceof Number) && !(value2 instanceof Boolean) && !(value2 instanceof Byte) && !(value2 instanceof Character)) {
                    if (!(value2 instanceof Map) && !(value2 instanceof JSONObject)) {
                        if (value2 instanceof Collection) {
                            map3.put(str2, getObjectFrom(value2));
                        } else if (value2 != null) {
                            map3.put(str2, value2);
                        }
                    } else {
                        map3.put(str2, getObjectFrom(value2));
                    }
                } else {
                    map3.put(str2, value2);
                }
            }
            lCObjectObjectFromClassName2.resetServerData(map3);
            return lCObjectObjectFromClassName2;
        }
        if (map.containsKey("@type") && (map.get("@type") instanceof String) && (str = (String) map.get("@type")) != null && str.startsWith("cn.leancloud.")) {
            try {
                LCObject lCObject = (LCObject) Class.forName(str).newInstance();
                map.remove("@type");
                HashMap map4 = new HashMap();
                for (Map.Entry<String, Object> entry3 : map.entrySet()) {
                    String key2 = entry3.getKey();
                    Object value3 = entry3.getValue();
                    if (!(value3 instanceof String) && !(value3 instanceof Number) && !(value3 instanceof Boolean) && !(value3 instanceof Byte) && !(value3 instanceof Character)) {
                        if (!(value3 instanceof Map) && !(value3 instanceof JSONObject)) {
                            if (value3 instanceof Collection) {
                                map4.put(key2, getObjectFrom(value3));
                            } else if (value3 != null) {
                                map4.put(key2, value3);
                            }
                        } else {
                            map4.put(key2, getObjectFrom(value3));
                        }
                    } else {
                        map4.put(key2, value3);
                    }
                }
                lCObject.resetServerData(map4);
                return lCObject;
            } catch (ClassNotFoundException e) {
                e.printStackTrace();
            } catch (IllegalAccessException e2) {
                e2.printStackTrace();
            } catch (InstantiationException e3) {
                e3.printStackTrace();
            }
        }
        HashMap map5 = new HashMap(map.size());
        for (Map.Entry<String, Object> entry4 : map.entrySet()) {
            map5.put(entry4.getKey(), getObjectFrom(entry4.getValue()));
        }
        return map5;
    }

    public static List getParsedList(Collection collection, boolean z) {
        if (!z) {
            return getParsedList(collection);
        }
        ArrayList arrayList = new ArrayList(collection.size());
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(getParsedObject(it.next(), true));
        }
        return arrayList;
    }

    public static Object getObjectFrom(Object obj) {
        if (obj instanceof Collection) {
            return getObjectFrom((Collection) obj);
        }
        return ((obj instanceof Map) || (obj instanceof JSONObject)) ? getObjectFrom((Map<String, Object>) obj) : obj;
    }
}
