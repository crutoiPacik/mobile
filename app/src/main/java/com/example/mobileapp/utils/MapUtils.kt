package com.example.mobileapp.utils

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.widget.Toast
import com.example.mobileapp.data.model.EducationCenter
import com.example.mobileapp.data.model.EducationCenterRepository

object MapUtils {
    
    fun openYandexMaps(context: Context) {
        try {
            // Попытка открыть Яндекс.Карты
            val yandexMapsIntent = Intent(Intent.ACTION_VIEW).apply {
                data = Uri.parse("yandexmaps://maps.yandex.ru/")
                setPackage("ru.yandex.yandexmaps")
            }
            
            if (yandexMapsIntent.resolveActivity(context.packageManager) != null) {
                context.startActivity(yandexMapsIntent)
            } else {
                // Если Яндекс.Карты не установлены, открываем веб-версию
                openYandexMapsWeb(context)
            }
        } catch (e: Exception) {
            // В случае ошибки открываем веб-версию
            openYandexMapsWeb(context)
        }
    }
    
    fun openYandexMapsWithEducationCenters(context: Context) {
        try {
            val centers = EducationCenterRepository.getAllCenters()
            val center = centers.first() // Берем первый центр как пример
            
            // Попытка открыть Яндекс.Карты с образовательными центрами
            val yandexMapsIntent = Intent(Intent.ACTION_VIEW).apply {
                data = Uri.parse("yandexmaps://maps.yandex.ru/?ll=${center.longitude},${center.latitude}&z=12&l=map")
                setPackage("ru.yandex.yandexmaps")
            }
            
            if (yandexMapsIntent.resolveActivity(context.packageManager) != null) {
                context.startActivity(yandexMapsIntent)
            } else {
                // Если Яндекс.Карты не установлены, открываем веб-версию
                val webIntent = Intent(Intent.ACTION_VIEW).apply {
                    data = Uri.parse("https://yandex.ru/maps/?ll=${center.longitude},${center.latitude}&z=12&l=map")
                }
                context.startActivity(webIntent)
            }
        } catch (e: Exception) {
            Toast.makeText(context, "Не удалось открыть карты", Toast.LENGTH_SHORT).show()
        }
    }
    
    private fun openYandexMapsWeb(context: Context) {
        try {
            val webIntent = Intent(Intent.ACTION_VIEW).apply {
                data = Uri.parse("https://yandex.ru/maps/")
            }
            context.startActivity(webIntent)
        } catch (e: Exception) {
            Toast.makeText(context, "Не удалось открыть карты", Toast.LENGTH_SHORT).show()
        }
    }
    
    fun openYandexMapsWithLocation(context: Context, latitude: Double, longitude: Double, label: String = "") {
        try {
            // Попытка открыть Яндекс.Карты с конкретным местоположением
            val yandexMapsIntent = Intent(Intent.ACTION_VIEW).apply {
                data = Uri.parse("yandexmaps://maps.yandex.ru/?ll=${longitude},${latitude}&z=16&l=map")
                setPackage("ru.yandex.yandexmaps")
            }
            
            if (yandexMapsIntent.resolveActivity(context.packageManager) != null) {
                context.startActivity(yandexMapsIntent)
            } else {
                // Если Яндекс.Карты не установлены, открываем веб-версию
                val webIntent = Intent(Intent.ACTION_VIEW).apply {
                    data = Uri.parse("https://yandex.ru/maps/?ll=${longitude},${latitude}&z=16&l=map")
                }
                context.startActivity(webIntent)
            }
        } catch (e: Exception) {
            Toast.makeText(context, "Не удалось открыть карты", Toast.LENGTH_SHORT).show()
        }
    }
    
    fun openEducationCenterOnMap(context: Context, center: EducationCenter) {
        try {
            val yandexMapsIntent = Intent(Intent.ACTION_VIEW).apply {
                data = Uri.parse("yandexmaps://maps.yandex.ru/?ll=${center.longitude},${center.latitude}&z=16&l=map&pt=${center.longitude},${center.latitude},pm2rdm")
                setPackage("ru.yandex.yandexmaps")
            }
            
            if (yandexMapsIntent.resolveActivity(context.packageManager) != null) {
                context.startActivity(yandexMapsIntent)
            } else {
                val webIntent = Intent(Intent.ACTION_VIEW).apply {
                    data = Uri.parse("https://yandex.ru/maps/?ll=${center.longitude},${center.latitude}&z=16&l=map&pt=${center.longitude},${center.latitude},pm2rdm")
                }
                context.startActivity(webIntent)
            }
        } catch (e: Exception) {
            Toast.makeText(context, "Не удалось открыть карты", Toast.LENGTH_SHORT).show()
        }
    }
    
    fun makePhoneCall(context: Context, phoneNumber: String) {
        try {
            val intent = Intent(Intent.ACTION_DIAL).apply {
                data = Uri.parse("tel:$phoneNumber")
            }
            context.startActivity(intent)
        } catch (e: Exception) {
            Toast.makeText(context, "Не удалось открыть телефон", Toast.LENGTH_SHORT).show()
        }
    }
    
    fun sendEmail(context: Context, email: String) {
        try {
            val intent = Intent(Intent.ACTION_SENDTO).apply {
                data = Uri.parse("mailto:$email")
            }
            context.startActivity(intent)
        } catch (e: Exception) {
            Toast.makeText(context, "Не удалось открыть почту", Toast.LENGTH_SHORT).show()
        }
    }
    
    fun openWebsite(context: Context, website: String) {
        try {
            val url = if (website.startsWith("http")) website else "https://$website"
            val intent = Intent(Intent.ACTION_VIEW).apply {
                data = Uri.parse(url)
            }
            context.startActivity(intent)
        } catch (e: Exception) {
            Toast.makeText(context, "Не удалось открыть сайт", Toast.LENGTH_SHORT).show()
        }
    }
}

