package ru.realism.cmp

import platform.UIKit.UIDevice

actual fun platformName(): String {
    val version = UIDevice.currentDevice().systemVersion
    return "iOS $version"
}
