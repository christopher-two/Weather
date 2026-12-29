package org.christophertwo.weather.features.weather.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class SysInfo(val country: String? = null)
