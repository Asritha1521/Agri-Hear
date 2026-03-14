package com.example.agrihear

import android.content.Context
import org.json.JSONObject

object DataManager {

    private fun readJSON(context: Context, fileName: String): JSONObject {
        val jsonString = context.assets.open(fileName)
            .bufferedReader()
            .use { it.readText() }

        return JSONObject(jsonString)
    }

    fun getCropAdvice(context: Context, crop: String): String {
        val data = readJSON(context, "crop_guide.json")
        val cropData = data.getJSONObject(crop)
        return cropData.getString("fertilizer")
    }

    fun getMarketPrice(context: Context, crop: String): String {
        val data = readJSON(context, "market_prices.json")
        val cropData = data.getJSONObject(crop)
        return cropData.getString("price")
    }

    fun getPestAlert(context: Context, crop: String): String {
        val data = readJSON(context, "pest_alerts.json")
        val cropData = data.getJSONObject(crop)
        return cropData.getString("pest")
    }
}