package com.kaushalpanjee.common.model.response

data class SectionAndPer(
    val wrappedList: List<StatusItem>,
    val responseCode: Int,
    val responseDesc: String,
    val responseMsg: String
)

data class StatusItem(
    val personalStatus: Int,
    val firstLogin: String,
    val imagePath: String,
    val educationalStatus: Int,
    val trainingStatus: Int,
    val seccStatus: Int,
    val addressStatus: Int,
    val employmentStatus: Int,
    val bankingStatus: Int,
    val totalPercentage: Float,
    val isFaceRegistred: String,
    val candidateName: String,
    val aadhaarEnc: String,
    val certFlag: String,
    val stateLgdCode: String,
    val schemeType: String,
    val stateCode: String,
    val ojtFlag: String,
    val cbtExam: String,
    val settledStatus: String,
    val batchEnrollment: String,
    val batchCompletion: String,
    val assessmentStatus: String,
    val certifiedStatus: String,
    val placementStatus: String,
    val candidateCertificate: String








    val cbtExam: String,
    val shgSectionStatus: String

)
