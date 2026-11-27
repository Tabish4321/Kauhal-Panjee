package com.kaushalpanjee.core.data.remote

import com.example.myapplication.CBT.api.CbtQuestionsResponse
import com.kaushalpanjee.common.model.response.CbtAnsersSubmit
import com.kaushalpanjee.common.model.response.SubmitExamResponse
import com.kaushalpanjee.common.model.SendMobileOTPResponse
import com.kaushalpanjee.common.model.SendOTPRequest
import com.kaushalpanjee.common.model.SendOtpEmailReq
import com.kaushalpanjee.common.model.StateDataResponse
import com.kaushalpanjee.common.model.StateListReq
import com.kaushalpanjee.core.util.ApiConstant
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Query
import retrofit2.http.Url
import com.kaushalpanjee.common.model.UidaiKycRequest
import com.kaushalpanjee.common.model.UidaiResp
import com.kaushalpanjee.common.model.Unnati
import com.kaushalpanjee.common.model.request.AadhaarCheckForgot
import com.kaushalpanjee.common.model.request.AadhaarCheckReq
import com.kaushalpanjee.common.model.request.AadhaarRekycReq
import com.kaushalpanjee.common.model.request.AddressInsertReq
import com.kaushalpanjee.common.model.request.AdharDetailsReq
import com.kaushalpanjee.common.model.request.AebasReq
import com.kaushalpanjee.common.model.request.BankListReq
import com.kaushalpanjee.common.model.request.BankLoanReq
import com.kaushalpanjee.common.model.request.BankingInsertReq
import com.kaushalpanjee.common.model.request.BankingReq
import com.kaushalpanjee.common.model.request.BannerReq
import com.kaushalpanjee.common.model.request.BlockReq
import com.kaushalpanjee.common.model.request.CandidateReq
import com.kaushalpanjee.common.model.request.CbtQuestionsReq
import com.kaushalpanjee.common.model.request.ChangePassReq
import com.kaushalpanjee.common.model.request.DistrictReq
import com.kaushalpanjee.common.model.request.EducationalInsertReq
import com.kaushalpanjee.common.model.request.EmploymentInsertReq
import com.kaushalpanjee.common.model.request.FaceCheckReq
import com.kaushalpanjee.common.model.request.GetLoginIdNdPassReq
import com.kaushalpanjee.common.model.request.GetSearchTraining
import com.kaushalpanjee.common.model.request.GramPanchayatReq
import com.kaushalpanjee.common.model.request.ImageChangeReq
import com.kaushalpanjee.common.model.request.InsertAadhaarTxnReq
import com.kaushalpanjee.common.model.request.InsertAccountConsentRequest
import com.kaushalpanjee.common.model.request.InsertBankConsentReq
import com.kaushalpanjee.common.model.request.InsertBankLoanReq
import com.kaushalpanjee.common.model.request.InsertOjtReq
import com.kaushalpanjee.common.model.request.InsertTrainingCenterReq
import com.kaushalpanjee.common.model.request.InstituteCourseReq
import com.kaushalpanjee.common.model.request.LoginReq
import com.kaushalpanjee.common.model.request.LogoutRequest
import com.kaushalpanjee.common.model.request.OrgInstituteReq
import com.kaushalpanjee.common.model.request.PersonalInsertReq
import com.kaushalpanjee.common.model.request.PiaListReq
import com.kaushalpanjee.common.model.request.PiaTradeReq
import com.kaushalpanjee.common.model.request.PiaTrainingCenterReq
import com.kaushalpanjee.common.model.request.SaveShgMobReq
import com.kaushalpanjee.common.model.request.SeccInsertReq
import com.kaushalpanjee.common.model.request.SeccReq
import com.kaushalpanjee.common.model.request.SectionAndPerReq
import com.kaushalpanjee.common.model.request.SectorRequest
import com.kaushalpanjee.common.model.request.ShgValidateReq
import com.kaushalpanjee.common.model.request.TechDomainReq
import com.kaushalpanjee.common.model.request.TechQualification
import com.kaushalpanjee.common.model.request.TokenReq
import com.kaushalpanjee.common.model.request.TradeSearchReq
import com.kaushalpanjee.common.model.request.TrainingCenterReq
import com.kaushalpanjee.common.model.request.TrainingInsertReq
import com.kaushalpanjee.common.model.request.TrainingSearch
import com.kaushalpanjee.common.model.request.ULBReq
import com.kaushalpanjee.common.model.request.UnnatiRequest
import com.kaushalpanjee.common.model.request.UnnatilistReq
import com.kaushalpanjee.common.model.request.UpdateEmailReq
import com.kaushalpanjee.common.model.request.UpdatePasswordForReq
import com.kaushalpanjee.common.model.request.UserCreationReq
import com.kaushalpanjee.common.model.request.ValidateOtpReq
import com.kaushalpanjee.common.model.request.VillageReq
import com.kaushalpanjee.common.model.request.WardReq
import com.kaushalpanjee.common.model.request.getShgDetailsReq
import com.kaushalpanjee.common.model.request.getShgReq
import com.kaushalpanjee.common.model.response.AadhaarCheckForRes
import com.kaushalpanjee.common.model.response.AadhaarCheckRes
import com.kaushalpanjee.common.model.response.AadhaarDetailRes
import com.kaushalpanjee.common.model.response.AadhaarEkycRes
import com.kaushalpanjee.common.model.response.AebasRes
import com.kaushalpanjee.common.model.response.BankListResponse
import com.kaushalpanjee.common.model.response.BankingRes
import com.kaushalpanjee.common.model.response.BannerResponse
import com.kaushalpanjee.common.model.response.BlockResponse
import com.kaushalpanjee.common.model.response.CandidateDetails
import com.kaushalpanjee.common.model.response.CreateTicketResponse
import com.kaushalpanjee.common.model.response.CreateUserRes
import com.kaushalpanjee.common.model.response.DistrictResponse
import com.kaushalpanjee.common.model.response.FaceResponse
import com.kaushalpanjee.common.model.response.ForgotIdOtpRes
import com.kaushalpanjee.common.model.response.GetDetailsBankLoanRes
import com.kaushalpanjee.common.model.response.InsertOjtRes
import com.kaushalpanjee.common.model.response.InsertRes
import com.kaushalpanjee.common.model.response.InsertTrainingCenterRes
import com.kaushalpanjee.common.model.response.InstituteCourseRes
import com.kaushalpanjee.common.model.response.JobcardResponse
import com.kaushalpanjee.common.model.response.LanguageList
import com.kaushalpanjee.common.model.response.LoginRes
import com.kaushalpanjee.common.model.response.LogoutResponse
import com.kaushalpanjee.common.model.response.OrgInstituteRes
import com.kaushalpanjee.common.model.response.OtpValidateResponse
import com.kaushalpanjee.common.model.response.PiaListResponse
import com.kaushalpanjee.common.model.response.PiaTrainingCenterRes
import com.kaushalpanjee.common.model.response.PiaTrainingRes
import com.kaushalpanjee.common.model.response.SaveShgRes
import com.kaushalpanjee.common.model.response.SeccDetailsRes
import com.kaushalpanjee.common.model.response.SectionAndPer
import com.kaushalpanjee.common.model.response.SectorResponse
import com.kaushalpanjee.common.model.response.ShgValidateRes
import com.kaushalpanjee.common.model.response.TechQualificationRes
import com.kaushalpanjee.common.model.response.TechnicalEduDomain
import com.kaushalpanjee.common.model.response.TokenRes
import com.kaushalpanjee.common.model.response.TradeSearchRes
import com.kaushalpanjee.common.model.response.TrainingCenterRes
import com.kaushalpanjee.common.model.response.UlbRes
import com.kaushalpanjee.common.model.response.UnnatiListResponse
import com.kaushalpanjee.common.model.response.UpdateEmailRes
import com.kaushalpanjee.common.model.response.UpdatePasswordForRes
import com.kaushalpanjee.common.model.response.VillageResponse
import com.kaushalpanjee.common.model.response.WardRes
import com.kaushalpanjee.common.model.response.WhereHaveYouHeardRes
import com.kaushalpanjee.common.model.response.getShgDetailsRes
import com.kaushalpanjee.common.model.response.getShgRes
import com.kaushalpanjee.common.model.response.grampanchayatResponse
import com.kaushalpanjee.core.util.ApiConstant.API_APPROVECONDIDATE
import com.kaushalpanjee.core.util.ApiConstant.API_GET_BANKLIST
import com.kaushalpanjee.core.util.ApiConstant.API_NOTIFICATION
import com.kaushalpanjee.notification.with_api.model.req.InvitationApprovalRequest
import com.kaushalpanjee.notification.with_api.model.res.NotificationListResponse
import okhttp3.MultipartBody
import okhttp3.RequestBody
import okhttp3.ResponseBody
import retrofit2.http.Field
import retrofit2.http.FormUrlEncoded
import retrofit2.http.Header
import retrofit2.http.Headers
import retrofit2.http.Multipart
import retrofit2.http.Part

interface AppLevelApi {


    @POST(ApiConstant.API_LOGIN)
    suspend fun getLoginAPI(@Body loginReq: LoginReq):LoginRes


    @POST(ApiConstant.API_CREATE_USER)
    suspend fun getCreateUserAPI(@Body creationReq: UserCreationReq):CreateUserRes




    @POST(ApiConstant.API_OTP_STATE)
    suspend fun getOtpStateListAPI(
        @Header("CandidateId") token: String,
        @Body stateListReq: StateListReq):StateDataResponse






    @POST(ApiConstant.API_STATE)
    suspend fun getStateListAPI(
        @Body stateListReq: StateListReq):StateDataResponse

    @POST(ApiConstant.GET_TOKEN_GENERATE)
    suspend fun getToken(@Body tokenReq: TokenReq):TokenRes

    @POST(ApiConstant.API_Aadhaar_FORGOT)
    suspend fun checkAadhaarFor(@Body aadhaarCheckForgot: AadhaarCheckForgot):AadhaarCheckForRes

    @POST(ApiConstant.API_Aadhaar_FORGOT_Update)
    suspend fun updatePasswordForget(@Body updatePasswordForReq: UpdatePasswordForReq):UpdatePasswordForRes


    @POST(ApiConstant. API_SMS_OTP)
    suspend fun sendMobileOTP(@Body sendOTPRequest: SendOTPRequest):SendMobileOTPResponse


    @POST(ApiConstant.API_EMAIL_OTP)
    suspend fun sendEmailTP(@Body sendOtpEmailReq: SendOtpEmailReq):SendMobileOTPResponse


    @POST(ApiConstant.API_UNNATI)
    suspend fun getUnnati(@Body languageString: UnnatiRequest): Unnati

    @POST(ApiConstant.Forgot_PASSWORD_OTP)
    suspend fun getChangePassOtp(@Body getLoginIdNdPassReq: GetLoginIdNdPassReq):ForgotIdOtpRes



    @POST(ApiConstant.GET_LOGINID_PASS)
    suspend fun getLoginIdPass(@Body getLoginIdNdPassReq: GetLoginIdNdPassReq):InsertRes


    @POST(ApiConstant.LANGUAGE_LIST)
    suspend fun getLanguageListAPI(@Body appVersion :String):LanguageList

    @POST(ApiConstant.API_OTP_VALIDATE)
    suspend fun getOtpValidateApi(@Body validateOtpReq: ValidateOtpReq): OtpValidateResponse

    @POST(ApiConstant.API_OTP_checkUserExistance)
    suspend fun getAadhaarCheck(@Body aadhaarCheckReq: AadhaarCheckReq):AadhaarCheckRes



    @POST(ApiConstant.API_PIA_LIST)
    suspend fun getPiaOrgList(@Header("Authorization") token: String,
                              @Body piaListReq: PiaListReq): PiaListResponse



    @POST(ApiConstant.API_PIA_TRAINING_CENTER)
    suspend fun getTrainingList(@Header("Authorization") token: String,
                                @Body piaTrainingCenterReq: PiaTrainingCenterReq): PiaTrainingCenterRes




    @POST(ApiConstant.API_PIA_TRADE)
    suspend fun getTrainingList(@Header("Authorization") token: String,
                                @Body piaTradeReq: PiaTradeReq): PiaTrainingRes




    @POST(ApiConstant.API_INSTITUTE)
    suspend fun getInstituteList(@Header("Authorization") token: String,
                                 @Body orgInstituteReq: OrgInstituteReq): OrgInstituteRes


    @POST(ApiConstant.API_INSTITUTE_COURSE)
    suspend fun getInstituteCourseList(@Header("Authorization") token: String,
                                       @Body instituteCourseReq: InstituteCourseReq): InstituteCourseRes


    @GET(API_NOTIFICATION)
    suspend fun getNotifications(
        @Query("candidateId") candidateId: String,
        @Query("page") page
        : Int,
        @Query("size") size: Int
    ): NotificationListResponse

    @POST(API_APPROVECONDIDATE)
    suspend fun invitationApproved(@Header("Authorization") token: String,
                                   @Body invitation: InvitationApprovalRequest): ResponseBody


    @POST(ApiConstant.API_INSERT_AADHAAR_TXN)
    suspend fun insertAadhaarTxn(@Body insertAadhaarTxnReq: InsertAadhaarTxnReq): InsertRes




    @POST(ApiConstant.API_TECH_EDUCATION)
    suspend fun getTechEducationAPI(@Header("Authorization") token: String,
                                    @Body techQualification: TechQualification):TechQualificationRes


    @POST(ApiConstant.API_ULB)
    suspend fun getUlbAPI(@Header("Authorization") token: String,
                                    @Body ulbReq: ULBReq):UlbRes

    @POST(ApiConstant.API_WARD)
    suspend fun getWardAPI(@Header("Authorization") token: String,
                          @Body wardReq: WardReq):WardRes


    @POST(ApiConstant.API_Update_CANDIDATE_EMAIL)
    suspend fun getUpdateEmailAPI(@Header("Authorization") token: String,
                                    @Body updateEmailReq: UpdateEmailReq):UpdateEmailRes
    @POST(ApiConstant.API_TECH_EDUCATION_DOMAIN)
    suspend fun getTechEducationDomainAPI(@Header("Authorization") token: String,
                                          @Body techDomainReq: TechDomainReq):TechnicalEduDomain

    @POST(ApiConstant.API_WHERE_HAVE_U_HEARD)
    suspend fun getWhereHaveYouHeardAPI(@Header("Authorization") token: String,

                                        @Body stateListReq: StateListReq ):WhereHaveYouHeardRes



    @POST(ApiConstant.API_DISTRICT)
    suspend fun getDistrictListAPI(@Header("Authorization") token: String,
                                   @Body districtReq: DistrictReq):DistrictResponse

    @POST(ApiConstant.API_DISTRICT)
    suspend fun getDistrictPreListAPI(@Header("Authorization") token: String,
                                      @Body districtReq: DistrictReq):DistrictResponse






    @POST(ApiConstant.API_BLOCK)
    suspend fun getBlockListAPI(@Header("Authorization") token: String,
                                @Body blockReq: BlockReq):BlockResponse

    @POST(ApiConstant.API_BLOCK)
    suspend fun getBlockPerListAPI(@Header("Authorization") token: String,
                                   @Body blockReq: BlockReq):BlockResponse





    @POST(ApiConstant.API_GP)
    suspend fun getGpListAPI(@Header("Authorization") token: String,
                             @Body gramPanchayatReq: GramPanchayatReq):grampanchayatResponse

    @POST(ApiConstant.API_GP)
    suspend fun getGpPerListAPI(@Header("Authorization") token: String,
                                @Body gramPanchayatReq: GramPanchayatReq):grampanchayatResponse




        @POST(ApiConstant.API_VILLAGE)
        suspend fun getVillageListAPI(@Header("Authorization") token: String,
                                      @Body villageReq: VillageReq):VillageResponse



    @POST(ApiConstant.API_VILLAGE)
    suspend fun getVillagePerListAPI(@Header("Authorization") token: String,
                                     @Body villageReq: VillageReq):VillageResponse


    @POST(ApiConstant.API_AADHAAR_DETAILS)
    suspend fun getAadhaarListAPI(@Header("Authorization") token: String,
                                  @Body adharDetailsReq: AdharDetailsReq):AadhaarDetailRes



    @POST(ApiConstant.API_SECC_DETAILS)
    suspend fun getSeccListAPI(@Header("Authorization") token: String,
                               @Body seccReq: SeccReq):SeccDetailsRes


    @POST(ApiConstant.API_SECTION_PERCENTAGE)
    suspend fun getSecctionAndPerAPI(@Header("Authorization") token: String,
                                     @Body sectionAndPerReq: SectionAndPerReq):SectionAndPer



    @POST(ApiConstant.BANK_DETAILS)
    suspend fun getBankDetailsAPI(@Header("Authorization") token: String,
                                  @Body bankingReq: BankingReq ):BankingRes




    @POST(ApiConstant.API_INSERT)
    suspend fun insertPersonalDataAPI(@Header("Authorization") token: String,
                                      @Body personalInsertReq: PersonalInsertReq ):InsertRes


    @POST(ApiConstant.API_INSERT)
    suspend fun insertAddressAPI(@Header("Authorization") token: String,
                                 @Body addressInsertReq: AddressInsertReq ):InsertRes



    @POST(ApiConstant.API_INSERT)
    suspend fun insertSeccAPI(@Header("Authorization") token: String,
                              @Body seccInsertReq: SeccInsertReq ):InsertRes



    @POST(ApiConstant.API_INSERT)
    suspend fun insertEducatio0nAPI(@Header("Authorization") token: String,
                                    @Body educationalInsertReq: EducationalInsertReq ):InsertRes



    @POST(ApiConstant.API_INSERT)
    suspend fun insertEmploymentAPI(@Header("Authorization") token: String,
                                    @Body employmentInsertReq: EmploymentInsertReq):InsertRes



    @POST(ApiConstant.API_INSERT)
    suspend fun insertTrainingAPI(@Header("Authorization") token: String,
                                  @Body trainingInsertReq: TrainingInsertReq ):InsertRes



    @POST(ApiConstant.API_INSERT)
    suspend fun insertBankingAPI(@Header("Authorization") token: String,
                                 @Body bankingInsertReq: BankingInsertReq):InsertRes






    @POST(ApiConstant.API_SECTOR)
    suspend fun getSectorListAPI(@Header("Authorization") token: String,
                                 @Body techQualification: SectorRequest):SectorResponse



    @POST(ApiConstant.API_SEARCH_TRADE)
    suspend fun getTradeListAPI(@Header("Authorization") token: String,
                                @Body tradeReq: TradeSearchReq):TradeSearchRes


    @POST(ApiConstant.API_TRAINING_SEARCH)
    suspend fun getTrainingSearchAPI(@Header("Authorization") token: String,
                                     @Body trainingSearch: TrainingSearch):TrainingCenterRes




    @POST(ApiConstant.INSERT_CONSENT)
    suspend fun insertBankAcConsent(@Header("Authorization") token: String,
                                     @Body insertAccountConsentRequest: InsertAccountConsentRequest): InsertRes






    @POST(ApiConstant.API_TRAINING_LIST)
    suspend fun getTrainingListAPI(@Header("Authorization") token: String,
                                   @Body trainingCenterReq: TrainingCenterReq):TrainingCenterRes

    @POST(ApiConstant.API_GET_SEARCH_TRAINING)
    suspend fun getSelectedTrainingListAPI(@Header("Authorization") token: String,
                                           @Body getSearchTraining: GetSearchTraining):TrainingCenterRes




    @POST(ApiConstant.API_CANDIDATE_DETAILS)
    suspend fun getCandidateDetailsAPI(@Header("Authorization") token: String,
                                       @Body candidateReq: CandidateReq):CandidateDetails




    @POST(ApiConstant.API_CHANGE_IMAGE_CANDIDATE)
    suspend fun getImageChangeAPI(@Header("Authorization") token: String,
                                  @Body imageChangeReq: ImageChangeReq):InsertRes



    @POST(ApiConstant.API_CHANGE_PASSWORD)
    suspend fun getChangePass(@Header("Authorization") token: String,
                              @Body changePassReq: ChangePassReq):InsertRes

    @POST(ApiConstant.API_LOGOUT)
    suspend fun getLogout(@Header("Authorization") token: String,
                          @Body logoutRequest: LogoutRequest): LogoutResponse



    @POST(ApiConstant.API_UPDATE_FACE)
    suspend fun updateFaceApi(@Header("Authorization") token: String,
                              @Body faceCheckReq: FaceCheckReq):FaceResponse

    @POST(ApiConstant.API_UPDATE_Aadhaar)
    suspend fun aadhaarRekycApi(@Header("Authorization") token: String,
                                @Body aadhaarRekycReq: AadhaarRekycReq):AadhaarEkycRes


    @POST(ApiConstant.API_UNNATI_SCHEME)
    suspend fun unnatiScheneListApi(@Header("Authorization") token: String,
                                @Body unnatilistReq: UnnatilistReq):UnnatiListResponse




    @POST
    suspend fun postOnAUAFaceAuthNREGA(
        @Url url: String,
        @Body request: UidaiKycRequest
    ): Response<UidaiResp>


    @POST
    suspend fun shgValidateAPI(
        @Url url: String,
        @Body request: ShgValidateReq
    ): Response<ShgValidateRes>

    @FormUrlEncoded
    @POST
    @Headers("Content-Type: application/x-www-form-urlencoded")
    suspend fun checkJobcard(
        @Url url: String, // Full URL passed manually
        @Header("username") username: String,
        @Header("password") password: String,
        @Field("jobcardno", encoded = true) jobcardNo: String
    ): Response<JobcardResponse>

    @POST(ApiConstant.API_OTP_getBanner)
    suspend fun getBannerAPI(@Header("Authorization") token: String,
                             @Body bannerReq: BannerReq): BannerResponse




    @POST(ApiConstant.API_INSERT_OJT_ATTENDANCE)
    suspend fun insertOjtAttendance( @Header("Authorization") token: String,
                                     @Body insertOjtReq: InsertOjtReq): InsertOjtRes




    @POST(ApiConstant.API_INSERT_TRAINING_CENTER)
    suspend fun insertTrainingCenter( @Header("Authorization") token: String,
        @Body insertTrainingCenterReq: InsertTrainingCenterReq ): InsertTrainingCenterRes



    @POST(API_GET_BANKLIST)
    suspend fun getBankListAPI(
        @Header("Authorization") token: String,
        @Body req: BankListReq
    ): BankListResponse




    @POST(ApiConstant.API_GET_DETAILS_FOR_BANK_LOAN)
    suspend fun getBankLoanDetails( @Header("Authorization") token: String,
                                 @Body bankLoanReq: BankLoanReq  ) : GetDetailsBankLoanRes



    @POST(ApiConstant.API_INSERT_FOR_BANK_LOAN)
    suspend fun insertBankLoanDetails( @Header("Authorization") token: String,
                                    @Body insertBankLoanReq: InsertBankLoanReq  ) : InsertRes





    @POST(ApiConstant.API_CANDIDATE_AEBAS_DETAIL)
    suspend fun getAebasDetails( @Header("Authorization") token: String,
                                   @Body aebasReq: AebasReq  ) : AebasRes



    @POST(ApiConstant.CBTGETQUESTION)
    suspend fun getCbtExam(
        @Header("Authorization") token: String,
        @Body cbtQuestionsReq: CbtQuestionsReq
    ): CbtQuestionsResponse


    @POST(ApiConstant.CBTSUBMITANSWERS)
    suspend fun submitExam(
        @Header("Authorization") token: String,
        @Body cbtAnsersSubmit: CbtAnsersSubmit
    ): SubmitExamResponse


    @Multipart
    @POST(ApiConstant.CREATE_TICKET)
    suspend fun createTicket(
        @Header("Authorization") header: String,
        @Part("data") data: RequestBody,
        @Part file: MultipartBody.Part?
    ): CreateTicketResponse


    // 1. Get SHG list by selected State, Block and GP
    @POST(ApiConstant.API_GET_SHG_BY_BLOCK)
    suspend fun getShgByBlock(
        @Header("Authorization") header: String,
        @Body getShgReq: getShgReq
    ): getShgRes


    // Get SHG Details
    @Headers(
        "x-api-key: rs_48573159e0340e2154585607bf206271af041e932bb5c08f315718f70938ace6",
        "x-service-id: RS-SVC-A5A401BFD29F3D29"
    )
    @POST(ApiConstant.API_GET_SHG_DETAILS)
    suspend fun getShgDetails(
        @Header("Authorization") header: String,
        @Body getShgDetailsReq: getShgDetailsReq
    ): getShgDetailsRes


    // Save Selected SHG Member
    @Headers(
        "x-api-key: rs_48573159e0340e2154585607bf206271af041e932bb5c08f315718f70938ace6",
        "x-service-id: RS-SVC-A5A401BFD29F3D29"
    )
    @POST(ApiConstant.API_SAVE_SELECTED_SHG_MEMBER)
    suspend fun saveSelectedShgMember(
        @Header("Authorization") header: String,
        @Body SaveShgMobReq: SaveShgMobReq
    ): SaveShgRes

}