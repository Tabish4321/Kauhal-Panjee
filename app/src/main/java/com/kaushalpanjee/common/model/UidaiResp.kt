package com.kaushalpanjee.common.model

import com.google.gson.annotations.SerializedName
import java.io.Serializable

data class UidaiResp(
    @SerializedName("d")
    val d: String? = null,
    @SerializedName("PostOnAUA_Face_authResult")
    val PostOnAUA_Face_authResult: String? = null
): Serializable