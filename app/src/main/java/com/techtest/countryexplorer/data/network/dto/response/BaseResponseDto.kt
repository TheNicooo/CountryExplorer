package com.techtest.countryexplorer.data.network.dto.response

import com.google.gson.annotations.SerializedName

data class BaseResponseDto<T>(
    @SerializedName("data")
    val data: DataWrapper<T>
)

data class DataWrapper<T>(
    @SerializedName("objects")
    val objects: T?,
    @SerializedName("meta")
    val meta: ApiMeta?
)

data class ApiMeta(
    @SerializedName("total")
    val total: Int?,
    @SerializedName("count")
    val count: Int?,
    @SerializedName("limit")
    val limit: Int?,
    @SerializedName("offset")
    val offset: Int?,
    @SerializedName("more")
    val more: Boolean?,
    @SerializedName("request_id")
    val requestId: String?,
    @SerializedName("duration")
    val duration: Int?
)
