package com.example.mobileagent.MobileController.abs

import com.example.mobileagent.MobileController.model.Action

abstract class MobileController {
    abstract fun control(action: Action)
}