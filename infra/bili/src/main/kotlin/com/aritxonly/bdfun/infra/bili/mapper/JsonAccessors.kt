package com.aritxonly.bdfun.infra.bili.mapper

import org.json.JSONObject
import org.json.JSONArray

fun JSONObject.s(key: String): String {
    if (isNull(key)) return ""
    return optString(key, "").takeIf { it != "null" } ?: ""
}

fun JSONObject.l(key: String): Long = optLong(key, 0L)

fun JSONArray?.objects(): List<JSONObject> {
    if (this == null) return emptyList()
    val result = ArrayList<JSONObject>(length())
    for (i in 0 until length()) {
        optJSONObject(i)?.let(result::add)
    }
    return result
}

/** 接口布尔字段偶尔以 1/"true" 形式返回，optBoolean 读不到，统一容错。 */
fun JSONObject.flag(key: String): Boolean = when (val v = opt(key)) {
    is Boolean -> v
    is Number -> v.toInt() == 1
    is String -> v == "true" || v == "1"
    else -> false
}
