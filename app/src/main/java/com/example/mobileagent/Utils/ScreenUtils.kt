import android.content.Context
import android.content.res.Configuration
import android.content.res.Resources
import android.graphics.Point
import android.os.Build
import android.util.DisplayMetrics
import android.view.WindowManager

object ScreenUtils {

    /**
     * 获取屏幕宽度（像素），应用可用区域[2,5](@ref)
     * 此宽度不包含系统装饰（如状态栏、导航栏）[6](@ref)。
     */
    fun getScreenWidthPx(context: Context): Int {
        val displayMetrics = DisplayMetrics()
        val windowManager = context.getSystemService(Context.WINDOW_SERVICE) as WindowManager
        windowManager.defaultDisplay.getMetrics(displayMetrics)
        return displayMetrics.widthPixels
    }

    /**
     * 获取屏幕高度（像素），应用可用区域[2,5](@ref)
     * 此高度不包含系统装饰（如状态栏、导航栏）[6](@ref)。
     */
    fun getScreenHeightPx(context: Context): Int {
        val displayMetrics = DisplayMetrics()
        val windowManager = context.getSystemService(Context.WINDOW_SERVICE) as WindowManager
        windowManager.defaultDisplay.getMetrics(displayMetrics)
        return displayMetrics.heightPixels
    }

    /**
     * 获取屏幕的实际物理宽度（像素），包含系统装饰[6](@ref)
     * 此方法获取的是屏幕硬件的完整宽度[6](@ref)。
     */
    fun getRealScreenWidthPx(context: Context): Int {
        val windowManager = context.getSystemService(Context.WINDOW_SERVICE) as WindowManager
        return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
            // Android 11 (API 30) 及以上推荐使用 currentWindowMetrics[3](@ref)
            val windowMetrics = windowManager.currentWindowMetrics
            windowMetrics.bounds.width()
        } else {
            // 旧版本使用 getRealMetrics[6](@ref)
            val realMetrics = DisplayMetrics()
            windowManager.defaultDisplay.getRealMetrics(realMetrics)
            realMetrics.widthPixels
        }
    }

    /**
     * 获取屏幕的实际物理高度（像素），包含系统装饰[6](@ref)
     * 此方法获取的是屏幕硬件的完整高度[6](@ref)。
     */
    fun getRealScreenHeightPx(context: Context): Int {
        val windowManager = context.getSystemService(Context.WINDOW_SERVICE) as WindowManager
        return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
            val windowMetrics = windowManager.currentWindowMetrics
            windowMetrics.bounds.height()
        } else {
            val realMetrics = DisplayMetrics()
            windowManager.defaultDisplay.getRealMetrics(realMetrics)
            realMetrics.heightPixels
        }
    }

    /**
     * 通过 Resources 获取屏幕宽度（像素），应用可用区域[2](@ref)
     */
    fun getScreenWidthPxByResources(context: Context): Int {
        return context.resources.displayMetrics.widthPixels
    }

    /**
     * 获取屏幕宽度（dp），应用可用区域[2](@ref)
     * 此值基于设备的屏幕密度，常用于布局。
     */
    fun getScreenWidthDp(context: Context): Int {
        val configuration: Configuration = context.resources.configuration
        return configuration.screenWidthDp
    }

    /**
     * 获取屏幕密度 DPI[1,4](@ref)
     */
    fun getDensityDpi(context: Context): Int {
        val displayMetrics = DisplayMetrics()
        val windowManager = context.getSystemService(Context.WINDOW_SERVICE) as WindowManager
        windowManager.defaultDisplay.getMetrics(displayMetrics)
        return displayMetrics.densityDpi
    }

    /**
     * 获取屏幕密度比例值[2](@ref)
     */
    fun getDensity(context: Context): Float {
        return context.resources.displayMetrics.density
    }

    /**
     * 将 dp 值转换为 px 值，保证尺寸在不同密度屏幕上显示一致[2,5](@ref)
     */
    fun dip2px(context: Context, dpValue: Float): Int {
        val scale = context.resources.displayMetrics.density
        return (dpValue * scale + 0.5f).toInt()
    }

    /**
     * 将 px 值转换为 dp 值[2,5](@ref)
     */
    fun px2dip(context: Context, pxValue: Float): Int {
        val scale = context.resources.displayMetrics.density
        return (pxValue / scale + 0.5f).toInt()
    }
}