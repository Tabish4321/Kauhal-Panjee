package com.kaushalpanjee.common

import android.provider.Settings
import androidx.activity.result.ActivityResultLauncher
import Language
import LanguageRead
import android.annotation.SuppressLint
import android.os.Bundle
import android.view.View
import android.widget.ArrayAdapter
import android.widget.AutoCompleteTextView
import android.widget.Toast
import androidx.fragment.app.activityViewModels
import androidx.lifecycle.lifecycleScope
import android.text.style.AbsoluteSizeSpan
import com.kaushalpanjee.common.model.WrappedList
import com.kaushalpanjee.common.model.response.BlockList
import com.kaushalpanjee.common.model.response.DistrictList
import com.kaushalpanjee.common.model.response.GrampanchayatList
import com.kaushalpanjee.common.model.response.VillageList
import com.kaushalpanjee.core.basecomponent.BaseFragment
import com.kaushalpanjee.core.util.Resource
import com.kaushalpanjee.core.util.gone
import com.kaushalpanjee.core.util.visible
import com.kaushalpanjee.databinding.FragmentHomeBinding
import kotlinx.coroutines.launch
import java.util.Calendar
import com.kaushalpanjee.R
import com.kaushalpanjee.core.util.toastLong
import android.graphics.Typeface
import android.text.Spannable
import android.text.SpannableStringBuilder
import android.text.style.StyleSpan
import android.app.AlertDialog
import android.app.Dialog
import android.content.Context
import android.content.pm.PackageManager
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.net.Uri
import android.os.CountDownTimer
import android.os.Environment
import android.text.Editable
import android.text.InputFilter
import android.text.TextWatcher
import android.transition.TransitionManager
import android.util.Base64
import android.util.Log
import android.util.Patterns
import android.view.KeyEvent
import android.view.WindowManager
import android.widget.Button
import android.widget.EditText
import android.widget.ImageButton
import android.widget.NumberPicker
import android.widget.ProgressBar
import android.widget.TextView
import androidx.activity.OnBackPressedCallback
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.content.res.AppCompatResources
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.constraintlayout.widget.ConstraintSet
import androidx.core.content.ContextCompat // For permission checks
import androidx.core.content.FileProvider
import androidx.lifecycle.MutableLiveData
import androidx.navigation.NavOptions
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.bottomsheet.BottomSheetDialog
import com.google.android.material.chip.Chip
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.kaushalpanjee.BuildConfig
import com.kaushalpanjee.common.model.request.AddressInsertReq
import com.kaushalpanjee.common.model.request.AdharDetailsReq
import com.kaushalpanjee.common.model.request.AebasReq
import com.kaushalpanjee.common.model.request.BankingInsertReq
import com.kaushalpanjee.common.model.request.BankingReq
import com.kaushalpanjee.common.model.request.CandidateReq
import com.kaushalpanjee.common.model.request.EducationalInsertReq
import com.kaushalpanjee.common.model.request.EmploymentInsertReq
import com.kaushalpanjee.common.model.request.ImageChangeReq
import com.kaushalpanjee.common.model.request.PersonalInsertReq
import com.kaushalpanjee.common.model.request.SeccInsertReq
import com.kaushalpanjee.common.model.request.SeccReq
import com.kaushalpanjee.common.model.request.SectionAndPerReq
import com.kaushalpanjee.common.model.request.ShgValidateReq
import com.kaushalpanjee.common.model.request.TradeSearchReq
import com.kaushalpanjee.common.model.request.TrainingInsertReq
import com.kaushalpanjee.common.model.request.ULBReq
import com.kaushalpanjee.common.model.request.UnnatilistReq
import com.kaushalpanjee.common.model.request.ValidateOtpReq
import com.kaushalpanjee.common.model.request.WardReq
import com.kaushalpanjee.common.model.response.Address
import com.kaushalpanjee.common.model.response.AddressDetail
import com.kaushalpanjee.common.model.response.AttendanceDetails
import com.kaushalpanjee.common.model.response.Bank
import com.kaushalpanjee.common.model.response.Educational
import com.kaushalpanjee.common.model.response.Employment
import com.kaushalpanjee.common.model.response.Personal
import com.kaushalpanjee.common.model.response.PersonalDetail
import com.kaushalpanjee.common.model.response.Secc
import com.kaushalpanjee.common.model.response.Training
import com.kaushalpanjee.common.model.response.UserDetails
import com.kaushalpanjee.common.model.response.UserIdName
import com.kaushalpanjee.core.util.AppConstant
import com.kaushalpanjee.core.util.AppUtil
import com.kaushalpanjee.core.util.createHalfCircleProgressBitmap
import com.kaushalpanjee.core.util.isNull
import com.kaushalpanjee.core.util.log
import com.kaushalpanjee.core.util.onDone
import com.kaushalpanjee.core.util.onRightDrawableClicked
import com.kaushalpanjee.core.util.setDrawable
import com.kaushalpanjee.core.util.setRightDrawablePassword
import com.kaushalpanjee.core.util.toastShort
import com.utilize.core.util.FileUtils.Companion.getFileName
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.withContext
import java.io.ByteArrayOutputStream
import java.io.File
import java.security.MessageDigest
import java.util.concurrent.TimeUnit
import kotlin.collections.joinToString
import kotlin.toString


import com.d2k.samiksha.SamikshaSdk
import com.d2k.samiksha.domain.ConsentRequest
import com.d2k.samiksha.domain.ConsentResult
import com.d2k.samiksha.domain.ConsentListener
import com.d2k.samiksha.domain.PollingPolicy
import com.d2k.samiksha.domain.SamikshaError
import com.d2k.samiksha.ui.ConsentApprovalOutcome
import com.d2k.samiksha.ui.SamikshaConsentContract
import com.kaushalpanjee.common.model.BankItem
import com.kaushalpanjee.common.model.request.InsertAccountConsentRequest
import com.kaushalpanjee.core.util.AESCryptography
import com.kaushalpanjee.core.util.copyToClipboard
import java.util.UUID
import android.Manifest
import android.content.Intent
import com.kaushalpanjee.common.model.request.SaveShgMobReq
import com.kaushalpanjee.common.model.request.getShgDetailsReq
import com.kaushalpanjee.common.model.request.getShgReq
import com.kaushalpanjee.common.model.response.ShgItem
import com.kaushalpanjee.common.model.response.ShgMember
import com.kaushalpanjee.common.model.response.shgMemberList
import kotlin.collections.addAll
import kotlin.compareTo
import kotlin.text.clear
import kotlin.text.mapNotNull
import kotlin.text.orEmpty


@AndroidEntryPoint
class HomeFragment : BaseFragment<FragmentHomeBinding>(FragmentHomeBinding::inflate) {

    private val commonViewModel: CommonViewModel by activityViewModels()

    private var currentRequestPurpose: String? = null
    private var countDownTimer: CountDownTimer? = null

    private lateinit var cameraImageUri: Uri

    //Boolean Values
    private var isPersonalVisible = true
    private var isShgMobVisible = true
    private var isAddressVisible = true
    private var isEducationalInfoVisible = true
    private var isEmploymentInfoVisible = true
    private var isTrainingInfoVisible = true
    private var isBankingInfoVisible = true
    private var isSeccInfoVisible = true
    private var isClickedPermanentYes = false
    private var isClickedPermanentNo = false

    //Other Values
    private var addressLine1 = ""
    private var addressLine2 = ""
    private var pinCode = ""
    private var voterIdImage = ""
    private var pmaygImage = ""
    private var shgImage = ""
    private var profilePicIdImage = ""
    private var voterIdNo = ""
    private var guardianName = ""
    private var motherName = ""
    private var guardianMobileNumber = ""
    private var drivingLicenceNumber = ""
    private var yearlyIncomeFamily = ""
    private var categoryCertiImage = ""
    private var drivingLicenceImage = ""
    private var minorityStatus = ""
    private var minorityImage = ""
    private var pwdStatus = ""
    private var pwdImage = ""
    private var pipImage = ""
    private var technicalEducationStatus = ""
    private var antoyadaStatus = "No"
    private var antoyadaImage = ""
    private var selectedCategoryItem = ""
    private var selectedMaritalItem = ""
    private var selectedPwdTypeItem = ""
    private var selectedHighestEducationItem = ""
    private var selectedSchemeItem = ""
    private var selectedHighestEducationItemNew = ""
    private var shgValidateStatus = ""
    private var nregaValidateStatus = ""
    private var nregaJobCard = ""
    private var nregaImageJobCard = ""
    private var shgName = ""
    private var shgCode = ""
    private var shgStatus = "No"
    private var pmayStatus = "No"
    private var nregaStatus = "No"
    private var rsbyStatus = "No"
    private var rsbyImage = ""
    private var pipStatus = "No"
    private var residenceImage = ""
    private var highestEducationDate = ""
    private var selectedTechEducationItem = ""
    private var selectedTechEducationItemCode = ""
    private var selectedTechEducationDomainItem = ""
    private var selectedTechEducationDomainCode = ""
    private var selectedTechEducationDate = ""
    private var selectedHeardABoutItem = ""
    private var selectedUlbCodeItem = ""
    private var selectedUlbNameItem = ""

    private var selectedPreUlbCodeItem = ""
    private var selectedPreUlbNameItem = ""

    private var selectedWardCodeItem = ""
    private var selectedWardNameItem = ""

    private var selectedPreWardCodeItem = ""
    private var selectedPreWardNameItem = ""


    private var selectedHeardABoutCode = ""
    private var selectedInterestedIn = ""
    private var selectedPrevCompleteTraining = ""
    private var selectedIEmploymentPref = ""
    private var selectedJobLocation = ""
    private var currentlyEmpStatus = ""
    private var natureEmpEmpStatus = ""
    private var traingBeforeStatus = ""

    private var sha512Aadhar = ""
    private var haveUHeardStatus = ""
    private var totalPercentange = 0.0f
    private var previouslycompletedduring = ""
    private var personalStatus = ""
    private var mobShgStatus = ""
    private var isPermanentStatus = ""
    private var educationalStatus = ""
    private var trainingStatus = ""
    private var seccStatus = ""
    private var isSeccStatus = "No"
    private var addressStatus = ""
    private var employmentStatus = ""
    private var bankingStatus = ""
    private var bankCode = ""
    private var bankName1 = ""
    private var branchCode = ""
    private var branchName = ""
    private var selectedSeccName = ""
    private var selectedAhlTin = ""
    private var IfscCode = ""
    private var BankName = ""
    private var selectedTypeItem = ""
    private var selectedPermanentTypeItem = ""
    private var BranchName = ""
    private var PanNumber = ""
    private var BankAcNo = ""
    private var previousTrainingDuration = ""
    private var result = StringBuilder()
    private var userCandidatePersonalDetailsList: List<Personal> = mutableListOf()
    private var userCandidatePersonalDetailsList2: List<PersonalDetail> = mutableListOf()
    private var userCandidateAddressDetailsList: List<Address> = mutableListOf()
    private var userCandidateAddressDetailsList2: List<AddressDetail> = mutableListOf()
    private var userCandidateSeccDetailsList: List<Secc> = mutableListOf()
    private var userCandidateEducationalDetailsList: List<Educational> = mutableListOf()
    private var userCandidateEmploymentDetailsList: List<Employment> = mutableListOf()
    private var userCandidateTrainingDetailsList: List<Training> = mutableListOf()
    private var userCandidateBankDetailsList: List<Bank> = mutableListOf()
    private var aebasDetailsList: List<AttendanceDetails> = mutableListOf()
    private var currentSalary = ""
    private var salaryExpectation = ""
    private var accLenghth = ""
    private var decryptMobileNo = ""
    private var decryptEmail = ""


    private var userCandidateShgDetailsDetailsList: List<shgMemberList> = mutableListOf()





    //Secc Address


    // State var
    private lateinit var stateSeccAdapter: ArrayAdapter<String>
    private lateinit var selectBranchAdapter: ArrayAdapter<String>
    private var selectedSeccStateCodeItem = ""
    private var selectedSeccStateItem = ""


    // district var
    private lateinit var districtSeccAdapter: ArrayAdapter<String>
    private var selectedSeccDistrictCodeItem = ""
    private var selectedSeccDistrictLgdCodeItem = ""
    private var selectedSeccDistrictItem = ""


    //block var
    private lateinit var blockSeccAdapter: ArrayAdapter<String>
    private var selectedSeccBlockCodeItem = ""
    private var selectedSeccBlockLgdCodeItem = ""
    private var selectedSeccBlockItem = ""


    //GP var
    private lateinit var gpSeccAdapter: ArrayAdapter<String>
    private var selectedSeccGpCodeItem = ""
    private var selectedSeccGpLgdCodeItem = ""
    private var selectedSeccGpItem = ""


    //Village var
    private lateinit var villageSeccAdapter: ArrayAdapter<String>
    private var selectedSeccVillageCodeItem = ""
    private var selectedbSeccVillageLgdCodeItem = ""
    private var selectedSeccVillageItem = ""


    //  Present
    var addressPresentLine1 = ""
    var addressPresentLine2 = ""
    var pinCodePresent = ""
    private var showPassword = true
    var isValidPan = false


    private lateinit var categoryAdapter: ArrayAdapter<String>
    private lateinit var maritalAdapter: ArrayAdapter<String>
    private lateinit var pwdTypeAdapter: ArrayAdapter<String>
    private lateinit var highestEducationAdapter: ArrayAdapter<String>
    private lateinit var highestEducationAdapterNew: ArrayAdapter<String>
    private lateinit var schemeListAdapter: ArrayAdapter<String>


    // State var
    private var stateList: MutableList<WrappedList> = mutableListOf()
    private lateinit var stateAdapter: ArrayAdapter<String>
    private lateinit var seccAdapter: SeccAdapter


    // SHG dropdown
    private val shgMobShgNames = arrayListOf<String>()
    private val shgMobShgItems = arrayListOf<ShgItem>()
    private lateinit var shgMobShgAdapter: ArrayAdapter<String>

    private var selectedShgMobShgCode = ""
    private var selectedShgMobShgName = ""

    // SHG Member dropdown
    private val shgMobMemberNames = arrayListOf<String>()
    private val shgMobMemberItems = arrayListOf<ShgMember>()
    private lateinit var shgMobMemberAdapter: ArrayAdapter<String>

    private var selectedShgMobMemberId = 0L
    private var selectedShgMobMemberName = ""



    private var state = ArrayList<String>()
    private var stateCode = ArrayList<String>()
    private var stateShortNameList = ArrayList<String>()
    private var stateLgdCode = ArrayList<String>()
    private var selectedStateCodeItem = ""
    private var selectedStateLgdCodeItem = ""
    private var selectedStateShortNameItem = ""
    private var selectedShgCode = ""
    private var selectedStateItem = ""
    private var stateRegCode = ""
    private var bottomSheetDialog: BottomSheetDialog? = null



    // Saved SHG member details for edit flow
    private var savedShgMember: shgMemberList? = null

    private var isShgEditFlow = false
    private var isShgEditRequested = false

    private var savedShgStateCode = ""
    private var savedShgDistrictCode = ""
    private var savedShgBlockCode = ""
    private var savedShgGpCode = ""
    private var savedShgVillageCode = ""

    private var savedShgStateName = ""
    private var savedShgDistrictName = ""
    private var savedShgBlockName = ""
    private var savedShgGpName = ""
    private var savedShgName = ""
    private var savedShgMemberName = ""
    private var savedShgCode = ""
    private var savedShgMemberId = ""


    // district var
    private var districtList: MutableList<DistrictList> = mutableListOf()
    private lateinit var districtAdapter: ArrayAdapter<String>
    private var district = ArrayList<String>()
    private var districtCode = ArrayList<String>()
    private var districtLgdCode = ArrayList<String>()
    private var branchListValue = ArrayList<String>()
    private var bankListValue = ArrayList<String>()
    private var bankAccountLenghth = ArrayList<String>()
    private var branchCodeList = ArrayList<String>()
    private var bankCodeList = ArrayList<String>()
    private var selectedDistrictCodeItem = ""
    private var selectedDistrictLgdCodeItem = ""
    private var selectedDistrictItem = ""


    //block var
    private var blockList: MutableList<BlockList> = mutableListOf()
    private var userAadhaarDetailsList: List<UserDetails> = mutableListOf()
    private lateinit var blockAdapter: ArrayAdapter<String>
    private var block = ArrayList<String>()
    private var blockCode = ArrayList<String>()
    private var blockLgdCode = ArrayList<String>()
    private var selectedBlockCodeItem = ""
    private var selectedbBlockLgdCodeItem = ""
    private var selectedBlockItem = ""


    //GP var
    private var gpList: MutableList<GrampanchayatList> = mutableListOf()
    private lateinit var gpAdapter: ArrayAdapter<String>
    private var gp = ArrayList<String>()
    private var gpCode = ArrayList<String>()
    private var gpLgdCode = ArrayList<String>()
    private var selectedGpCodeItem = ""
    private var selectedbGpLgdCodeItem = ""
    private var selectedGpItem = ""

    //Village var
    private var villageList: MutableList<VillageList> = mutableListOf()
    private lateinit var villageAdapter: ArrayAdapter<String>
    private var village = ArrayList<String>()
    private var courseesName = ArrayList<String>()
    private var courseesCode = ArrayList<String>()
    private var courseesDomainName = ArrayList<String>()
    private var courseesDomainCode = ArrayList<String>()
    private var statePer = ArrayList<String>()
    private var blockPer = ArrayList<String>()
    private var gpPer = ArrayList<String>()
    private var heardName = ArrayList<String>()
    private var fatherName = ArrayList<String>()
    private var ahlTinNo = ArrayList<String>()
    private var seccName = ArrayList<String>()
    private var heardCode = ArrayList<String>()
    private var villageCode = ArrayList<String>()
    private var villageLgdCode = ArrayList<String>()
    private var selectedVillageCodeItem = ""
    private var selectedbVillageLgdCodeItem = ""
    private var newEmail = ""
    private var selectedVillageItem = ""

    //  Present Address Variables


    // State var
    private lateinit var statePresentAdapter: ArrayAdapter<String>
    private var selectedStatePresentCodeItem = ""
    private var selectedStatePresentLgdCodeItem = ""
    private var selectedStatePresentItem = ""

    // district var
    private lateinit var districtPresentAdapter: ArrayAdapter<String>
    private var selectedDistrictPresentCodeItem = ""
    private var selectedDistrictPresentLgdCodeItem = ""
    private var selectedDistrictPresentItem = ""


    //block var
    private lateinit var blockPresentAdapter: ArrayAdapter<String>
    private var selectedBlockPresentCodeItem = ""
    private var selectedbBlockPresentLgdCodeItem = ""
    private var selectedBlockPresentItem = ""


    //GP var
    private lateinit var gpPresentAdapter: ArrayAdapter<String>
    private var selectedGpPresentCodeItem = ""
    private var selectedbGpPresentLgdCodeItem = ""
    private var selectedGpPresentItem = ""


    //Village var
    private lateinit var villagePresentAdapter: ArrayAdapter<String>
    private var selectedVillagePresentCodeItem = ""
    private var selectedbVillagePresentLgdCodeItem = ""
    private var selectedVillagePresentItem = ""
    private var unnatiFlag = ""



    // ==========================================
// MOBILIZED BY SHG MEMBER - STEP 1 VARIABLES
// ==========================================

    // State
    private val shgMobStateList = mutableListOf<String>()
    private val shgMobStateCodeList = mutableListOf<String>()
    private val shgMobStateLgdCodeList = mutableListOf<String>()
    private lateinit var shgMobStateAdapter: ArrayAdapter<String>

    private var selectedShgMobStateName = ""
    private var selectedShgMobStateCode = ""
    private var selectedShgMobStateLgdCode = ""

    // District
    private val shgMobDistrictList = mutableListOf<String>()
    private val shgMobDistrictCodeList = mutableListOf<String>()
    private val shgMobDistrictLgdCodeList = mutableListOf<String>()
    private lateinit var shgMobDistrictAdapter: ArrayAdapter<String>

    private var selectedShgMobDistrictName = ""
    private var selectedShgMobDistrictCode = ""
    private var selectedShgMobDistrictLgdCode = ""

    // Block
    private val shgMobBlockList = mutableListOf<String>()
    private val shgMobBlockCodeList = mutableListOf<String>()
    private val shgMobBlockLgdCodeList = mutableListOf<String>()
    private lateinit var shgMobBlockAdapter: ArrayAdapter<String>

    private var selectedShgMobBlockName = ""
    private var selectedShgMobBlockCode = ""
    private var selectedShgMobBlockLgdCode = ""

    // Gram Panchayat
    private val shgMobGpList = mutableListOf<String>()
    private val shgMobGpCodeList = mutableListOf<String>()
    private val shgMobGpLgdCodeList = mutableListOf<String>()
    private lateinit var shgMobGpAdapter: ArrayAdapter<String>

    private var selectedShgMobGpName = ""
    private var selectedShgMobGpCode = ""
    private var selectedShgMobGpLgdCode = ""




    private var consentId: String? = null
    private var status: String? = null

    private var observingConsentId: String? = null

    private val requestCameraPermission: ActivityResultLauncher<String> =
        registerForActivityResult(
            ActivityResultContracts.RequestPermission()
        ) { isGranted: Boolean ->
            if (isGranted) {
                launchDocumentCamera()
            } else {
                showCameraPermissionDeniedDialog()
            }
        }

// ============================================================
// SAMIKSHA CONSENT RESULT LAUNCHER
// ============================================================

    private val samikshaConsentLauncher =
        registerForActivityResult(
            SamikshaConsentContract()
        )
        { outcome ->

            when (outcome) {

                // ====================================================
                // APPROVED
                // ====================================================
                is ConsentApprovalOutcome.Approved -> {

                    Log.d(
                        "Samiksha",
                        "Consent approval result: APPROVED"
                    )

                    val returnedConsentId =
                        outcome.result.consentId

                    Log.d(
                        "Samiksha",
                        "Returned consentId=$returnedConsentId"
                    )

                    if (!returnedConsentId.isNullOrBlank()) {

                        consentId = returnedConsentId

                        watchConsent(returnedConsentId)

                    } else {

                        Log.e(
                            "Samiksha",
                            "Approved but consentId is null/empty"
                        )

                        showSnackBar(
                            "Invalid consent ID received after approval"
                        )
                    }
                }


                // ====================================================
                // DECLINED
                // ====================================================
                is ConsentApprovalOutcome.Declined -> {

                    Log.d(
                        "Samiksha",
                        "Consent approval result: DECLINED"
                    )

                    showSnackBar(
                        outcome.result.remarks
                            ?: "Consent declined"
                    )
                }


                // ====================================================
                // DISMISSED
                // ====================================================
                is ConsentApprovalOutcome.Dismissed -> {

                    Log.d(
                        "Samiksha",
                        "Consent approval screen dismissed"
                    )

                    /*
                     * Do not create a new consent here.
                     *
                     * If consentId already exists,
                     * continue observing that consent.
                     */

                    consentId
                        ?.takeIf { it.isNotBlank() }
                        ?.let { id ->

                            Log.d(
                                "Samiksha",
                                "Dismissed -> observing consentId=$id"
                            )

                            watchConsent(id)
                        }
                }


                // ====================================================
                // FAILED
                // ====================================================
                is ConsentApprovalOutcome.Failed -> {

                    Log.e(
                        "Samiksha",
                        "Consent approval failed: ${outcome.error.message}"
                    )

                    showSnackBar(
                        outcome.error.message
                            ?: "Consent approval failed"
                    )
                }
            }
        }



    private lateinit var TechEduAdapter: ArrayAdapter<String>
    private lateinit var TechEduDomaiAdapter: ArrayAdapter<String>
    private lateinit var HeardAdapter: ArrayAdapter<String>


    //Value for dropdown
    private val categoryList = listOf("SC", "ST", "OBC", "OTHER")
    private val typeList = listOf("URBAN", "RURAL")
    private lateinit var typeAdapter: ArrayAdapter<String>
    private lateinit var ulbAdapter: ArrayAdapter<String>
    private var ulbName = ArrayList<String>()
    private var ulbCode = ArrayList<String>()

    private lateinit var wardAdapter: ArrayAdapter<String>
    private var wardName = ArrayList<String>()
    private var wardCode = ArrayList<String>()


    private lateinit var ulbPreAdapter: ArrayAdapter<String>
    private var ulbPreName = ArrayList<String>()
    private var ulbPreCode = ArrayList<String>()

    private lateinit var wardPreAdapter: ArrayAdapter<String>
    private var wardPreName = ArrayList<String>()
    private var wardPreCode = ArrayList<String>()

    private lateinit var typePresentAdapter: ArrayAdapter<String>


    private val maritalList = listOf("Married", "Unmarried", "Divorce")
    private val pwdTypeList = listOf("Physically Handicapped", "Visual/Hearing Impaired", "Mentally Disability")
    private val highestEducationList =
        mutableListOf("1", "2", "3", "4", "5", "6", "7", "8", "9", "10", "11", "12")

    private val highestEducationListNew = listOf("Schooling", "Diploma", "Graduation", "Post Graduation")

    private var schemesList: MutableList<String> = mutableListOf()

    private val searchQuery = MutableLiveData<String>()

    private val tradeNameList = mutableListOf<String>()
    private val tradeCodeList = mutableListOf<String>()
    private val sectorCodeList = mutableListOf<Int>()


    private val selectedTradeNames = linkedSetOf<String>()
    private val selectedTradeCodes = linkedSetOf<String>()
    private val selectedSectorCodes = linkedSetOf<Int>()



    private var selectedSector = ""
    private var selectedSectorCode =""
    private var selectedTradeCode = ""
    private var selectedTrade = ""
    private var decryptedUserName = ""


    // Selected SHG details
    private var selectedShgId: Long = 0L
    private var selectedShgNameLocal: String = ""
    private var selectedNicShgCode: String = ""

    // Complete selected member object
    private var selectedShgMember: ShgMember? = null






    private val takePicture =
        registerForActivityResult(
            ActivityResultContracts.TakePicture()
        )
        { success ->

            if (success) {

                val fileName = getFileName(requireContext(), cameraImageUri)

                handleImageSelection(cameraImageUri, fileName)
            }
        }



    private val pickMedia =
        registerForActivityResult(
            ActivityResultContracts.PickVisualMedia()
        )
        { uri ->

            uri?.let {

                val fileName = getFileName(requireContext(), it)

                handleImageSelection(it, fileName)
            }
        }


    private val pickPdf =
        registerForActivityResult(
            ActivityResultContracts.OpenDocument()
        )
        { uri ->

            uri?.let {

                val fileName = getFileName(requireContext(), it)

                handlePdfSelection(it, fileName)
            }
        }


    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.etNregaValidate.apply {
            filters = arrayOf(InputFilter.AllCaps())
        }


        init()



        setupShgMobDropdowns()
        setupShgMobDropdownListeners()
        setupShgMobListeners()
        collectShgByBlockResponse()
        collectShgDetailsResponse()
        collectSaveSelectedShgMemberResponse()


        collectStateResponse()
        collectDistrictResponse()
        collectBlockResponse()
        collectGpResponse()
        collectUpdateEmailResponse()
        collectVillageResponse()
        collectShgValidateResponse()
        collectTechEducationDomainResponse()
        collectWhereHaveUHeardResponse()
        collectTechEducationResponse()
        collectSeccListResponse()
        collectUlbResponse()
        collectWardResponse()
        collectNregaValidateResponse()
        collectSendEmailOTPResponse()
        collectInsertConsentResponse()
        //  bankDetails()
        allResponseintrade()

        // collectSectorResponse()

        schemeListAdapter = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_spinner_dropdown_item,
            schemesList
        )
        binding.spinnerSchemeInterestedIn.setAdapter(schemeListAdapter)



        collectUnnatiResponse()

        // Register collector before API request so the response cannot be missed.
        commonViewModel.getCandidateDetailsAPI(
            CandidateReq(
                BuildConfig.VERSION_NAME,
                userPreferences.getUseID()
            ), AppUtil.getSavedTokenPreference(requireContext())
        )

        collectCandidateDetailsResponse()


        requireActivity().onBackPressedDispatcher.addCallback(
            viewLifecycleOwner,
            object : OnBackPressedCallback(true) {
                override fun handleOnBackPressed() {
                    // Custom behavior when back is pressed

                    // Example: Navigate to HomeFragment and clear back stack
                    findNavController().navigate(
                        R.id.mainHomePage,
                        null,
                        NavOptions.Builder().setPopUpTo(R.id.homeFragment, true).build()
                    )
                }
            })
        showBankListUI()
        binding.bankingView.expandBanking.visible()


    }


    private fun showConsentStatusDialog(
        result: ConsentResult
    )
    {

        val message = buildString {

            append("Consent ID: ${result.consentId}\n\n")
            append("Status: ${result.status}\n")
            append("Account Match: ${result.accountMatch}\n")
            append("Verified: ${result.isVerified}\n")

            if (!result.referenceId.isNullOrBlank()) {
                append("Reference ID: ${result.referenceId}\n")
            }

            if (!result.aggregatorName.isNullOrBlank()) {
                append("Aggregator: ${result.aggregatorName}\n")
            }

            if (!result.remarks.isNullOrBlank()) {
                append("Remarks: ${result.remarks}\n")
            }
        }

        MaterialAlertDialogBuilder(requireContext())
            .setTitle("Consent Status")
            .setMessage(message)
            .setPositiveButton("OK", null)
            .show()
    }

    @SuppressLint("SuspiciousIndentation")
    private fun checkConsentStatus(
        consentId: String,
        item: BankItem
    ) {

        // ============================================================
        // VALIDATE CONSENT ID
        // ============================================================

        if (consentId.isBlank()) {

            showSnackBar(
                "No consent found. Please give consent first."
            )

            return
        }


        // ============================================================
        // LOG
        // ============================================================

        Log.d(
            "SamikshaStatus",
            "Checking consent status: consentId=$consentId"
        )


        // ============================================================
        // GET CONSENT STATUS
        // ============================================================

        SamikshaSdk.getConsentStatus(

            consentId = consentId,

            onSuccess = { result ->


                // ====================================================
                // OLD VALUES FROM BANK ITEM
                // ====================================================

                val oldAccountMatch =
                    item.accountMatch
                        .trim()

                val oldConsentStatus =
                    item.consentStatus
                        .trim()

                val oldAccountVerified =
                    item.accountVerified
                        .trim()

                val oldAggregator =
                    item.aggregator
                        .trim()


                // ====================================================
                // NEW VALUES FROM SAMIKSHA
                // ====================================================

                val newAccountMatch =
                    result.accountMatch
                        ?.toString()
                        ?.trim()
                        .orEmpty()

                val newConsentStatus =
                    result.status
                        ?.toString()
                        ?.trim()
                        .orEmpty()

                val newAccountVerified =
                    result.isVerified
                        .toString()
                        .trim()

                val newAggregator =
                    result.aggregatorName
                        ?.toString()
                        ?.trim()
                        .orEmpty()


                // ====================================================
                // FINAL RESPONSE LOG
                // ====================================================

                Log.d(
                    "SamikshaStatus",
                    """
                
                ===== CONSENT STATUS RESPONSE =====
                
                consentId          = ${result.consentId}
                
                OLD VALUES
                accountMatch       = $oldAccountMatch
                consentStatus      = $oldConsentStatus
                accountVerified    = $oldAccountVerified
                aggregator         = $oldAggregator
                
                NEW VALUES
                accountMatch       = $newAccountMatch
                consentStatus      = $newConsentStatus
                accountVerified    = $newAccountVerified
                aggregator         = $newAggregator
                
                OTHER DETAILS
                referenceId        = ${result.referenceId}
                remarks            = ${result.remarks}
                isResolved         = ${result.isResolved}
                isVerified         = ${result.isVerified}
                
                ====================================
                
                """.trimIndent()
                )


                // ====================================================
                // CHECK EACH VALUE
                // ====================================================

                val accountMatchChanged =
                    !oldAccountMatch.equals(
                        newAccountMatch,
                        ignoreCase = true
                    )

                val consentStatusChanged =
                    !oldConsentStatus.equals(
                        newConsentStatus,
                        ignoreCase = true
                    )

                val accountVerifiedChanged =
                    !oldAccountVerified.equals(
                        newAccountVerified,
                        ignoreCase = true
                    )

                val aggregatorChanged =
                    !oldAggregator.equals(
                        newAggregator,
                        ignoreCase = true
                    )


                // ====================================================
                // LOG CHANGE STATUS
                // ====================================================

                Log.d(
                    "SamikshaStatus",
                    """
                
                ===== VALUE CHANGE CHECK =====
                
                accountMatchChanged    = $accountMatchChanged
                consentStatusChanged    = $consentStatusChanged
                accountVerifiedChanged = $accountVerifiedChanged
                aggregatorChanged       = $aggregatorChanged
                
                =================================
                
                """.trimIndent()
                )


                // ====================================================
                // IF ANY VALUE CHANGED
                // ====================================================

                if (
                    accountMatchChanged ||
                    consentStatusChanged ||
                    accountVerifiedChanged ||
                    aggregatorChanged
                ) {

                    Log.d(
                        "SamikshaStatus",
                        """
                    
                    Account consent data has changed.
                    Updating backend using insertBankConsent API.
                    
                    """.trimIndent()
                    )


                    // =================================================
                    // INSERT / UPDATE BACKEND
                    // =================================================

                    val decryptAcNo =   AESCryptography.decryptIntoString(
                        item.accountNumber,
                        AppConstant.Constants.ENCRYPT_KEY,
                        AppConstant.Constants.ENCRYPT_IV_KEY
                    ) ?: "N/A"


                    saveConsentResult(result,decryptAcNo)


                } else {

                    // =================================================
                    // NO CHANGE
                    // =================================================

                    Log.d(
                        "SamikshaStatus",
                        """
                    
                    Account consent data is unchanged.
                    Insert API is NOT required.
                    
                    """.trimIndent()
                    )
                }


                // ====================================================
                // SHOW STATUS DIALOG
                // ====================================================

                showConsentStatusDialog(result)
            },


            // ========================================================
            // ERROR
            // ========================================================

            onError = { error ->

                Log.e(
                    "SamikshaStatus",
                    "Status check failed: ${error.message}"
                )

                showSnackBar(
                    error.message
                        ?: "Unable to check consent status"
                )
            }
        )
    }



    fun bankDetails() {

        // Existing KP bank list API
        commonViewModel.getBankList(
            AppUtil.getSavedTokenPreference(requireContext()),
            userPreferences.getUseID()
        )

        lifecycleScope.launch {

            commonViewModel.bankList.collectLatest { resource ->

                when (resource) {

                    is Resource.Success -> {

                        hideProgressBar()

                        val apiList = resource.data?.data ?: emptyList()

                        binding.bankingView.llBankContainer.removeAllViews()

                        if (apiList.isEmpty()) {

                            binding.bankingView.tvNoBank.visible()

                            return@collectLatest
                        }

                        binding.bankingView.tvNoBank.gone()

                        apiList.forEach { item ->

                            val itemView = layoutInflater.inflate(
                                R.layout.item_bank,
                                binding.bankingView.llBankContainer,
                                false
                            )

                            // Existing bank details
                            itemView.findViewById<TextView>(
                                R.id.tvIfsc
                            ).text = item.ifscCode

                            itemView.findViewById<TextView>(
                                R.id.tvBankName
                            ).text = item.bankName

                            itemView.findViewById<TextView>(
                                R.id.tvAccount
                            ).text = item.accountNumber

                            itemView.findViewById<TextView>(
                                R.id.tvPan
                            ).text =
                                AESCryptography.decryptIntoString(
                                    item.panNo,
                                    AppConstant.Constants.ENCRYPT_KEY,
                                    AppConstant.Constants.ENCRYPT_IV_KEY
                                )

                            binding.bankingView.llBankContainer.addView(itemView)


                            val tvConsent = itemView.findViewById<TextView>(R.id.tvConsent)

                            val accountMatch = item.accountMatch
                                .trim()
                                .uppercase()
                                .replace(" ", "_")

                            if (
                                accountMatch == "MATCHED" ||
                                accountMatch == "PARTIALLY_MATCHED"
                            ) {
                                tvConsent.gone()
                            } else {
                                // uncomment for start

                                //tvConsent.visible()
                            }

                            // Samiksha Consent click
                            itemView.findViewById<TextView>(
                                R.id.tvConsent
                            ).setOnClickListener {




                                showConsentDialog(
                                    userId = userPreferences.getUseID(),
                                    mobile = decryptMobileNo,
                                    email = decryptEmail,
                                    fipId = item.fipId,
                                    bankName = item.bankName,
                                    ifscCode = item.ifscCode,
                                    accountNumber = AESCryptography.decryptIntoString(
                                        item.accountNumber,
                                        AppConstant.Constants.ENCRYPT_KEY,
                                        AppConstant.Constants.ENCRYPT_IV_KEY
                                    ) ?: "N/A",
                                    pan = AESCryptography.decryptIntoString(
                                        item.panNo,
                                        AppConstant.Constants.ENCRYPT_KEY,
                                        AppConstant.Constants.ENCRYPT_IV_KEY
                                    ) ?: ""
                                )
                            }



                            /*   itemView.findViewById<TextView>(
                                   R.id.tvCheckConsentStatus
                               ).setOnClickListener {

                                   //checkConsentStatus("d533adbb-629c-43ba-91b8-b5ef557b65f8")
                                   //checkConsentStatus("96872b83-c2b1-483e-b6bc-0dc2bd9b64dd")
                                   //checkConsentStatus("b02f6e6c-fa44-479a-8338-54c984f143f7")

                               }*/



                            itemView.findViewById<TextView>(
                                R.id.tvCheckConsentStatus
                            ).setOnClickListener {

                                if (item.consentId.isNullOrBlank()) {
                                    showSnackBar("No consent found for this bank.")
                                    return@setOnClickListener
                                }

                                checkConsentStatus(
                                    item.consentId,
                                    item
                                )
                            }

                        }
                    }


                    is Resource.Error -> {

                        resource.error?.let { baseErrorResponse ->

                            showSnackBar(
                                baseErrorResponse.message
                                    ?: "Something went wrong"
                            )
                        }

                        hideProgressBar()

                        binding.bankingView.tvNoBank.visible()
                    }


                    is Resource.Loading -> {

                        showProgressBar()
                    }
                }
            }
        }
    }



    private fun showConsentDialog(
        userId: String,
        mobile: String,
        email: String,
        fipId: String,
        bankName: String,
        ifscCode: String,
        accountNumber: String,
        pan: String
    ) {

        val dialogView = layoutInflater.inflate(
            R.layout.dialog_submit_consent,
            null
        )

        val etMobile =
            dialogView.findViewById<EditText>(R.id.etMobile)

        val btnSubmit =
            dialogView.findViewById<TextView>(R.id.btnSubmitConsent)

        val progressBar =
            dialogView.findViewById<ProgressBar>(R.id.progressBar)

        val btnClose =
            dialogView.findViewById<ImageButton>(R.id.btnCloseConsent)

        etMobile.setText(mobile)

        // Create Dialog
        val dialog = MaterialAlertDialogBuilder(requireContext())
            .setView(dialogView)
            .setCancelable(true)
            .create()

        dialog.show()

        // Outside touch se dialog close nahi hoga
        dialog.setCanceledOnTouchOutside(false)

        // Close icon click par dialog close hoga
        btnClose.setOnClickListener {
            dialog.dismiss()
        }

        // Submit Consent
        btnSubmit.setOnClickListener {

            val mobileNo =
                etMobile.text
                    .toString()
                    .trim()


            // ====================================================
            // VALIDATION
            // ====================================================

            if (mobileNo.isEmpty()) {

                etMobile.error =
                    "Please enter mobile number"

                return@setOnClickListener
            }


            progressBar.visible()

            btnSubmit.isEnabled = false


            // ====================================================
            // STOP PREVIOUS OBSERVER
            // ====================================================

            stopCurrentConsentObservation()


            // ====================================================
            // CLEAR OLD CONSENT STATE
            // ====================================================

            consentId = null
            status = null


            // ====================================================
            // CREATE NEW CONSENT REQUEST
            // ====================================================


            val request = ConsentRequest(



                candidateId = userId,

                candidateName = decryptedUserName,

                mobileNo = mobileNo,

                userId = userPreferences.getUseID(),

                fipId = fipId ,
                bankName = bankName,

                ifscCode = ifscCode,

                accountNumber = accountNumber,

                // New reference ID every time
                referenceId = UUID.randomUUID().toString(),

                email = email,

                pan = pan
            )

            // ====================================================
            // REQUEST LOG
            // ====================================================

            Log.d(
                "SamikshaRequest",
                """
            ===== SAMIKSHA CONSENT REQUEST =====
            candidateId     = ${request.candidateId}
            candidateName   = ${request.candidateName}
            mobileNo        = ${request.mobileNo}
            userId          = ${request.userId}
            fipId           = ${request.fipId}
            bankName        = ${request.bankName}
            ifscCode        = ${request.ifscCode}
            accountNumber   = ${request.accountNumber}
            referenceId     = ${request.referenceId}
            email           = ${request.email}
            pan             = ${request.pan}
            ====================================
            """.trimIndent()
            )


            // ====================================================
            // CREATE CONSENT
            // ====================================================




            SamikshaSdk.requestConsent(

                request = request,

                onSuccess = { result ->

                    progressBar.gone()

                    btnSubmit.isEnabled = true


                    val id = result.consentId


                    // ====================================================
                    // VALIDATE CONSENT ID
                    // ====================================================

                    if (id.isNullOrBlank()) {

                        Log.e(
                            "Samiksha",
                            "Invalid consent ID received"
                        )

                        showSnackBar(
                            "Invalid consent ID received"
                        )

                        return@requestConsent
                    }


                    // ====================================================
                    // SAVE CONSENT
                    // ====================================================

                    consentId = id

                    status =
                        result.status?.toString()


                    Log.d(
                        "Samiksha",
                        "===================================="
                    )

                    Log.d(
                        "Samiksha",
                        "NEW CONSENT CREATED"
                    )

                    Log.d(
                        "Samiksha",
                        "consentId=$id"
                    )

                    // "consentId=$id".copyToClipboard(requireContext())

                    Log.d(
                        "Samiksha",
                        "status=${result.status}"
                    )

                    Log.d(
                        "Samiksha",
                        "referenceId=${result.referenceId}"
                    )

                    Log.d(
                        "Samiksha",
                        "===================================="
                    )


                    // ====================================================
                    // FINAL RESPONSE LOG
                    // ====================================================

                    Log.d(
                        "SamikshaFinalSubmit",
                        """
                    ===== FINAL SUBMIT RESPONSE =====
                    consentId      = ${result.consentId}
                    candidateId    = ${result.candidateId}
                    status         = ${result.status}
                    accountMatch   = ${result.accountMatch}
                    referenceId    = ${result.referenceId}
                    aggregatorName = ${result.aggregatorName}
                    redirectUrl    = ${result.redirectUrl}
                    remarks        = ${result.remarks}
                    isResolved     = ${result.isResolved}
                    isVerified     = ${result.isVerified}
                    ==================================
                    """.trimIndent()
                    )


                    saveConsentResult(result,request.accountNumber)


                    dialog.dismiss()


                    try {

                        samikshaConsentLauncher.launch(id)

                    } catch (e: Exception) {

                        Log.e(
                            "Samiksha",
                            "Failed to launch consent approval",
                            e
                        )

                        showSnackBar(
                            e.message
                                ?: "Unable to open consent approval"
                        )
                    }
                },


                // ====================================================
                // REQUEST ERROR
                // ====================================================

                onError = { error ->

                    progressBar.gone()

                    btnSubmit.isEnabled = true

                    Log.e(
                        "Samiksha",
                        "Consent request failed: ${error.message}"
                    )

                    showSnackBar(
                        error.message
                            ?: "Unable to create consent"
                    )
                }
            )
        }
    }


// ============================================================
// START CONSENT OBSERVATION
// ============================================================

    private fun watchConsent(
        newConsentId: String
    ) {

        // ====================================================
        // VALIDATE
        // ====================================================

        if (newConsentId.isBlank()) {

            Log.e(
                "SamikshaStatus",
                "Consent ID is empty"
            )

            return
        }


        // ====================================================
        // PREVENT DUPLICATE OBSERVER
        // ====================================================

        if (observingConsentId == newConsentId) {

            Log.d(
                "SamikshaStatus",
                "Already observing consentId=$newConsentId"
            )

            return
        }


        // ====================================================
        // STOP OLD OBSERVER
        // ====================================================

        observingConsentId?.let { oldId ->

            if (oldId != newConsentId) {

                Log.d(
                    "SamikshaStatus",
                    "Stopping previous observer: $oldId"
                )

                try {

                    SamikshaSdk.stopObserving(oldId)

                } catch (e: Exception) {

                    Log.e(
                        "SamikshaStatus",
                        "Error stopping previous observer",
                        e
                    )
                }
            }
        }


        // ====================================================
        // SAVE CURRENT OBSERVER ID
        // ====================================================

        observingConsentId = newConsentId


        Log.d(
            "SamikshaStatus",
            "===================================="
        )

        Log.d(
            "SamikshaStatus",
            "STARTING CONSENT OBSERVATION"
        )

        Log.d(
            "SamikshaStatus",
            "consentId=$newConsentId"
        )

        Log.d(
            "SamikshaStatus",
            "===================================="
        )


        // ====================================================
        // START OBSERVATION
        // ====================================================

        SamikshaSdk.observeConsent(

            consentId = newConsentId,

            listener = object : ConsentListener {


                // =================================================
                // STATUS CHANGED
                // =================================================

                override fun onStatusChanged(
                    result: ConsentResult
                ) {

                    status =
                        result.status?.toString()

                    Log.d(
                        "SamikshaStatus",
                        """
                    ===== CONSENT STATUS CHANGED =====
                    consentId     = ${result.consentId}
                    candidateId   = ${result.candidateId}
                    status        = ${result.status}
                    accountMatch  = ${result.accountMatch}
                    referenceId   = ${result.referenceId}
                    aggregator    = ${result.aggregatorName}
                    remarks       = ${result.remarks}
                    isResolved    = ${result.isResolved}
                    isVerified    = ${result.isVerified}
                    ==================================
                    """.trimIndent()
                    )
                }


                // =================================================
                // RESOLVED
                // =================================================

                override fun onResolved(
                    result: ConsentResult
                ) {

                    Log.d(
                        "SamikshaStatus",
                        """
                    ===== CONSENT RESOLVED =====
                    consentId     = ${result.consentId}
                    status        = ${result.status}
                    accountMatch  = ${result.accountMatch}
                    referenceId   = ${result.referenceId}
                    aggregator    = ${result.aggregatorName}
                    remarks       = ${result.remarks}
                    isResolved    = ${result.isResolved}
                    isVerified    = ${result.isVerified}
                    ============================
                    """.trimIndent()
                    )


                    // =================================================
                    // STOP OBSERVER
                    // =================================================

                    stopCurrentConsentObservation()


                    // =================================================
                    // VERIFIED
                    // =================================================

                    if (result.isVerified) {

                        Log.d(
                            "SamikshaStatus",
                            "FINAL RESULT: VERIFIED"
                        )

                        showSnackBar(
                            "Bank account verified successfully"
                        )


                    } else {



                        showSnackBar(
                            result.remarks
                                ?: "Bank account Consent Requested successFully Kindly check the status"
                        )
                    }
                }


                // =================================================
                // ERROR
                // =================================================

                override fun onError(
                    error: SamikshaError,
                    willRetry: Boolean
                ) {

                    Log.e(
                        "SamikshaStatus",
                        "Status check error: ${error.message}, willRetry=$willRetry"
                    )

                    if (!willRetry) {

                        if (observingConsentId == newConsentId) {
                            observingConsentId = null
                        }

                        showSnackBar(
                            error.message
                                ?: "Unable to check consent status"
                        )
                    }
                }
            },


            // ====================================================
            // POLLING
            // ====================================================

            policy = PollingPolicy(
                intervalSeconds = 15,
                maxDurationMinutes = 30
            )
        )
    }


// ============================================================
// STOP CURRENT CONSENT OBSERVATION
// ============================================================

    private fun stopCurrentConsentObservation() {

        val currentId =
            observingConsentId


        if (currentId.isNullOrBlank()) {

            Log.d(
                "SamikshaStatus",
                "No active consent observer"
            )

            return
        }


        Log.d(
            "SamikshaStatus",
            "Stopping consent observation: $currentId"
        )


        try {

            SamikshaSdk.stopObserving(currentId)

        } catch (e: Exception) {

            Log.e(
                "SamikshaStatus",
                "Error while stopping consent observation",
                e
            )
        }


        observingConsentId = null
    }


// ============================================================
// IMPORTANT:
// DO NOT STOP OBSERVER IN onStop()
// ============================================================
//
// The SDK approval screen can cause Activity/Fragment lifecycle
// changes. Calling stopObserving() from onStop() can therefore
// interfere with the consent flow.
//
// Keep onStop() empty unless SDK documentation specifically
// requires stopObserving() there.
// ============================================================

    override fun onStop() {
        super.onStop()

        Log.d(
            "Samiksha",
            "Fragment/Activity onStop called"
        )

        // Do NOT call:
        // SamikshaSdk.stopObserving(...)
    }

    private fun showBankListUI() {
        bankDetails()
        binding.bankingView.llBankContainer.visible()
        binding.bankingView.btnAddBank.visible()
        binding.bankingView.btnAddBank.text = "Add Bank Details"

        binding.bankingView.llIfscCode.gone()
        binding.bankingView.llBankName.gone()
        binding.bankingView.llBranchName.gone()
        binding.bankingView.llBankAcNo.gone()
        binding.bankingView.llPanNumber.gone()
    }

    private fun showBankFormUI() {
        binding.bankingView.llBankContainer.gone()
        binding.bankingView.btnAddBank.text = "View Bank Details"
        binding.bankingView.btnAddBank.visible()

        binding.bankingView.llIfscCode.visible()
        binding.bankingView.llBankName.visible()
        binding.bankingView.llBranchName.visible()
        binding.bankingView.llBankAcNo.visible()
        binding.bankingView.llPanNumber.visible()
    }

    private fun setupTradeSearch() {
        binding.searchTradeView.addTextChangedListener(object : TextWatcher {
            private var job: Job? = null
            private var lastQuery: String = ""

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                val query = s.toString().trim()
                job?.cancel()
                if (query.length < 3) {
                    tradeNameList.clear()
                    return
                }

                if (query == lastQuery) return

                lastQuery = query

                job = lifecycleScope.launch {
                    delay(400)
                    withContext(Dispatchers.Main) {
                        tradeNameList.clear()
                    }

                    commonViewModel.getTradeListAPI(
                        TradeSearchReq(
                            BuildConfig.VERSION_NAME,
                            userPreferences.getUseID(),
                            query,
                            selectedSchemeItem
                        ),
                        AppUtil.getSavedTokenPreference(requireContext())
                    )
                }
            }

            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun afterTextChanged(s: Editable?) {}
        })
    }

    private fun allResponseintrade() {
        //   setupTradeAdapter()
        setupTradeSearch()
        collectTradeResponse()

        binding.searchTradeView.setOnItemClickListener { _, _, position, _ ->
            val tradeName = tradeNameList[position]
            val tradeCode = tradeCodeList[position]
            val secotreCode= sectorCodeList[position]

            selectedTradeNames.add(tradeName)
            selectedTradeCodes.add(tradeCode)
            selectedSectorCodes.add(secotreCode)


            updateSelectedTradesUI()

            binding.searchTradeView.text.clear()
        }
    }

    private fun updateSelectedTradesUI() {
        if (selectedTradeNames.isEmpty()) {
            binding.tvTradeItems.visibility = View.GONE
        } else {
            binding.tvTradeItems.visibility = View.VISIBLE
            binding.tvTradeItems.text = selectedTradeNames.joinToString(",")
            selectedSectorCode = selectedSectorCodes.joinToString(",")
            selectedTradeCode = selectedTradeCodes.joinToString(",")
            selectedTrade = selectedTradeNames.joinToString(",")
        }
    }

    private fun collectTradeResponse() {
        lifecycleScope.launch {
            commonViewModel.getTradeListAPI.collectLatest { response ->
                when (response) {
                    is Resource.Loading -> {
                        showProgressBar()
                    }

                    is Resource.Error -> {
                        hideProgressBar()
                        response.error?.message?.let { showSnackBar(it) }

                        // Clear dropdown on error
                        tradeNameList.clear()
                    }

                    is Resource.Success -> {
                        hideProgressBar()

                        response.data?.let { response ->
                            if (response.responseCode == 200) {
                                withContext(Dispatchers.Main) {

                                    tradeNameList.clear()
                                    tradeCodeList.clear()
                                    sectorCodeList.clear()

                                    response.wrappedList.forEach { trade ->
                                        tradeNameList.add(trade.trade ?: "")
                                        tradeCodeList.add(trade.tradeCode ?: "")
                                        sectorCodeList.add(trade.sectorId ?: 0)
                                    }

                                    // Create NEW adapter each time (as a last resort)
                                    val newAdapter = ArrayAdapter(
                                        requireContext(),
                                        android.R.layout.simple_dropdown_item_1line,
                                        tradeNameList
                                    )
                                    binding.searchTradeView.setAdapter(newAdapter)

                                    // Force dropdown
                                    if (tradeNameList.isNotEmpty()) {
                                        binding.searchTradeView.post {
                                            binding.searchTradeView.showDropDown()
                                        }
                                    }
                                }
                            }
                        }
                    }


                }
            }
        }
    }

    private fun init() {
        listener()

        commonViewModel.getAadhaarListAPI(
            AdharDetailsReq
                (
                BuildConfig.VERSION_NAME,
                AppUtil.getAndroidId(requireContext()),
                userPreferences.getUseID()
            ), AppUtil.getSavedTokenPreference(requireContext())
        )


        collectAadharDetailsResponse()



        commonViewModel.getAebasDetails(AppUtil.getSavedTokenPreference(requireContext()),
            AebasReq(
                BuildConfig.VERSION_NAME,
                userPreferences.getUseID()
                //"2506415871"
            ))

        collectAebasDetailsResponse()



        binding.profileView.viewAttendanceDetails.setOnClickListener {

            showAttendanceDetailsDialog()
        }



        commonViewModel.getSecctionAndPerAPI(
            SectionAndPerReq(
                BuildConfig.VERSION_NAME,
                userPreferences.getUseID(),
                AppUtil.getAndroidId(requireContext())
            ), AppUtil.getSavedTokenPreference(requireContext())
        )


        collectSetionAndPerResponse()

        commonViewModel.getStateListApi()
        /*     commonViewModel.getSectorListAPI(
                 SectorRequest(
                     BuildConfig.VERSION_NAME,
                     userPreferences.getUseID()
                 ), AppUtil.getSavedTokenPreference(requireContext())
             )
     */


    }


    @SuppressLint("SetTextI18n", "CheckResult", "SuspiciousIndentation")
    private fun listener() {


        binding.spinnerType.setOnItemClickListener { parent, view, position, id ->
            selectedTypeItem = parent.getItemAtPosition(position).toString()


            selectedUlbCodeItem = ""
            selectedUlbNameItem = ""
            binding.spinnerUlb.clearFocus()
            binding.spinnerUlb.setText("", false)


            selectedWardCodeItem = ""
            selectedWardNameItem = ""
            binding.spinnerWard.clearFocus()
            binding.spinnerWard.setText("", false)




            selectedBlockCodeItem = ""
            selectedbBlockLgdCodeItem = ""
            selectedBlockItem = ""
            binding.spinnerBlock.clearFocus()
            binding.spinnerBlock.setText("", false)





            selectedGpCodeItem = ""
            selectedbGpLgdCodeItem = ""
            selectedGpItem = ""
            binding.spinnerGp.clearFocus()
            binding.spinnerGp.setText("", false)



            binding.spinnerPresentAddressGp.clearFocus()
            binding.spinnerPresentAddressGp.setText("", false)


            selectedVillageCodeItem = ""
            selectedbVillageLgdCodeItem = ""
            selectedVillageItem = ""
            binding.spinnerVillage.clearFocus()
            binding.spinnerVillage.setText("", false)





            selectedPreUlbCodeItem = ""
            selectedPreUlbNameItem = ""
            binding.spinnerPresentAddressUlb.clearFocus()
            binding.spinnerPresentAddressUlb.setText("", false)


            selectedPreWardCodeItem = ""
            selectedPreWardNameItem = ""
            binding.spinnerPresentAddressWard.clearFocus()
            binding.spinnerPresentAddressWard.setText("", false)




            selectedVillagePresentCodeItem = ""
            selectedbVillagePresentLgdCodeItem = ""
            selectedVillagePresentItem = ""
            selectedGpPresentCodeItem = ""
            selectedbGpPresentLgdCodeItem = ""
            selectedGpPresentItem = ""
            selectedBlockPresentCodeItem = ""
            selectedbBlockPresentLgdCodeItem = ""
            selectedBlockPresentItem = ""
            selectedDistrictPresentCodeItem = ""
            selectedDistrictPresentLgdCodeItem = ""
            selectedDistrictPresentItem = ""


            binding.spinnerPresentAddressVillage.clearFocus()
            binding.spinnerPresentAddressVillage.setText("", false)
            binding.spinnerPresentAddressDistrict.clearFocus()
            binding.spinnerPresentAddressDistrict.setText("", false)
            binding.SpinnerPresentAddressStateName.clearFocus()
            binding.SpinnerPresentAddressStateName.setText("", false)
            binding.spinnerPresentAddressBlock.clearFocus()
            binding.spinnerPresentAddressBlock.setText("", false)



            if (selectedTypeItem.isNotEmpty()) {

                // First update visibilities
                if (selectedTypeItem == "URBAN") {
                    binding.llBlock.visibility = View.GONE
                    binding.llGp.visibility = View.GONE
                    binding.llVillage.visibility = View.GONE
                    binding.llWard.visibility = View.VISIBLE
                    binding.llUlb.visibility = View.VISIBLE

                    commonViewModel.getUlbAPI(
                        ULBReq(
                            BuildConfig.VERSION_NAME,
                            userPreferences.getUseID(),
                            selectedDistrictLgdCodeItem
                        ), AppUtil.getSavedTokenPreference(requireContext())
                    )
                    ulbAdapter.notifyDataSetChanged()

                } else {

                    commonViewModel.getBlockListApi(
                        selectedDistrictCodeItem,
                        AppUtil.getSavedTokenPreference(requireContext()),
                        userPreferences.getUseID()
                    )
                    blockAdapter.notifyDataSetChanged()

                    binding.llBlock.visibility = View.VISIBLE
                    binding.llGp.visibility = View.VISIBLE
                    binding.llVillage.visibility = View.VISIBLE
                    binding.llWard.visibility = View.GONE
                    binding.llUlb.visibility = View.GONE
                }

                // Then update constraints
                val constraintSet = ConstraintSet()
                constraintSet.clone(binding.expandAddress)

                // Clear old constraint
                constraintSet.clear(binding.llAdressLine.id, ConstraintSet.TOP)

                // Add new constraint
                val targetId = if (selectedTypeItem == "URBAN") {
                    binding.llWard.id
                } else {
                    binding.llVillage.id
                }

                constraintSet.connect(
                    binding.llAdressLine.id,
                    ConstraintSet.TOP,
                    targetId,
                    ConstraintSet.BOTTOM
                )

                // Apply transition and new constraints
                TransitionManager.beginDelayedTransition(binding.expandAddress)
                constraintSet.applyTo(binding.expandAddress)
            }
        }



        binding.spinnerPresentAddressType.setOnItemClickListener { parent, view, position, id ->
            selectedPermanentTypeItem = parent.getItemAtPosition(position).toString()




            selectedPreUlbCodeItem = ""
            selectedPreUlbNameItem = ""
            binding.spinnerPresentAddressUlb.clearFocus()
            binding.spinnerPresentAddressUlb.setText("", false)


            selectedPreWardCodeItem = ""
            selectedPreWardNameItem = ""
            binding.spinnerPresentAddressWard.clearFocus()
            binding.spinnerPresentAddressWard.setText("", false)




            selectedVillagePresentCodeItem = ""
            selectedbVillagePresentLgdCodeItem = ""
            selectedVillagePresentItem = ""
            selectedGpPresentCodeItem = ""
            selectedbGpPresentLgdCodeItem = ""
            selectedGpPresentItem = ""
            selectedBlockPresentCodeItem = ""
            selectedbBlockPresentLgdCodeItem = ""
            selectedBlockPresentItem = ""



            binding.spinnerPresentAddressVillage.clearFocus()
            binding.spinnerPresentAddressVillage.setText("", false)

            binding.spinnerPresentAddressBlock.clearFocus()
            binding.spinnerPresentAddressBlock.setText("", false)

            binding.spinnerPresentAddressGp.clearFocus()
            binding.spinnerPresentAddressGp.setText("", false)



            if (selectedPermanentTypeItem.isNotEmpty()) {

                // First update visibility
                if (selectedPermanentTypeItem == "URBAN") {


                    wardPreCode.clear()
                    wardPreName.clear()



                    binding.llPresentAddressBlock.visibility = View.GONE
                    binding.llPresentAddressGp.visibility = View.GONE
                    binding.llPresentAddressVillage.visibility = View.GONE
                    binding.llPresentAddressWard.visibility = View.VISIBLE
                    binding.llPresentAddressUlb.visibility = View.VISIBLE
                } else {
                    binding.llPresentAddressBlock.visibility = View.VISIBLE
                    binding.llPresentAddressGp.visibility = View.VISIBLE
                    binding.llPresentAddressVillage.visibility = View.VISIBLE
                    binding.llPresentAddressWard.visibility = View.GONE
                    binding.llPresentAddressUlb.visibility = View.GONE
                }

                // Now clone layout and adjust constraints
                val constraintSet = ConstraintSet()
                constraintSet.clone(binding.expandAddress)

                // Clear old constraint
                constraintSet.clear(binding.llPresentAddressAdressLine.id, ConstraintSet.TOP)

                // Set new constraint target
                val topView = if (selectedPermanentTypeItem == "URBAN") {
                    binding.llPresentAddressWard.id
                } else {
                    binding.llPresentAddressVillage.id
                }

                constraintSet.connect(
                    binding.llPresentAddressAdressLine.id,
                    ConstraintSet.TOP,
                    topView,
                    ConstraintSet.BOTTOM
                )

                // Apply the constraint changes with animation
                TransitionManager.beginDelayedTransition(binding.expandAddress)
                constraintSet.applyTo(binding.expandAddress)
            }
        }




        binding.profileView.editEmailButton.setOnClickListener {

            showEditEmailBottomSheet()


        }




        binding.profileView.editImageButton.setOnClickListener {

            showFileSelectionDialog("PROFILE_PIC")

        }

        binding.tvLanguages.setOnClickListener {

            showStyledLanguageSelectionDialog()
        }


        // Secc Search Text
        searchQuery.observe(viewLifecycleOwner) { query ->
            if (query.length >= 4) {
                handleSearchQuery(query) // Trigger API call
            }
        }



        binding.progressBackButton.setOnClickListener {

            findNavController().navigateUp()
        }


        // Add TextWatcher to EditText
        binding.searchView.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                searchQuery.value = s.toString()
            }

            override fun afterTextChanged(s: Editable?) {}
        })

        binding.llPresentAddressState.gone()
        binding.llPresentAddressDistrict.gone()
        binding.llPresentAddressType.gone()
        binding.llPresentAddressBlock.gone()
        binding.llPresentAddressGp.gone()
        binding.llPresentAddressVillage.gone()
        binding.llPresentAddressAdressLine.gone()


        //Adapter Category

        categoryAdapter = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_spinner_dropdown_item,
            categoryList
        )
        binding.SpinnerCategory.setAdapter(categoryAdapter)


        //Adapter Multiple Branch

        selectBranchAdapter = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_spinner_dropdown_item,
            branchListValue
        )
        binding.bankingView.spinnerBranchName.setAdapter(selectBranchAdapter)


        //Adapter Marital

        maritalAdapter = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_spinner_dropdown_item,
            maritalList
        )

        binding.SpinnerMarital.setAdapter(maritalAdapter)






        pwdTypeAdapter = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_spinner_dropdown_item,
            pwdTypeList
        )

        binding.SpinnerPwdType.setAdapter(pwdTypeAdapter)




        gpPresentAdapter = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_spinner_dropdown_item,
            gp
        )

        binding.spinnerPresentAddressGp.setAdapter(gpPresentAdapter)


        //Adapter Highest Education

        highestEducationAdapter = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_spinner_dropdown_item,
            highestEducationList
        )

        highestEducationAdapterNew = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_spinner_dropdown_item,
            highestEducationListNew
        )




        binding.spinnerHighestEducation.setAdapter(highestEducationAdapter)
        binding.spinnerHighestEducationNew.setAdapter(highestEducationAdapterNew)

        //Adapter state setting
        stateAdapter = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_spinner_dropdown_item,
            state
        )

        binding.spinnerState.setAdapter(stateAdapter)
        //Secc Adapter Setting


        binding.recyclerView.layoutManager = LinearLayoutManager(requireContext())
        seccAdapter = SeccAdapter { selectedItem ->

            selectedAhlTin = selectedItem.ahltin
            selectedSeccName = selectedItem.seccname
            binding.searchView.setText("Father:-" + selectedItem.fathername)
            toastShort("Selected Item: ${selectedItem.seccname}")
            binding.recyclerView.gone()
        }
        binding.recyclerView.adapter = seccAdapter

        //Adapter District setting

        districtAdapter = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_spinner_dropdown_item,
            district
        )

        binding.spinnerDistrict.setAdapter(districtAdapter)


        //Adapter Block setting

        blockAdapter = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_spinner_dropdown_item,
            block
        )

        binding.spinnerBlock.setAdapter(blockAdapter)

        //Adapter GP setting

        gpAdapter = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_spinner_dropdown_item,
            gp
        )

        binding.spinnerGp.setAdapter(gpAdapter)


        //Adapter Village setting

        villageAdapter = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_spinner_dropdown_item,
            village
        )

        binding.spinnerVillage.setAdapter(villageAdapter)


        //Present Address Adapter

        //Adapter state setting
        statePresentAdapter = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_spinner_dropdown_item,
            state
        )

        binding.SpinnerPresentAddressStateName.setAdapter(statePresentAdapter)


        //Adapter District setting

        districtPresentAdapter = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_spinner_dropdown_item,
            district
        )

        binding.spinnerPresentAddressDistrict.setAdapter(districtPresentAdapter)


        //Adapter Block setting

        blockPresentAdapter = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_spinner_dropdown_item,
            block
        )
        binding.spinnerPresentAddressBlock.setAdapter(blockPresentAdapter)



        villagePresentAdapter = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_spinner_dropdown_item,
            village
        )




        binding.spinnerPresentAddressVillage.setAdapter(villagePresentAdapter)


        //Secc Address Adapter

        stateSeccAdapter = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_spinner_dropdown_item,
            state
        )


        //Adapter District setting

        districtSeccAdapter = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_spinner_dropdown_item,
            district
        )

        binding.spinnerDistrictSecc.setAdapter(districtSeccAdapter)


        //Adapter Block setting

        blockSeccAdapter = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_spinner_dropdown_item,
            block
        )

        binding.spinnerBlockSecc.setAdapter(blockSeccAdapter)


        //Adapter GP setting

        gpSeccAdapter = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_spinner_dropdown_item,
            gp
        )

        binding.spinnerGpSecc.setAdapter(gpSeccAdapter)


        //Adapter Village setting

        villageSeccAdapter = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_spinner_dropdown_item,
            village
        )

        binding.spinnerVillageSecc.setAdapter(villageSeccAdapter)

        //Adapter TechEducation setting

        TechEduAdapter = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_spinner_dropdown_item,
            courseesName
        )

        binding.spinnerTechnicalEducation.setAdapter(TechEduAdapter)

        //Adapter TechDomainEducation setting

        TechEduDomaiAdapter = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_spinner_dropdown_item,
            courseesDomainName
        )

        binding.spinnerDomainOfTech.setAdapter(TechEduDomaiAdapter)

        //Adapter Where Have u heard setting

        HeardAdapter = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_spinner_dropdown_item,
            heardName
        )

        binding.spinnerHeardAboutddugky.setAdapter(HeardAdapter)



        typeAdapter = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_spinner_dropdown_item,
            typeList
        )

        binding.spinnerType.setAdapter(typeAdapter)




        ulbAdapter = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_spinner_dropdown_item,
            ulbPreName
        )

        binding.spinnerUlb.setAdapter(ulbAdapter)


        wardAdapter = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_spinner_dropdown_item,
            wardName
        )

        binding.spinnerWard.setAdapter(wardAdapter)




        ulbPreAdapter = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_spinner_dropdown_item,
            ulbPreName
        )

        binding.spinnerPresentAddressUlb.setAdapter(ulbPreAdapter)


        wardPreAdapter = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_spinner_dropdown_item,
            wardPreName
        )

        binding.spinnerPresentAddressWard.setAdapter(wardPreAdapter)



        typePresentAdapter = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_spinner_dropdown_item,
            typeList
        )

        binding.spinnerPresentAddressType.setAdapter(typePresentAdapter)





        binding.profileView.viewDetails.setText(R.string.view_profile)


        binding.shgMobView.llTopShgMob.setOnClickListener {


            if (isShgMobVisible && mobShgStatus.contains("0")) {


                isShgMobVisible = false
                binding.shgMobView.expandShgMob.visible()
                binding.shgMobView.viewShgMob.visible()

            }

            else{

                isShgMobVisible = true
                binding.shgMobView.expandShgMob.gone()
                binding.shgMobView.viewShgMob.gone()

            }

            if (mobShgStatus.contains("1"))

            {

                showYesNoDialog(
                    context = requireContext(),  // Use your context here (e.g., `requireContext()` in fragments)
                    title = "Confirmation",
                    message = "Do you want to edit your personal info?",
                    onYesClicked = {
                        // Action for Yes button
                        isShgMobVisible = false
                        binding.shgMobView.expandShgMob.visible()
                        binding.shgMobView.viewShgMob.visible()


                        startSavedShgEditFlow()


                    },
                    onNoClicked = {

                    }
                )



            }
        }



        // open llTop by 1 change 0



        binding.llTopPersonal.setOnClickListener {

            if (isPersonalVisible && personalStatus.contains("0")) {

                isPersonalVisible = false
                binding.personalExpand.visible()
                binding.viewSecc.visible()

            }
            else {
                isPersonalVisible = true
                binding.personalExpand.gone()
                binding.viewSecc.gone()
            }


            if (personalStatus.contains("1")) {

                showYesNoDialog(
                    context = requireContext(),  // Use your context here (e.g., `requireContext()` in fragments)
                    title = "Confirmation",
                    message = "Do you want to edit your personal info?",
                    onYesClicked = {
                        // Action for Yes button
                        isPersonalVisible = false
                        binding.personalExpand.visible()
                        binding.viewSecc.visible()

                        for (x in userCandidatePersonalDetailsList2) {
                            try {
                                // Populate the UI
                                binding.etGName.setText(x.guardianName)
                                binding.etGNumber.setText(x.guardianMobilNo)
                                binding.etMotherName.setText(x.motherName)
                                binding.etFIncome.setText(x.annualFamilyIncome)
                                binding.etllVoterId.setText(x.voterId)
                                binding.etdrivingId.setText(x.dlNo)
                                //  binding.SpinnerCategory.setText(x.castCategory)
                                setDropdownValue(
                                    binding.SpinnerCategory,
                                    x.castCategory,
                                    categoryList
                                )
                                setDropdownValue(
                                    binding.SpinnerMarital,
                                    x.maritalStatus,
                                    maritalList
                                )

                                if (x.isDisablity == "Yes")
                                {
                                    binding.tvPwdType.visible()
                                    binding.llPwdType.visible()
                                }

                                setDropdownValue(
                                    binding.SpinnerPwdType,
                                    x.disabilityType?:"N/A",
                                    pwdTypeList
                                )

                                binding.etShgValidate.setText(x.shgNo)
                                binding.etNregaValidate.setText(x.naregaJobCard)

                                val minorityStatusn = x.isMinority
                                val pwdStatusn = x.isDisablity
                                val nregaJobCardStatusn = x.isNarega
                                val shgStatusn = x.isSHG
                                val pmayStatusn = x.isPmayg
                                val antyodayaStatusn = x.antyodaya
                                val rsbyStatusm = x.isRSBY
                                val pipStatusn = x.isPIP

                                // Set the UI based on conditions
                                handleStatus(
                                    binding.optionMinorityYesSelect,
                                    binding.optionMinorityNoSelect,
                                    minorityStatusn
                                )
                                handleStatus(
                                    binding.optionPwdYesSelect,
                                    binding.optionPwdNoSelect,
                                    pwdStatusn
                                )
                                handleStatus(
                                    binding.optionNregaJobYesSelect,
                                    binding.optionNregaJobNoSelect,
                                    nregaJobCardStatusn
                                )
                                handleStatus(
                                    binding.optionShgYesSelect,
                                    binding.optionShgNoSelect,
                                    shgStatusn
                                )
                                //Changes
                                handleStatus(
                                    binding.optionPmayYesSelect,
                                    binding.optionPmayNoSelect,
                                    pmayStatusn
                                )
                                handleStatus(
                                    binding.optionAntyodayaYesSelect,
                                    binding.optionAntyodayaNoSelect,
                                    antyodayaStatusn
                                )
                                handleStatus(
                                    binding.optionllRsbyYesSelect,
                                    binding.optionllRsbyNoSelect,
                                    rsbyStatusm
                                )
                                handleStatus(
                                    binding.optionPipYesSelect,
                                    binding.optionPipNoSelect,
                                    pipStatusn
                                )

                                if (shgStatusn == "No") {

                                    binding.etShgValidate.gone()
                                    binding.btnShgValidate.gone()
                                }

                                if (pmayStatusn == "No") {

                                    binding.pmaygUpload.gone()
                                } else
                                    binding.pmaygUpload.visible()

                                guardianName = x.guardianName
                                motherName = x.motherName
                                guardianMobileNumber = x.guardianMobilNo
                                yearlyIncomeFamily = x.annualFamilyIncome
                                voterIdNo = x.voterId
                                drivingLicenceNumber = x.dlNo
                                selectedCategoryItem = x.castCategory
                                selectedMaritalItem = x.maritalStatus
                                selectedPwdTypeItem = x.disabilityType?:"N/A"
                                minorityStatus = x.isMinority
                                pwdStatus = x.isDisablity
                                nregaStatus = x.isNarega
                                pmayStatus = x.isPmayg
                                nregaJobCard = x.naregaJobCard
                                shgStatus = x.isSHG
                                shgCode = x.shgNo
                                antoyadaStatus = x.antyodaya
                                rsbyStatus = x.isRSBY
                                pipStatus = x.isPIP

                            } catch (e: Exception) {
                                showSnackBar("Error setting data: ${e.message}")
                            }
                        }

                    },
                    onNoClicked = {

                    }
                )


            }


        }

        binding.llTopSecc.setOnClickListener {


            if (isSeccInfoVisible && seccStatus.contains("0")) {

                isSeccInfoVisible = false
                binding.expandSecc.visible()
                binding.viewSeccc.visible()
                commonViewModel.getDistrictListApi(
                    stateRegCode,
                    AppUtil.getSavedTokenPreference(requireContext()),
                    userPreferences.getUseID()
                )
                block.clear()
                gp.clear()
                village.clear()


            } else {

                isSeccInfoVisible = true
                binding.expandSecc.gone()
                binding.viewSeccc.gone()
            }

            if (seccStatus.contains("1")) {

                showYesNoDialog(
                    context = requireContext(),  // Use your context here (e.g., `requireContext()` in fragments)
                    title = "Confirmation",
                    message = "Do you want to edit your Secc info?",
                    onYesClicked = {
                        isSeccInfoVisible = false
                        binding.expandSecc.visible()
                        binding.viewSeccc.visible()


                        for (x in userCandidateSeccDetailsList) {


                            lifecycleScope.launch {

                                commonViewModel.getDistrictListApi(
                                    x.seccStateCode,
                                    AppUtil.getSavedTokenPreference(requireContext()),
                                    userPreferences.getUseID()
                                )
                                commonViewModel.getBlockListApi(
                                    x.seccDistrictCode,
                                    AppUtil.getSavedTokenPreference(requireContext()),
                                    userPreferences.getUseID()
                                )
                                gpSeccAdapter.notifyDataSetChanged()
                                commonViewModel.getGpListApi(
                                    x.seccBlcokCode,
                                    AppUtil.getSavedTokenPreference(requireContext()),
                                    userPreferences.getUseID()
                                )
                                commonViewModel.getVillageListApi(
                                    x.seccGPCode,
                                    AppUtil.getSavedTokenPreference(requireContext()),
                                    userPreferences.getUseID()
                                )

                                delay(2000)

                                binding.stateesecc.text = x.seccStateName


                                // setDropdownValue(binding.spinnerStateSecc, x.seccStateName, state)
                                setDropdownValue(
                                    binding.spinnerDistrictSecc,
                                    x.seccDistrictName,
                                    district
                                )
                                setDropdownValue(binding.spinnerBlockSecc, x.seccBlockName, block)
                                setDropdownValue(binding.spinnerGpSecc, x.seccGPName, gp)
                                setDropdownValue(
                                    binding.spinnerVillageSecc,
                                    x.seccVillageName,
                                    village
                                )

                            }



                            selectedSeccStateCodeItem = x.seccStateCode
                            selectedSeccDistrictCodeItem = x.seccDistrictCode
                            selectedSeccBlockCodeItem = x.seccBlcokCode
                            selectedSeccGpCodeItem = x.seccGPCode
                            selectedSeccVillageCodeItem = x.seccVillageCode
                            selectedSeccName = x.seccCandidateName
                            selectedAhlTin = x.seccAHLTIN
                            selectedbSeccVillageLgdCodeItem = x.seccLgdVillCode


                        }


                    },
                    onNoClicked = {

                    }
                )

            }


        }

        binding.llTopAddress.setOnClickListener {

            if (isAddressVisible && addressStatus.contains("0")) {
                isAddressVisible = false
                binding.expandAddress.visible()
                binding.viewAddress.visible()
                commonViewModel.getDistrictListApi(
                    stateRegCode,
                    AppUtil.getSavedTokenPreference(requireContext()),
                    userPreferences.getUseID()
                )
                block.clear()
                gp.clear()
                village.clear()
                ulbCode.clear()
                ulbName.clear()
                wardName.clear()
                wardCode.clear()

            } else {
                isAddressVisible = true
                binding.expandAddress.gone()
                binding.viewAddress.gone()
            }

            if (addressStatus.contains("1")) {
                showYesNoDialog(
                    context = requireContext(),
                    title = "Confirmation",
                    message = "Do you want to edit your Address info?",
                    onYesClicked = {
                        isAddressVisible = false
                        binding.expandAddress.visible()
                        binding.viewAddress.visible()
                        binding.btnAddressSubmit.visible()


                        for (x in userCandidateAddressDetailsList2) {

                            selectedDistrictLgdCodeItem = x.permanentDistrictLgdCode
                            selectedDistrictCodeItem = x.permanentDistrictCode

                            if (x.permanentLocality == "RURAL") {


                                lifecycleScope.launch {
                                    //   district.clear()

                                    commonViewModel.getBlockListApi(
                                        x.permanentDistrictCode,
                                        AppUtil.getSavedTokenPreference(requireContext()),
                                        userPreferences.getUseID()
                                    )
                                    gpAdapter.notifyDataSetChanged()
                                    //  binding.TvDisName.visible()
                                    //  binding.spinnerAutoDistrict.gone()
                                    //binding.TvDisName.text = x.permanentDistrictName


                                    setDropdownValue(
                                        binding.spinnerDistrict,
                                        x.permanentDistrictName,
                                        district
                                    )


                                    commonViewModel.getGpListApi(
                                        x.permanentBlcokCode,
                                        AppUtil.getSavedTokenPreference(requireContext()),
                                        userPreferences.getUseID()
                                    )
                                    commonViewModel.getVillageListApi(
                                        x.permanentGPCode,
                                        AppUtil.getSavedTokenPreference(requireContext()),
                                        userPreferences.getUseID()
                                    )


                                    delay(1000)



                                    setDropdownValue(
                                        binding.spinnerType,
                                        x.permanentLocality,
                                        typeList
                                    )

                                    setDropdownValue(
                                        binding.spinnerBlock,
                                        x.permanentBlockName,
                                        block
                                    )
                                    setDropdownValue(binding.spinnerGp, x.permanentGPName, gp)
                                    setDropdownValue(
                                        binding.spinnerVillage,
                                        x.permanentVillageName,
                                        village
                                    )


                                }






                                binding.etAdressLine.setText(x.permanentStreet1)
                                binding.etAdressLine2.setText(x.permanentStreet2)
                                binding.etPinCode.setText(x.permanentPinCode)
                                val adreessStatus = x.isPresentAddressSame

                                binding.etPresentAddressAdressLine.setText(x.presentStreet1)
                                binding.etPresentLine2.setText(x.presentStreet2)
                                binding.etPresentPinCode.setText(x.presentPinCode)

                                handleStatus(
                                    binding.optionllSamePermanentYesSelect,
                                    binding.optionSamePermanentNoSelect,
                                    adreessStatus
                                )


                                selectedStateCodeItem = x.permanentStateCode
                                selectedDistrictCodeItem = x.permanentDistrictCode
                                selectedDistrictLgdCodeItem = x.permanentDistrictLgdCode


                                selectedDistrictPresentLgdCodeItem = x.presentDistrictLgdCode



                                selectedTypeItem = x.permanentLocality
                                selectedPermanentTypeItem = x.presentLocality
                                selectedBlockCodeItem = x.permanentBlcokCode
                                selectedGpCodeItem = x.permanentGPCode
                                selectedVillageCodeItem = x.permanentVillageCode

                                isPermanentStatus = x.isPresentAddressSame


                                selectedStatePresentCodeItem = x.presentStateCode
                                selectedDistrictPresentCodeItem = x.presentDistrictCode
                                selectedBlockPresentCodeItem = x.presentBlcokCode
                                selectedGpPresentCodeItem = x.presentGPCode
                                selectedVillagePresentCodeItem = x.presentVillageCode



                                addressPresentLine1 = x.presentStreet1
                                addressPresentLine2 = x.presentStreet2
                                pinCodePresent = x.presentPinCode

                                addressLine1 = x.permanentStreet1
                                addressLine2 = x.permanentStreet2
                                pinCode = x.permanentPinCode


                            } else if (x.permanentLocality == "URBAN") {

                                lifecycleScope.launch {
                                    district.clear()

                                    val constraintSet1 = ConstraintSet()
                                    constraintSet1.clone(binding.expandAddress)

                                    // Clear old constraint
                                    constraintSet1.clear(binding.llAdressLine.id, ConstraintSet.TOP)


                                    val targetId1 = if (x.isPresentAddressSame == "No") {
                                        binding.llWard.id


                                    } else {
                                        binding.llVillage.id
                                    }

                                    constraintSet1.connect(
                                        binding.llAdressLine.id,
                                        ConstraintSet.TOP,
                                        targetId1,
                                        ConstraintSet.BOTTOM
                                    )

                                    // Apply transition and new constraints
                                    TransitionManager.beginDelayedTransition(binding.expandAddress)
                                    constraintSet1.applyTo(binding.expandAddress)


                                    commonViewModel.getUlbAPI(
                                        ULBReq(
                                            BuildConfig.VERSION_NAME,
                                            userPreferences.getUseID(),
                                            x.permanentDistrictLgdCode
                                        ), AppUtil.getSavedTokenPreference(requireContext())
                                    )
                                    gpAdapter.notifyDataSetChanged()
                                    //  binding.TvDisName.visible()
                                    //   binding.spinnerAutoDistrict.gone()
                                    binding.llBlock.visibility = View.GONE
                                    binding.llGp.visibility = View.GONE
                                    binding.llVillage.visibility = View.GONE
                                    binding.llWard.visibility = View.VISIBLE
                                    binding.llUlb.visibility = View.VISIBLE
                                    //      binding.TvDisName.text = x.permanentDistrictName


                                    setDropdownValue(
                                        binding.spinnerDistrict,
                                        x.permanentDistrictName,
                                        district
                                    )






                                    val constraintSet = ConstraintSet()
                                    constraintSet.clone(binding.expandAddress)

                                    // Clear old constraint
                                    constraintSet.clear(binding.llAdressLine.id, ConstraintSet.TOP)

                                    // Add new constraint
                                    val targetId =
                                        binding.llWard.id


                                    constraintSet.connect(
                                        binding.llAdressLine.id,
                                        ConstraintSet.TOP,
                                        targetId,
                                        ConstraintSet.BOTTOM
                                    )

                                    // Apply transition and new constraints
                                    TransitionManager.beginDelayedTransition(binding.expandAddress)
                                    constraintSet.applyTo(binding.expandAddress)


                                    commonViewModel.getWardAPI(
                                        WardReq(
                                            BuildConfig.VERSION_NAME,
                                            userPreferences.getUseID(),
                                            x.permanentulbCode
                                        ), AppUtil.getSavedTokenPreference(requireContext())
                                    )


                                    delay(1000)



                                    setDropdownValue(
                                        binding.spinnerType,
                                        x.permanentLocality,
                                        typeList
                                    )

                                    setDropdownValue(
                                        binding.spinnerUlb,
                                        x.permanentulbName,
                                        ulbName
                                    )
                                    setDropdownValue(
                                        binding.spinnerWard,
                                        x.permanentWardName,
                                        wardName
                                    )

                                }





                                binding.etAdressLine.setText(x.permanentStreet1)
                                binding.etAdressLine2.setText(x.permanentStreet2)
                                binding.etPinCode.setText(x.permanentPinCode)
                                val adreessStatus = x.isPresentAddressSame

                                binding.etPresentAddressAdressLine.setText(x.presentStreet1)
                                binding.etPresentLine2.setText(x.presentStreet2)
                                binding.etPresentPinCode.setText(x.presentPinCode)

                                handleStatus(
                                    binding.optionllSamePermanentYesSelect,
                                    binding.optionSamePermanentNoSelect,
                                    adreessStatus
                                )




                                selectedStateCodeItem = x.permanentStateCode
                                selectedDistrictCodeItem = x.permanentDistrictCode
                                selectedTypeItem = x.permanentLocality
                                selectedPermanentTypeItem = x.presentLocality

                                selectedBlockCodeItem = x.permanentBlcokCode
                                selectedGpCodeItem = x.permanentGPCode
                                selectedVillageCodeItem = x.permanentVillageCode

                                selectedUlbCodeItem = x.permanentulbCode
                                selectedWardCodeItem = x.permanentWardCode






                                isPermanentStatus = x.isPresentAddressSame


                                selectedStatePresentCodeItem = x.presentStateCode
                                selectedDistrictPresentCodeItem = x.presentDistrictCode
                                selectedBlockPresentCodeItem = x.presentBlcokCode
                                selectedGpPresentCodeItem = x.presentGPCode
                                selectedVillagePresentCodeItem = x.presentVillageCode


                                selectedPreUlbCodeItem = x.presentUlbCode
                                selectedPreWardCodeItem = x.presentWardCode


                                addressPresentLine1 = x.presentStreet1
                                addressPresentLine2 = x.presentStreet2
                                pinCodePresent = x.presentPinCode

                                addressLine1 = x.permanentStreet1
                                addressLine2 = x.permanentStreet2
                                pinCode = x.permanentPinCode


                            }


                        }


                    },
                    onNoClicked = {

                    }
                )


            }
        }

        binding.llTopEducational.setOnClickListener {

            if (isEducationalInfoVisible && educationalStatus.contains("0")) {
                isEducationalInfoVisible = false
                binding.expandEducational.visible()
                binding.viewEducational.visible()
            } else {


                isEducationalInfoVisible = true
                binding.expandEducational.gone()
                binding.viewEducational.gone()
            }

            if (educationalStatus.contains("1")) {
                showYesNoDialog(
                    context = requireContext(),  // Use your context here (e.g., `requireContext()` in fragments)
                    title = "Confirmation",
                    message = "Do you want to edit your Educational info?",
                    onYesClicked = {
                        isEducationalInfoVisible = false
                        binding.expandEducational.visible()
                        binding.viewEducational.visible()

                        for (x in userCandidateEducationalDetailsList) {



                            if (x.highesteducation == "Schooling") {
                                binding.schoolingInput.visibility = View.VISIBLE
                                binding.classLabel.visibility = View.VISIBLE
                                binding.schoolingInput.hint = "Class"
                                binding.llYearOfPassingTech.visibility = View.VISIBLE
                                binding.btnEIddressSubmit.visible()
                                binding.llTechEducation.visibility = View.GONE
                                binding.llDomainOfTech.visibility = View.GONE
                            }else{
                                commonViewModel.getTechEducation(
                                    BuildConfig.VERSION_NAME,
                                    AppUtil.getSavedTokenPreference(requireContext()),
                                    userPreferences.getUseID(),
                                    x.highesteducation
                                )

                                commonViewModel.getTechEducationDomainAPI(
                                    BuildConfig.VERSION_NAME,
                                    x.techQualificationId,
                                    AppUtil.getSavedTokenPreference(requireContext()),
                                    userPreferences.getUseID()
                                )
                                binding.llTechEducation.visibility = View.VISIBLE
                                binding.llDomainOfTech.visibility = View.VISIBLE
                                binding.llYearOfPassingTech.visibility = View.VISIBLE
                                binding.schoolingInput.visibility = View.GONE
                                binding.classLabel.visibility = View.GONE
                                binding.btnEIddressSubmit.visible()
                            }

                            lifecycleScope.launch {
                                showProgressBar()

                                delay(1000)

                                setDropdownValue(
                                    binding.spinnerHighestEducationNew,
                                    x.highesteducation,
                                    highestEducationListNew
                                )
                                setDropdownValue(
                                    binding.spinnerHighestEducation,
                                    x.highestClass,
                                    highestEducationList
                                )
                                setDropdownValue(
                                    binding.spinnerTechnicalEducation,
                                    x.techQualification,
                                    courseesName
                                )
                                setDropdownValue(
                                    binding.spinnerDomainOfTech,
                                    x.techDomain,
                                    courseesDomainName
                                )
                                hideProgressBar()
                            }



                            binding.tvClickYearOfPassing.setText(x.monthYearOfPassing)
                            binding.tvLanguages.setText(x.language)
                            handleStatus(
                                binding.optionTechnicalEducationYesSelect,
                                binding.optionTechnicalEducationNoSelect,
                                ""
                            )


                            binding.tvClickYearOfPassingTech.setText(x.monthYearOfPassing)



                            selectedHighestEducationItem = x.highestClass
                            highestEducationDate = x.monthYearOfPassing

                            result = StringBuilder(x.language)

                            //technicalEducationStatus = x.isTechEducate
                            selectedTechEducationItemCode = x.techQualificationId
                            //selectedTechEducationDate = x.passingTechYear
                            selectedTechEducationDomainCode = x.techDomainId


                        }
                    },
                    onNoClicked = {

                    }
                )

            }
        }

        binding.llTopEmployment.setOnClickListener {

            if (isEmploymentInfoVisible && employmentStatus.contains("0")) {
                isEmploymentInfoVisible = false
                binding.expandEmployment.visible()
                binding.viewEmployment.visible()
            } else {

                isEmploymentInfoVisible = true
                binding.expandEmployment.gone()
                binding.viewEmployment.gone()
            }
            if (employmentStatus.contains("1")) {
                showYesNoDialog(
                    context = requireContext(),  // Use your context here (e.g., `requireContext()` in fragments)
                    title = "Confirmation",
                    message = "Do you want to edit your Employment info?",
                    onYesClicked = {
                        isEmploymentInfoVisible = false
                        binding.expandEmployment.visible()
                        binding.viewEmployment.visible()


                        for (x in userCandidateEmploymentDetailsList) {

                            val currentluempo = x.isEmployeed
                            val natureEmp = x.empNature
                            if (currentluempo=="Yes"){

                                binding.llnatureOfEmpl.visible()

                            }
                            else
                                binding.llnatureOfEmpl.gone()


                            if (natureEmp.contains("Self Employed")) {
                                binding.optionnatureOfEmplYesSelect.setBackgroundResource(R.drawable.card_background_selected)
                                binding.optionnatureOfEmpldNoSelect.setBackgroundResource(R.drawable.card_background)
                            } else if (natureEmp.contains("Salaried")) {

                                binding.optionnatureOfEmpldNoSelect.setBackgroundResource(R.drawable.card_background_selected)
                                binding.optionnatureOfEmplYesSelect.setBackgroundResource(R.drawable.card_background)
                            }

                            handleStatus(
                                binding.optionCurentlyEmployedYesSelect,
                                binding.optionCurentlyEmployedNoSelect,
                                currentluempo
                            )


                            binding.etCurrentEarning.setText(x.monthlyEarning)
                            binding.etExpectationSalary.setText(x.expectedSalary)


                            currentlyEmpStatus = x.isEmployeed
                            natureEmpEmpStatus = x.empNature
                            //selectedInterestedIn = x.intrestedIn
                            selectedIEmploymentPref = x.empPreference
                            selectedJobLocation = x.preferJobLocation
                            currentSalary = x.monthlyEarning
                            salaryExpectation = x.expectedSalary


                        }


                    },
                    onNoClicked = {

                    }
                )


            }
        }



        binding.bankingView.llTopBanking.setOnClickListener {

            if (isBankingInfoVisible && bankingStatus.contains("0")) {
                isBankingInfoVisible = false
                binding.bankingView.expandBanking.visible()
                binding.bankingView.viewBanking.visible()
                showBankListUI()
            } else {

                isBankingInfoVisible = true
                binding.bankingView.expandBanking.gone()
                binding.bankingView.viewBanking.gone()
            }
            if (bankingStatus.contains("1")) {
                showYesNoDialog(
                    context = requireContext(),  // Use your context here (e.g., `requireContext()` in fragments)
                    title = "Confirmation",
                    message = "Do you want to edit your Banking info?",
                    onYesClicked = {
                        isBankingInfoVisible = false
                        binding.bankingView.expandBanking.visible()
                        binding.bankingView.viewBanking.visible()
                        showBankFormUI()



                    },
                    onNoClicked = {

                    }
                )

            }
        }

        binding.llTopTraining.setOnClickListener {

            if (isTrainingInfoVisible && trainingStatus.contains("0")) {
                isTrainingInfoVisible = false
                binding.expandTraining.visible()
                binding.viewTraining.visible()
            } else {
                isTrainingInfoVisible = true
                binding.expandTraining.gone()
                binding.viewTraining.gone()
            }
            if (trainingStatus.contains("1")) {


                showYesNoDialog(
                    context = requireContext(),
                    title = "Confirmation",
                    message = "Do you want to edit your Training info?",
                    onYesClicked = {
                        isTrainingInfoVisible = false
                        binding.expandTraining.visible()
                        binding.viewTraining.visible()



                        for (x in userCandidateTrainingDetailsList) {
                            val recievedTrainingBeforeStatus = x.isPreTraining
                            // val heardStatus = x.hearedAboutScheme

                            // Set the UI based on conditions
                            handleStatus(
                                binding.optionrecievedAnyTrainingBeforeYesSelect,
                                binding.optioRecievedAnyTrainingBeforeNoSelect,
                                recievedTrainingBeforeStatus
                            )
                            setDropdownValue(
                                binding.spinnerSchemeInterestedIn,
                                x.schemeType,
                                schemesList
                            )

                            binding.tvClickPreviouslycompletedduring.text = x.compTrainingDuration
                            binding.tvSectorItems.text = x.sectorName
                            binding.tvTradeItems.text = x.trade
                            traingBeforeStatus = x.isPreTraining
                            selectedPrevCompleteTraining = x.preCompTraining
                            previousTrainingDuration = x.compTrainingDuration
                            // haveUHeardStatus = x.hearedAboutScheme
                            //selectedHeardABoutItem = x.hearedFrom
                            selectedSector = x.sectorName
                            selectedTrade = x.trade
                            selectedSchemeItem= x.schemeType


                        }


                    },
                    onNoClicked = {
                    }
                )
            }
        }

        binding.tvClickYearOfPassing.setOnClickListener {
            showMonthYearPicker { selectedYear, selectedMonth ->
                // Handle the selected month and year
                highestEducationDate = "$selectedMonth/$selectedYear"
                binding.tvClickYearOfPassing.text = "$selectedMonth/$selectedYear"

            }
        }

        binding.tvClickYearOfPassingTech.setOnClickListener {

            showMonthYearPicker { selectedYear, selectedMonth ->
                // Handle the selected month and year
                binding.tvClickYearOfPassingTech.text = "$selectedMonth/$selectedYear"
                highestEducationDate = "$selectedMonth/$selectedYear"

            }
        }

        binding.tvClickPreviouslycompletedduring.setOnClickListener {

            showMonthYearPicker { selectedYear, selectedMonth ->
                // Handle the selected month and year
                previouslycompletedduring = "$selectedMonth/$selectedYear"
                binding.tvClickPreviouslycompletedduring.text = "$selectedMonth/$selectedYear"

            }
        }

        //Ifsc Search

        binding.bankingView.progressButton.centerButton.setOnClickListener {
            val inputText = binding.bankingView.etIfscCode.text.toString()
            val upperCaseText = inputText.uppercase()
            val encryptedUpperCaseText = AESCryptography.encryptIntoBase64String(
                upperCaseText,
                AppConstant.Constants.ENCRYPT_KEY,
                AppConstant.Constants.ENCRYPT_IV_KEY
            )

            commonViewModel.getBankDetailsAPI(
                BankingReq(
                    BuildConfig.VERSION_NAME,
                    encryptedUpperCaseText, userPreferences.getUseID()
                ), AppUtil.getSavedTokenPreference(requireContext())
            )
            collectBankResponse()
        }

        //Category Selection

        binding.SpinnerCategory.setOnItemClickListener { parent, view, position, id ->
            selectedCategoryItem = parent.getItemAtPosition(position).toString()
        }


        // Marital selection

        binding.SpinnerMarital.setOnItemClickListener { parent, view, position, id ->
            selectedMaritalItem = parent.getItemAtPosition(position).toString()


        }


        // pwdType selection

        binding.SpinnerPwdType.setOnItemClickListener { parent, view, position, id ->
            selectedPwdTypeItem = parent.getItemAtPosition(position).toString()


        }


        // Highest Education selection

        binding.spinnerHighestEducation.setOnItemClickListener { parent, view, position, id ->
            selectedHighestEducationItem = parent.getItemAtPosition(position).toString()
        }

        binding.spinnerSchemeInterestedIn.setOnItemClickListener { parent, view, position, id ->
            selectedSchemeItem = parent.getItemAtPosition(position).toString()
        }



        binding.spinnerHighestEducationNew.setOnItemClickListener { parent, view, position, id ->
            selectedHighestEducationItemNew = parent.getItemAtPosition(position).toString()
            if (selectedHighestEducationItemNew == "Schooling") {
                binding.schoolingInput.visibility = View.VISIBLE
                binding.classLabel.visibility = View.VISIBLE
                binding.schoolingInput.hint = "Class"
                binding.llYearOfPassingTech.visibility = View.VISIBLE
                binding.btnEIddressSubmit.visible()
                binding.llTechEducation.visibility = View.GONE
                binding.llDomainOfTech.visibility = View.GONE
                selectedTechEducationDate = ""
                selectedTechEducationItemCode = ""
                selectedTechEducationDomainCode = ""
                selectedHighestEducationItem = ""



                // clear month/year
                binding.tvClickYearOfPassingTech.clearFocus()
                binding.tvClickYearOfPassingTech.text = ""

                //clear course
                TechEduAdapter.notifyDataSetChanged()
                binding.spinnerTechnicalEducation.clearFocus()
                binding.spinnerTechnicalEducation.setText("", false)

                //clear domain
                TechEduDomaiAdapter.notifyDataSetChanged()
                binding.spinnerDomainOfTech.clearFocus()
                binding.spinnerDomainOfTech.setText("", false)

            }
            else if (selectedHighestEducationItemNew == "Diploma") {
                binding.llTechEducation.visibility = View.VISIBLE
                binding.llDomainOfTech.visibility = View.VISIBLE
                binding.llYearOfPassingTech.visibility = View.VISIBLE
                binding.schoolingInput.visibility = View.GONE
                binding.classLabel.visibility = View.GONE
                binding.btnEIddressSubmit.visible()
                commonViewModel.getTechEducation(
                    BuildConfig.VERSION_NAME,
                    AppUtil.getSavedTokenPreference(requireContext()),
                    userPreferences.getUseID(),
                    selectedHighestEducationItemNew.toString()
                )
                selectedTechEducationDate = ""
                selectedTechEducationItemCode = ""
                selectedTechEducationDomainCode = ""
                selectedHighestEducationItem = ""

                //clear class
                highestEducationAdapter.notifyDataSetChanged()
                binding.spinnerHighestEducation.clearFocus()
                binding.spinnerHighestEducation.setText("", false)

                // clear month/year
                binding.tvClickYearOfPassingTech.clearFocus()
                binding.tvClickYearOfPassingTech.text = ""

                //clear course
                TechEduAdapter.notifyDataSetChanged()
                binding.spinnerTechnicalEducation.clearFocus()
                binding.spinnerTechnicalEducation.setText("", false)

                //clear domain
                TechEduDomaiAdapter.notifyDataSetChanged()
                binding.spinnerDomainOfTech.clearFocus()
                binding.spinnerDomainOfTech.setText("", false)

            }
            else if (selectedHighestEducationItemNew == "Graduation") {
                binding.llTechEducation.visibility = View.VISIBLE
                binding.llDomainOfTech.visibility = View.VISIBLE
                binding.llYearOfPassingTech.visibility = View.VISIBLE
                binding.schoolingInput.visibility = View.GONE
                binding.classLabel.visibility = View.GONE
                binding.btnEIddressSubmit.visible()
                commonViewModel.getTechEducation(
                    BuildConfig.VERSION_NAME,
                    AppUtil.getSavedTokenPreference(requireContext()),
                    userPreferences.getUseID(),
                    selectedHighestEducationItemNew.toString()
                )
                selectedTechEducationDate = ""
                selectedTechEducationItemCode = ""
                selectedTechEducationDomainCode = ""
                selectedHighestEducationItem = ""

                //clear class
                highestEducationAdapter.notifyDataSetChanged()
                binding.spinnerHighestEducation.clearFocus()
                binding.spinnerHighestEducation.setText("", false)

                // clear month/year
                binding.tvClickYearOfPassingTech.clearFocus()
                binding.tvClickYearOfPassingTech.text = ""

                //clear course
                TechEduAdapter.notifyDataSetChanged()
                binding.spinnerTechnicalEducation.clearFocus()
                binding.spinnerTechnicalEducation.setText("", false)

                //clear domain
                TechEduDomaiAdapter.notifyDataSetChanged()
                binding.spinnerDomainOfTech.clearFocus()
                binding.spinnerDomainOfTech.setText("", false)

            }
            else if (selectedHighestEducationItemNew == "Post Graduation") {
                binding.llTechEducation.visibility = View.VISIBLE
                binding.llDomainOfTech.visibility = View.VISIBLE
                binding.llYearOfPassingTech.visibility = View.VISIBLE
                binding.schoolingInput.visibility = View.GONE
                binding.classLabel.visibility = View.GONE
                binding.btnEIddressSubmit.visible()
                commonViewModel.getTechEducation(
                    BuildConfig.VERSION_NAME,
                    AppUtil.getSavedTokenPreference(requireContext()),
                    userPreferences.getUseID(),
                    selectedHighestEducationItemNew.toString()
                )
                selectedTechEducationDate = ""
                selectedTechEducationItemCode = ""
                selectedTechEducationDomainCode = ""
                selectedHighestEducationItem = ""

                //clear class
                highestEducationAdapter.notifyDataSetChanged()
                binding.spinnerHighestEducation.clearFocus()
                binding.spinnerHighestEducation.setText("", false)

                // clear month/year
                binding.tvClickYearOfPassingTech.clearFocus()
                binding.tvClickYearOfPassingTech.text = ""

                //clear course
                TechEduAdapter.notifyDataSetChanged()
                binding.spinnerTechnicalEducation.clearFocus()
                binding.spinnerTechnicalEducation.setText("", false)

                //clear domain
                TechEduDomaiAdapter.notifyDataSetChanged()
                binding.spinnerDomainOfTech.clearFocus()
                binding.spinnerDomainOfTech.setText("", false)

            }
            else {
                binding.schoolingInput.visibility = View.GONE
                binding.classLabel.visibility = View.GONE
                binding.llTechEducation.visibility = View.GONE
                binding.llDomainOfTech.visibility = View.GONE
            }
        }


        // Tech Education selection

        binding.spinnerTechnicalEducation.setOnItemClickListener { parent, view, position, id ->
            selectedTechEducationItem = parent.getItemAtPosition(position).toString()
            if (position in courseesName.indices) {
                selectedTechEducationItemCode = courseesCode[position]

                commonViewModel.getTechEducationDomainAPI(
                    BuildConfig.VERSION_NAME,
                    selectedTechEducationItemCode,
                    AppUtil.getSavedTokenPreference(requireContext()),
                    userPreferences.getUseID()
                )
            } else toastShort("Wrong Selection")
        }

        // Tech Education Domain selection

        binding.spinnerDomainOfTech.setOnItemClickListener { parent, view, position, id ->
            selectedTechEducationDomainItem = parent.getItemAtPosition(position).toString()
            if (position in courseesDomainName.indices) {
                selectedTechEducationDomainCode = courseesDomainCode[position]
            } else toastShort("Wrong Selection")
        }

        // Tech Heard about selection

        binding.spinnerHeardAboutddugky.setOnItemClickListener { parent, view, position, id ->
            binding.spinnerHeardAboutddugky.clearFocus()
            selectedHeardABoutItem = parent.getItemAtPosition(position).toString()

            if (position in heardName.indices) {
                selectedHeardABoutCode = heardCode[position]
            } else toastShort("Wrong Selection")
        }

        binding.spinnerUlb.setOnItemClickListener { parent, view, position, id ->
            binding.spinnerUlb.clearFocus()
            selectedUlbNameItem = parent.getItemAtPosition(position).toString()

            if (position in ulbName.indices) {
                selectedUlbCodeItem = ulbCode[position]

                commonViewModel.getWardAPI(
                    WardReq(
                        BuildConfig.VERSION_NAME,
                        userPreferences.getUseID(),
                        selectedUlbCodeItem
                    ), AppUtil.getSavedTokenPreference(requireContext())
                )

                selectedWardCodeItem = ""
                selectedWardNameItem = ""
                binding.spinnerWard.clearFocus()
                binding.spinnerWard.setText("", false)


                selectedBlockCodeItem = ""
                selectedbBlockLgdCodeItem = ""
                selectedBlockItem = ""
                binding.spinnerBlock.clearFocus()
                binding.spinnerBlock.setText("", false)





                selectedGpCodeItem = ""
                selectedbGpLgdCodeItem = ""
                selectedGpItem = ""
                binding.spinnerGp.clearFocus()
                binding.spinnerGp.setText("", false)



                binding.spinnerPresentAddressGp.clearFocus()
                binding.spinnerPresentAddressGp.setText("", false)


                selectedVillageCodeItem = ""
                selectedbVillageLgdCodeItem = ""
                selectedVillageItem = ""
                binding.spinnerVillage.clearFocus()
                binding.spinnerVillage.setText("", false)


                selectedVillagePresentCodeItem = ""
                selectedbVillagePresentLgdCodeItem = ""
                selectedVillagePresentItem = ""
                selectedDistrictPresentCodeItem = ""
                selectedDistrictPresentLgdCodeItem = ""
                selectedDistrictPresentItem = ""
                selectedGpPresentCodeItem = ""
                selectedbGpPresentLgdCodeItem = ""
                selectedGpPresentItem = ""
                selectedBlockPresentCodeItem = ""
                selectedbBlockPresentLgdCodeItem = ""
                selectedBlockPresentItem = ""
                selectedDistrictPresentCodeItem = ""
                selectedDistrictPresentLgdCodeItem = ""
                selectedDistrictPresentItem = ""


                binding.spinnerPresentAddressVillage.clearFocus()
                binding.spinnerPresentAddressVillage.setText("", false)
                binding.spinnerPresentAddressDistrict.clearFocus()
                binding.spinnerPresentAddressDistrict.setText("", false)
                binding.SpinnerPresentAddressStateName.clearFocus()
                binding.SpinnerPresentAddressStateName.setText("", false)
                binding.spinnerPresentAddressBlock.clearFocus()
                binding.spinnerPresentAddressBlock.setText("", false)


            } else toastShort("Wrong Selection")
        }

        binding.spinnerWard.setOnItemClickListener { parent, view, position, id ->
            binding.spinnerWard.clearFocus()
            selectedWardNameItem = parent.getItemAtPosition(position).toString()

            if (position in wardName.indices) {
                selectedWardCodeItem = wardCode[position]




                selectedBlockCodeItem = ""
                selectedbBlockLgdCodeItem = ""
                selectedBlockItem = ""
                binding.spinnerBlock.clearFocus()
                binding.spinnerBlock.setText("", false)





                selectedGpCodeItem = ""
                selectedbGpLgdCodeItem = ""
                selectedGpItem = ""
                binding.spinnerGp.clearFocus()
                binding.spinnerGp.setText("", false)



                binding.spinnerPresentAddressGp.clearFocus()
                binding.spinnerPresentAddressGp.setText("", false)


                selectedVillageCodeItem = ""
                selectedbVillageLgdCodeItem = ""
                selectedVillageItem = ""
                binding.spinnerVillage.clearFocus()
                binding.spinnerVillage.setText("", false)


                selectedVillagePresentCodeItem = ""
                selectedbVillagePresentLgdCodeItem = ""
                selectedVillagePresentItem = ""
                selectedDistrictPresentCodeItem = ""
                selectedDistrictPresentLgdCodeItem = ""
                selectedGpPresentCodeItem = ""
                selectedbGpPresentLgdCodeItem = ""
                selectedGpPresentItem = ""
                selectedBlockPresentCodeItem = ""
                selectedbBlockPresentLgdCodeItem = ""
                selectedBlockPresentItem = ""
                selectedDistrictPresentItem = ""
                selectedPreUlbNameItem = ""
                selectedPreUlbCodeItem = ""
                selectedPreWardCodeItem = ""
                selectedPreWardCodeItem = ""


                binding.spinnerPresentAddressVillage.clearFocus()
                binding.spinnerPresentAddressVillage.setText("", false)
                binding.spinnerPresentAddressDistrict.clearFocus()
                binding.spinnerPresentAddressDistrict.setText("", false)
                binding.SpinnerPresentAddressStateName.clearFocus()
                binding.SpinnerPresentAddressStateName.setText("", false)
                binding.spinnerPresentAddressBlock.clearFocus()
                binding.spinnerPresentAddressBlock.setText("", false)

                binding.spinnerPresentAddressUlb.clearFocus()
                binding.spinnerPresentAddressUlb.setText("", false)
                binding.spinnerPresentAddressWard.clearFocus()
                binding.spinnerPresentAddressWard.setText("", false)


            } else toastShort("Wrong Selection")
        }



        binding.spinnerPresentAddressUlb.setOnItemClickListener { parent, view, position, id ->
            binding.spinnerPresentAddressUlb.clearFocus()
            selectedPreUlbNameItem = parent.getItemAtPosition(position).toString()

            if (position in ulbPreName.indices) {
                selectedPreUlbCodeItem = ulbPreCode[position]

                commonViewModel.getWardAPI(
                    WardReq(
                        BuildConfig.VERSION_NAME,
                        userPreferences.getUseID(),
                        selectedPreUlbCodeItem
                    ), AppUtil.getSavedTokenPreference(requireContext())
                )

            } else toastShort("Wrong Selection")
        }

        binding.spinnerPresentAddressWard.setOnItemClickListener { parent, view, position, id ->
            binding.spinnerPresentAddressUlb.clearFocus()
            selectedPreWardNameItem = parent.getItemAtPosition(position).toString()

            if (position in wardPreName.indices) {
                selectedPreWardCodeItem = wardPreCode[position]


            } else toastShort("Wrong Selection")
        }

        // Secc State selection


        // Secc District selection

        binding.spinnerDistrictSecc.setOnItemClickListener { parent, view, position, id ->
            selectedSeccDistrictItem = parent.getItemAtPosition(position).toString()
            if (position in district.indices) {
                selectedSeccDistrictCodeItem = districtCode[position]
                selectedSeccDistrictLgdCodeItem = districtLgdCode[position]
                commonViewModel.getBlockListApi(
                    selectedSeccDistrictCodeItem,
                    AppUtil.getSavedTokenPreference(requireContext()),
                    userPreferences.getUseID()
                )
                gpSeccAdapter.notifyDataSetChanged()


                selectedSeccBlockCodeItem = ""
                selectedSeccBlockLgdCodeItem = ""
                selectedBlockItem = ""
                binding.spinnerBlockSecc.clearFocus()
                binding.spinnerBlockSecc.setText("", false)



                selectedSeccGpCodeItem = ""
                selectedSeccGpLgdCodeItem = ""
                selectedSeccGpItem = ""
                binding.spinnerGpSecc.clearFocus()
                binding.spinnerGpSecc.setText("", false)


                selectedSeccVillageCodeItem = ""
                selectedbSeccVillageLgdCodeItem = ""
                selectedSeccVillageItem = ""
                binding.spinnerVillageSecc.clearFocus()
                binding.spinnerVillageSecc.setText("", false)


            } else {
                Toast.makeText(requireContext(), "Invalid selection", Toast.LENGTH_SHORT).show()
            }
        }

        // Secc Block selection

        binding.spinnerBlockSecc.setOnItemClickListener { parent, view, position, id ->
            selectedSeccBlockItem = parent.getItemAtPosition(position).toString()
            if (position in block.indices) {
                selectedSeccBlockCodeItem = blockCode[position]
                selectedSeccBlockLgdCodeItem = blockLgdCode[position]
                commonViewModel.getGpListApi(
                    selectedSeccBlockCodeItem,
                    AppUtil.getSavedTokenPreference(requireContext()),
                    userPreferences.getUseID()
                )

                selectedSeccGpCodeItem = ""
                selectedSeccGpLgdCodeItem = ""
                selectedSeccGpItem = ""
                binding.spinnerGpSecc.clearFocus()
                binding.spinnerGpSecc.setText("", false)


                selectedSeccVillageCodeItem = ""
                selectedbSeccVillageLgdCodeItem = ""
                selectedSeccVillageItem = ""
                binding.spinnerVillageSecc.clearFocus()
                binding.spinnerVillageSecc.setText("", false)


            } else {
                Toast.makeText(requireContext(), "Invalid selection", Toast.LENGTH_SHORT).show()
            }
        }

        // Secc GP selection

        binding.spinnerGpSecc.setOnItemClickListener { parent, view, position, id ->
            selectedSeccGpItem = parent.getItemAtPosition(position).toString()
            if (position in gp.indices) {
                selectedSeccGpCodeItem = gpCode[position]
                selectedSeccGpLgdCodeItem = gpLgdCode[position]
                commonViewModel.getVillageListApi(
                    selectedSeccGpCodeItem,
                    AppUtil.getSavedTokenPreference(requireContext()),
                    userPreferences.getUseID()
                )



                selectedSeccVillageCodeItem = ""
                selectedbSeccVillageLgdCodeItem = ""
                selectedSeccVillageItem = ""
                binding.spinnerVillageSecc.clearFocus()
                binding.spinnerVillageSecc.setText("", false)


            } else {
                Toast.makeText(requireContext(), "Invalid selection", Toast.LENGTH_SHORT).show()
            }
        }

        // Secc Village selection

        binding.spinnerVillageSecc.setOnItemClickListener { parent, view, position, id ->
            selectedSeccVillageItem = parent.getItemAtPosition(position).toString()
            if (position in village.indices) {
                selectedSeccVillageCodeItem = villageCode[position]
                selectedbSeccVillageLgdCodeItem = villageLgdCode[position]


            } else {
                Toast.makeText(requireContext(), "Invalid selection", Toast.LENGTH_SHORT).show()
            }
        }


        //State selection

        binding.spinnerState.setOnItemClickListener { parent, view, position, id ->
            selectedStateItem = parent.getItemAtPosition(position).toString()
            if (position in state.indices) {
                selectedStateCodeItem = stateCode[position]
                selectedStateLgdCodeItem = stateLgdCode[position]
                commonViewModel.getDistrictListApi(
                    selectedStateCodeItem,
                    AppUtil.getSavedTokenPreference(requireContext()),
                    userPreferences.getUseID()
                )

                district.clear()
                block.clear()
                gp.clear()
                village.clear()
                wardName.clear()
                ulbName.clear()




                selectedDistrictCodeItem = ""
                selectedDistrictLgdCodeItem = ""
                selectedDistrictItem = ""
                binding.spinnerDistrict.clearFocus()
                binding.spinnerDistrict.setText("", false)




                districtAdapter.notifyDataSetChanged()


                selectedUlbCodeItem = ""
                selectedUlbNameItem = ""
                binding.spinnerUlb.clearFocus()
                binding.spinnerUlb.setText("", false)



                selectedWardCodeItem = ""
                selectedWardNameItem = ""
                binding.spinnerWard.clearFocus()
                binding.spinnerWard.setText("", false)


                selectedBlockCodeItem = ""
                selectedbBlockLgdCodeItem = ""
                selectedBlockItem = ""
                binding.spinnerBlock.clearFocus()
                binding.spinnerBlock.setText("", false)





                selectedGpCodeItem = ""
                selectedbGpLgdCodeItem = ""
                selectedGpItem = ""
                binding.spinnerGp.clearFocus()
                binding.spinnerGp.setText("", false)



                binding.spinnerPresentAddressGp.clearFocus()
                binding.spinnerPresentAddressGp.setText("", false)


                selectedVillageCodeItem = ""
                selectedbVillageLgdCodeItem = ""
                selectedVillageItem = ""
                binding.spinnerVillage.clearFocus()
                binding.spinnerVillage.setText("", false)


                selectedVillagePresentCodeItem = ""
                selectedbVillagePresentLgdCodeItem = ""
                selectedVillagePresentItem = ""
                selectedDistrictPresentCodeItem = ""
                selectedDistrictPresentLgdCodeItem = ""
                selectedDistrictPresentItem = ""
                selectedGpPresentCodeItem = ""
                selectedbGpPresentLgdCodeItem = ""
                selectedGpPresentItem = ""
                selectedBlockPresentCodeItem = ""
                selectedbBlockPresentLgdCodeItem = ""
                selectedBlockPresentItem = ""
                selectedDistrictPresentCodeItem = ""
                selectedDistrictPresentLgdCodeItem = ""
                selectedDistrictPresentItem = ""


                binding.spinnerPresentAddressVillage.clearFocus()
                binding.spinnerPresentAddressVillage.setText("", false)
                binding.spinnerPresentAddressDistrict.clearFocus()
                binding.spinnerPresentAddressDistrict.setText("", false)
                binding.SpinnerPresentAddressStateName.clearFocus()
                binding.SpinnerPresentAddressStateName.setText("", false)
                binding.spinnerPresentAddressBlock.clearFocus()
                binding.spinnerPresentAddressBlock.setText("", false)

            } else {
                Toast.makeText(requireContext(), "Invalid selection", Toast.LENGTH_SHORT).show()
            }
        }


        //District selection
        binding.spinnerDistrict.setOnItemClickListener { parent, view, position, id ->
            selectedDistrictItem = parent.getItemAtPosition(position).toString()
            if (position in district.indices) {
                selectedDistrictCodeItem = districtCode[position]
                selectedDistrictLgdCodeItem = districtLgdCode[position]
                commonViewModel.getBlockListApi(
                    selectedDistrictCodeItem,
                    AppUtil.getSavedTokenPreference(requireContext()),
                    userPreferences.getUseID()
                )


                commonViewModel.getUlbAPI(
                    ULBReq(
                        BuildConfig.VERSION_NAME,
                        userPreferences.getUseID(),
                        selectedDistrictLgdCodeItem
                    ), AppUtil.getSavedTokenPreference(requireContext())
                )

                gpAdapter.notifyDataSetChanged()
                ulbAdapter.notifyDataSetChanged()


                block.clear()
                gp.clear()
                village.clear()
                wardName.clear()
                ulbName.clear()

                selectedUlbCodeItem = ""
                selectedUlbNameItem = ""
                binding.spinnerUlb.clearFocus()
                binding.spinnerUlb.setText("", false)



                selectedWardCodeItem = ""
                selectedWardNameItem = ""
                binding.spinnerWard.clearFocus()
                binding.spinnerWard.setText("", false)


                selectedBlockCodeItem = ""
                selectedbBlockLgdCodeItem = ""
                selectedBlockItem = ""
                binding.spinnerBlock.clearFocus()
                binding.spinnerBlock.setText("", false)





                selectedGpCodeItem = ""
                selectedbGpLgdCodeItem = ""
                selectedGpItem = ""
                binding.spinnerGp.clearFocus()
                binding.spinnerGp.setText("", false)



                binding.spinnerPresentAddressGp.clearFocus()
                binding.spinnerPresentAddressGp.setText("", false)


                selectedVillageCodeItem = ""
                selectedbVillageLgdCodeItem = ""
                selectedVillageItem = ""
                binding.spinnerVillage.clearFocus()
                binding.spinnerVillage.setText("", false)


                selectedVillagePresentCodeItem = ""
                selectedbVillagePresentLgdCodeItem = ""
                selectedVillagePresentItem = ""
                selectedDistrictPresentCodeItem = ""
                selectedDistrictPresentLgdCodeItem = ""
                selectedDistrictPresentItem = ""
                selectedGpPresentCodeItem = ""
                selectedbGpPresentLgdCodeItem = ""
                selectedGpPresentItem = ""
                selectedBlockPresentCodeItem = ""
                selectedbBlockPresentLgdCodeItem = ""
                selectedBlockPresentItem = ""
                selectedDistrictPresentCodeItem = ""
                selectedDistrictPresentLgdCodeItem = ""
                selectedDistrictPresentItem = ""


                binding.spinnerPresentAddressVillage.clearFocus()
                binding.spinnerPresentAddressVillage.setText("", false)
                binding.spinnerPresentAddressDistrict.clearFocus()
                binding.spinnerPresentAddressDistrict.setText("", false)
                binding.SpinnerPresentAddressStateName.clearFocus()
                binding.SpinnerPresentAddressStateName.setText("", false)
                binding.spinnerPresentAddressBlock.clearFocus()
                binding.spinnerPresentAddressBlock.setText("", false)

            } else {
                Toast.makeText(requireContext(), "Invalid selection", Toast.LENGTH_SHORT).show()
            }
        }

        //Block Spinner
        binding.spinnerBlock.setOnItemClickListener { parent, view, position, id ->
            selectedBlockItem = parent.getItemAtPosition(position).toString()
            if (position in block.indices) {
                selectedBlockCodeItem = blockCode[position]
                selectedbBlockLgdCodeItem = blockLgdCode[position]
                commonViewModel.getGpListApi(
                    selectedBlockCodeItem,
                    AppUtil.getSavedTokenPreference(requireContext()),
                    userPreferences.getUseID()
                )

                gp.clear()
                village.clear()
                wardName.clear()
                ulbName.clear()

                selectedGpCodeItem = ""
                selectedbGpLgdCodeItem = ""
                selectedGpItem = ""
                binding.spinnerGp.clearFocus()
                binding.spinnerGp.setText("", false)



                selectedVillageCodeItem = ""
                selectedbVillageLgdCodeItem = ""
                selectedVillageItem = ""
                binding.spinnerVillage.clearFocus()
                binding.spinnerVillage.setText("", false)


                selectedVillagePresentCodeItem = ""
                selectedbVillagePresentLgdCodeItem = ""
                selectedVillagePresentItem = ""
                selectedDistrictPresentCodeItem = ""
                selectedDistrictPresentLgdCodeItem = ""
                selectedDistrictPresentItem = ""
                selectedGpPresentCodeItem = ""
                selectedbGpPresentLgdCodeItem = ""
                selectedGpPresentItem = ""
                selectedBlockPresentCodeItem = ""
                selectedbBlockPresentLgdCodeItem = ""
                selectedBlockPresentItem = ""
                selectedDistrictPresentCodeItem = ""
                selectedDistrictPresentLgdCodeItem = ""
                selectedDistrictPresentItem = ""


                binding.spinnerPresentAddressVillage.clearFocus()
                binding.spinnerPresentAddressVillage.setText("", false)
                binding.spinnerPresentAddressDistrict.clearFocus()
                binding.spinnerPresentAddressDistrict.setText("", false)
                binding.SpinnerPresentAddressStateName.clearFocus()
                binding.SpinnerPresentAddressStateName.setText("", false)
                binding.spinnerPresentAddressBlock.clearFocus()
                binding.spinnerPresentAddressBlock.setText("", false)
                binding.spinnerPresentAddressGp.clearFocus()
                binding.spinnerPresentAddressGp.setText("", false)
            } else {
                Toast.makeText(requireContext(), "Invalid selection", Toast.LENGTH_SHORT).show()
            }
        }


        //GP Spinner
        binding.spinnerGp.setOnItemClickListener { parent, view, position, id ->
            selectedGpItem = parent.getItemAtPosition(position).toString()

            if (position in gp.indices) {
                selectedGpCodeItem = gpCode[position]
                selectedbGpLgdCodeItem = gpLgdCode[position]
                commonViewModel.getVillageListApi(
                    selectedGpCodeItem,
                    AppUtil.getSavedTokenPreference(requireContext()),
                    userPreferences.getUseID()
                )

                collectVillageResponse()




                village.clear()
                wardName.clear()
                ulbName.clear()

                selectedVillageCodeItem = ""
                selectedbVillageLgdCodeItem = ""
                selectedVillageItem = ""
                binding.spinnerVillage.clearFocus()
                binding.spinnerVillage.setText("", false)
                selectedVillagePresentCodeItem = ""
                selectedbVillagePresentLgdCodeItem = ""
                selectedVillagePresentItem = ""
                selectedDistrictPresentCodeItem = ""
                selectedDistrictPresentLgdCodeItem = ""
                selectedDistrictPresentItem = ""
                selectedGpPresentCodeItem = ""
                selectedbGpPresentLgdCodeItem = ""
                selectedGpPresentItem = ""
                selectedBlockPresentCodeItem = ""
                selectedbBlockPresentLgdCodeItem = ""
                selectedBlockPresentItem = ""
                selectedDistrictPresentCodeItem = ""
                selectedDistrictPresentLgdCodeItem = ""
                selectedDistrictPresentItem = ""


                binding.spinnerPresentAddressVillage.clearFocus()
                binding.spinnerPresentAddressVillage.setText("", false)
                binding.spinnerPresentAddressDistrict.clearFocus()
                binding.spinnerPresentAddressDistrict.setText("", false)
                binding.SpinnerPresentAddressStateName.clearFocus()
                binding.SpinnerPresentAddressStateName.setText("", false)
                binding.spinnerPresentAddressBlock.clearFocus()
                binding.spinnerPresentAddressBlock.setText("", false)
                binding.spinnerPresentAddressGp.clearFocus()
                binding.spinnerPresentAddressGp.setText("", false)

            } else {
                Toast.makeText(requireContext(), "Invalid selection", Toast.LENGTH_SHORT).show()
            }
        }


        //Village Spinner
        binding.spinnerVillage.setOnItemClickListener { parent, view, position, id ->
            selectedVillageItem = parent.getItemAtPosition(position).toString()
            if (position in village.indices) {
                selectedVillageCodeItem = villageCode[position]
                selectedbVillageLgdCodeItem = villageLgdCode[position]

                ulbName.clear()
                wardName.clear()


                selectedVillagePresentCodeItem = ""
                selectedbVillagePresentLgdCodeItem = ""
                selectedVillagePresentItem = ""
                selectedDistrictPresentCodeItem = ""
                selectedDistrictPresentLgdCodeItem = ""
                selectedDistrictPresentItem = ""
                selectedGpPresentCodeItem = ""
                selectedbGpPresentLgdCodeItem = ""
                selectedGpPresentItem = ""
                selectedBlockPresentCodeItem = ""
                selectedbBlockPresentLgdCodeItem = ""
                selectedBlockPresentItem = ""
                selectedDistrictPresentCodeItem = ""
                selectedDistrictPresentLgdCodeItem = ""
                selectedDistrictPresentItem = ""


                binding.spinnerPresentAddressVillage.clearFocus()
                binding.spinnerPresentAddressVillage.setText("", false)
                binding.spinnerPresentAddressDistrict.clearFocus()
                binding.spinnerPresentAddressDistrict.setText("", false)
                binding.SpinnerPresentAddressStateName.clearFocus()
                binding.SpinnerPresentAddressStateName.setText("", false)
                binding.spinnerPresentAddressBlock.clearFocus()
                binding.spinnerPresentAddressBlock.setText("", false)
                binding.spinnerPresentAddressGp.clearFocus()
                binding.spinnerPresentAddressGp.setText("", false)


            } else {
                Toast.makeText(requireContext(), "Invalid selection", Toast.LENGTH_SHORT).show()
            }
        }


        //Present Address Spinner Setting


        //State selection
        binding.SpinnerPresentAddressStateName.setOnItemClickListener { parent, view, position, id ->
            selectedStatePresentItem = parent.getItemAtPosition(position).toString()
            if (position in state.indices) {
                selectedStatePresentCodeItem = stateCode[position]
                selectedStatePresentLgdCodeItem = stateLgdCode[position]
                commonViewModel.getDistrictListApi(
                    selectedStatePresentCodeItem,
                    AppUtil.getSavedTokenPreference(requireContext()),
                    userPreferences.getUseID()
                )

                lifecycleScope.launch {
                }
                selectedVillagePresentCodeItem = ""
                selectedbVillagePresentLgdCodeItem = ""
                selectedVillagePresentItem = ""
                selectedDistrictPresentCodeItem = ""
                selectedDistrictPresentLgdCodeItem = ""
                selectedDistrictPresentItem = ""
                selectedGpPresentCodeItem = ""
                selectedbGpPresentLgdCodeItem = ""
                selectedGpPresentItem = ""
                selectedBlockPresentCodeItem = ""
                selectedbBlockPresentLgdCodeItem = ""
                selectedBlockPresentItem = ""
                selectedDistrictPresentCodeItem = ""
                selectedDistrictPresentLgdCodeItem = ""
                selectedDistrictPresentItem = ""

                selectedPreUlbCodeItem = ""
                selectedPreUlbNameItem = ""

                selectedPreWardCodeItem = ""
                selectedPreWardNameItem = ""



                wardPreName.clear()
                wardPreCode.clear()
                ulbPreName.clear()
                ulbPreCode.clear()



                selectedPreWardCodeItem = ""
                selectedPreUlbCodeItem = ""

                selectedPreWardNameItem = ""
                selectedPreUlbNameItem = ""



                binding.spinnerPresentAddressUlb.clearFocus()
                binding.spinnerPresentAddressUlb.setText("", false)

                binding.spinnerPresentAddressWard.clearFocus()
                binding.spinnerPresentAddressWard.setText("", false)


                binding.spinnerPresentAddressVillage.clearFocus()
                binding.spinnerPresentAddressVillage.setText("", false)
                binding.spinnerPresentAddressDistrict.clearFocus()
                binding.spinnerPresentAddressDistrict.setText("", false)
                binding.SpinnerPresentAddressStateName.clearFocus()
                binding.spinnerPresentAddressBlock.clearFocus()
                binding.spinnerPresentAddressBlock.setText("", false)
                binding.spinnerPresentAddressGp.clearFocus()
                binding.spinnerPresentAddressGp.setText("", false)


            } else {
                Toast.makeText(requireContext(), "Invalid selection", Toast.LENGTH_SHORT).show()
            }
        }

        //District selection
        binding.spinnerPresentAddressDistrict.setOnItemClickListener { parent, view, position, id ->
            selectedDistrictPresentItem = parent.getItemAtPosition(position).toString()
            if (position in district.indices) {
                selectedDistrictPresentCodeItem = districtCode[position]

                selectedDistrictPresentLgdCodeItem = districtLgdCode[position]
                commonViewModel.getBlockListApi(
                    selectedDistrictPresentCodeItem,
                    AppUtil.getSavedTokenPreference(requireContext()),
                    userPreferences.getUseID()
                )
                collectBlockResponse()
                gpPresentAdapter.notifyDataSetChanged()

                wardPreName.clear()
                wardPreCode.clear()

                commonViewModel.getUlbAPI(
                    ULBReq(
                        BuildConfig.VERSION_NAME,
                        userPreferences.getUseID(),
                        selectedDistrictPresentLgdCodeItem
                    ), AppUtil.getSavedTokenPreference(requireContext())
                )


                selectedVillagePresentCodeItem = ""
                selectedbVillagePresentLgdCodeItem = ""
                selectedVillagePresentItem = ""
                selectedGpPresentCodeItem = ""
                selectedbGpPresentLgdCodeItem = ""
                selectedGpPresentItem = ""
                selectedBlockPresentCodeItem = ""
                selectedbBlockPresentLgdCodeItem = ""
                selectedBlockPresentItem = ""

                selectedPreWardCodeItem = ""
                selectedPreUlbCodeItem = ""

                selectedPreWardNameItem = ""
                selectedPreUlbNameItem = ""



                binding.spinnerPresentAddressUlb.clearFocus()
                binding.spinnerPresentAddressUlb.setText("", false)

                binding.spinnerPresentAddressWard.clearFocus()
                binding.spinnerPresentAddressWard.setText("", false)




                binding.spinnerPresentAddressVillage.clearFocus()
                binding.spinnerPresentAddressVillage.setText("", false)
                binding.spinnerPresentAddressBlock.clearFocus()
                binding.spinnerPresentAddressBlock.setText("", false)
                binding.spinnerPresentAddressGp.clearFocus()
                binding.spinnerPresentAddressGp.setText("", false)


            } else {
                Toast.makeText(requireContext(), "Invalid selection", Toast.LENGTH_SHORT).show()
            }
        }

        //Block Spinner
        binding.spinnerPresentAddressBlock.setOnItemClickListener { parent, view, position, id ->
            selectedBlockPresentItem = parent.getItemAtPosition(position).toString()
            if (position in block.indices) {
                selectedBlockPresentCodeItem = blockCode[position]
                selectedbBlockPresentLgdCodeItem = blockLgdCode[position]
                commonViewModel.getGpListApi(
                    selectedBlockPresentCodeItem,
                    AppUtil.getSavedTokenPreference(requireContext()),
                    userPreferences.getUseID()
                )

                selectedVillagePresentCodeItem = ""
                selectedbVillagePresentLgdCodeItem = ""
                selectedVillagePresentItem = ""
                selectedGpPresentCodeItem = ""
                selectedbGpPresentLgdCodeItem = ""
                selectedGpPresentItem = ""


                binding.spinnerPresentAddressVillage.clearFocus()
                binding.spinnerPresentAddressVillage.setText("", false)
                binding.spinnerPresentAddressGp.clearFocus()
                binding.spinnerPresentAddressGp.setText("", false)
            } else {
                Toast.makeText(requireContext(), "Invalid selection", Toast.LENGTH_SHORT).show()
            }
        }


        //GP Spinner
        binding.spinnerPresentAddressGp.setOnItemClickListener { parent, view, position, id ->
            selectedGpPresentItem = parent.getItemAtPosition(position).toString()
            if (position in gp.indices) {
                selectedGpPresentCodeItem = gpCode[position]
                selectedbGpPresentLgdCodeItem = gpLgdCode[position]
                commonViewModel.getVillageListApi(
                    selectedGpPresentCodeItem,
                    AppUtil.getSavedTokenPreference(requireContext()),
                    userPreferences.getUseID()
                )


                selectedVillagePresentCodeItem = ""
                selectedbVillagePresentLgdCodeItem = ""
                selectedVillagePresentItem = ""

                binding.spinnerPresentAddressVillage.clearFocus()
                binding.spinnerPresentAddressVillage.setText("", false)

            } else {
                Toast.makeText(requireContext(), "Invalid selection", Toast.LENGTH_SHORT).show()
            }
        }


        //Village Spinner
        binding.spinnerPresentAddressVillage.setOnItemClickListener { parent, view, position, id ->
            selectedVillagePresentItem = parent.getItemAtPosition(position).toString()
            if (position in village.indices) {
                selectedVillagePresentCodeItem = villageCode[position]
                selectedbVillagePresentLgdCodeItem = villageLgdCode[position]

            } else {
                Toast.makeText(requireContext(), "Invalid selection", Toast.LENGTH_SHORT).show()
            }
        }


        //  SET ADAPTER ONCE (IMPORTANT)
        val adapter = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_dropdown_item_1line,
            branchListValue
        )
        binding.bankingView.spinnerBranchName.setAdapter(adapter)


//  ADD BUTTON (OUTSIDE spinner listener)
        //  binding.bankingView.expandBanking.gone() // default hidden

        binding.bankingView.btnAddBank.setOnClickListener {
            if (binding.bankingView.llBankContainer.visibility == View.VISIBLE) {
                showBankFormUI()
            } else {
                showBankListUI()
            }
        }


//  SINGLE ITEM CLICK LISTENER (FIXED)
        binding.bankingView.spinnerBranchName.setOnItemClickListener { parent, view, position, id ->

            val selectedItem = parent.getItemAtPosition(position).toString()
            val originalPosition = branchListValue.indexOf(selectedItem)

            if (originalPosition != -1 && originalPosition in branchListValue.indices) {

                branchName = branchListValue[originalPosition]
                branchCode = branchCodeList[originalPosition]
                bankCode = bankCodeList[originalPosition]
                bankName1 = bankListValue[originalPosition]
                accLenghth = bankAccountLenghth[originalPosition]

                binding.bankingView.etBankName.setText(bankName1)
                binding.bankingView.etBranchName.setText(branchName)

                //  CLEAR OLD WATCHERS (IMPORTANT FIX)
                binding.bankingView.etBankAcNo.addTextChangedListener(null)

                if (accLenghth.isNotBlank()) {

                    val lengths = accLenghth.split(",")
                        .mapNotNull { it.toIntOrNull() }
                        .sorted()

                    val maxLength = lengths.maxOrNull() ?: 0

                    if (lengths.size == 1) {

                        binding.bankingView.etBankAcNo.filters =
                            arrayOf(InputFilter.LengthFilter(lengths.first()))

                    } else if (lengths.isNotEmpty()) {

                        binding.bankingView.etBankAcNo.filters =
                            arrayOf(InputFilter.LengthFilter(maxLength))

                        //  ADD WATCHER ONLY ONCE
                        binding.bankingView.etBankAcNo.addTextChangedListener(object : TextWatcher {

                            override fun afterTextChanged(s: Editable?) {
                                s?.let {
                                    if (it.length in lengths || it.isEmpty()) {
                                        binding.bankingView.etBankAcNo.error = null
                                        binding.bankingView.btnBnakingSubmit.visible()
                                    } else {
                                        binding.bankingView.etBankAcNo.error =
                                            "Account number must be ${lengths.joinToString(", ")} digits"
                                        binding.bankingView.btnBnakingSubmit.gone()
                                    }
                                }
                            }

                            override fun beforeTextChanged(
                                s: CharSequence?, start: Int, count: Int, after: Int
                            ) {}

                            override fun onTextChanged(
                                s: CharSequence?, start: Int, before: Int, count: Int
                            ) {}
                        })
                    }

                } else {
                    binding.bankingView.etBankAcNo.filters = arrayOf()
                }

            } else {
                Toast.makeText(requireContext(), "Invalid selection", Toast.LENGTH_SHORT).show()
            }
        }


//  TEXT CHANGE VALIDATION (UNCHANGED LOGIC)
        binding.bankingView.spinnerBranchName.addTextChangedListener(object : TextWatcher {

            override fun afterTextChanged(s: Editable?) {}

            override fun beforeTextChanged(
                s: CharSequence?, start: Int, count: Int, after: Int
            ) {}

            override fun onTextChanged(
                s: CharSequence?, start: Int, before: Int, count: Int
            ) {
                if (!branchListValue.contains(s.toString())) {
                    branchName = ""
                    branchCode = ""
                    bankCode = ""
                    bankName1 = ""
                    accLenghth = ""
                }
            }
        })


        // If Present Address is same as permanent

        binding.optionllSamePermanentYesSelect.setOnClickListener {
            addressLine1 = binding.etAdressLine.text.toString()
            addressLine2 = binding.etAdressLine2.text.toString()
            pinCode = binding.etPinCode.text.toString()


            binding.llPresentAddressWard.gone()
            binding.llPresentAddressUlb.gone()

            if (selectedTypeItem.isNotEmpty() && selectedTypeItem == "RURAL") {
                if (selectedStateCodeItem.isNotEmpty() &&
                    selectedDistrictCodeItem.isNotEmpty() &&
                    selectedBlockCodeItem.isNotEmpty() &&
                    selectedGpCodeItem.isNotEmpty() &&
                    selectedVillageCodeItem.isNotEmpty() && addressLine1.isNotEmpty()
                    && pinCode.isNotEmpty()
                ) {


                    binding.optionllSamePermanentYesSelect.setBackgroundResource(R.drawable.card_background_selected)
                    binding.optionSamePermanentNoSelect.setBackgroundResource(R.drawable.card_background)

                    isClickedPermanentYes = true
                    isClickedPermanentNo = false
                    isPermanentStatus = "Yes"

                    binding.llPresentAddressState.gone()
                    binding.llPresentAddressDistrict.gone()
                    binding.llPresentAddressType.gone()
                    binding.llPresentAddressBlock.gone()
                    binding.llPresentAddressGp.gone()
                    binding.llPresentAddressVillage.gone()
                    binding.llPresentAddressAdressLine.gone()
                    binding.llPresentAddressWard.gone()
                    binding.llPresentAddressUlb.gone()
                    binding.btnAddressSubmit.visible()

                    addressPresentLine1 = addressLine1
                    addressPresentLine2 = addressLine2
                    pinCodePresent = pinCode


                    //Set State Value
                    selectedStatePresentCodeItem = selectedStateCodeItem
                    selectedStatePresentLgdCodeItem = selectedStateLgdCodeItem
                    selectedStatePresentItem = selectedStateItem


                    //Set District Value

                    selectedDistrictPresentCodeItem = selectedDistrictCodeItem
                    selectedDistrictPresentLgdCodeItem = selectedDistrictLgdCodeItem
                    selectedDistrictPresentItem = selectedDistrictItem

                    //Set Block Value

                    selectedBlockPresentCodeItem = selectedBlockCodeItem
                    selectedbBlockPresentLgdCodeItem = selectedbBlockLgdCodeItem
                    selectedBlockPresentItem = selectedBlockItem

                    //Set GP Value
                    selectedGpPresentCodeItem = selectedGpCodeItem
                    selectedbGpPresentLgdCodeItem = selectedbGpLgdCodeItem
                    selectedGpPresentItem = selectedGpItem


                    //Set Village Value
                    selectedVillagePresentCodeItem = selectedVillageCodeItem
                    selectedbVillagePresentLgdCodeItem = selectedbVillageLgdCodeItem
                    selectedVillagePresentItem = selectedVillageItem

                    //others

                } else

                    toastLong("Please Complete Your Permanent Address First")

            } else if (selectedTypeItem.isNotEmpty() && selectedTypeItem == "URBAN") {

                if (selectedStateCodeItem.isNotEmpty() &&
                    selectedDistrictCodeItem.isNotEmpty() &&
                    selectedUlbCodeItem.isNotEmpty() &&
                    selectedWardCodeItem.isNotEmpty()
                    && addressLine1.isNotEmpty()
                    && pinCode.isNotEmpty()
                ) {


                    binding.optionllSamePermanentYesSelect.setBackgroundResource(R.drawable.card_background_selected) // Reset to default
                    binding.optionSamePermanentNoSelect.setBackgroundResource(R.drawable.card_background) // Change to clicked color

                    isClickedPermanentYes = true
                    isClickedPermanentNo = false
                    isPermanentStatus = "Yes"

                    binding.llPresentAddressState.gone()
                    binding.llPresentAddressDistrict.gone()
                    binding.llPresentAddressType.gone()
                    binding.llPresentAddressBlock.gone()
                    binding.llPresentAddressGp.gone()

                    binding.llPresentAddressVillage.gone()
                    binding.llPresentAddressAdressLine.gone()
                    binding.btnAddressSubmit.visible()

                    addressPresentLine1 = addressLine1
                    addressPresentLine2 = addressLine2
                    pinCodePresent = pinCode


                    //Set State Value
                    selectedStatePresentCodeItem = selectedStateCodeItem
                    selectedStatePresentLgdCodeItem = selectedStateLgdCodeItem
                    selectedStatePresentItem = selectedStateItem


                    //Set District Value

                    selectedDistrictPresentCodeItem = selectedDistrictCodeItem
                    selectedDistrictPresentLgdCodeItem = selectedDistrictLgdCodeItem
                    selectedDistrictPresentItem = selectedDistrictItem

                    /* //Set Block Value

                     selectedBlockPresentCodeItem = selectedBlockCodeItem
                     selectedbBlockPresentLgdCodeItem = selectedbBlockLgdCodeItem
                     selectedBlockPresentItem = selectedBlockItem

                     //Set GP Value
                     selectedGpPresentCodeItem = selectedGpCodeItem
                     selectedbGpPresentLgdCodeItem = selectedbGpLgdCodeItem
                     selectedGpPresentItem = selectedGpItem


                     //Set Village Value
                     selectedVillagePresentCodeItem = selectedVillageCodeItem
                     selectedbVillagePresentLgdCodeItem = selectedbVillageLgdCodeItem
                     selectedVillagePresentItem = selectedVillageItem
 */

                    //Set Urban Value
                    selectedPreUlbCodeItem = selectedUlbCodeItem
                    selectedPreUlbNameItem = selectedUlbNameItem


                    //Set ward Value
                    selectedPreWardCodeItem = selectedWardCodeItem
                    selectedPreWardNameItem = selectedWardNameItem
                    selectedPermanentTypeItem = selectedTypeItem


                } else

                    toastLong("Please Complete Your Permanent Address First")
            }


        }

        // If Present Address is not same as permanent

        binding.optionSamePermanentNoSelect.setOnClickListener {
            addressLine1 = binding.etAdressLine.text.toString()
            addressLine2 = binding.etAdressLine2.text.toString()
            pinCode = binding.etPinCode.text.toString()

            if (selectedTypeItem.isNotEmpty() && selectedTypeItem == "RURAL") {


                if (selectedStateCodeItem.isNotEmpty() &&
                    selectedDistrictCodeItem.isNotEmpty() &&
                    selectedBlockCodeItem.isNotEmpty() &&
                    selectedGpCodeItem.isNotEmpty() &&
                    selectedVillageCodeItem.isNotEmpty() && addressLine1.isNotEmpty()
                    && pinCode.isNotEmpty()
                ) {


                    isClickedPermanentNo = true
                    isClickedPermanentYes = false
                    isPermanentStatus = "No"

                    binding.btnAddressSubmit.visible()

                    district.clear()
                    block.clear()
                    gp.clear()
                    village.clear()
                    ulbName.clear()
                    ulbCode.clear()
                    wardCode.clear()
                    wardName.clear()

                    binding.optionSamePermanentNoSelect.setBackgroundResource(R.drawable.card_background_selected) // Reset to default
                    binding.optionllSamePermanentYesSelect.setBackgroundResource(R.drawable.card_background) // Change to clicked color


                    binding.llPresentAddressState.visible()
                    binding.llPresentAddressDistrict.visible()
                    binding.llPresentAddressBlock.visible()
                    binding.llPresentAddressType.visible()
                    binding.llPresentAddressGp.visible()
                    binding.llPresentAddressVillage.visible()
                    binding.llPresentAddressAdressLine.visible()

                    //Set State Value
                    selectedStatePresentCodeItem = ""
                    selectedStatePresentLgdCodeItem = ""
                    selectedStatePresentItem = ""


                    //Set District Value

                    selectedDistrictPresentCodeItem = ""
                    selectedDistrictPresentLgdCodeItem = ""
                    selectedDistrictPresentItem = ""

                    //Set Block Value

                    selectedBlockPresentCodeItem = ""
                    selectedbBlockPresentLgdCodeItem = ""
                    selectedBlockPresentItem = ""

                    //Set GP Value
                    selectedGpPresentCodeItem = ""
                    selectedbGpPresentLgdCodeItem = ""
                    selectedGpPresentItem = ""


                    //Set Village Value
                    selectedVillagePresentCodeItem = ""
                    selectedbVillagePresentLgdCodeItem = ""
                    selectedVillagePresentItem = ""


                    //others

                    addressPresentLine1 = ""
                    addressPresentLine2 = ""
                    pinCodePresent = ""
                } else
                    toastLong("Please Complete Your Permanent Address First")
            } else if (selectedTypeItem.isNotEmpty() && selectedTypeItem == "URBAN") {

                if (selectedStateCodeItem.isNotEmpty() &&
                    selectedDistrictCodeItem.isNotEmpty() &&
                    selectedUlbCodeItem.isNotEmpty() &&
                    selectedWardCodeItem.isNotEmpty()
                    && addressLine1.isNotEmpty()
                    && pinCode.isNotEmpty()
                ) {


                    isClickedPermanentNo = true
                    isClickedPermanentYes = false
                    isPermanentStatus = "No"

                    binding.btnAddressSubmit.visible()

                    district.clear()
                    block.clear()
                    gp.clear()
                    village.clear()
                    ulbName.clear()
                    ulbCode.clear()
                    wardCode.clear()
                    wardName.clear()

                    binding.optionSamePermanentNoSelect.setBackgroundResource(R.drawable.card_background_selected) // Reset to default
                    binding.optionllSamePermanentYesSelect.setBackgroundResource(R.drawable.card_background) // Change to clicked color


                    binding.llPresentAddressState.visible()
                    binding.llPresentAddressDistrict.visible()
                    binding.llPresentAddressBlock.visible()
                    binding.llPresentAddressType.visible()
                    binding.llPresentAddressGp.visible()
                    binding.llPresentAddressVillage.visible()
                    binding.llPresentAddressAdressLine.visible()

                    //Set State Value
                    selectedStatePresentCodeItem = ""
                    selectedStatePresentLgdCodeItem = ""
                    selectedStatePresentItem = ""


                    //Set District Value

                    selectedDistrictPresentCodeItem = ""
                    selectedDistrictPresentLgdCodeItem = ""
                    selectedDistrictPresentItem = ""

                    //Set Block Value

                    selectedBlockPresentCodeItem = ""
                    selectedbBlockPresentLgdCodeItem = ""
                    selectedBlockPresentItem = ""

                    //Set GP Value
                    selectedGpPresentCodeItem = ""
                    selectedbGpPresentLgdCodeItem = ""
                    selectedGpPresentItem = ""


                    //Set Village Value
                    selectedVillagePresentCodeItem = ""
                    selectedbVillagePresentLgdCodeItem = ""
                    selectedVillagePresentItem = ""


                    //others

                    addressPresentLine1 = ""
                    addressPresentLine2 = ""
                    pinCodePresent = ""
                } else

                    toastLong("Please Complete Your Permanent Address First")
            }


        }

        //Marital Selection If yes
        binding.optionMinorityYesSelect.setOnClickListener {
            binding.optionMinorityYesSelect.setBackgroundResource(R.drawable.card_background_selected)
            binding.optionMinorityNoSelect.setBackgroundResource(R.drawable.card_background)

            minorityStatus = "Yes"
            binding.minorityImageUpload.visible()


        }
        //Marital Selection If No
        binding.optionMinorityNoSelect.setOnClickListener {
            binding.optionMinorityYesSelect.setBackgroundResource(R.drawable.card_background)
            binding.optionMinorityNoSelect.setBackgroundResource(R.drawable.card_background_selected)

            minorityStatus = "No"

            binding.minorityImageUpload.gone()


        }


        //PWD Selection If yes
        binding.optionPwdYesSelect.setOnClickListener {
            binding.optionPwdYesSelect.setBackgroundResource(R.drawable.card_background_selected)
            binding.optionPwdNoSelect.setBackgroundResource(R.drawable.card_background)

            pwdStatus = "Yes"
            binding.pwdImageUpload.visible()
            binding.llPwdType.visible()
            binding.tvPwdType.visible()


        }
        //PWD Selection If No
        binding.optionPwdNoSelect.setOnClickListener {
            binding.optionPwdYesSelect.setBackgroundResource(R.drawable.card_background)
            binding.optionPwdNoSelect.setBackgroundResource(R.drawable.card_background_selected)

            pwdStatus = "No"

            binding.pwdImageUpload.gone()
            binding.llPwdType.gone()
            binding.tvPwdType.gone()


        }


        //Have You Heard About DDUGKY Selection If yes
        binding.optionHaveYouHeardYes.setOnClickListener {
            binding.optionHaveYouHeardYes.setBackgroundResource(R.drawable.card_background_selected)
            binding.optionHaveYouHeardNo.setBackgroundResource(R.drawable.card_background)

            haveUHeardStatus = "Yes"
            commonViewModel.getWhereHaveYouHeardAPI(
                AppUtil.getSavedTokenPreference(requireContext()),
                userPreferences.getUseID()
            )
            binding.upHeardAboutddugky.visible()
            binding.tvHeardAboutddugky.visible()


        }
        //Have You Heard About DDUGKY Selection If No
        binding.optionHaveYouHeardNo.setOnClickListener {
            binding.optionHaveYouHeardYes.setBackgroundResource(R.drawable.card_background)
            binding.optionHaveYouHeardNo.setBackgroundResource(R.drawable.card_background_selected)

            haveUHeardStatus = "No"

            binding.upHeardAboutddugky.gone()
            binding.tvHeardAboutddugky.gone()


        }


        //Technical Education Selection If yes
        binding.optionTechnicalEducationYesSelect.setOnClickListener {
            binding.optionTechnicalEducationYesSelect.setBackgroundResource(R.drawable.card_background_selected)
            binding.optionTechnicalEducationNoSelect.setBackgroundResource(R.drawable.card_background)

            technicalEducationStatus = "Yes"
            binding.llTechEducation.visible()
            binding.llYearOfPassingTech.visible()
            binding.llDomainOfTech.visible()
            binding.btnEIddressSubmit.visible()


        }
        //Technical Education Selection If No
        binding.optionTechnicalEducationNoSelect.setOnClickListener {
            binding.optionTechnicalEducationYesSelect.setBackgroundResource(R.drawable.card_background)
            binding.optionTechnicalEducationNoSelect.setBackgroundResource(R.drawable.card_background_selected)

            technicalEducationStatus = "No"

            binding.llTechEducation.gone()
            binding.llYearOfPassingTech.gone()
            binding.llDomainOfTech.gone()
            binding.btnEIddressSubmit.visible()


        }


        //Shg Selection If yes
        binding.optionShgYesSelect.setOnClickListener {
            binding.optionShgYesSelect.setBackgroundResource(R.drawable.card_background_selected)
            binding.optionShgNoSelect.setBackgroundResource(R.drawable.card_background)

            shgStatus = "Yes"
            binding.etShgValidate.visible()
            binding.btnShgValidate.visible()
            binding.shgCertificateUpload.visible()


        }
        //SHG Selection If No
        binding.optionShgNoSelect.setOnClickListener {
            binding.optionShgYesSelect.setBackgroundResource(R.drawable.card_background)
            binding.optionShgNoSelect.setBackgroundResource(R.drawable.card_background_selected)

            shgStatus = "No"
            binding.etShgValidate.gone()
            binding.btnShgValidate.gone()
            binding.tvShgValidate.gone()
            binding.shgCertificateUpload.gone()


        }

        //Pmay Selection If yes
        binding.optionPmayYesSelect.setOnClickListener {
            binding.optionPmayYesSelect.setBackgroundResource(R.drawable.card_background_selected)
            binding.optionPmayNoSelect.setBackgroundResource(R.drawable.card_background)

            pmayStatus = "Yes"
            binding.pmaygUpload.visible()

        }
        //Pmay Selection If No
        binding.optionPmayNoSelect.setOnClickListener {
            binding.optionPmayYesSelect.setBackgroundResource(R.drawable.card_background)
            binding.optionPmayNoSelect.setBackgroundResource(R.drawable.card_background_selected)
            pmayStatus = "No"
            binding.pmaygUpload.gone()

        }


        //Nrega Selection If yes
        binding.optionNregaJobYesSelect.setOnClickListener {
            binding.optionNregaJobYesSelect.setBackgroundResource(R.drawable.card_background_selected)
            binding.optionNregaJobNoSelect.setBackgroundResource(R.drawable.card_background)

            nregaStatus = "Yes"
            binding.etNregaValidate.visible()
            binding.btnjobcardnoValidate.visible()
            binding.nregaJobUpload.visible()


        }
        //Nrega Selection If No
        binding.optionNregaJobNoSelect.setOnClickListener {
            binding.optionNregaJobYesSelect.setBackgroundResource(R.drawable.card_background)
            binding.optionNregaJobNoSelect.setBackgroundResource(R.drawable.card_background_selected)

            nregaStatus = "No"
            binding.etNregaValidate.gone()
            binding.btnjobcardnoValidate.gone()
            binding.nregaJobUpload.gone()


        }


        //Antoyada Selection If yes
        binding.optionAntyodayaYesSelect.setOnClickListener {
            binding.optionAntyodayaYesSelect.setBackgroundResource(R.drawable.card_background_selected)
            binding.optionAntyodayaNoSelect.setBackgroundResource(R.drawable.card_background)

            antoyadaStatus = "Yes"
            binding.antyodayaCardUpload.visible()


        }
        //Antoyada Selection If No
        binding.optionAntyodayaNoSelect.setOnClickListener {
            binding.optionAntyodayaYesSelect.setBackgroundResource(R.drawable.card_background)
            binding.optionAntyodayaNoSelect.setBackgroundResource(R.drawable.card_background_selected)

            antoyadaStatus = "No"

            binding.antyodayaCardUpload.gone()


        }

        //Rsby Selection If yes
        binding.optionllRsbyYesSelect.setOnClickListener {
            binding.optionllRsbyYesSelect.setBackgroundResource(R.drawable.card_background_selected)
            binding.optionllRsbyNoSelect.setBackgroundResource(R.drawable.card_background)

            rsbyStatus = "Yes"
            binding.rsbyUpload.visible()


        }
        //Rsby Selection If No
        binding.optionllRsbyNoSelect.setOnClickListener {
            binding.optionllRsbyYesSelect.setBackgroundResource(R.drawable.card_background)
            binding.optionllRsbyNoSelect.setBackgroundResource(R.drawable.card_background_selected)

            rsbyStatus = "No"

            binding.rsbyUpload.gone()


        }


        //PIP Selection If yes
        binding.optionPipYesSelect.setOnClickListener {
            binding.optionPipYesSelect.setBackgroundResource(R.drawable.card_background_selected)
            binding.optionPipNoSelect.setBackgroundResource(R.drawable.card_background)

            pipStatus = "Yes"
            binding.pipdUpload.visible()


        }
        //PIP Selection If No
        binding.optionPipNoSelect.setOnClickListener {
            binding.optionPipYesSelect.setBackgroundResource(R.drawable.card_background)
            binding.optionPipNoSelect.setBackgroundResource(R.drawable.card_background_selected)

            pipStatus = "No"
            binding.pipdUpload.gone()


        }

        //Currently Emp Selection If yes
        binding.optionCurentlyEmployedYesSelect.setOnClickListener {
            binding.optionCurentlyEmployedYesSelect.setBackgroundResource(R.drawable.card_background_selected)
            binding.optionCurentlyEmployedNoSelect.setBackgroundResource(R.drawable.card_background)
            binding.llnatureOfEmpl.visibility = View.VISIBLE
            currentlyEmpStatus = "Yes"


        }
        //Currently Emp  Selection If No
        binding.optionCurentlyEmployedNoSelect.setOnClickListener {
            binding.optionCurentlyEmployedYesSelect.setBackgroundResource(R.drawable.card_background)
            binding.optionCurentlyEmployedNoSelect.setBackgroundResource(R.drawable.card_background_selected)
            binding.llnatureOfEmpl.visibility = View.GONE
            binding.optionnatureOfEmplYesSelect.setBackgroundResource(R.drawable.card_background)
            binding.optionnatureOfEmpldNoSelect.setBackgroundResource(R.drawable.card_background)
            binding.optionnatureOfEmplYesSelect.setBackgroundResource(R.drawable.card_background)
            binding.optionnatureOfEmpldNoSelect.setBackgroundResource(R.drawable.card_background)
            currentlyEmpStatus = "No"
            natureEmpEmpStatus = ""
        }


        //Nature Of Emp Selection If yes
        binding.optionnatureOfEmplYesSelect.setOnClickListener {
            binding.optionnatureOfEmplYesSelect.setBackgroundResource(R.drawable.card_background_selected)
            binding.optionnatureOfEmpldNoSelect.setBackgroundResource(R.drawable.card_background)

            natureEmpEmpStatus = "Self Employed"


        }
        //Nature Of  Selection If No
        binding.optionnatureOfEmpldNoSelect.setOnClickListener {
            binding.optionnatureOfEmplYesSelect.setBackgroundResource(R.drawable.card_background)
            binding.optionnatureOfEmpldNoSelect.setBackgroundResource(R.drawable.card_background_selected)

            natureEmpEmpStatus = "Salary"

        }


        //Have u received training beforeSelection If yes
        binding.optionrecievedAnyTrainingBeforeYesSelect.setOnClickListener {
            binding.optionrecievedAnyTrainingBeforeYesSelect.setBackgroundResource(R.drawable.card_background_selected)
            binding.optioRecievedAnyTrainingBeforeNoSelect.setBackgroundResource(R.drawable.card_background)

            traingBeforeStatus = "Yes"
            binding.previouslyTrainingChips.llPreviousComTraining.visible()
            binding.tvPrevCom.visible()
            binding.tvClickPreviouslycompletedduring.visible()


        }
        //Have u received training beforeSelection If No
        binding.optioRecievedAnyTrainingBeforeNoSelect.setOnClickListener {
            binding.optionrecievedAnyTrainingBeforeYesSelect.setBackgroundResource(R.drawable.card_background)
            binding.optioRecievedAnyTrainingBeforeNoSelect.setBackgroundResource(R.drawable.card_background_selected)

            traingBeforeStatus = "No"
            binding.previouslyTrainingChips.llPreviousComTraining.gone()
            binding.tvPrevCom.gone()
            binding.tvClickPreviouslycompletedduring.gone()

        }

        binding.optionOrigSecccYesSelect.setOnClickListener {

            binding.optionOrigSecccYesSelect.setBackgroundResource(R.drawable.card_background_selected) // Reset to default
            binding.optionOrigSecccNoSelect.setBackgroundResource(R.drawable.card_background) // Change to clicked color

            binding.etATINName.visible()
            binding.searchView.gone()
            binding.recyclerView.gone()
            isSeccStatus = "Yes"


        }

        binding.optionOrigSecccNoSelect.setOnClickListener {

            binding.optionOrigSecccNoSelect.setBackgroundResource(R.drawable.card_background_selected) // Reset to default
            binding.optionOrigSecccYesSelect.setBackgroundResource(R.drawable.card_background) // Change to clicked color

            binding.etATINName.gone()
            binding.searchView.visible()
            binding.recyclerView.visible()
            isSeccStatus = "No"

        }

        binding.bankingView.etBankAcNo.onRightDrawableClicked {

            log("onRightDrawableClicked", "onRightDrawableClicked")
            if (showPassword) {
                showPassword = false
                binding.bankingView.etBankAcNo.setRightDrawablePassword(
                    true, null, null,
                    ContextCompat.getDrawable(requireContext(), R.drawable.ic_open_eye), null
                )
            } else {
                showPassword = true

                binding.bankingView.etBankAcNo.setRightDrawablePassword(
                    false, null, null,
                    ContextCompat.getDrawable(requireContext(), R.drawable.close_eye), null
                )

            }

        }



        //All Submit Button Here


        binding.bankingView.etPanNumber.addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(s: Editable?) {
                val panRegex = Regex("[A-Z]{5}[0-9]{4}[A-Z]{1}")

                if (s.toString().matches(panRegex)) {
                    binding.bankingView.etPanNumber.error = null  //  Valid PAN
                    isValidPan = true
                    //  binding.btnBnakingSubmit.visible()

                } else {
                    binding.bankingView.etPanNumber.error = "Invalid PAN Format"
                    isValidPan = false
                    //  binding.btnBnakingSubmit.gone()

                }
            }

            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
        })


        binding.profileView.viewDetails.setOnClickListener {

            findNavController().navigate(
                HomeFragmentDirections.actionHomeFragmentToViewDetailsFragment(),
                NavOptions.Builder()
                    .setPopUpTo(
                        R.id.homeFragment,
                        true
                    ) // Removes all previous fragments including HomeFragment
                    .build()
            )
        }

        binding.bankingView.btnBnakingSubmit.setOnClickListener {

            PanNumber = binding.bankingView.etPanNumber.text.toString()
            IfscCode = binding.bankingView.etIfscCode.text.toString()
            BankName = binding.bankingView.etBankName.text.toString()
            BranchName = binding.bankingView.etBranchName.text.toString()
            BankAcNo = binding.bankingView.etBankAcNo.text.toString()



            if (IfscCode.isNotEmpty() && BankName.isNotEmpty() &&
                BranchName.isNotEmpty() && BankAcNo.isNotEmpty()
            /* && PanNumber.isNotEmpty()*/) {


                // Hit Insert API

                //    val encryptedUserID =   AESCryptography.encryptIntoBase64String(userPreferences.getUseID(), AppConstant.Constants.ENCRYPT_KEY, AppConstant.Constants.ENCRYPT_IV_KEY)
                val encryptedBankCode = AESCryptography.encryptIntoBase64String(
                    bankCode,
                    AppConstant.Constants.ENCRYPT_KEY,
                    AppConstant.Constants.ENCRYPT_IV_KEY
                )
                val encryptedBranchCode = AESCryptography.encryptIntoBase64String(
                    branchCode,
                    AppConstant.Constants.ENCRYPT_KEY,
                    AppConstant.Constants.ENCRYPT_IV_KEY
                )
                val encryptedBankAcNo = AESCryptography.encryptIntoBase64String(
                    BankAcNo,
                    AppConstant.Constants.ENCRYPT_KEY,
                    AppConstant.Constants.ENCRYPT_IV_KEY
                )
                val encryptedIfscCode = AESCryptography.encryptIntoBase64String(
                    IfscCode,
                    AppConstant.Constants.ENCRYPT_KEY,
                    AppConstant.Constants.ENCRYPT_IV_KEY
                )
                val encryptedPanNumber = AESCryptography.encryptIntoBase64String(
                    PanNumber,
                    AppConstant.Constants.ENCRYPT_KEY,
                    AppConstant.Constants.ENCRYPT_IV_KEY
                )
                commonViewModel.insertBankingAPI(
                    BankingInsertReq(
                        BuildConfig.VERSION_NAME,
                        userPreferences.getUseID(),
                        AppUtil.getAndroidId(requireContext()),
                        "7",
                        encryptedBankCode,
                        encryptedBranchCode,
                        encryptedBankAcNo,
                        encryptedIfscCode,
                        encryptedPanNumber
                    ), AppUtil.getSavedTokenPreference(requireContext())
                )

                collectInsertBankingResponse()


            } else
                toastShort("Please Complete Bank Details First")
        }


        binding.btnTrainingSubmit.setOnClickListener {

            //Previous Training

            val selectedChipIds = binding.previouslyTrainingChips.chipPreviousComTraGroup.checkedChipIds

            // Map selected chip IDs to chip text
            val selectedOptions = selectedChipIds.mapNotNull { id ->
                val chip = binding.previouslyTrainingChips.chipPreviousComTraGroup.findViewById<Chip>(id)
                chip?.text?.toString()
            }

            // Join the selected options into a comma-separated string
            selectedPrevCompleteTraining = selectedOptions.joinToString(", ")
            //  traingBeforeStatus
            previousTrainingDuration = binding.tvClickPreviouslycompletedduring.text.toString()



            if (traingBeforeStatus.isEmpty() && selectedTradeCode.isEmpty()) {
                toastShort("Please complete training info first")
                return@setOnClickListener
            }

            if (traingBeforeStatus.contains("Yes") && selectedPrevCompleteTraining.isEmpty()) {
                toastShort("Please complete training info first")
                return@setOnClickListener
            }

            val request = TrainingInsertReq(
                BuildConfig.VERSION_NAME,
                userPreferences.getUseID(),
                AppUtil.getAndroidId(requireContext()),
                "6",
                traingBeforeStatus,
                selectedPrevCompleteTraining,
                previousTrainingDuration,
                selectedSectorCode,
                selectedTrade,
                selectedTradeCode,
                selectedSchemeItem
            )

            commonViewModel.insertTrainingAPI(
                request,
                AppUtil.getSavedTokenPreference(requireContext())
            )

            collectInsertTrainingResponse()



        }

        binding.btnEmployementSubmit.setOnClickListener {


            //Interested In

            val selectedChipIds = binding.chipGroup.checkedChipIds

            // Map selected chip IDs to chip text
            val selectedOptions = selectedChipIds.mapNotNull { id ->
                val chip = binding.chipGroup.findViewById<Chip>(id)
                chip?.text?.toString()
            }

            // Join the selected options into a comma-separated string
            selectedInterestedIn = selectedOptions.joinToString(", ")


            // Employment Pref

            val selectedSelfEmpChipIds = binding.chipemployementPrefGroup.checkedChipIds

            // Map selected chip IDs to chip text
            val selectedSEOptions = selectedSelfEmpChipIds.mapNotNull { id ->
                val chip = binding.chipemployementPrefGroup.findViewById<Chip>(id)
                chip?.text?.toString()
            }

            // Join the selected options into a comma-separated string
            selectedIEmploymentPref = selectedSEOptions.joinToString(", ")


            // Job Location

            val selectedJobLocChipIds = binding.chipJobLocGroup.checkedChipIds

            // Map selected chip IDs to chip text
            val selectedJobLocOptions = selectedJobLocChipIds.mapNotNull { id ->
                val chip = binding.chipJobLocGroup.findViewById<Chip>(id)
                chip?.text?.toString()
            }

            // Join the selected options into a comma-separated string
            selectedJobLocation = selectedJobLocOptions.joinToString(", ")





            if (currentlyEmpStatus.isEmpty()) {

                toastShort("Please select Currently Employed")


            }

            else if (selectedJobLocation.isNotEmpty() && selectedIEmploymentPref.isNotEmpty()) {


                //HitInsertAPI
                currentSalary = binding.etCurrentEarning.text.toString()
                salaryExpectation = binding.etExpectationSalary.text.toString()
                if (salaryExpectation.isNull) {


                    toastShort("Please fill Salary expectation first")

                } else {

                    commonViewModel.insertEmploymentAPI(
                        EmploymentInsertReq(
                            BuildConfig.VERSION_NAME,
                            userPreferences.getUseID(),
                            AppUtil.getAndroidId(requireContext()),
                            "5",
                            currentlyEmpStatus,
                            natureEmpEmpStatus,
                            selectedIEmploymentPref,
                            selectedJobLocation,
                            currentSalary,
                            salaryExpectation
                        ), AppUtil.getSavedTokenPreference(requireContext())
                    )


                    collectInsertEmployementResponse()


                }


            } else {

                toastShort("Please complete Employment info first")


            }

        }

        binding.btnEIddressSubmit.setOnClickListener {

            commonViewModel.insertEducationAPI(
                EducationalInsertReq(
                    BuildConfig.VERSION_NAME,
                    userPreferences.getUseID(),
                    AppUtil.getAndroidId(requireContext()),
                    "4",
                    highestEducationDate,
                    result.toString(),
                    selectedTechEducationItemCode,
                    selectedTechEducationDomainCode,
                    selectedHighestEducationItem
                )  ,
                AppUtil.getSavedTokenPreference(requireContext())
            )
            collectInsertEducationalResponse()

        }


        binding.btnShgValidate.setOnClickListener {
            commonViewModel.shgValidateAPI(
                ShgValidateReq(
                    binding.etShgValidate.text.toString(),
                    userPreferences.getUserStateLgdCode()
                )
            )  //41358

            lifecycleScope.launch {
                delay(1000)
                if (shgValidateStatus == "Y") {

                    binding.tvShgValidate.visible()
                    binding.shgCertificateUpload.visible()
                    binding.btnShgValidate.gone()
                    shgCode = binding.etShgValidate.text.toString()
                    binding.tvShgValidate.text = "Validate Successfully: $shgName"
                } else toastLong("Validation Failed please check your SHG Code")
            }
        }



        binding.btnjobcardnoValidate.setOnClickListener {

            val username = HashUtils.sha512("GRAMG")
            val password = HashUtils.sha512("GRAMG@2026")
            val jobCardNo = binding.etNregaValidate.text.toString().trim()

            val fullUrl = "https://vbgramgweb4.dord.gov.in/GRAMG_webAPI/api/checkjobcard"

            when {
                jobCardNo.isEmpty() -> {
                    binding.etNregaValidate.error = "Please enter Job Card No."
                    toastLong("Please enter Job Card No.")
                }

                !isValidJobCard(jobCardNo) -> {
                    binding.etNregaValidate.error = "Enter valid format (e.g. HR-12345)"

                    toastLong("Enter valid format (e.g. HR-12345)")
                }

                else -> {
                    binding.etNregaValidate.error = null
                    commonViewModel.getCheckJobCardAPI(
                        fullUrl,
                        username,
                        password,
                        jobCardNo
                    )
                }
            }
        }

        binding.btnAddressSubmit.setOnClickListener {

            if (residenceImage.isNull) {

                residenceImage = "N/A"

            }


            addressLine1 = binding.etAdressLine.text.toString()
            addressLine2 = binding.etAdressLine2.text.toString()
            pinCode = binding.etPinCode.text.toString()

            if (isClickedPermanentNo) {
                addressPresentLine1 = binding.etPresentAddressAdressLine.text.toString()
                addressPresentLine2 = binding.etPresentLine2.text.toString()
                pinCodePresent = binding.etPresentPinCode.text.toString()




                if (selectedTypeItem.isNotEmpty() && selectedPermanentTypeItem.isNotEmpty()) {

                    val permanentFields = mutableMapOf<String, String>()
                    val presentFields = mutableMapOf<String, String>()

                    if (selectedTypeItem == "RURAL") {
                        permanentFields.putAll(
                            mapOf(
                                "select State" to selectedStateCodeItem,
                                "select District" to selectedDistrictCodeItem,
                                "select Block" to selectedBlockCodeItem,
                                "select Gp" to selectedGpCodeItem,
                                "select Village" to selectedVillageCodeItem,
                                "addressLine1" to addressLine1,
                                "pinCode" to pinCode
                            )
                        )
                    } else if (selectedTypeItem == "URBAN") {
                        permanentFields.putAll(
                            mapOf(
                                "select State" to selectedStateCodeItem,
                                "select District" to selectedDistrictCodeItem,
                                "select Ulb" to selectedUlbCodeItem,
                                "select Ward " to selectedWardCodeItem,
                                "addressLine1" to addressLine1,
                                "pinCode" to pinCode
                            )
                        )
                    }

                    if (selectedPermanentTypeItem == "RURAL") {
                        presentFields.putAll(
                            mapOf(
                                "select State " to selectedStatePresentCodeItem,
                                "select District" to selectedDistrictPresentCodeItem,
                                "selected Block" to selectedBlockPresentCodeItem,
                                "select Gp" to selectedGpPresentCodeItem,
                                "select Village" to selectedVillagePresentCodeItem,
                                "addressPresentLine1" to addressPresentLine1,
                                "pinCodePresent" to pinCodePresent
                            )
                        )
                    } else if (selectedPermanentTypeItem == "URBAN") {
                        presentFields.putAll(
                            mapOf(
                                "select State" to selectedStatePresentCodeItem,
                                "select District" to selectedDistrictPresentCodeItem,
                                "select Ulb" to selectedPreUlbCodeItem,
                                "select Ward " to selectedPreWardCodeItem,
                                "addressPresentLine1" to addressPresentLine1,
                                "pinCodePresent" to pinCodePresent
                            )
                        )
                    }

                    //  Now call the helper
                    val missingPermanent = getMissingFields(permanentFields)
                    val missingPresent = getMissingFields(presentFields)

                    if (missingPermanent.isEmpty() && missingPresent.isEmpty()) {
                        callInsertAddressAPI()
                    } else {
                        val missingFields = (missingPermanent + missingPresent).joinToString(", ")
                        toastLong("Kindly: $missingFields")
                    }

                } else {
                    toastLong("Please select types")
                }


            } else {

                commonViewModel.insertAddressAPI(
                    AddressInsertReq(
                        BuildConfig.VERSION_NAME,
                        userPreferences.getUseID(),
                        AppUtil.getAndroidId(requireContext()),
                        "2",

                        selectedStateCodeItem,
                        selectedDistrictCodeItem,
                        selectedBlockCodeItem,
                        selectedGpCodeItem,
                        selectedVillageCodeItem,
                        addressLine1,
                        addressLine2,
                        pinCode,
                        residenceImage,
                        isPermanentStatus,
                        selectedStatePresentCodeItem,
                        selectedDistrictPresentCodeItem,
                        selectedBlockPresentCodeItem,
                        selectedGpPresentCodeItem,
                        selectedVillagePresentCodeItem,
                        addressPresentLine1,
                        addressPresentLine2,
                        pinCodePresent,
                        selectedTypeItem,
                        selectedPermanentTypeItem,
                        selectedUlbCodeItem,
                        selectedWardCodeItem,
                        selectedPreWardCodeItem,
                        selectedPreUlbCodeItem
                    ), AppUtil.getSavedTokenPreference(requireContext())
                )

                collectInsertAddressResponse()
            }


        }


        binding.btnSeccSubmit.setOnClickListener {


            if (selectedSeccStateCodeItem.isNotEmpty() && selectedSeccDistrictCodeItem.isNotEmpty()
                && selectedSeccBlockCodeItem.isNotEmpty() && selectedSeccGpCodeItem.isNotEmpty()
                && selectedSeccVillageCodeItem.isNotEmpty()
            ) {

                if (isSeccStatus.contains("No")) {
                    if (selectedAhlTin.isNotEmpty() && selectedSeccName.isNotEmpty()) {

                        commonViewModel.insertSeccAPI(
                            SeccInsertReq(
                                BuildConfig.VERSION_NAME,
                                userPreferences.getUseID(),
                                AppUtil.getAndroidId(requireContext()),
                                "3",
                                selectedSeccStateCodeItem,
                                selectedSeccDistrictCodeItem,
                                selectedSeccBlockCodeItem,
                                selectedSeccGpCodeItem,
                                selectedSeccVillageCodeItem,
                                selectedSeccName,
                                selectedAhlTin
                            ),
                            AppUtil.getSavedTokenPreference(requireContext())
                        )
                        collectInsertSeccResponse()

                    }


                } else {
                    selectedSeccName = binding.etATINName.text.toString()

                    if (selectedSeccName.isNotEmpty()) {


                        commonViewModel.insertSeccAPI(
                            SeccInsertReq(
                                BuildConfig.VERSION_NAME,
                                userPreferences.getUseID(),
                                AppUtil.getAndroidId(requireContext()),
                                "3",
                                selectedSeccStateCodeItem,
                                selectedSeccDistrictCodeItem,
                                selectedSeccBlockCodeItem,
                                selectedSeccGpCodeItem,
                                selectedSeccVillageCodeItem,
                                selectedSeccName,
                                selectedAhlTin
                            ), AppUtil.getSavedTokenPreference(requireContext())
                        )

                        collectInsertSeccResponse()


                    } else

                        toastLong("Please fill Secc Name First")


                }


            } else
                toastLong("Please Complete SECC info First")

        }

        binding.btnPersonalSubmit.setOnClickListener {

            guardianName = binding.etGName.text.toString()
            motherName = binding.etMotherName.text.toString()
            guardianMobileNumber = binding.etGNumber.text.toString()
            yearlyIncomeFamily = binding.etFIncome.text.toString()

            voterIdNo = binding.etllVoterId.text.toString()
            drivingLicenceNumber = binding.etdrivingId.text.toString()


            if (guardianName.isNotEmpty() && motherName.isNotEmpty() && guardianMobileNumber.isNotEmpty()
                && selectedCategoryItem.isNotEmpty() && selectedMaritalItem.isNotEmpty() && minorityStatus.isNotEmpty() &&
                pwdStatus.isNotEmpty()
            ) {

                //Hit Insert API

                if (voterIdImage.isNull) {

                    voterIdImage = "N/A"

                }

                if (pmaygImage.isNull) {

                    pmaygImage = "N/A"

                }


                if (shgImage.isNull) {

                    shgImage = "N/A"

                }

                if (drivingLicenceImage.isNull) {

                    drivingLicenceImage = "N/A"

                }
                if (categoryCertiImage.isNull) {

                    categoryCertiImage = "N/A"

                }


                if (minorityImage.isNull) {

                    minorityImage = "N/A"

                }
                if (pwdImage.isNull) {

                    pwdImage = "N/A"

                }
                if (pipImage.isNull) {

                    pipImage = "N/A"

                }




                if (nregaImageJobCard.isNull) {

                    nregaImageJobCard = "N/A"

                }
                if (antoyadaImage.isNull) {

                    antoyadaImage = "N/A"

                }

                if (rsbyImage.isNull) {

                    rsbyImage = "N/A"

                }


                commonViewModel.insertPersonalDataAPI(
                    PersonalInsertReq(
                        BuildConfig.VERSION_NAME,
                        userPreferences.getUseID(),
                        AppUtil.getAndroidId(requireContext()),
                        "1",
                        guardianName,
                        motherName,
                        guardianMobileNumber,
                        yearlyIncomeFamily,
                        voterIdNo,
                        voterIdImage,
                        drivingLicenceNumber,
                        drivingLicenceImage,
                        selectedCategoryItem,
                        categoryCertiImage,
                        selectedMaritalItem,
                        minorityStatus,
                        minorityImage,
                        pwdStatus,
                        pwdImage,
                        nregaStatus,
                        nregaImageJobCard,
                        nregaJobCard,
                        shgStatus,
                        shgCode,
                        antoyadaStatus,
                        antoyadaImage,
                        rsbyStatus,
                        rsbyImage,
                        pipStatus,
                        pipImage,
                        pmayStatus,
                        pmaygImage,
                        shgImage,
                        selectedPwdTypeItem
                    ), AppUtil.getSavedTokenPreference(requireContext())
                )

                collectInsertPersonalResponse()

            } else toastShort("Kindly complete Personal detail Mandatory Fields")


        }

        // External Validation


        //image Upload

        binding.voterIdUpload.setOnClickListener {
            showFileSelectionDialog("VOTER_ID")

        }
        binding.nregaJobUpload.setOnClickListener {

            showFileSelectionDialog("NREGA_ID")


        }

        binding.pipdUpload.setOnClickListener {

            showFileSelectionDialog("PIP_ID")

        }

        binding.pmaygUpload.setOnClickListener {

            showFileSelectionDialog("Pmayg_ID")


        }

        binding.drivingLicenceUpload.setOnClickListener {
            showFileSelectionDialog("DRIVING_LICENSE")

        }

        binding.minorityImageUpload.setOnClickListener {
            showFileSelectionDialog("MINORITY_CERTIFICATE")

        }
        binding.categoryCertificateUpload.setOnClickListener {
            showFileSelectionDialog("CATEGORY_CERTIFICATE")

        }

        binding.shgCertificateUpload.setOnClickListener {
            showFileSelectionDialog("SHG_CERTIFICATE")

        }

        binding.pwdImageUpload.setOnClickListener {
            showFileSelectionDialog("PWD_CERTIFICATE")

        }

        binding.antyodayaCardUpload.setOnClickListener {
            showFileSelectionDialog("ANTOYADA_CERTIFICATE")

        }
        binding.rsbyUpload.setOnClickListener {
            showFileSelectionDialog("RSBY_CERTIFICATE")

        }

        binding.uploadResidenceImage.setOnClickListener {
            showFileSelectionDialog("RESIDENCE_CERTIFICATE")

        }
    }


    private fun collectInsertPersonalResponse() {
        lifecycleScope.launch {
            collectLatestLifecycleFlow(commonViewModel.insertPersonalDataAPI) {
                when (it) {
                    is Resource.Loading -> showProgressBar()
                    is Resource.Error -> {
                        hideProgressBar()
                        it.error?.let { baseErrorResponse ->
                            toastShort(baseErrorResponse.message)
                        }
                    }

                    is Resource.Success -> {
                        hideProgressBar()
                        it.data?.let { insertPersResponse ->
                            when (insertPersResponse.responseCode) {
                                200 -> {

                                    showSnackBar(insertPersResponse.responseMsg)
                                    commonViewModel.getCandidateDetailsAPI(
                                        CandidateReq(
                                            BuildConfig.VERSION_NAME,
                                            userPreferences.getUseID()
                                        ), AppUtil.getSavedTokenPreference(requireContext())
                                    )
                                    commonViewModel.getSecctionAndPerAPI(
                                        SectionAndPerReq(
                                            BuildConfig.VERSION_NAME,
                                            userPreferences.getUseID(),
                                            AppUtil.getAndroidId(requireContext())
                                        ), AppUtil.getSavedTokenPreference(requireContext())
                                    )

                                    if (isPersonalVisible && personalStatus.contains("0")) {
                                        isPersonalVisible = false
                                        binding.personalExpand.visible()
                                        binding.viewSecc.visible()

                                    } else {
                                        isPersonalVisible = true
                                        binding.personalExpand.gone()
                                        binding.viewSecc.gone()
                                    }

                                }

                                301 -> {
                                    showSnackBar("Please Update from PlayStore")
                                }

                                401 -> {
                                    AppUtil.showSessionExpiredDialog(
                                        findNavController(),
                                        requireContext()
                                    )
                                }

                                else -> {
                                    showSnackBar(insertPersResponse.responseDesc)
                                }
                            }
                        } ?: showSnackBar("Internal Server Error")
                    }
                }

            }
        }
    }

    private fun callInsertAddressAPI() {
        commonViewModel.insertAddressAPI(
            AddressInsertReq(
                BuildConfig.VERSION_NAME,
                userPreferences.getUseID(),
                AppUtil.getAndroidId(requireContext()),
                "2",
                selectedStateCodeItem,
                selectedDistrictCodeItem,
                selectedBlockCodeItem,
                selectedGpCodeItem,
                selectedVillageCodeItem,
                addressLine1,
                addressLine2,
                pinCode,
                residenceImage,
                isPermanentStatus,
                selectedStatePresentCodeItem,
                selectedDistrictPresentCodeItem,
                selectedBlockPresentCodeItem,
                selectedGpPresentCodeItem,
                selectedVillagePresentCodeItem,
                addressPresentLine1,
                addressPresentLine2,
                pinCodePresent,
                selectedTypeItem,
                selectedPermanentTypeItem,
                selectedUlbCodeItem,
                selectedWardCodeItem,
                selectedPreWardCodeItem,
                selectedPreUlbCodeItem
            ),
            AppUtil.getSavedTokenPreference(requireContext())
        )

        collectInsertAddressResponse()
    }


    private fun collectInsertAddressResponse() {
        lifecycleScope.launch {
            collectLatestLifecycleFlow(commonViewModel.insertAddressAPI) {
                when (it) {
                    is Resource.Loading -> showProgressBar()
                    is Resource.Error -> {
                        hideProgressBar()
                        it.error?.let { baseErrorResponse ->

                            toastShort(baseErrorResponse.message)
                        }
                    }

                    is Resource.Success -> {
                        hideProgressBar()
                        it.data?.let { insertPersResponse ->
                            when (insertPersResponse.responseCode) {
                                200 -> {

                                    showSnackBar(insertPersResponse.responseMsg)

                                    commonViewModel.getCandidateDetailsAPI(
                                        CandidateReq(
                                            BuildConfig.VERSION_NAME,
                                            userPreferences.getUseID()
                                        ), AppUtil.getSavedTokenPreference(requireContext())
                                    )

                                    commonViewModel.getSecctionAndPerAPI(
                                        SectionAndPerReq(
                                            BuildConfig.VERSION_NAME,
                                            userPreferences.getUseID(),
                                            AppUtil.getAndroidId(requireContext())
                                        ), AppUtil.getSavedTokenPreference(requireContext())
                                    )
                                    if (isAddressVisible && addressStatus.contains("0")) {
                                        isAddressVisible = false
                                        binding.expandAddress.visible()
                                        binding.viewAddress.visible()
                                    } else {
                                        isAddressVisible = true
                                        binding.expandAddress.gone()
                                        binding.viewAddress.gone()
                                    }


                                }

                                301 -> {
                                    showSnackBar("Please Update from PlayStore")
                                }

                                401 -> {
                                    AppUtil.showSessionExpiredDialog(
                                        findNavController(),
                                        requireContext()
                                    )
                                }
                                403 -> {
                                    showSnackBar(insertPersResponse.responseDesc)
                                }

                                else -> {
                                    showSnackBar(insertPersResponse.responseDesc)
                                }
                            }
                        } ?: showSnackBar("Internal Server Error")
                    }
                }
            }
        }
    }

    private fun collectInsertSeccResponse() {
        lifecycleScope.launch {
            collectLatestLifecycleFlow(commonViewModel.insertSeccAPI) {
                when (it) {
                    is Resource.Loading -> showProgressBar()
                    is Resource.Error -> {
                        hideProgressBar()
                        it.error?.let { baseErrorResponse ->
                            toastShort(baseErrorResponse.message)
                        }
                    }

                    is Resource.Success -> {
                        hideProgressBar()
                        it.data?.let { insertPersResponse ->
                            when (insertPersResponse.responseCode) {
                                200 -> {

                                    showSnackBar(insertPersResponse.responseMsg)
                                    commonViewModel.getSecctionAndPerAPI(
                                        SectionAndPerReq(
                                            BuildConfig.VERSION_NAME,
                                            userPreferences.getUseID(),
                                            AppUtil.getAndroidId(requireContext())
                                        ), AppUtil.getSavedTokenPreference(requireContext())
                                    )
                                    commonViewModel.getCandidateDetailsAPI(
                                        CandidateReq(
                                            BuildConfig.VERSION_NAME,
                                            userPreferences.getUseID()
                                        ), AppUtil.getSavedTokenPreference(requireContext())
                                    )

                                    if (isSeccInfoVisible && seccStatus.contains("0")) {

                                        isSeccInfoVisible = false
                                        binding.expandSecc.visible()
                                        binding.viewSeccc.visible()


                                    } else {
                                        isSeccInfoVisible = true
                                        binding.expandSecc.gone()
                                        binding.viewSeccc.gone()
                                    }

                                }

                                301 -> {
                                    showSnackBar("Please Update from PlayStore")
                                }

                                401 -> {
                                    AppUtil.showSessionExpiredDialog(
                                        findNavController(),
                                        requireContext()
                                    )
                                }

                                else -> {
                                    showSnackBar(insertPersResponse.responseDesc)
                                }
                            }
                        } ?: showSnackBar("Internal Server Error")
                    }
                }

            }
        }
    }

    private fun collectInsertEducationalResponse() {
        lifecycleScope.launch {
            collectLatestLifecycleFlow(commonViewModel.insertEducationAPI) {
                when (it) {
                    is Resource.Loading -> showProgressBar()
                    is Resource.Error -> {
                        hideProgressBar()
                        it.error?.let { baseErrorResponse ->
                            toastShort(baseErrorResponse.message)
                        }
                    }

                    is Resource.Success -> {
                        hideProgressBar()
                        it.data?.let { insertPersResponse ->
                            when (insertPersResponse.responseCode) {
                                200 -> {

                                    showSnackBar(insertPersResponse.responseMsg)
                                    commonViewModel.getCandidateDetailsAPI(
                                        CandidateReq(
                                            BuildConfig.VERSION_NAME,
                                            userPreferences.getUseID()
                                        ), AppUtil.getSavedTokenPreference(requireContext())
                                    )

                                    commonViewModel.getSecctionAndPerAPI(
                                        SectionAndPerReq(
                                            BuildConfig.VERSION_NAME,
                                            userPreferences.getUseID(),
                                            AppUtil.getAndroidId(requireContext())
                                        ), AppUtil.getSavedTokenPreference(requireContext())
                                    )
                                    if (isEducationalInfoVisible && educationalStatus.contains("0")) {
                                        isEducationalInfoVisible = false
                                        binding.expandEducational.visible()
                                        binding.viewEducational.visible()
                                    } else {
                                        isEducationalInfoVisible = true
                                        binding.expandEducational.gone()
                                        binding.viewEducational.gone()
                                    }

                                }

                                301 -> {
                                    showSnackBar("Please Update from PlayStore")
                                }

                                401 -> {
                                    AppUtil.showSessionExpiredDialog(
                                        findNavController(),
                                        requireContext()
                                    )
                                }

                                else -> {
                                    showSnackBar(insertPersResponse.responseDesc)
                                }
                            }
                        } ?: showSnackBar("Internal Server Error")
                    }
                }
            }
        }
    }

    private fun collectInsertEmployementResponse() {
        lifecycleScope.launch {
            collectLatestLifecycleFlow(commonViewModel.insertEmploymentAPI) {
                when (it) {
                    is Resource.Loading -> showProgressBar()
                    is Resource.Error -> {
                        hideProgressBar()
                        //    it.error?.let { it1 -> toastShort(it1.message) }
                    }

                    is Resource.Success -> {
                        hideProgressBar()
                        it.data?.let { insertPersResponse ->
                            when (insertPersResponse.responseCode) {
                                200 -> {

                                    showSnackBar(insertPersResponse.responseMsg)
                                    commonViewModel.getSecctionAndPerAPI(
                                        SectionAndPerReq(
                                            BuildConfig.VERSION_NAME,
                                            userPreferences.getUseID(),
                                            AppUtil.getAndroidId(requireContext())
                                        ), AppUtil.getSavedTokenPreference(requireContext())
                                    )
                                    commonViewModel.getCandidateDetailsAPI(
                                        CandidateReq(
                                            BuildConfig.VERSION_NAME,
                                            userPreferences.getUseID()
                                        ), AppUtil.getSavedTokenPreference(requireContext())
                                    )

                                    if (isEmploymentInfoVisible && employmentStatus.contains("0")) {
                                        isEmploymentInfoVisible = false
                                        binding.expandEmployment.visible()
                                        binding.viewEmployment.visible()
                                    } else {
                                        isEmploymentInfoVisible = true
                                        binding.expandEmployment.gone()
                                        binding.viewEmployment.gone()
                                    }

                                }

                                301 -> {
                                    showSnackBar("Please Update from PlayStore")
                                }

                                401 -> {
                                    AppUtil.showSessionExpiredDialog(
                                        findNavController(),
                                        requireContext()
                                    )
                                }

                                else -> {
                                    showSnackBar(insertPersResponse.responseDesc)
                                }
                            }
                        } ?: showSnackBar("Internal Server Error")
                    }

                    else -> {}
                }
            }
        }
    }

    private fun collectInsertTrainingResponse() {
        lifecycleScope.launch {
            collectLatestLifecycleFlow(commonViewModel.insertTrainingAPI) {
                when (it) {
                    is Resource.Loading -> showProgressBar()
                    is Resource.Error -> {
                        hideProgressBar()
                        it.error?.let { baseErrorResponse ->
                            toastShort(baseErrorResponse.message)
                        }
                    }

                    is Resource.Success -> {
                        hideProgressBar()
                        it.data?.let { insertPersResponse ->
                            when (insertPersResponse.responseCode) {
                                200 -> {

                                    showSnackBar(insertPersResponse.responseMsg)
                                    commonViewModel.getCandidateDetailsAPI(
                                        CandidateReq(
                                            BuildConfig.VERSION_NAME,
                                            userPreferences.getUseID()
                                        ), AppUtil.getSavedTokenPreference(requireContext())
                                    )

                                    commonViewModel.getSecctionAndPerAPI(
                                        SectionAndPerReq(
                                            BuildConfig.VERSION_NAME,
                                            userPreferences.getUseID(),
                                            AppUtil.getAndroidId(requireContext())
                                        ), AppUtil.getSavedTokenPreference(requireContext())
                                    )
                                    if (isTrainingInfoVisible && trainingStatus.contains("1")) {
                                        isTrainingInfoVisible = false
                                        binding.expandTraining.visible()
                                        binding.viewTraining.visible()
                                    } else {
                                        isTrainingInfoVisible = true
                                        binding.expandTraining.gone()
                                        binding.viewTraining.gone()
                                    }

                                }

                                301 -> {
                                    showSnackBar("Please Update from PlayStore")
                                }

                                401 -> {
                                    AppUtil.showSessionExpiredDialog(
                                        findNavController(),
                                        requireContext()
                                    )
                                }

                                else -> {
                                    showSnackBar(insertPersResponse.responseDesc)
                                }
                            }
                        } ?: showSnackBar("Internal Server Error")
                    }
                }
            }
        }
    }

    private fun collectInsertBankingResponse() {
        lifecycleScope.launch {
            collectLatestLifecycleFlow(commonViewModel.insertBankingAPI) {
                when (it) {
                    is Resource.Loading -> showProgressBar()
                    is Resource.Error -> {
                        hideProgressBar()
                        it.error?.let { baseErrorResponse ->
                            //   toastShort(baseErrorResponse.message)
                        }
                    }

                    is Resource.Success -> {
                        hideProgressBar()
                        it.data?.let { insertPersResponse ->
                            when (insertPersResponse.responseCode) {
                                200 -> {

                                    bankDetails()

                                    showSnackBar(insertPersResponse.responseMsg)
                                    commonViewModel.getCandidateDetailsAPI(
                                        CandidateReq(
                                            BuildConfig.VERSION_NAME,
                                            userPreferences.getUseID()
                                        ), AppUtil.getSavedTokenPreference(requireContext())
                                    )

                                    commonViewModel.getSecctionAndPerAPI(
                                        SectionAndPerReq(
                                            BuildConfig.VERSION_NAME,
                                            userPreferences.getUseID(),
                                            AppUtil.getAndroidId(requireContext())
                                        ), AppUtil.getSavedTokenPreference(requireContext())
                                    )
                                    if (isBankingInfoVisible && bankingStatus.contains("0")) {
                                        isBankingInfoVisible = false
                                        binding.bankingView.expandBanking.visible()
                                        binding.bankingView.viewBanking.visible()
                                    } else {
                                        isBankingInfoVisible = true
                                        binding.bankingView.expandBanking.gone()
                                        binding.bankingView.viewBanking.gone()
                                    }

                                }

                                301 -> {
                                    showSnackBar("Please Update from PlayStore")
                                }

                                401 -> {
                                    AppUtil.showSessionExpiredDialog(
                                        findNavController(),
                                        requireContext()
                                    )
                                }

                                else -> {
                                    showSnackBar(insertPersResponse.responseDesc)
                                }
                            }
                        } ?: showSnackBar("Internal Server Error")
                    }
                }
            }
        }
    }




    private fun collectInsertConsentResponse() {
        lifecycleScope.launch {
            collectLatestLifecycleFlow(commonViewModel.insertBankAcConsent) {
                when (it) {
                    is Resource.Loading -> showProgressBar()
                    is Resource.Error -> {
                        hideProgressBar()
                        it.error?.let { baseErrorResponse ->
                            //   toastShort(baseErrorResponse.message)
                        }
                    }

                    is Resource.Success -> {
                        hideProgressBar()
                        it.data?.let { insertBankAcConsent ->
                            when (insertBankAcConsent.responseCode) {

                                200 -> {


                                    showSnackBar(insertBankAcConsent.responseMsg)


                                }

                                301 -> {
                                    showSnackBar("Please Update from PlayStore")
                                }

                                401 -> {
                                    AppUtil.showSessionExpiredDialog(
                                        findNavController(),
                                        requireContext()
                                    )
                                }

                                else -> {
                                    showSnackBar(insertBankAcConsent.responseDesc)
                                }
                            }
                        } ?: showSnackBar("Internal Server Error")
                    }
                }
            }
        }
    }










    private fun collectStateResponse() {
        lifecycleScope.launch {
            collectLatestLifecycleFlow(commonViewModel.getStateList) {
                when (it) {
                    is Resource.Loading -> showProgressBar()
                    is Resource.Error -> {
                        hideProgressBar()
                        it.error?.let { baseErrorResponse ->
                            toastShort(baseErrorResponse.message)
                        }
                    }

                    is Resource.Success -> {
                        hideProgressBar()
                        it.data?.let { getStateResponse ->
                            if (getStateResponse.responseCode == 200) {
                                stateList = getStateResponse.stateList
                                state.clear()
                                stateCode.clear()
                                stateLgdCode.clear()
                                stateShortNameList.clear()

                                shgMobStateList.clear()
                                shgMobStateCodeList.clear()
                                shgMobStateLgdCodeList.clear()

                                for (x in stateList) {
                                    state.add(x.stateName)
                                    statePer.add(x.stateName)
                                    stateCode.add(x.stateCode) // Replace with actual field
                                    stateShortNameList.add(x.stateShortName) // Replace with actual field
                                    stateLgdCode.add(x.lgdStateCode) // Replace with actual field

                                    shgMobStateList.add(x.stateName)
                                    shgMobStateCodeList.add(x.stateCode)
                                    shgMobStateLgdCodeList.add(x.lgdStateCode)
                                }
                                shgMobStateAdapter.notifyDataSetChanged()
                                Log.d("SHG_EDIT", "State API success. State count=${shgMobStateList.size}")
                                if (isShgEditFlow) restoreSavedShgState()

                                //     stateAdapter.notifyDataSetChanged()
                            } else if (getStateResponse.responseCode == 301) {
                                showSnackBar("Please Update from PlayStore")
                            } else {
                                showSnackBar(getStateResponse.responseDesc)
                            }
                        } ?: showSnackBar("Internal Server Error")
                    }
                }
            }
        }
    }

    @SuppressLint("SuspiciousIndentation")
    private fun collectDistrictResponse() {
        lifecycleScope.launch {
            collectLatestLifecycleFlow(commonViewModel.getDistrictList) {
                when (it) {
                    is Resource.Loading -> showProgressBar()
                    is Resource.Error -> {
                        hideProgressBar()
                        it.error?.let { baseErrorResponse ->
                            showSnackBar(baseErrorResponse.message)
                        }
                    }

                    is Resource.Success -> {
                        hideProgressBar()
                        it.data?.let { getDistrictResponse ->
                            if (getDistrictResponse.responseCode == 200) {
                                districtList = getDistrictResponse.districtList

                                districtLgdCode.clear()
                                district.clear()
                                districtCode.clear()

                                shgMobDistrictList.clear()
                                shgMobDistrictCodeList.clear()
                                shgMobDistrictLgdCodeList.clear()

                                for (x in districtList) {
                                    district.add(x.districtName)
                                    districtCode.add(x.districtCode)
                                    districtLgdCode.add(x.lgdDistrictCode)

                                    shgMobDistrictList.add(x.districtName)
                                    shgMobDistrictCodeList.add(x.districtCode)
                                    shgMobDistrictLgdCodeList.add(x.lgdDistrictCode)
                                }





                                withContext(Dispatchers.Main) {
                                    districtAdapter.notifyDataSetChanged()
                                    districtSeccAdapter.notifyDataSetChanged()
                                    districtPresentAdapter.notifyDataSetChanged()
                                    shgMobDistrictAdapter.notifyDataSetChanged()
                                    Log.d("SHG_EDIT", "District API success. District count=${shgMobDistrictList.size}")
                                    if (isShgEditFlow) restoreSavedShgDistrict()

                                }
                            } else if (getDistrictResponse.responseCode == 301) {
                                showSnackBar("Please Update from PlayStore")
                            } else if (getDistrictResponse.responseCode == 401) {
                                AppUtil.showSessionExpiredDialog(
                                    findNavController(),
                                    requireContext()
                                )

                            } else {
                                showSnackBar(getDistrictResponse.responseDesc)

                            }
                        } ?: showSnackBar("Internal Server Error")
                    }
                }
            }
        }
    }

    private fun collectBlockResponse() {
        lifecycleScope.launch {
            collectLatestLifecycleFlow(commonViewModel.getBlockList) {
                when (it) {
                    is Resource.Loading -> showProgressBar()
                    is Resource.Error -> {
                        hideProgressBar()
                        it.error?.let { baseErrorResponse ->
                            showSnackBar(baseErrorResponse.message)
                        }
                    }

                    is Resource.Success -> {
                        hideProgressBar()
                        it.data?.let { getBlockResponse ->
                            if (getBlockResponse.responseCode == 200) {
                                blockList = getBlockResponse.blockList
                                block.clear()
                                blockPer.clear()
                                blockCode.clear()
                                blockLgdCode.clear()
                                shgMobBlockList.clear()
                                shgMobBlockCodeList.clear()
                                shgMobBlockLgdCodeList.clear()

                                for (x in blockList) {
                                    block.add(x.blockName)
                                    blockPer.add(x.blockName)
                                    blockCode.add(x.blockCode) // Replace with actual field
                                    blockLgdCode.add(x.lgdBlockCode) // Replace with actual field
                                    shgMobBlockList.add(x.blockName)
                                    shgMobBlockCodeList.add(x.blockCode)
                                    shgMobBlockLgdCodeList.add(x.lgdBlockCode)
                                }
                                blockAdapter.notifyDataSetChanged()
                                shgMobBlockAdapter.notifyDataSetChanged()
                                Log.d("SHG_EDIT", "Block API success. Block count=${shgMobBlockList.size}")
                                if (isShgEditFlow) restoreSavedShgBlock()
                            } else if (getBlockResponse.responseCode == 301) {
                                showSnackBar("Please Update from PlayStore")
                            } else if (getBlockResponse.responseCode == 303) {
                                showSnackBar(getBlockResponse.responseMsg)
                            } else if (getBlockResponse.responseCode == 401) {
                                AppUtil.showSessionExpiredDialog(
                                    findNavController(),
                                    requireContext()
                                )

                            } else {
                                showSnackBar(getBlockResponse.responseDesc)

                            }
                        } ?: showSnackBar("Internal Server Error")
                    }
                }
            }
        }
    }

    private fun collectGpResponse() {
        lifecycleScope.launch {
            collectLatestLifecycleFlow(commonViewModel.getGpList) {
                when (it) {
                    is Resource.Loading -> showProgressBar()
                    is Resource.Error -> {
                        hideProgressBar()
                        it.error?.let { baseErrorResponse ->
                            showSnackBar(baseErrorResponse.message)
                        }
                    }

                    is Resource.Success -> {
                        hideProgressBar()
                        it.data?.let { getGpResponse ->
                            if (getGpResponse.responseCode == 200) {
                                gpList = getGpResponse.grampanchayatList
                                gp.clear()
                                gpPer.clear()
                                gpCode.clear()
                                gpLgdCode.clear()
                                shgMobGpList.clear()
                                shgMobGpCodeList.clear()
                                shgMobGpLgdCodeList.clear()

                                for (x in gpList) {
                                    gp.add(x.gpName)
                                    gpPer.add(x.gpName)
                                    gpCode.add(x.gpCode) // Replace with actual field
                                    gpLgdCode.add(x.lgdGpCode) // Replace with actual field
                                    shgMobGpList.add(x.gpName)
                                    shgMobGpCodeList.add(x.gpCode)
                                    shgMobGpLgdCodeList.add(x.lgdGpCode)
                                }
                                blockAdapter.notifyDataSetChanged()
                                gpAdapter.notifyDataSetChanged()
                                shgMobGpAdapter.notifyDataSetChanged()
                                Log.d("SHG_EDIT", "GP API success. GP count=${shgMobGpList.size}")
                                if (isShgEditFlow) restoreSavedShgGp()

                            } else if (getGpResponse.responseCode == 301) {
                                showSnackBar("Please Update from PlayStore")
                            } else if (getGpResponse.responseCode == 401) {
                                AppUtil.showSessionExpiredDialog(
                                    findNavController(),
                                    requireContext()
                                )

                            } else {
                                showSnackBar(getGpResponse.responseDesc)
                            }
                        } ?: showSnackBar("Internal Server Error")
                    }
                }
            }
        }
    }

    private fun collectVillageResponse() {
        lifecycleScope.launch {
            collectLatestLifecycleFlow(commonViewModel.getVillageList) { result ->
                when (result) {
                    is Resource.Loading -> showProgressBar()
                    is Resource.Error -> {
                        hideProgressBar()
                        showSnackBar(result.error?.message ?: "Error fetching data")
                    }

                    is Resource.Success -> {
                        hideProgressBar()
                        result.data?.let { getVillageResponse ->
                            if (getVillageResponse.responseCode == 200) {
                                villageList = getVillageResponse.villageList

                                village.clear()
                                villageCode.clear()
                                villageLgdCode.clear()

                                for (x in villageList) {
                                    village.add(x.villageName)
                                    villageCode.add(x.villageCode)
                                    villageLgdCode.add(x.lgdVillageCode)
                                }

                                // ✅ Update UI after data is set
                                withContext(Dispatchers.Main) {
                                    villageAdapter.notifyDataSetChanged()
                                }
                            } else if (getVillageResponse.responseCode == 401) {
                                AppUtil.showSessionExpiredDialog(
                                    findNavController(),
                                    requireContext()
                                )

                            } else {
                                showSnackBar(getVillageResponse.responseDesc)

                            }
                        } ?: showSnackBar("Internal Server Error")
                    }
                }
            }
        }
    }

    private fun collectUnnatiResponse() {
        lifecycleScope.launch {
            collectLatestLifecycleFlow(commonViewModel.unnatiScheneListApi) { result ->
                when (result) {
                    is Resource.Loading -> showProgressBar()
                    is Resource.Error -> {
                        hideProgressBar()
                        showSnackBar(result.error?.message ?: "Error fetching data")
                    }

                    is Resource.Success -> {
                        hideProgressBar()
                        result.data?.let { getUnnatiResponse ->
                            if (getUnnatiResponse.responseCode == 200) {


                                for (x in getUnnatiResponse.wrappedList){
                                    schemesList.clear()
                                    schemesList.addAll(x.scheme)
                                    unnatiFlag = x.status

                                }

                                schemeListAdapter.notifyDataSetChanged()


                            } else if (getUnnatiResponse.responseCode == 401) {
                                AppUtil.showSessionExpiredDialog(
                                    findNavController(),
                                    requireContext()
                                )

                            } else {
                                showSnackBar("Something went wrong")
                            }
                        } ?: showSnackBar("Internal Server Error")
                    }
                }
            }
        }
    }

    private fun collectAadharDetailsResponse() {
        lifecycleScope.launch {
            collectLatestLifecycleFlow(commonViewModel.getAadhaarList) {
                when (it) {
                    is Resource.Loading -> showProgressBar()
                    is Resource.Error -> {
                        hideProgressBar()
                        it.error?.let { error ->
                            showSnackBar(error.message ?: "Unknown Error")
                        }
                    }

                    is Resource.Success -> {
                        hideProgressBar()
                        it.data?.let { getAadharDetailsRes ->
                            if (getAadharDetailsRes.responseCode == 200) {
                                userAadhaarDetailsList = getAadharDetailsRes.wrappedList

                                if (userAadhaarDetailsList.isNotEmpty()) {
                                    withContext(Dispatchers.Main) {
                                        for (x in userAadhaarDetailsList) {

                                            // Decrypt Aadhaar Details
                                            decryptedUserName =
                                                AESCryptography.decryptIntoString(
                                                    x.userName,
                                                    AppConstant.Constants.ENCRYPT_KEY,
                                                    AppConstant.Constants.ENCRYPT_IV_KEY
                                                ) ?: "N/A"

                                            val decryptedGender = AESCryptography.decryptIntoString(
                                                x.gender,
                                                AppConstant.Constants.ENCRYPT_KEY,
                                                AppConstant.Constants.ENCRYPT_IV_KEY
                                            ) ?: "N/A"

                                            val decryptedMobileNo =
                                                AESCryptography.decryptIntoString(
                                                    x.mobileNo,
                                                    AppConstant.Constants.ENCRYPT_KEY,
                                                    AppConstant.Constants.ENCRYPT_IV_KEY
                                                ) ?: "N/A"

                                            decryptMobileNo = decryptedMobileNo

                                            val decryptedDob = AESCryptography.decryptIntoString(
                                                x.dateOfBirth,
                                                AppConstant.Constants.ENCRYPT_KEY,
                                                AppConstant.Constants.ENCRYPT_IV_KEY
                                            ) ?: "N/A"

                                            val decryptedAddress =
                                                AESCryptography.decryptIntoString(
                                                    x.comAddress,
                                                    AppConstant.Constants.ENCRYPT_KEY,
                                                    AppConstant.Constants.ENCRYPT_IV_KEY
                                                ) ?: "N/A"

                                            val decryptedEmail = AESCryptography.decryptIntoString(
                                                x.emailId,
                                                AppConstant.Constants.ENCRYPT_KEY,
                                                AppConstant.Constants.ENCRYPT_IV_KEY
                                            ) ?: "N/A"

                                            decryptEmail = decryptedEmail


                                            // Set Data to UI
                                            binding.profileView.tvAadhaarName.text =
                                                decryptedUserName
                                            binding.profileView.tvAaadharMobile.text =
                                                decryptedMobileNo
                                            binding.profileView.tvAaadharGender.text =
                                                decryptedGender
                                            binding.profileView.tvAaadharDob.text = decryptedDob
                                            binding.profileView.tvAaadharAddress.text =
                                                decryptedAddress
                                            binding.profileView.tvEmailMobile.text = decryptedEmail

                                            // Set Profile Image

                                            if (x.imagePath != null) {

                                                val bytes: ByteArray =
                                                    Base64.decode(x.imagePath, Base64.DEFAULT)
                                                val bitmap = BitmapFactory.decodeByteArray(
                                                    bytes,
                                                    0,
                                                    bytes.size
                                                )
                                                binding.profileView.circleImageView.setImageBitmap(
                                                    bitmap
                                                )
                                            }


                                            // Set State & District
                                            selectedStateItem = x.regState
                                            selectedSeccStateItem = x.regState
                                            selectedStateCodeItem = x.regStateCode
                                            selectedSeccStateCodeItem = x.regStateCode
                                            // binding.TvSpinnerStateName.text = x.regState

                                            setDropdownValue(
                                                binding.spinnerState,
                                                x.regState,
                                                state
                                            )

                                            binding.stateesecc.text = x.regState
                                            stateRegCode = x.regStateCode
                                            commonViewModel.getDistrictListApi(
                                                x.regStateCode,
                                                AppUtil.getSavedTokenPreference(requireContext()),
                                                userPreferences.getUseID()
                                            )
                                        }
                                    }
                                } else {
                                    Log.e("AadhaarDetails", "List is empty!")
                                }
                            } else if (getAadharDetailsRes.responseCode == 401) {
                                AppUtil.showSessionExpiredDialog(
                                    findNavController(),
                                    requireContext()
                                )

                            } else {
                                showSnackBar("Something went wrong")
                            }
                        } ?: showSnackBar("Internal Server Error")
                    }
                }
            }
        }
    }

    @SuppressLint("SuspiciousIndentation")
    private fun collectTechEducationResponse() {
        lifecycleScope.launch {
            collectLatestLifecycleFlow(commonViewModel.techEducation) {
                when (it) {
                    is Resource.Loading -> showProgressBar()
                    is Resource.Error -> {
                        hideProgressBar()
                        it.error?.let { baseErrorResponse ->
                            showSnackBar(baseErrorResponse.message)
                        }
                    }

                    is Resource.Success -> {
                        hideProgressBar()
                        it.data?.let { getTechEduRes ->
                            if (getTechEduRes.responseCode == 200) {
                                val courseList = getTechEduRes.courseList
                                courseesName.clear()
                                courseesCode.clear()
                                for (x in courseList) {

                                    courseesName.add(x.qualName)
                                    courseesCode.add(x.qualCode)
                                }
                                TechEduAdapter.notifyDataSetChanged()
                            } else if (getTechEduRes.responseCode == 301) {
                                showSnackBar("Please Update from PlayStore")
                            } else if (getTechEduRes.responseCode == 401) {
                                AppUtil.showSessionExpiredDialog(
                                    findNavController(),
                                    requireContext()
                                )

                            } else {
                                showSnackBar("Something went wrong")
                            }
                        } ?: showSnackBar("Internal Server Error")
                    }
                }
            }
        }
    }

    private fun collectTechEducationDomainResponse() {
        lifecycleScope.launch {
            collectLatestLifecycleFlow(commonViewModel.techEducationDomain) {
                when (it) {
                    is Resource.Loading -> showProgressBar()
                    is Resource.Error -> {
                        hideProgressBar()
                        it.error?.let { baseErrorResponse ->
                            showSnackBar(baseErrorResponse.message)
                        }
                    }

                    is Resource.Success -> {
                        hideProgressBar()
                        it.data?.let { getTechEduRes ->
                            if (getTechEduRes.responseCode == 200) {
                                val courseList = getTechEduRes.domainList
                                courseesDomainName.clear()
                                courseesDomainCode.clear()

                                for (x in courseList) {
                                    courseesDomainName.add(x.domainName)
                                    courseesDomainCode.add(x.domainCode)
                                }
                                TechEduDomaiAdapter.notifyDataSetChanged()
                            } else if (getTechEduRes.responseCode == 301) {
                                showSnackBar("Please Update from PlayStore")
                            } else if (getTechEduRes.responseCode == 401) {
                                AppUtil.showSessionExpiredDialog(
                                    findNavController(),
                                    requireContext()
                                )

                            } else {
                                showSnackBar("Something went wrong")
                            }
                        } ?: showSnackBar("Internal Server Error")
                    }
                }
            }
        }
    }

    private fun collectWhereHaveUHeardResponse() {
        lifecycleScope.launch {
            collectLatestLifecycleFlow(commonViewModel.getWhereHaveYouHeard) {
                when (it) {
                    is Resource.Loading -> showProgressBar()
                    is Resource.Error -> {
                        hideProgressBar()
                        it.error?.let { baseErrorResponse ->
                            showSnackBar(baseErrorResponse.message)
                        }
                    }

                    is Resource.Success -> {
                        hideProgressBar()
                        it.data?.let { getWhereHeard ->
                            if (getWhereHeard.responseCode == 200) {
                                val heardList = getWhereHeard.surveyList

                                heardName.clear()
                                heardCode.clear()
                                for (x in heardList) {

                                    heardName.add(x.mediumName)
                                    heardCode.add(x.surveyCode)
                                }
                                HeardAdapter.notifyDataSetChanged()
                            } else if (getWhereHeard.responseCode == 301) {
                                showSnackBar("Please Update from PlayStore")
                            } else if (getWhereHeard.responseCode == 401) {
                                AppUtil.showSessionExpiredDialog(
                                    findNavController(),
                                    requireContext()
                                )

                            } else {
                                showSnackBar("Something went wrong")
                            }
                        } ?: showSnackBar("Internal Server Error")
                    }
                }
            }
        }
    }

    private fun collectDpChangeResponse() {
        lifecycleScope.launch {
            collectLatestLifecycleFlow(commonViewModel.getImageChangeAPI) {
                when (it) {
                    is Resource.Loading -> showProgressBar()
                    is Resource.Error -> {
                        hideProgressBar()
                        it.error?.let { baseErrorResponse ->
                            showSnackBar(baseErrorResponse.message)
                        }
                    }

                    is Resource.Success -> {
                        hideProgressBar()
                        it.data?.let { getImageChangeAPI ->
                            if (getImageChangeAPI.responseCode == 200) {
                                showSnackBar(getImageChangeAPI.responseMsg)
                                commonViewModel.getAadhaarListAPI(
                                    AdharDetailsReq
                                        (
                                        BuildConfig.VERSION_NAME,
                                        AppUtil.getAndroidId(requireContext()),
                                        userPreferences.getUseID()
                                    ), AppUtil.getSavedTokenPreference(requireContext())
                                )
                            } else if (getImageChangeAPI.responseCode == 401) {
                                AppUtil.showSessionExpiredDialog(
                                    findNavController(),
                                    requireContext()
                                )
                            } else if (getImageChangeAPI.responseCode == 301) {
                                showSnackBar("Please Update from PlayStore")
                            } else {
                                showSnackBar("Something went wrong")
                            }
                        } ?: showSnackBar("Internal Server Error")
                    }
                }
            }
        }
    }


    private fun collectSeccListResponse() {
        lifecycleScope.launch {
            collectLatestLifecycleFlow(commonViewModel.getSeccListAPI) {
                when (it) {
                    is Resource.Loading -> showProgressBar()
                    is Resource.Error -> {
                        hideProgressBar()
                        it.error?.let { baseErrorResponse ->
                            showSnackBar(baseErrorResponse.message)
                        }
                    }

                    is Resource.Success -> {
                        hideProgressBar()
                        it.data?.let { getSeccList ->
                            if (getSeccList.responseCode == 200) {
                                val heardList = getSeccList.wrappedList
                                seccName.clear()
                                fatherName.clear()
                                ahlTinNo.clear()
                                binding.recyclerView.visible()

                                for (x in heardList) {

                                    seccName.add(x.seccname)
                                    fatherName.add(x.fathername)
                                    ahlTinNo.add(x.ahltin)
                                }

                                seccAdapter.submitList(it.data.wrappedList)


                            } else if (getSeccList.responseCode == 301) {
                                showSnackBar("Please Update from PlayStore")
                            } else if (getSeccList.responseCode == 302) {
                                showSnackBar(getSeccList.responseMsg)
                            } else if (getSeccList.responseCode == 401) {
                                AppUtil.showSessionExpiredDialog(
                                    findNavController(),
                                    requireContext()
                                )

                            }

                            else
                                toastLong(getSeccList.responseDesc)
                        } ?: showSnackBar("Internal Server Error")
                    }
                }
            }
        }
    }

    private fun collectSetionAndPerResponse() {
        lifecycleScope.launch {
            collectLatestLifecycleFlow(commonViewModel.getSecctionAndPerAPI) {
                when (it) {
                    is Resource.Loading -> showProgressBar()
                    is Resource.Error -> {
                        hideProgressBar()
                        it.error?.let { baseErrorResponse ->
                            //showSnackBar(baseErrorResponse.message)
                        }
                    }

                    is Resource.Success -> {
                        hideProgressBar()
                        it.data?.let { getSecctionAndPerAPI ->
                            if (getSecctionAndPerAPI.responseCode == 200) {
                                val percentageList = getSecctionAndPerAPI.wrappedList

                                for (x in percentageList) {

                                    personalStatus = x.personalStatus.toString()
                                    educationalStatus = x.educationalStatus.toString()
                                    trainingStatus = x.trainingStatus.toString()
                                    seccStatus = x.seccStatus.toString()
                                    addressStatus = x.addressStatus.toString()
                                    employmentStatus = x.employmentStatus.toString()
                                    bankingStatus = x.bankingStatus.toString()
                                    totalPercentange = x.totalPercentage
                                    mobShgStatus = x.shgSectionStatus.orEmpty()

                                  //  val decAadhaar = AESCryptography.decryptIntoString(x.aadhaarEnc,AppConstant.Constants.ENCRYPT_KEY,AppConstant.Constants.ENCRYPT_IV_KEY)
                                  //  sha512Aadhar =  AppUtil.sha512Hash(decAadhaar)

                                }

                                commonViewModel.unnatiScheneListApi(
                                    UnnatilistReq(
                                        BuildConfig.VERSION_NAME,
                                        userPreferences.getUseID(),
                                        AppUtil.getAndroidId(requireContext()),
                                        sha512Aadhar
                                    ), AppUtil.getSavedTokenPreference(requireContext())
                                )


                                // set dynamic meter


                                binding.profileView.ivProgress.setImageBitmap(
                                    createHalfCircleProgressBitmap(
                                        300, 300, totalPercentange,
                                        ContextCompat.getColor(
                                            requireContext(),
                                            R.color.color_dark_green
                                        ),
                                        ContextCompat.getColor(
                                            requireContext(),
                                            R.color.color_green
                                        ), 35f, 20f,
                                        ContextCompat.getColor(requireContext(), R.color.black),
                                        ContextCompat.getColor(
                                            requireContext(),
                                            R.color.color_background
                                        )
                                    )
                                )

                                // set section completed drawable

                                if (personalStatus.contains("1")) {

                                    binding.tvPersonal.setDrawable(
                                        null, null,
                                        AppCompatResources.getDrawable(
                                            requireContext(),
                                            R.drawable.ic_verified
                                        ), null
                                    )

                                }
                                if (addressStatus.contains("1")) {

                                    binding.tv.setDrawable(
                                        null, null,
                                        AppCompatResources.getDrawable(
                                            requireContext(),
                                            R.drawable.ic_verified
                                        ), null
                                    )

                                }
                                if (seccStatus.contains("1")) {

                                    binding.tvSecccon.setDrawable(
                                        null, null,
                                        AppCompatResources.getDrawable(
                                            requireContext(),
                                            R.drawable.ic_verified
                                        ), null
                                    )

                                }
                                if (educationalStatus.contains("1")) {

                                    binding.tvEducational.setDrawable(
                                        null, null,
                                        AppCompatResources.getDrawable(
                                            requireContext(),
                                            R.drawable.ic_verified
                                        ), null
                                    )

                                }

                                if (employmentStatus.contains("1")) {

                                    binding.tvEmployment.setDrawable(
                                        null, null,
                                        AppCompatResources.getDrawable(
                                            requireContext(),
                                            R.drawable.ic_verified
                                        ), null
                                    )

                                }

                                if (trainingStatus.contains("1")) {

                                    binding.tvTraining.setDrawable(
                                        null, null,
                                        AppCompatResources.getDrawable(
                                            requireContext(),
                                            R.drawable.ic_verified
                                        ), null
                                    )

                                }

                                if (mobShgStatus.contains("1")) {

                                    binding.shgMobView.tvNew.setDrawable(
                                        null, null,
                                        AppCompatResources.getDrawable(
                                            requireContext(),
                                            R.drawable.ic_verified
                                        ), null
                                    )

                                }

                                if (bankingStatus.contains("1")) {

                                    binding.bankingView.tvBanking.setDrawable(
                                        null, null,
                                        AppCompatResources.getDrawable(
                                            requireContext(),
                                            R.drawable.ic_verified
                                        ), null
                                    )

                                }


                            } else if (getSecctionAndPerAPI.responseCode == 301) {
                                showSnackBar("Please Update from PlayStore")
                            }
                            else if (getSecctionAndPerAPI.responseCode == 401) {
                                AppUtil.showSessionExpiredDialog(
                                    findNavController(),
                                    requireContext()
                                )

                            }
                            else {
                                showSnackBar("Something went wrong")
                            }
                        } ?: showSnackBar("Internal Server Error")
                    }
                }
            }
        }
    }

    private fun collectShgValidateResponse() {
        lifecycleScope.launch {
            collectLatestLifecycleFlow(commonViewModel.shgValidate) {
                when (it) {
                    is Resource.Loading -> showProgressBar()
                    is Resource.Error -> {
                        hideProgressBar()
                        it.error?.let { baseErrorResponse ->
                            showSnackBar(baseErrorResponse.message)
                        }
                    }

                    is Resource.Success -> {
                        hideProgressBar()
                        it.data?.let { getValidateStatus ->
                            if (getValidateStatus.isSuccessful) {
                                shgValidateStatus = getValidateStatus.body()?.Valid.toString()
                                shgName = getValidateStatus.body()?.shg_name.toString()

                            }
                        } ?: showSnackBar("Internal Server Error")
                    }
                }
            }
        }
    }

    @SuppressLint("SuspiciousIndentation")
    private fun collectNregaValidateResponse() {
        lifecycleScope.launch {
            collectLatestLifecycleFlow(commonViewModel.nRegaValidate) {
                when (it) {
                    is Resource.Loading -> showProgressBar()
                    is Resource.Error -> {
                        hideProgressBar()
                        it.error?.let { baseErrorResponse ->
                            showSnackBar(baseErrorResponse.message)
                        }
                    }

                    is Resource.Success -> {
                        hideProgressBar()
                        it.data?.let { getValidateStatus ->
                            if (getValidateStatus.isSuccessful) {
                                nregaValidateStatus = getValidateStatus.body()?.Status ?: ""
                                if (getValidateStatus.body()?.Remarks.toString()=="Some error occurred"){

                                    toastLong("Please enter a valid Job Card Number (e.g., HR-00-000-000-000/0000).")

                                }

                                else
                                    toastLong(getValidateStatus.body()?.Remarks.toString())

                                nregaJobCard = binding.etNregaValidate.text.toString()


                            }
                        } ?: showSnackBar("Internal Server Error")
                    }
                }
            }
        }
    }

    private fun collectBankResponse() {
        lifecycleScope.launch {
            collectLatestLifecycleFlow(commonViewModel.getBankDetailsAPI) {
                when (it) {
                    is Resource.Loading -> showProgressBar()
                    is Resource.Error -> {
                        hideProgressBar()
                        it.error?.let { baseErrorResponse ->
                            showSnackBar(baseErrorResponse.message)
                        }
                    }

                    is Resource.Success -> {
                        hideProgressBar()
                        it.data?.let { getBankList ->
                            if (getBankList.responseCode == 200) {


                                binding.bankingView.etBankAcNo.setText("")
                                BankAcNo = ""
                                val bankList = getBankList.bankDetailsList

                                branchCodeList.clear()
                                branchListValue.clear()
                                bankCodeList.clear()
                                bankListValue.clear()
                                bankAccountLenghth.clear()


                                for (x in bankList) {


                                    val encryptedbankCode = AESCryptography.decryptIntoString(
                                        x.bankCode,
                                        AppConstant.Constants.ENCRYPT_KEY,
                                        AppConstant.Constants.ENCRYPT_IV_KEY
                                    )

                                    val encryptedbankName = AESCryptography.decryptIntoString(
                                        x.bankName,
                                        AppConstant.Constants.ENCRYPT_KEY,
                                        AppConstant.Constants.ENCRYPT_IV_KEY
                                    )

                                    val encryptedbranchCode = AESCryptography.decryptIntoString(
                                        x.branchCode,
                                        AppConstant.Constants.ENCRYPT_KEY,
                                        AppConstant.Constants.ENCRYPT_IV_KEY
                                    )

                                    val encryptedbranchName = AESCryptography.decryptIntoString(
                                        x.branchName,
                                        AppConstant.Constants.ENCRYPT_KEY,
                                        AppConstant.Constants.ENCRYPT_IV_KEY
                                    )

                                    val encryptedaccLength = AESCryptography.decryptIntoString(
                                        x.accLength,
                                        AppConstant.Constants.ENCRYPT_KEY,
                                        AppConstant.Constants.ENCRYPT_IV_KEY
                                    )

                                    branchCodeList.add(encryptedbranchCode)
                                    branchListValue.add(encryptedbranchName)
                                    bankCodeList.add(encryptedbankCode)
                                    bankListValue.add(encryptedbankName)
                                    bankAccountLenghth.add(encryptedaccLength)

                                    if (branchListValue.size == 1) {

                                        binding.bankingView.branchNameSelectUp.gone()


                                        bankCode = encryptedbankCode
                                        bankName1 = encryptedbankName
                                        branchCode = encryptedbranchCode
                                        branchName = encryptedbranchName
                                        accLenghth = encryptedaccLength

                                        binding.bankingView.etBankName.setText(bankName1)
                                        binding.bankingView.etBranchName.setText(branchName)

                                        if (accLenghth.isNotBlank()) {
                                            val lengths = accLenghth.split(",")
                                                .mapNotNull { it.toIntOrNull() }
                                                .sorted()

                                            val maxLength = lengths.maxOrNull() ?: 0

                                            if (lengths.size == 1) {
                                                binding.bankingView.etBankAcNo.filters =
                                                    arrayOf(InputFilter.LengthFilter(lengths.first()))
                                            } else if (lengths.isNotEmpty()) {
                                                binding.bankingView.etBankAcNo.filters =
                                                    arrayOf(InputFilter.LengthFilter(maxLength))

                                                // Add text change listener for validation
                                                binding.bankingView.etBankAcNo.addTextChangedListener(
                                                    object : TextWatcher {
                                                        override fun afterTextChanged(s: Editable?) {
                                                            s?.let {
                                                                if (it.length in lengths || it.isEmpty()) {
                                                                    binding.bankingView.etBankAcNo.error =
                                                                        null
                                                                    binding.bankingView.btnBnakingSubmit.visible()
                                                                } else {
                                                                    binding.bankingView.etBankAcNo.error =
                                                                        "Account number must be ${
                                                                            lengths.joinToString(
                                                                                ", "
                                                                            )
                                                                        } digits"
                                                                }
                                                            }
                                                        }

                                                        override fun beforeTextChanged(
                                                            s: CharSequence?,
                                                            start: Int,
                                                            count: Int,
                                                            after: Int
                                                        ) {
                                                        }

                                                        override fun onTextChanged(
                                                            s: CharSequence?,
                                                            start: Int,
                                                            before: Int,
                                                            count: Int
                                                        ) {
                                                        }
                                                    })
                                            }
                                        } else {
                                            // accLenghth is blank: remove filters if needed
                                            binding.bankingView.etBankAcNo.filters = arrayOf()
                                        }


                                    } else if (branchListValue.size > 1) {

                                        binding.bankingView.branchNameSelectUp.visible()

                                    } else {
                                        println("No bank codes available.")
                                    }


                                }

                                //   binding.btnBnakingSubmit.visible()


                            } else if (getBankList.responseCode == 301) {
                                showSnackBar(getBankList.responseMsg)
                            } else if (getBankList.responseCode == 401) {
                                AppUtil.showSessionExpiredDialog(
                                    findNavController(),
                                    requireContext()
                                )
                            } else if (getBankList.responseCode == 302) {
                                showSnackBar(getBankList.responseMsg)
                            } else {
                                showSnackBar("Something went wrong")
                            }
                        } ?: showSnackBar("Internal Server Error")
                    }
                }
            }
        }
    }



    private fun setDropdownValue(
        autoCompleteTextView: AutoCompleteTextView,
        value: String,
        dataList: List<String>
    ) {

        autoCompleteTextView.post {
            if (dataList.isNotEmpty()) {
                val adapter = ArrayAdapter(
                    autoCompleteTextView.context,
                    android.R.layout.simple_dropdown_item_1line,
                    dataList
                )
                autoCompleteTextView.setAdapter(adapter)
                adapter.notifyDataSetChanged()




                autoCompleteTextView.setText(value, false)

            }
        }
    }

    private fun showFileSelectionDialog(purpose: String) {
        if (purpose == "PROFILE_PIC") {

            openGalleryForDocument(purpose)
            return
        }

        val options = arrayOf("Capture Image", "Select Image", "Select PDF")
        val builder = AlertDialog.Builder(requireContext())
        builder.setTitle("Choose File")
        builder.setItems(options) { _, which ->
            when (which) {
                0 -> openCameraForDocument(purpose)
                1 -> openGalleryForDocument(purpose)
                2 -> openPdfPickerForDocument(purpose)
            }
        }
        builder.show()
    }

    private fun openCameraForDocument(purpose: String) {
        currentRequestPurpose = purpose

        if (
            ContextCompat.checkSelfPermission(
                requireContext(),
                Manifest.permission.CAMERA
            ) == PackageManager.PERMISSION_GRANTED
        ) {
            launchDocumentCamera()
        } else {
            requestCameraPermission.launch(Manifest.permission.CAMERA)
        }
    }
    private fun launchDocumentCamera() {
        val file = File(
            requireContext().getExternalFilesDir(
                Environment.DIRECTORY_PICTURES
            ),
            "captured_image.jpg"
        )

        cameraImageUri = FileProvider.getUriForFile(
            requireContext(),
            "${requireContext().packageName}.provider",
            file
        )

        takePicture.launch(cameraImageUri)
    }
    // Select Image from Gallery
    private fun openGalleryForDocument(purpose: String) {

        currentRequestPurpose = purpose

        pickMedia.launch(
            PickVisualMediaRequest(
                ActivityResultContracts.PickVisualMedia.ImageOnly
            )
        )
    }

    // Select PDF from File Picker

    private fun openPdfPickerForDocument(purpose: String) {

        currentRequestPurpose = purpose

        pickPdf.launch(arrayOf("application/pdf"))
    }



    private fun handleImageSelection(uri: Uri?, fileName: String?) {
        val base64Image = uri?.let { compressAndConvertImageToBase64(it) } ?: ""

        when (currentRequestPurpose) {
            "VOTER_ID" -> {
                binding.voterimageText.text = fileName
                voterIdImage = base64Image
            }

            "SHG_CERTIFICATE" -> {
                binding.shgCertimageText.text = fileName
                shgImage = base64Image
            }

            "Pmayg_ID" -> {
                binding.pmaygimageText.text = fileName
                pmaygImage = base64Image
            }

            "PIP_ID" -> {
                binding.pipimageText.text = fileName
                pipImage = base64Image
            }


            "DRIVING_LICENSE" -> {
                binding.drivingLicenceimageText.text = fileName
                drivingLicenceImage = base64Image
            }

            "MINORITY_CERTIFICATE" -> {
                binding.minorityimageText.text = fileName
                minorityImage = base64Image
            }

            "CATEGORY_CERTIFICATE" -> {
                binding.categoryCertimageText.text = fileName
                categoryCertiImage = base64Image
            }

            "PWD_CERTIFICATE" -> {
                binding.pwdImageText.text = fileName
                pwdImage = base64Image
            }

            "ANTOYADA_CERTIFICATE" -> {
                binding.antyodayamageText.text = fileName
                antoyadaImage = base64Image
            }

            "RSBY_CERTIFICATE" -> {
                binding.rsbyimageText.text = fileName
                rsbyImage = base64Image
            }

            "RESIDENCE_CERTIFICATE" -> {
                binding.residentalimageText.text = fileName
                residenceImage = base64Image
            }

            "PROFILE_PIC" -> {
                profilePicIdImage = base64Image
                commonViewModel.getImageChangeAPI(
                    ImageChangeReq(
                        BuildConfig.VERSION_NAME,
                        profilePicIdImage,
                        userPreferences.getUseID(),
                        AppUtil.getAndroidId(requireContext())
                    ), AppUtil.getSavedTokenPreference(requireContext())
                )
                collectDpChangeResponse()

            }

            "NREGA_ID" -> {
                binding.nrehaJobimageText.text = fileName
                nregaImageJobCard = base64Image
            }
        }
    }

    private fun handlePdfSelection(uri: Uri?, fileName: String?) {
        val base64Pdf = uri?.let { convertPdfToBase64(it) } ?: ""

        when (currentRequestPurpose) {
            "VOTER_ID" -> {
                binding.voterimageText.text = fileName
                voterIdImage = base64Pdf
            }

            "OTHER_ID" -> {
                binding.pmaygimageText.text = fileName
                pmaygImage = base64Pdf
            }

            "SHG_CERTIFICATE" -> {
                binding.shgCertimageText.text = fileName
                shgImage = base64Pdf
            }


            "PIP_ID" -> {
                binding.pipimageText.text = fileName
                pipImage = base64Pdf
            }


            "DRIVING_LICENSE" -> {
                binding.drivingLicenceimageText.text = fileName
                drivingLicenceImage = base64Pdf
            }

            "MINORITY_CERTIFICATE" -> {
                binding.minorityimageText.text = fileName
                minorityImage = base64Pdf
            }

            "CATEGORY_CERTIFICATE" -> {
                binding.categoryCertimageText.text = fileName
                categoryCertiImage = base64Pdf
            }

            "PWD_CERTIFICATE" -> {
                binding.pwdImageText.text = fileName
                pwdImage = base64Pdf
            }

            "ANTOYADA_CERTIFICATE" -> {
                binding.antyodayamageText.text = fileName
                antoyadaImage = base64Pdf
            }

            "RSBY_CERTIFICATE" -> {
                binding.rsbyimageText.text = fileName
                rsbyImage = base64Pdf
            }

            "RESIDENCE_CERTIFICATE" -> {
                binding.residentalimageText.text = fileName
                residenceImage = base64Pdf
            }

            "PROFILE_PIC" -> {
                profilePicIdImage = base64Pdf
            }

            "NREGA_ID" -> {
                binding.nrehaJobimageText.text = fileName
                nregaImageJobCard = base64Pdf
            }
        }
    }

    private fun compressAndConvertImageToBase64(imageUri: Uri, maxSizeKB: Int = 200): String? {
        try {
            val context = requireContext()
            val contentResolver = context.contentResolver

            // Decode the image from URI
            val inputStream = contentResolver.openInputStream(imageUri)
            val bitmap = BitmapFactory.decodeStream(inputStream) ?: return null
            inputStream?.close()

            // Compress and convert to Base64
            return compressImageToBase64(bitmap, maxSizeKB)
        } catch (e: Exception) {
            e.printStackTrace()
            return null
        }
    }

    // Function to compress bitmap and convert to Base64
    private fun compressImageToBase64(bitmap: Bitmap, maxSizeKB: Int): String {
        var quality = 100 // Start with full quality
        val stream = ByteArrayOutputStream()

        do {
            stream.reset() // Clear the stream
            bitmap.compress(Bitmap.CompressFormat.JPEG, quality, stream) // Compress the bitmap
            quality -= 5 // Reduce quality by 5%
        } while (stream.size() / 1024 > maxSizeKB && quality > 10) // Stop when size is within limit

        return Base64.encodeToString(stream.toByteArray(), Base64.NO_WRAP)
    }

    // Convert PDF to Base64
    private fun convertPdfToBase64(pdfUri: Uri): String {
        val inputStream = requireContext().contentResolver.openInputStream(pdfUri)
        val byteArray = inputStream?.readBytes()
        return Base64.encodeToString(byteArray, Base64.NO_WRAP)
    }

    @SuppressLint("MissingInflatedId")
    private fun showMonthYearPicker(onDateSelected: (year: Int, month: Int) -> Unit) {
        val calendar = Calendar.getInstance()
        val currentMonth = calendar.get(Calendar.MONTH) + 1 // Months are 0-indexed
        val currentYear = calendar.get(Calendar.YEAR)

        val dialogView = layoutInflater.inflate(R.layout.month_year_picker, null)
        val monthPicker = dialogView.findViewById<NumberPicker>(R.id.monthPicker)
        val yearPicker = dialogView.findViewById<NumberPicker>(R.id.yearPicker)

        // Configure the MonthPicker
        monthPicker.minValue = 1
        monthPicker.maxValue = 12
        monthPicker.value = currentMonth
        monthPicker.displayedValues = arrayOf(
            "Jan", "Feb", "Mar", "Apr", "May", "Jun", "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"
        )

        // Configure the YearPicker
        val startYear = 1900
        yearPicker.minValue = startYear
        yearPicker.maxValue = currentYear
        yearPicker.value = currentYear
        yearPicker.wrapSelectorWheel = false

        // Show the AlertDialog
        AlertDialog.Builder(requireContext())
            .setTitle("Select Month and Year")
            .setView(dialogView)
            .setPositiveButton("OK") { _, _ ->
                val selectedMonth = monthPicker.value
                val selectedYear = yearPicker.value
                onDateSelected(selectedMonth, selectedYear)
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    private fun handleSearchQuery(query: String) {

        commonViewModel.getSeccListAPI(
            SeccReq(
                BuildConfig.VERSION_NAME,
                selectedbSeccVillageLgdCodeItem,
                query,
                userPreferences.getUseID(),
                AppUtil.getAndroidId(requireContext())
            ), AppUtil.getSavedTokenPreference(requireContext())
        )


    }

    private val selectedLanguageStates = mutableMapOf<String, MutableMap<String, Boolean>>()

    private fun showStyledLanguageSelectionDialog() {
        // Create a dialog
        val dialog = Dialog(requireContext())
        dialog.setContentView(R.layout.dialoge_language)

        // Get references to UI components
        val recyclerView = dialog.findViewById<RecyclerView>(R.id.recyclerViewLanguages)
        val btnSave = dialog.findViewById<Button>(R.id.btnSave)
        val btnCancel = dialog.findViewById<Button>(R.id.btnCancel)

        // Prepare the RecyclerView
        recyclerView.layoutManager = LinearLayoutManager(requireContext())

        val languages = listOf(
            Language("Gujarati"),
            Language("English"),
            Language("Assamese"),
            Language("Bengali"),
            Language("Hindi"),
            Language("Kannada"),
            Language("Kashmiri"),
            Language("Maithili"),
            Language("Malayalam"),
            Language("Marathi"),
            Language("Meitei"),
            Language("Odia"),
            Language("Punjabi"),
            Language("Sanskrit"),
            Language("Tamil"),
            Language("Telugu"),
            Language("Urdu")
        )

        // Create adapter with the language list and the map to store checkbox states
        val adapter = LanguageRead(languages, selectedLanguageStates)
        recyclerView.adapter = adapter

        // Handle Save button click
        btnSave.setOnClickListener {
            // Prepare the result as a string for display
            binding.tvLanguages.text = ""
            result.clear()
            for (language in languages) {
                // Get the checkbox states for each language
                val languageState = selectedLanguageStates[language.name] ?: mutableMapOf()
                if (languageState["canRead"] == true || languageState["canWrite"] == true || languageState["canSpeak"] == true) {
                    // Only append the properties that are true
                    val languageResult = StringBuilder("${language.name}: ")
                    if (languageState["canRead"] == true) languageResult.append("Read ")
                    if (languageState["canWrite"] == true) languageResult.append("Write ")
                    if (languageState["canSpeak"] == true) languageResult.append("Speak ")

                    // Trim trailing spaces and append to the result
                    result.append(languageResult.trim().toString()).append("\n")
                }
            }

            // Show the result in the TextView
            binding.tvLanguages.text = result

            // Display the selected values (example: Toast or Log)
            if (result.isNotEmpty()) {
                Toast.makeText(requireContext(), result.toString(), Toast.LENGTH_LONG).show()
            } else {
                Toast.makeText(requireContext(), "No languages selected", Toast.LENGTH_SHORT).show()
            }

            dialog.dismiss()
        }

        // Handle Cancel button click
        btnCancel.setOnClickListener {
            dialog.dismiss()
        }

        // Show the dialog
        dialog.window?.setBackgroundDrawableResource(android.R.color.transparent)
        dialog.show()
    }

    private fun showYesNoDialog(
        context: Context,
        title: String,
        message: String,
        onYesClicked: () -> Unit,
        onNoClicked: () -> Unit
    ) {
        // Create the AlertDialog.Builder
        val builder = AlertDialog.Builder(context)

        // Set the title and message
        builder.setTitle(title)
        builder.setMessage(message)

        // Set the positive button (Yes)
        builder.setPositiveButton("Yes") { dialog, _ ->
            onYesClicked() // Execute the Yes action
            dialog.dismiss()
        }

        // Set the negative button (No)
        builder.setNegativeButton("No") { dialog, _ ->
            onNoClicked() // Execute the No action
            dialog.dismiss()
        }

        // Optionally set the dialog to be cancelable (can be canceled by clicking outside)
        builder.setCancelable(true)

        // Create and show the dialog
        val dialog = builder.create()
        dialog.show()
    }

    object HashUtils {
        fun sha512(input: String): String {
            val bytes = MessageDigest.getInstance("SHA-512").digest(input.toByteArray())
            return bytes.joinToString("") { "%02x".format(it) }
        }
    }


    private fun collectCandidateDetailsResponse() {
        lifecycleScope.launch {
            try {
                collectLatestLifecycleFlow(commonViewModel.getCandidateDetailsAPI) {
                    when (it) {
                        is Resource.Loading -> showProgressBar()
                        is Resource.Error -> {
                            hideProgressBar()
                            it.error?.let { baseErrorResponse ->
                                showSnackBar(baseErrorResponse.message ?: "Unknown error occurred")
                            } ?: showSnackBar("Unknown error occurred")
                        }

                        is Resource.Success -> {
                            hideProgressBar()
                            try {
                                it.data?.let { getCandidateDetailsAPI ->
                                    if (getCandidateDetailsAPI.responseCode == 200) {
                                        // Extract details from the API response
                                        userCandidatePersonalDetailsList =
                                            getCandidateDetailsAPI.personalList
                                        userCandidateAddressDetailsList =
                                            getCandidateDetailsAPI.addressList
                                        userCandidateSeccDetailsList =
                                            getCandidateDetailsAPI.seccList
                                        userCandidateEducationalDetailsList =
                                            getCandidateDetailsAPI.educationalList
                                        userCandidateEmploymentDetailsList =
                                            getCandidateDetailsAPI.employementList
                                        userCandidateTrainingDetailsList =
                                            getCandidateDetailsAPI.trainingList
                                        userCandidateBankDetailsList =
                                            getCandidateDetailsAPI.bankList

                                        // SHG member data returned by Candidate Details API.
                                        userCandidateShgDetailsDetailsList =
                                            getCandidateDetailsAPI.shgMemberList

                                        Log.d(
                                            "SHG_EDIT",
                                            "Candidate SHG saved records = ${userCandidateShgDetailsDetailsList.size}"
                                        )

                                        // If user tapped Edit before Candidate Details finished loading,
                                        // resume the edit flow now that saved SHG data is available.
                                        if (isShgEditRequested) {
                                            isShgEditRequested = false
                                            startSavedShgEditFlow()
                                        }

                                        for (x in userCandidatePersonalDetailsList) {
                                            userCandidatePersonalDetailsList2 = x.personaldetails

                                            try {
                                                // Decode and display images
                                                categoryCertiImage = x.categoryCertPath
                                                if (categoryCertiImage == "") {

                                                    binding.categoryCertimageText.setText("")
                                                } else
                                                    binding.categoryCertimageText.setText("Category_CertiImage")




                                                minorityImage = x.minorityCertPath
                                                if (minorityImage == "") {

                                                    binding.minorityimageText.setText("")
                                                } else
                                                    binding.minorityimageText.setText("Minority_Image")

                                                pwdImage = x.disablityCertPath

                                                if (pwdImage == "") {

                                                    binding.pwdImageText.setText("")
                                                } else
                                                    binding.pwdImageText.setText("PWD_Image")

                                                drivingLicenceImage = x.dlImagePath
                                                if (drivingLicenceImage == "") {

                                                    binding.drivingLicenceimageText.setText("")
                                                } else
                                                    binding.drivingLicenceimageText.setText("DL_Image")

                                                nregaImageJobCard = x.naregaCardPath
                                                if (nregaImageJobCard == "") {

                                                    binding.tvNregaJob.setText("")
                                                } else
                                                    binding.nrehaJobimageText.setText("Nrega_Image_JobCard")

                                                rsbyImage = x.rsbyCardPath
                                                if (rsbyImage == "") {

                                                    binding.rsbyimageText.setText("")
                                                } else
                                                    binding.rsbyimageText.setText("rsby_Image")

                                                voterIdImage = x.VoterImagePath

                                                if (voterIdImage == "") {

                                                    binding.voterimageText.setText("")
                                                } else
                                                    binding.voterimageText.setText("voterId_Image")


                                                pipImage = x.pipCert

                                                if (pipImage == "") {

                                                    binding.pipimageText.setText("")
                                                } else
                                                    binding.pipimageText.setText("pip_Image")

                                                pmaygImage = x.pmaygAttachment

                                                if (pmaygImage == "") {

                                                    binding.pmaygimageText.setText("")
                                                } else
                                                    binding.pmaygimageText.setText("PMAYG_Image")



                                                antoyadaImage = x.rationCardPath
                                                if (antoyadaImage == "") {

                                                    binding.antyodayamageText.setText("")
                                                } else
                                                    binding.antyodayamageText.setText("antoyada_Image")


                                            } catch (e: Exception) {
                                                showSnackBar("Error decoding image: ${e.message}")
                                            }
                                        }


                                        for (x in userCandidatePersonalDetailsList) {
                                            userCandidatePersonalDetailsList2 = x.personaldetails

                                        }
                                        for (x in userCandidateAddressDetailsList) {

                                            userCandidateAddressDetailsList2 = x.addressDetails
                                            residenceImage = x.residenceCertPath

                                        }

                                    } else if (getCandidateDetailsAPI.responseCode == 401) {
                                        AppUtil.showSessionExpiredDialog(
                                            findNavController(),
                                            requireContext()
                                        )
                                    } else if (getCandidateDetailsAPI.responseCode == 301) {
                                        showSnackBar("Please Update from PlayStore")
                                    } else {
                                        showSnackBar("Something went wrong")
                                    }
                                } ?: showSnackBar("Internal Server Error")
                            } catch (e: Exception) {
                                showSnackBar("Error processing response: ${e.message}")
                            }
                        }
                    }
                }
            } catch (e: Exception) {
                hideProgressBar()
                showSnackBar("Unexpected error occurred: ${e.message}")
            }
        }
    }

    // Helper function to handle status UI
    private fun handleStatus(viewYes: View, viewNo: View, status: String) {
        if (status.contains("Yes", ignoreCase = true)) {
            viewYes.setBackgroundResource(R.drawable.card_background_selected)
            viewNo.setBackgroundResource(R.drawable.card_background)
        } else if (status.contains("No", ignoreCase = true)) {
            viewYes.setBackgroundResource(R.drawable.card_background)
            viewNo.setBackgroundResource(R.drawable.card_background_selected)
        }
    }

    private fun showEditEmailBottomSheet() {
        bottomSheetDialog = BottomSheetDialog(requireContext())
        val view = layoutInflater.inflate(R.layout.bottom_sheet_edit_email, null)
        bottomSheetDialog?.setContentView(view)

        val emailEditText = view.findViewById<EditText>(R.id.emailEditText)
        val tvTimer = view.findViewById<TextView>(R.id.tvTimer)
        val tvSendOtpAgain = view.findViewById<TextView>(R.id.tvSendOtpAgain)
        val saveButton = view.findViewById<ImageButton>(R.id.centerButton)
        val clOTP = view.findViewById<ConstraintLayout>(R.id.clOTP)
        val et1 = view.findViewById<EditText>(R.id.et1)
        val et2 = view.findViewById<EditText>(R.id.et2)
        val et3 = view.findViewById<EditText>(R.id.et3)
        val et4 = view.findViewById<EditText>(R.id.et4)

        saveButton.setOnClickListener {
            newEmail = emailEditText.text.toString().trim()
            if (Patterns.EMAIL_ADDRESS.matcher(newEmail).matches()) {

                commonViewModel.sendEmailOTP(
                    newEmail,
                    BuildConfig.VERSION_NAME, AppUtil.getAndroidId(requireContext())
                )

                tvSendOtpAgain.isEnabled = false
                tvSendOtpAgain.setTextColor(
                    ContextCompat.getColor(
                        requireContext(),
                        R.color.color_grey
                    )
                )
                clOTP.visible()
                saveButton.gone()
                countDownTimer?.let {
                    it.cancel()
                }

                countDownTimer = object : CountDownTimer(60000.toLong(), 1000) {
                    override fun onTick(millisUntilFinished: Long) {
                        val minutes: Long = TimeUnit.MILLISECONDS.toMinutes(millisUntilFinished)
                        val seconds: Long =
                            TimeUnit.MILLISECONDS.toSeconds(millisUntilFinished) - (minutes * 60)
                        var minutesInString = minutes.toString()
                        var secondsInString = seconds.toString()
                        if (minutes.toString().length == 1) {
                            minutesInString = "0$minutes"
                        } else if (minutes.toString().isEmpty()) {
                            minutesInString = "00"
                        }
                        if (seconds.toString().length == 1) {
                            secondsInString = "0$seconds"
                        } else if (seconds.toString().isEmpty()) {
                            secondsInString = "00"
                        }
                        ("$minutesInString:$secondsInString").also {
                            tvTimer.text = it
                        }
                    }

                    override fun onFinish() {
                        tvSendOtpAgain.setTextColor(
                            ContextCompat.getColor(
                                requireContext(),
                                R.color.color_dark_green
                            )
                        )
                        tvSendOtpAgain.isEnabled = true
                    }
                }.start()


                /* Toast.makeText(requireContext(), "Email updated to: $newEmail", Toast.LENGTH_SHORT).show()
                 bottomSheetDialog.dismiss()*/
            } else {
                emailEditText.error = "Enter a valid email"
            }
        }



        setupOtpEditTexts(et1, et2, et3, et4) { otp ->


            commonViewModel.getOtpValidateApi(
                ValidateOtpReq(
                    BuildConfig.VERSION_NAME,
                    newEmail,
                    "",
                    AppUtil.getAndroidId(requireContext()),
                    otp
                )
            )
            collectValidateOtpResponse()


        }

        tvSendOtpAgain.setOnClickListener {
            tvSendOtpAgain.isEnabled = false
            tvSendOtpAgain.setTextColor(
                ContextCompat.getColor(
                    requireContext(),
                    R.color.color_grey
                )
            )



            if (newEmail.isNotEmpty()) {

                commonViewModel.sendEmailOTP(
                    newEmail,
                    BuildConfig.VERSION_NAME, AppUtil.getAndroidId(requireContext())
                )

            } else toastShort("please Enter Email")





            countDownTimer?.let {
                it.cancel()
            }

            countDownTimer = object : CountDownTimer(60000.toLong(), 1000) {
                override fun onTick(millisUntilFinished: Long) {
                    val minutes: Long = TimeUnit.MILLISECONDS.toMinutes(millisUntilFinished)
                    val seconds: Long =
                        TimeUnit.MILLISECONDS.toSeconds(millisUntilFinished) - (minutes * 60)
                    var minutesInString = minutes.toString()
                    var secondsInString = seconds.toString()
                    if (minutes.toString().length == 1) {
                        minutesInString = "0$minutes"
                    } else if (minutes.toString().isEmpty()) {
                        minutesInString = "00"
                    }
                    if (seconds.toString().length == 1) {
                        secondsInString = "0$seconds"
                    } else if (seconds.toString().isEmpty()) {
                        secondsInString = "00"
                    }
                    ("$minutesInString:$secondsInString").also {
                        tvTimer.text = it
                    }
                }

                override fun onFinish() {
                    tvSendOtpAgain.setTextColor(
                        ContextCompat.getColor(
                            requireContext(),
                            R.color.color_dark_green
                        )
                    )
                    tvSendOtpAgain.isEnabled = true
                }
            }.start()

        }

        bottomSheetDialog?.show()
    }


    private fun collectSendEmailOTPResponse() {
        lifecycleScope.launch {
            collectLatestLifecycleFlow(commonViewModel.sendEmailOTP) {
                when (it) {
                    is Resource.Loading -> {}
                    is Resource.Error -> {
                        hideProgressBar()
                        it.error?.let { baseErrorResponse ->
                            showSnackBar(baseErrorResponse.message)
                        }
                    }

                    is Resource.Success -> {
                        hideProgressBar()
                        it.data?.let { sendMobileOTPResponse ->
                            if (sendMobileOTPResponse.responseCode == 200) {
                                toastShort(sendMobileOTPResponse.responseDesc)
                            } else if (sendMobileOTPResponse.responseCode == 201)
                                showSnackBar("Incorrect email Id")
                            else if (sendMobileOTPResponse.responseCode == 301)
                                showSnackBar("Kindly update from play store")

                        } ?: showSnackBar("Internal Sever Error")
                    }
                }
            }
        }
    }

    fun setupOtpEditTexts(
        vararg editTexts: EditText,
        onOtpComplete: (String) -> Unit
    ) {
        for (i in editTexts.indices) {
            val editText = editTexts[i]

            editText.addTextChangedListener(object : TextWatcher {
                override fun afterTextChanged(s: Editable?) {
                    if (s?.length == 1) {
                        if (i < editTexts.size - 1) {
                            editTexts[i + 1].requestFocus()
                        } else {
                            editText.clearFocus()
                        }
                    }

                    // Check if all fields are filled
                    val otp = editTexts.joinToString(separator = "") { it.text.toString() }
                    if (otp.length == editTexts.size) {
                        onOtpComplete(otp)
                    }
                }

                override fun beforeTextChanged(
                    s: CharSequence?,
                    start: Int,
                    count: Int,
                    after: Int
                ) {
                }

                override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            })

            editText.setOnKeyListener { _, keyCode, event ->
                if (keyCode == KeyEvent.KEYCODE_DEL && event.action == KeyEvent.ACTION_DOWN) {
                    if (editText.text.isEmpty() && i > 0) {
                        editTexts[i - 1].requestFocus()
                        // Optionally clear previous field:
                        // editTexts[i - 1].text = null
                        return@setOnKeyListener true
                    }
                }
                false
            }
        }
    }

    private fun collectValidateOtpResponse() {
        lifecycleScope.launch {
            collectLatestLifecycleFlow(commonViewModel.getOtpValidateApi) {
                when (it) {
                    is Resource.Loading -> showProgressBar()
                    is Resource.Error -> {
                        hideProgressBar()
                        it.error?.let { baseErrorResponse ->
                            toastShort(baseErrorResponse.message)
                        }
                    }

                    is Resource.Success -> {
                        hideProgressBar()
                        it.data?.let { getOtpValidateApi ->
                            if (getOtpValidateApi.responseCode == 200) {

                                commonViewModel.getUpdateEmailAPI(
                                    AppUtil.getSavedTokenPreference(
                                        requireContext()
                                    ),
                                    BuildConfig.VERSION_NAME,
                                    userPreferences.getUseID(),
                                    AppUtil.getAndroidId(requireContext()),
                                    newEmail
                                )

                            } else if (getOtpValidateApi.responseCode == 301) {
                                showSnackBar("Please Update from PlayStore")

                            } else if (getOtpValidateApi.responseCode == 207) {
                                toastShort(getOtpValidateApi.responseDesc)

                            } else if (getOtpValidateApi.responseCode == 210) {
                                toastShort(getOtpValidateApi.responseDesc)

                            } else {
                                showSnackBar("Something went wrong")
                            }
                        } ?: showSnackBar("Internal Server Error")
                    }
                }
            }
        }
    }

    private fun collectUpdateEmailResponse() {
        lifecycleScope.launch {
            collectLatestLifecycleFlow(commonViewModel.getUpdateEmailAPI) {
                when (it) {
                    is Resource.Loading -> showProgressBar()
                    is Resource.Error -> {
                        hideProgressBar()
                        it.error?.let { baseErrorResponse ->
                            toastShort(baseErrorResponse.message)
                            bottomSheetDialog?.dismiss()

                        }
                    }

                    is Resource.Success -> {
                        hideProgressBar()
                        it.data?.let { getOtpValidateApi ->
                            if (getOtpValidateApi.responseCode == 200) {


                                toastShort("Updated successfully")


                                toastShort(getOtpValidateApi.responseDesc)
                                bottomSheetDialog?.dismiss()


                            } else if (getOtpValidateApi.responseCode == 301) {
                                showSnackBar("Please Update from PlayStore")
                                bottomSheetDialog?.dismiss()

                            } else if (getOtpValidateApi.responseCode == 207) {
                                toastShort(getOtpValidateApi.responseDesc)
                                bottomSheetDialog?.dismiss()

                            } else if (getOtpValidateApi.responseCode == 210) {
                                toastShort(getOtpValidateApi.responseDesc)
                                bottomSheetDialog?.dismiss()

                            } else {
                                showSnackBar("Something went wrong")
                                bottomSheetDialog?.dismiss()

                            }
                        } ?: showSnackBar("Internal Server Error")
                    }
                }
            }
        }
    }

    @SuppressLint("SuspiciousIndentation")
    private fun collectUlbResponse() {
        lifecycleScope.launch {
            collectLatestLifecycleFlow(commonViewModel.getUlbAPI) {
                when (it) {
                    is Resource.Loading -> showProgressBar()
                    is Resource.Error -> {
                        hideProgressBar()
                        it.error?.let { baseErrorResponse ->
                            toastShort(baseErrorResponse.message)

                        }
                    }

                    is Resource.Success -> {
                        hideProgressBar()
                        it.data?.let { getUlbAPI ->
                            if (getUlbAPI.responseCode == 200) {


                                val ulbData = getUlbAPI.wrappedList

                                ulbName.clear()
                                ulbCode.clear()
                                ulbPreName.clear()
                                ulbPreCode.clear()

                                for (x in ulbData) {


                                    ulbCode.add(x.ulbCode)
                                    ulbName.add(x.ulbName)

                                    ulbPreCode.add(x.ulbCode)
                                    ulbPreName.add(x.ulbName)


                                    ulbAdapter.notifyDataSetChanged()
                                    ulbPreAdapter.notifyDataSetChanged()

                                }

                            } else if (getUlbAPI.responseCode == 301) {
                                showSnackBar("Please Update from PlayStore")
                                ulbName.clear()
                                ulbCode.clear()
                                ulbPreName.clear()
                                ulbPreCode.clear()
                            } else if (getUlbAPI.responseCode == 207) {
                                toastShort(getUlbAPI.responseMsg)
                                ulbName.clear()
                                ulbCode.clear()
                                ulbPreName.clear()
                                ulbPreCode.clear()
                            } else if (getUlbAPI.responseCode == 210) {
                                toastShort(getUlbAPI.responseMsg)
                                ulbName.clear()
                                ulbCode.clear()
                                ulbPreName.clear()
                                ulbPreCode.clear()
                            } else {
                                toastShort(getUlbAPI.responseMsg)
                                ulbName.clear()
                                ulbCode.clear()
                                ulbPreName.clear()
                                ulbPreCode.clear()

                            }
                        } ?: showSnackBar("Internal Server Error")
                    }
                }
            }
        }
    }

    private fun collectWardResponse() {
        lifecycleScope.launch {
            collectLatestLifecycleFlow(commonViewModel.getWardAPI) {
                when (it) {
                    is Resource.Loading -> showProgressBar()
                    is Resource.Error -> {
                        hideProgressBar()
                        it.error?.let { baseErrorResponse ->
                            toastShort(baseErrorResponse.message)

                        }
                    }

                    is Resource.Success -> {
                        hideProgressBar()
                        it.data?.let { getWardAPI ->
                            if (getWardAPI.responseCode == 200) {


                                val wardData = getWardAPI.wrappedList

                                wardName.clear()
                                wardCode.clear()
                                wardPreCode.clear()
                                wardPreName.clear()

                                for (x in wardData) {

                                    wardCode.add(x.wardCode)
                                    wardName.add(x.wardName)

                                    wardPreCode.add(x.wardCode)
                                    wardPreName.add(x.wardName)

                                    wardAdapter.notifyDataSetChanged()
                                    wardPreAdapter.notifyDataSetChanged()

                                }

                            } else if (getWardAPI.responseCode == 301) {
                                showSnackBar("Please Update from PlayStore")
                                wardName.clear()
                                wardCode.clear()
                                wardPreCode.clear()
                                wardPreName.clear()
                            } else if (getWardAPI.responseCode == 207) {
                                toastShort(getWardAPI.responseMsg)
                                wardName.clear()
                                wardCode.clear()
                                wardPreCode.clear()
                                wardPreName.clear()
                            } else if (getWardAPI.responseCode == 210) {
                                toastShort(getWardAPI.responseMsg)
                                wardName.clear()
                                wardCode.clear()
                                wardPreCode.clear()
                                wardPreName.clear()
                            } else {
                                toastShort(getWardAPI.responseMsg)


                            }
                        } ?: showSnackBar("Internal Server Error")
                    }
                }
            }
        }
    }


    private fun getMissingFields(fields: Map<String, String>): List<String> {
        return fields.filter { it.value.isBlank() }.map { it.key }
    }



    private fun collectAebasDetailsResponse() {
        lifecycleScope.launch {
            collectLatestLifecycleFlow(commonViewModel.getAebasDetails) {
                when (it) {
                    is Resource.Loading -> showProgressBar()
                    is Resource.Error -> {
                        hideProgressBar()
                        it.error?.let { baseErrorResponse ->
                            //showSnackBar(baseErrorResponse.message)
                        }
                    }

                    is Resource.Success -> {
                        hideProgressBar()
                        it.data?.let { getAebasDetails ->
                            if (getAebasDetails.responseCode == 200) {

                                aebasDetailsList = getAebasDetails.wrappedList
                                for (x in getAebasDetails.wrappedList) {

                                    binding.profileView.tvAttendanceId.text = x.attendanceId.toString()

                                }
                            }

                            else if (getAebasDetails.responseCode == 301) {
                                showSnackBar("Please Update from PlayStore")
                            }

                            else if (getAebasDetails.responseCode == 401) {
                                AppUtil.showSessionExpiredDialog(
                                    findNavController(),
                                    requireContext()
                                )

                            }
                        } ?: showSnackBar("Internal Server Error")
                    }
                }
            }
        }
    }

    private fun showAttendanceDetailsDialog() {
        if (aebasDetailsList.isEmpty()) {
            toastLong("No attendance details found")
            return
        }
        val details = aebasDetailsList[0]

        val spannable = SpannableStringBuilder()

        fun addRow(label: String, value: String?) {
            val start = spannable.length

            spannable.append(label)

            // Bold
            spannable.setSpan(
                StyleSpan(Typeface.BOLD),
                start,
                spannable.length,
                Spannable.SPAN_EXCLUSIVE_EXCLUSIVE
            )

            // Label size 18sp
            spannable.setSpan(
                AbsoluteSizeSpan(16, true),
                start,
                spannable.length,
                Spannable.SPAN_EXCLUSIVE_EXCLUSIVE
            )

            val valueStart = spannable.length
            spannable.append(" ${value ?: "-"}\n\n")

            // Value size 16sp
            spannable.setSpan(
                AbsoluteSizeSpan(14, true),
                valueStart,
                spannable.length,
                Spannable.SPAN_EXCLUSIVE_EXCLUSIVE
            )
        }
        addRow("Employee Status :", details.empStatus)
        addRow("Employee Location :", details.empLocation)
        addRow("Registration Date :", details.regDate)
        addRow("Attendance ID :", details.attendanceId.toString())
        addRow("Previous Employee Code :", details.previousEmpCode)

        val trimmed = spannable.trimEnd()

        val titleView = TextView(requireContext()).apply {
            text = "Attendance Details :"
            textSize = 22f   // Title size
            setTypeface(typeface, Typeface.BOLD)
            setPadding(50, 40, 50, 20)
        }


        val dialog = MaterialAlertDialogBuilder(
            requireContext(),
            R.style.RoundedDialog
        )
            .setCustomTitle(titleView)
            .setMessage(trimmed)
            .setPositiveButton("OK", null)
            .create()

        dialog.show()
        dialog.window?.setBackgroundDrawableResource(R.drawable.dialog_bg)
    }


    private fun isValidJobCard(jobCard: String): Boolean {
        val regex = Regex("^[A-Z]{2}(?:-\\d+)+/\\d+$")
        return regex.matches(jobCard)
    }




    private fun saveConsentResult(result: ConsentResult,acNo : String) {

        val accountMatch = result.accountMatch?.toString().orEmpty()
        val consentStatus = result.status?.toString().orEmpty()
        val accountVerified = result.isVerified.toString()
        val aggregator = result.aggregatorName?.toString().orEmpty()




        val encryptedAcc =   AESCryptography.encryptIntoBase64String(acNo, AppConstant.Constants.ENCRYPT_KEY, AppConstant.Constants.ENCRYPT_IV_KEY)



        commonViewModel.insertBankAcConsent(
            InsertAccountConsentRequest(
                BuildConfig.VERSION_NAME,
                userPreferences.getUseID(),
                encryptedAcc,
                result.consentId.orEmpty(),
                consentStatus,
                accountMatch,
                accountVerified,
                aggregator
            ),
            AppUtil.getSavedTokenPreference(requireContext())
        )
    }


    private fun showCameraPermissionDeniedDialog() {
        val shouldShowRationale =
            shouldShowRequestPermissionRationale(
                Manifest.permission.CAMERA
            )

        AlertDialog.Builder(requireContext())
            .setTitle("Camera Permission Required")
            .setMessage(
                "Camera permission is required to capture the document. Please allow camera access."
            )
            .setPositiveButton(
                if (shouldShowRationale) "Allow Camera" else "Open Settings"
            ) { _, _ ->
                if (shouldShowRationale) {
                    requestCameraPermission.launch(
                        Manifest.permission.CAMERA
                    )
                } else {
                    val intent = Intent(
                        Settings.ACTION_APPLICATION_DETAILS_SETTINGS,
                        Uri.fromParts(
                            "package",
                            requireContext().packageName,
                            null
                        )
                    )
                    startActivity(intent)
                }
            }
            .setNegativeButton("Cancel", null)
            .show()
    }




    // SHG EDIT: restore saved values in the same API order as manual selection.
    // Existing manual selection listeners and API collectors are retained.
    private fun startSavedShgEditFlow() {
        // Candidate Details API may still be in progress when Edit is tapped.
        // Request it again and continue automatically from its collector.
        if (userCandidateShgDetailsDetailsList.isEmpty()) {
            isShgEditRequested = true
            isShgEditFlow = true
            Log.d("SHG_EDIT", "Saved SHG data empty. Calling Candidate Details API again")
            commonViewModel.getCandidateDetailsAPI(
                CandidateReq(
                    BuildConfig.VERSION_NAME,
                    userPreferences.getUseID()
                ),
                AppUtil.getSavedTokenPreference(requireContext())
            )
            return
        }

        val saved = userCandidateShgDetailsDetailsList.firstOrNull()
        if (saved == null) {
            isShgEditFlow = false
            showSnackBar("Saved SHG member details not available")
            return
        }
        savedShgMember = saved
        savedShgStateCode = saved.memberStateCode?.toString().orEmpty().trim()
        savedShgDistrictCode = saved.memberDistrictCode?.toString().orEmpty().trim()
        savedShgBlockCode = saved.memberBlockCode?.toString().orEmpty().trim()
        savedShgGpCode = saved.memberPanchayatCode?.toString().orEmpty().trim()
        savedShgVillageCode = saved.memberVillageCode?.toString().orEmpty().trim()
        savedShgStateName = saved.memberStateName?.toString().orEmpty().trim()
        savedShgDistrictName = saved.memberDistrictName?.toString().orEmpty().trim()
        savedShgBlockName = saved.memberBlockName?.toString().orEmpty().trim()
        savedShgGpName = saved.memberGramPanchayatName?.toString().orEmpty().trim()
        savedShgName = saved.shgName?.toString().orEmpty().trim()
        savedShgMemberName = saved.memberName?.toString().orEmpty().trim()
        savedShgCode = saved.shgCode?.toString().orEmpty().trim()
        savedShgMemberId = saved.memberId?.toString().orEmpty().trim()
        isShgEditFlow = true

        Log.d(
            "SHG_EDIT",
            "Starting cascade: state=$savedShgStateCode, district=$savedShgDistrictCode, " +
                    "block=$savedShgBlockCode, gp=$savedShgGpCode, shg=$savedShgCode, member=$savedShgMemberId"
        )

        // State list is the first dependency. The remaining APIs are called
        // automatically from their respective response collectors.
        if (shgMobStateList.isNotEmpty()) {
            restoreSavedShgState()
        } else {
            Log.d("SHG_EDIT", "Calling State List API")
            commonViewModel.getStateListApi()
        }
    }

    private fun savedIndex(codes: List<String>, code: String, names: List<String>, name: String): Int {
        val byCode = if (code.isBlank()) -1 else codes.indexOfFirst { it.trim() == code }
        return if (byCode >= 0) byCode else if (name.isNotBlank())
            names.indexOfFirst { it.trim().equals(name, ignoreCase = true) } else -1
    }

    private fun stopSavedShgEdit(step: String) {
        isShgEditFlow = false
        Log.w("SHG_EDIT", "Saved $step not found in API response")
        showSnackBar("Saved $step not found. Please select manually")
    }

    private fun restoreSavedShgState() {
        val i = savedIndex(shgMobStateCodeList, savedShgStateCode, shgMobStateList, savedShgStateName)
        if (i < 0) return stopSavedShgEdit("State")
        selectedShgMobStateName = shgMobStateList[i]
        selectedShgMobStateCode = shgMobStateCodeList[i]
        selectedShgMobStateLgdCode = shgMobStateLgdCodeList[i]
        selectedStateShortNameItem = stateShortNameList.getOrElse(i) { savedShgMember?.stateShortName.orEmpty() }
        binding.shgMobView.spinnerShgMobState.setText(selectedShgMobStateName, false)
        Log.d("SHG_EDIT", "Calling District API with stateCode=$selectedShgMobStateCode")
        commonViewModel.getDistrictListApi(
            selectedShgMobStateCode,
            AppUtil.getSavedTokenPreference(requireContext()),
            userPreferences.getUseID()
        )
    }

    private fun restoreSavedShgDistrict() {
        val i = savedIndex(shgMobDistrictCodeList, savedShgDistrictCode, shgMobDistrictList, savedShgDistrictName)
        if (i < 0) return stopSavedShgEdit("District")
        selectedShgMobDistrictName = shgMobDistrictList[i]
        selectedShgMobDistrictCode = shgMobDistrictCodeList[i]
        selectedShgMobDistrictLgdCode = shgMobDistrictLgdCodeList[i]
        binding.shgMobView.spinnerShgMobDistrict.setText(selectedShgMobDistrictName, false)
        Log.d("SHG_EDIT", "Calling Block API with districtCode=$selectedShgMobDistrictCode")
        commonViewModel.getBlockListApi(
            selectedShgMobDistrictCode,
            AppUtil.getSavedTokenPreference(requireContext()),
            userPreferences.getUseID()
        )
    }

    private fun restoreSavedShgBlock() {
        val i = savedIndex(shgMobBlockCodeList, savedShgBlockCode, shgMobBlockList, savedShgBlockName)
        if (i < 0) return stopSavedShgEdit("Block")
        selectedShgMobBlockName = shgMobBlockList[i]
        selectedShgMobBlockCode = shgMobBlockCodeList[i]
        selectedShgMobBlockLgdCode = shgMobBlockLgdCodeList[i]
        binding.shgMobView.spinnerShgMobBlock.setText(selectedShgMobBlockName, false)
        Log.d("SHG_EDIT", "Calling GP API with blockCode=$selectedShgMobBlockCode")
        commonViewModel.getGpListApi(
            selectedShgMobBlockCode,
            AppUtil.getSavedTokenPreference(requireContext()),
            userPreferences.getUseID()
        )
    }

    private fun restoreSavedShgGp() {
        val i = savedIndex(shgMobGpCodeList, savedShgGpCode, shgMobGpList, savedShgGpName)
        if (i < 0) return stopSavedShgEdit("Gram Panchayat")
        selectedShgMobGpName = shgMobGpList[i]
        selectedShgMobGpCode = shgMobGpCodeList[i]
        selectedShgMobGpLgdCode = shgMobGpLgdCodeList[i]
        binding.shgMobView.spinnerShgMobGp.setText(selectedShgMobGpName, false)
        Log.d(
            "SHG_EDIT",
            "Calling SHG API with stateShortName=${selectedStateShortNameItem.lowercase()}, " +
                    "blockLGD=$selectedShgMobBlockLgdCode, gpLGD=$selectedShgMobGpLgdCode"
        )
        commonViewModel.getShgByBlock(
            header = AppUtil.getSavedTokenPreference(requireContext()),
            getShgReq = getShgReq(BuildConfig.VERSION_NAME,
                selectedStateShortNameItem.trim().lowercase(),
                selectedShgMobBlockLgdCode, selectedShgMobGpLgdCode)
        )
    }

    private fun restoreSavedShg() {
        val i = shgMobShgItems.indexOfFirst {
            (savedShgCode.isNotBlank() && it.code.orEmpty().trim() == savedShgCode) ||
                    (savedShgCode.isBlank() && it.name.orEmpty().trim().equals(savedShgName, true))
        }
        if (i < 0) return stopSavedShgEdit("SHG")
        val shg = shgMobShgItems[i]
        selectedShgMobShgCode = shg.code.orEmpty().trim()
        selectedShgCode = selectedShgMobShgCode
        selectedShgMobShgName = shg.name.orEmpty().trim()
        selectedShgNameLocal = shg.shgNameLocal.orEmpty()
        binding.shgMobView.spinnerShg.setText(selectedShgMobShgName, false)
        commonViewModel.getShgDetails(
            header = AppUtil.getSavedTokenPreference(requireContext()),
            getShgDetailsReq = getShgDetailsReq(BuildConfig.VERSION_NAME,
                selectedStateShortNameItem.trim().lowercase(), selectedShgMobShgCode)
        )
    }

    private fun restoreSavedShgMember() {
        val i = shgMobMemberItems.indexOfFirst {
            (savedShgMemberId.isNotBlank() && it.member_id?.toString() == savedShgMemberId) ||
                    (savedShgMemberId.isBlank() && it.member_name.orEmpty().trim().equals(savedShgMemberName, true))
        }
        if (i < 0) return stopSavedShgEdit("SHG Member")
        val member = shgMobMemberItems[i]
        selectedShgMember = member
        selectedShgMobMemberId = member.member_id ?: 0L
        selectedShgMobMemberName = member.member_name.orEmpty().trim()
        binding.shgMobView.spinnerShgMember.setText(selectedShgMobMemberName, false)
        binding.shgMobView.btnShgMobSubmit.isEnabled = selectedShgMobMemberId > 0L
        isShgEditFlow = false
    }

    private fun setupShgMobDropdowns() {

        shgMobStateAdapter = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_dropdown_item_1line,
            shgMobStateList
        )
        binding.shgMobView.spinnerShgMobState.setAdapter(shgMobStateAdapter)

        shgMobDistrictAdapter = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_dropdown_item_1line,
            shgMobDistrictList
        )
        binding.shgMobView.spinnerShgMobDistrict.setAdapter(shgMobDistrictAdapter)

        shgMobBlockAdapter = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_dropdown_item_1line,
            shgMobBlockList
        )
        binding.shgMobView.spinnerShgMobBlock.setAdapter(shgMobBlockAdapter)

        shgMobGpAdapter = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_dropdown_item_1line,
            shgMobGpList
        )
        binding.shgMobView.spinnerShgMobGp.setAdapter(shgMobGpAdapter)

        // SHG and SHG Member API will be connected in Step 2.
        binding.shgMobView.spinnerShg.setText("", false)
        binding.shgMobView.spinnerShgMember.setText("", false)


        shgMobShgAdapter = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_dropdown_item_1line,
            shgMobShgNames
        )
        binding.shgMobView.spinnerShg.setAdapter(shgMobShgAdapter)

        shgMobMemberAdapter = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_dropdown_item_1line,
            shgMobMemberNames
        )
        binding.shgMobView.spinnerShgMember.setAdapter(shgMobMemberAdapter)

        binding.shgMobView.spinnerShg.setText("", false)
        binding.shgMobView.spinnerShgMember.setText("", false)

        binding.shgMobView.spinnerShg.isEnabled = false
        binding.shgMobView.spinnerShgMember.isEnabled = false
        binding.shgMobView.btnShgMobSubmit.isEnabled = false
    }
    private fun clearShgAndMemberSelection() {
        // Reset selected SHG values
        selectedShgMobShgCode = ""
        selectedShgMobShgName = ""
        selectedShgCode = ""
        selectedShgNameLocal = ""
        selectedShgId = 0L
        selectedNicShgCode = ""

        // Reset selected member values
        selectedShgMobMemberId = 0L
        selectedShgMobMemberName = ""
        selectedShgMember = null

        // Clear SHG list and visible value
        shgMobShgItems.clear()
        shgMobShgNames.clear()
        shgMobShgAdapter.notifyDataSetChanged()
        binding.shgMobView.spinnerShg.setText("", false)
        binding.shgMobView.spinnerShg.isEnabled = false

        // Clear member list and visible value
        shgMobMemberItems.clear()
        shgMobMemberNames.clear()
        shgMobMemberAdapter.notifyDataSetChanged()
        binding.shgMobView.spinnerShgMember.setText("", false)
        binding.shgMobView.spinnerShgMember.isEnabled = false

        // User must select a new member before submitting
        binding.shgMobView.btnShgMobSubmit.isEnabled = false

        Log.d("SHG_MOBILIZED", "SHG and Member dropdowns cleared after location change")
    }

    private fun setupShgMobDropdownListeners() {

        // =====================================
        // STATE SELECTION
        // =====================================

        binding.shgMobView.spinnerShgMobState.setOnItemClickListener { parent, _, position, _ ->
            isShgEditFlow = false

            if (position !in shgMobStateList.indices) return@setOnItemClickListener

            // Any location change invalidates the previous SHG/member selection.
            clearShgAndMemberSelection()

            selectedShgMobStateName = parent.getItemAtPosition(position).toString()
            selectedShgMobStateCode = shgMobStateCodeList[position]
            selectedShgMobStateLgdCode = shgMobStateLgdCodeList[position]
            selectedStateShortNameItem = stateShortNameList[position]

            // Clear dependent selections
            selectedShgMobDistrictName = ""
            selectedShgMobDistrictCode = ""
            selectedShgMobDistrictLgdCode = ""

            selectedShgMobBlockName = ""
            selectedShgMobBlockCode = ""
            selectedShgMobBlockLgdCode = ""

            selectedShgMobGpName = ""
            selectedShgMobGpCode = ""
            selectedShgMobGpLgdCode = ""

            binding.shgMobView.spinnerShgMobDistrict.setText("", false)
            binding.shgMobView.spinnerShgMobBlock.setText("", false)
            binding.shgMobView.spinnerShgMobGp.setText("", false)

            shgMobDistrictList.clear()
            shgMobDistrictCodeList.clear()
            shgMobDistrictLgdCodeList.clear()
            shgMobDistrictAdapter.notifyDataSetChanged()

            shgMobBlockList.clear()
            shgMobBlockCodeList.clear()
            shgMobBlockLgdCodeList.clear()
            shgMobBlockAdapter.notifyDataSetChanged()

            shgMobGpList.clear()
            shgMobGpCodeList.clear()
            shgMobGpLgdCodeList.clear()
            shgMobGpAdapter.notifyDataSetChanged()

            // Existing District API
            commonViewModel.getDistrictListApi(
                selectedShgMobStateCode,
                AppUtil.getSavedTokenPreference(requireContext()),
                userPreferences.getUseID()
            )

            Log.d(
                "SHG_MOBILIZED",
                "State: $selectedShgMobStateName | Code: $selectedShgMobStateCode | LGD: $selectedShgMobStateLgdCode"
            )
        }


        // =====================================
        // DISTRICT SELECTION
        // =====================================

        binding.shgMobView.spinnerShgMobDistrict.setOnItemClickListener { parent, _, position, _ ->
            isShgEditFlow = false

            if (position !in shgMobDistrictList.indices) return@setOnItemClickListener

            // Any location change invalidates the previous SHG/member selection.
            clearShgAndMemberSelection()

            selectedShgMobDistrictName = parent.getItemAtPosition(position).toString()
            selectedShgMobDistrictCode = shgMobDistrictCodeList[position]
            selectedShgMobDistrictLgdCode = shgMobDistrictLgdCodeList[position]

            // Clear dependent selections
            selectedShgMobBlockName = ""
            selectedShgMobBlockCode = ""
            selectedShgMobBlockLgdCode = ""

            selectedShgMobGpName = ""
            selectedShgMobGpCode = ""
            selectedShgMobGpLgdCode = ""

            binding.shgMobView.spinnerShgMobBlock.setText("", false)
            binding.shgMobView.spinnerShgMobGp.setText("", false)

            shgMobBlockList.clear()
            shgMobBlockCodeList.clear()
            shgMobBlockLgdCodeList.clear()
            shgMobBlockAdapter.notifyDataSetChanged()

            shgMobGpList.clear()
            shgMobGpCodeList.clear()
            shgMobGpLgdCodeList.clear()
            shgMobGpAdapter.notifyDataSetChanged()

            // Existing Block API
            commonViewModel.getBlockListApi(
                selectedShgMobDistrictCode,
                AppUtil.getSavedTokenPreference(requireContext()),
                userPreferences.getUseID()
            )

            Log.d(
                "SHG_MOBILIZED",
                "District: $selectedShgMobDistrictName | Code: $selectedShgMobDistrictCode | LGD: $selectedShgMobDistrictLgdCode"
            )
        }


        // =====================================
        // BLOCK SELECTION
        // =====================================

        binding.shgMobView.spinnerShgMobBlock.setOnItemClickListener { parent, _, position, _ ->
            isShgEditFlow = false

            if (position !in shgMobBlockList.indices) return@setOnItemClickListener

            // Any location change invalidates the previous SHG/member selection.
            clearShgAndMemberSelection()

            selectedShgMobBlockName = parent.getItemAtPosition(position).toString()
            selectedShgMobBlockCode = shgMobBlockCodeList[position]
            selectedShgMobBlockLgdCode = shgMobBlockLgdCodeList[position]

            // Clear dependent GP
            selectedShgMobGpName = ""
            selectedShgMobGpCode = ""
            selectedShgMobGpLgdCode = ""

            binding.shgMobView.spinnerShgMobGp.setText("", false)

            shgMobGpList.clear()
            shgMobGpCodeList.clear()
            shgMobGpLgdCodeList.clear()
            shgMobGpAdapter.notifyDataSetChanged()

            // Existing GP API
            commonViewModel.getGpListApi(
                selectedShgMobBlockCode,
                AppUtil.getSavedTokenPreference(requireContext()),
                userPreferences.getUseID()
            )

            Log.d(
                "SHG_MOBILIZED",
                "Block: $selectedShgMobBlockName | Code: $selectedShgMobBlockCode | LGD: $selectedShgMobBlockLgdCode"
            )
        }

        // GRAM PANCHAYAT SELECTION
        binding.shgMobView.spinnerShgMobGp.setOnItemClickListener { parent, _, position, _ ->
            isShgEditFlow = false

            if (position !in shgMobGpList.indices) {
                return@setOnItemClickListener
            }

            // Any location change invalidates the previous SHG/member selection.
            clearShgAndMemberSelection()

            selectedShgMobGpName = parent.getItemAtPosition(position).toString()
            selectedShgMobGpCode = shgMobGpCodeList[position]
            selectedShgMobGpLgdCode = shgMobGpLgdCodeList[position]

            // Reset selected SHG and member data
            selectedShgMobShgCode = ""
            selectedShgMobShgName = ""
            selectedShgCode = ""

            selectedShgId = 0L
            selectedShgNameLocal = ""
            selectedNicShgCode = ""

            selectedShgMobMemberId = 0L
            selectedShgMobMemberName = ""
            selectedShgMember = null

            // Clear SHG dropdown
            shgMobShgItems.clear()
            shgMobShgNames.clear()
            shgMobShgAdapter.notifyDataSetChanged()

            binding.shgMobView.spinnerShg.setText("", false)
            binding.shgMobView.spinnerShg.isEnabled = false

            // Clear member dropdown
            shgMobMemberItems.clear()
            shgMobMemberNames.clear()
            shgMobMemberAdapter.notifyDataSetChanged()

            binding.shgMobView.spinnerShgMember.setText("", false)
            binding.shgMobView.spinnerShgMember.isEnabled = false

            binding.shgMobView.btnShgMobSubmit.isEnabled = false

            if (
                selectedStateShortNameItem.isNotBlank() &&
                selectedShgMobBlockLgdCode.isNotBlank() &&
                selectedShgMobGpLgdCode.isNotBlank()
            ) {

                commonViewModel.getShgByBlock(
                    header = AppUtil.getSavedTokenPreference(requireContext()),
                    getShgReq = getShgReq(
                        appVersion = BuildConfig.VERSION_NAME,
                        stateShortName = selectedStateShortNameItem.trim().lowercase(),
                        blockCode = selectedShgMobBlockLgdCode,
                        gpCode = selectedShgMobGpLgdCode
                    )
                )

            } else {
                showSnackBar("Please select valid State, Block and Gram Panchayat")
            }

            Log.d(
                "SHG_MOBILIZED",
                "State=${selectedStateShortNameItem}, " +
                        "Block=${selectedShgMobBlockLgdCode}, " +
                        "GP=${selectedShgMobGpLgdCode}"
            )
        }
    }


    // ============================================
// COLLECT SHG LIST RESPONSE
// ============================================

    private fun collectShgByBlockResponse() {

        viewLifecycleOwner.lifecycleScope.launch {

            commonViewModel.shgByBlock.collectLatest { result ->

                when (result) {

                    is Resource.Loading -> {

                        showProgressBar()

                        binding.shgMobView.spinnerShg.isEnabled = false
                    }

                    is Resource.Error -> {

                        hideProgressBar()

                        shgMobShgItems.clear()
                        shgMobShgNames.clear()

                        shgMobShgAdapter.notifyDataSetChanged()

                        binding.shgMobView.spinnerShg.setText("", false)
                        binding.shgMobView.spinnerShg.isEnabled = false

                        Log.e(
                            "SHG_DEBUG",
                            "SHG List Error: ${result.error?.message}"
                        )

                        showSnackBar(
                            result.error?.message ?: "Unable to load SHG list"
                        )
                    }

                    is Resource.Success -> {

                        hideProgressBar()

                        val response = result.data

                        shgMobShgItems.clear()
                        shgMobShgNames.clear()

                        if (response?.responseCode == 200) {

                            val shgList = response.wrappedList.orEmpty()

                            shgMobShgItems.addAll(shgList)

                            shgMobShgNames.addAll(
                                shgList.mapNotNull { shg ->
                                    shg.name
                                        ?.trim()
                                        ?.takeIf { it.isNotEmpty() }
                                }
                            )

                            shgMobShgAdapter.notifyDataSetChanged()
                            Log.d("SHG_EDIT", "SHG API success. SHG count=${shgMobShgItems.size}")
                            if (isShgEditFlow) restoreSavedShg()

                            binding.shgMobView.spinnerShg.isEnabled =
                                shgMobShgNames.isNotEmpty()

                            Log.d(
                                "SHG_DEBUG",
                                "SHG Count=${shgMobShgItems.size}, Names=$shgMobShgNames"
                            )

                            if (shgMobShgNames.isEmpty()) {
                                showSnackBar("No SHG found for selected GP")
                            }

                        } else {

                            shgMobShgAdapter.notifyDataSetChanged()

                            binding.shgMobView.spinnerShg.isEnabled = false

                            showSnackBar(
                                response?.responseDesc ?: "SHG list not available"
                            )
                        }
                    }
                }
            }
        }
    }


    // ============================================
// SHG AND MEMBER DROPDOWN LISTENERS
// ============================================

    private fun setupShgMobListeners() {

        // ========================================
        // SHG SELECTED
        // ========================================

        binding.shgMobView.spinnerShg.setOnItemClickListener { _, _, position, _ ->
            isShgEditFlow = false

            if (position !in shgMobShgItems.indices) {
                return@setOnItemClickListener
            }

            val selectedShg = shgMobShgItems[position]

            selectedShgMobShgCode = selectedShg.code.orEmpty().trim()
            selectedShgMobShgName = selectedShg.name.orEmpty().trim()
            selectedShgCode = selectedShgMobShgCode

            selectedShgNameLocal = selectedShg.shgNameLocal.orEmpty()

            // Reset previous SHG details
            selectedShgId = 0L
            selectedNicShgCode = ""

            // Reset member selection
            selectedShgMobMemberId = 0L
            selectedShgMobMemberName = ""
            selectedShgMember = null

            // Clear previous member list
            shgMobMemberItems.clear()
            shgMobMemberNames.clear()

            shgMobMemberAdapter.notifyDataSetChanged()

            binding.shgMobView.spinnerShgMember.setText("", false)
            binding.shgMobView.spinnerShgMember.isEnabled = false
            binding.shgMobView.btnShgMobSubmit.isEnabled = false

            Log.d(
                "SHG_DEBUG",
                "Selected SHG: $selectedShgMobShgName, Code: $selectedShgMobShgCode"
            )

            if (selectedShgMobShgCode.isNotBlank()) {

                commonViewModel.getShgDetails(
                    header = AppUtil.getSavedTokenPreference(requireContext()),
                    getShgDetailsReq = getShgDetailsReq(
                        appVersion = BuildConfig.VERSION_NAME,
                        stateShortName = selectedStateShortNameItem.trim().lowercase(),
                        shgCode = selectedShgMobShgCode
                    )
                )

            } else {
                showSnackBar("Invalid SHG selected")
            }
        }


        // ========================================
        // SHG MEMBER SELECTED
        // ========================================

        binding.shgMobView.spinnerShgMember.setOnItemClickListener { _, _, position, _ ->
            isShgEditFlow = false

            if (position !in shgMobMemberItems.indices) {
                return@setOnItemClickListener
            }

            val member = shgMobMemberItems[position]

            val memberId = member.member_id
            val memberName = member.member_name.orEmpty().trim()

            if (memberId == null || memberId <= 0L || memberName.isBlank()) {

                selectedShgMobMemberId = 0L
                selectedShgMobMemberName = ""
                selectedShgMember = null

                binding.shgMobView.btnShgMobSubmit.isEnabled = false

                showSnackBar("Invalid SHG member selected")
                return@setOnItemClickListener
            }

            // Store complete member object for submit API
            selectedShgMember = member

            selectedShgMobMemberId = memberId
            selectedShgMobMemberName = memberName

            binding.shgMobView.btnShgMobSubmit.isEnabled = true

            Log.d(
                "SHG_MOBILIZED",
                "Selected Member: $memberName, ID: $memberId"
            )
        }


        // ========================================
        // SUBMIT
        // ========================================

        binding.shgMobView.btnShgMobSubmit.setOnClickListener {
            submitMobilizedByShgMember()
        }
    }
    // ============================================
// COLLECT SHG DETAILS / MEMBER LIST RESPONSE
// ============================================

    private fun collectShgDetailsResponse() {

        viewLifecycleOwner.lifecycleScope.launch {

            commonViewModel.shgDetails.collectLatest { result ->

                when (result) {

                    is Resource.Loading -> {

                        showProgressBar()

                        binding.shgMobView.spinnerShgMember.isEnabled = false
                        binding.shgMobView.btnShgMobSubmit.isEnabled = false
                    }

                    is Resource.Error -> {

                        hideProgressBar()

                        shgMobMemberItems.clear()
                        shgMobMemberNames.clear()

                        shgMobMemberAdapter.notifyDataSetChanged()

                        binding.shgMobView.spinnerShgMember.setText("", false)
                        binding.shgMobView.spinnerShgMember.isEnabled = false
                        binding.shgMobView.btnShgMobSubmit.isEnabled = false

                        Log.e(
                            "SHG_DEBUG",
                            "SHG Details Error: ${result.error?.message}"
                        )

                        showSnackBar(
                            result.error?.message ?: "Unable to load SHG members"
                        )
                    }

                    is Resource.Success -> {

                        hideProgressBar()

                        val response = result.data

                        shgMobMemberItems.clear()
                        shgMobMemberNames.clear()

                        if (response?.responseCode == 200) {

                            val shgDetails = response.wrappedList.orEmpty()
                                .firstOrNull()

                            if (shgDetails != null) {

                                // Store SHG details for submit request
                                selectedShgId = shgDetails.id ?: 0L
                                selectedShgMobShgName =
                                    shgDetails.shg_name ?: selectedShgMobShgName

                                selectedShgNameLocal =
                                    shgDetails.shg_name_local ?: selectedShgNameLocal

                                selectedNicShgCode =
                                    shgDetails.nic_shg_code.orEmpty()

                                // Extract all members
                                val members = shgDetails.shg_members.orEmpty()

                                shgMobMemberItems.addAll(members)

                                shgMobMemberNames.addAll(
                                    members.mapNotNull { member ->
                                        member.member_name
                                            ?.trim()
                                            ?.takeIf { it.isNotEmpty() }
                                    }
                                )

                                shgMobMemberAdapter.notifyDataSetChanged()

                                binding.shgMobView.spinnerShgMember.isEnabled =
                                    shgMobMemberNames.isNotEmpty()

                                binding.shgMobView.btnShgMobSubmit.isEnabled = false

                                // Restore after defaults so saved member selection can enable Submit.
                                Log.d("SHG_EDIT", "SHG Details API success. Member count=${shgMobMemberItems.size}")
                                if (isShgEditFlow) restoreSavedShgMember()

                                Log.d(
                                    "SHG_DEBUG",
                                    """
                                SHG ID: $selectedShgId
                                SHG Name: $selectedShgMobShgName
                                SHG Local Name: $selectedShgNameLocal
                                NIC SHG Code: $selectedNicShgCode
                                Member Count: ${members.size}
                                Member Names: $shgMobMemberNames
                                """.trimIndent()
                                )

                                if (shgMobMemberNames.isEmpty()) {
                                    showSnackBar("No members found in selected SHG")
                                }

                            } else {

                                binding.shgMobView.spinnerShgMember.isEnabled = false

                                showSnackBar("SHG details not found")
                            }

                        } else {

                            binding.shgMobView.spinnerShgMember.isEnabled = false

                            showSnackBar(
                                response?.responseDesc ?: "SHG details not available"
                            )
                        }
                    }
                }
            }
        }
    }

    // ============================================
// SUBMIT MOBILIZED BY SHG MEMBER
// ============================================

    private fun submitMobilizedByShgMember() {

        // Validate State
        if (selectedShgMobStateCode.isBlank()) {
            binding.shgMobView.spinnerShgMobState.error = "Please select State"
            return
        }

        // Validate District
        if (selectedShgMobDistrictCode.isBlank()) {
            binding.shgMobView.spinnerShgMobDistrict.error = "Please select District"
            return
        }

        // Validate Block
        if (selectedShgMobBlockCode.isBlank()) {
            binding.shgMobView.spinnerShgMobBlock.error = "Please select Block"
            return
        }

        // Validate GP
        if (selectedShgMobGpCode.isBlank()) {
            binding.shgMobView.spinnerShgMobGp.error = "Please select Gram Panchayat"
            return
        }

        // Validate SHG
        if (
            selectedShgMobShgCode.isBlank() ||
            selectedShgId <= 0L
        ) {
            binding.shgMobView.spinnerShg.error = "Please select SHG"
            return
        }

        // Validate Member
        val member = selectedShgMember

        if (member == null || selectedShgMobMemberId <= 0L) {
            binding.shgMobView.spinnerShgMember.error = "Please select SHG Member"
            return
        }

        // Candidate ID
        val candidateId = userPreferences.getUseID()

        if (candidateId.isBlank()) {
            showSnackBar("Candidate ID not found. Please login again.")
            return
        }

        // Extract nested member details
        val address = member.member_addresses?.firstOrNull()
        val phone = member.member_phones?.firstOrNull()?.phone_no.orEmpty()
        val designation =
            member.member_designations?.firstOrNull()?.designation.orEmpty()

        // Build complete save request
        val request = SaveShgMobReq(
            appVersion = BuildConfig.VERSION_NAME,
            candidateId = candidateId,
            stateShortName = selectedStateShortNameItem.trim().uppercase(),

            shgId = selectedShgId,
            shgCode = selectedShgMobShgCode,
            shgName = selectedShgMobShgName,
            shgNameLocal = selectedShgNameLocal,
            nicShgCode = selectedNicShgCode,

            memberId = member.member_id ?: 0L,
            memberCode = member.member_code.orEmpty(),
            memberName = member.member_name.orEmpty(),
            aadharVerified = member.aadhar_verified ?: false,
            gender = member.gender.orEmpty(),
            relationName = member.relation_name.orEmpty(),
            dob = member.dob.orEmpty(),
            designation = designation,
            phone = phone,
            rtoken = member.rtoken.orEmpty(),

            memberStateCode = address?.state_code.orEmpty(),
            districtCode = address?.district_code.orEmpty(),
            blockCode = address?.block_code.orEmpty(),
            panchayatCode = address?.panchayat_code.orEmpty(),
            villageCode = address?.village_code?.trim().orEmpty()
        )

        Log.d(
            "SHG_MOBILIZED_SUBMIT",
            """
        Candidate ID: ${request.candidateId}
        State: ${request.stateShortName}
        SHG ID: ${request.shgId}
        SHG Code: ${request.shgCode}
        SHG Name: ${request.shgName}
        NIC SHG Code: ${request.nicShgCode}
        Member ID: ${request.memberId}
        Member Name: ${request.memberName}
        Gender: ${request.gender}
        Phone: ${request.phone}
        Designation: ${request.designation}
        Address: ${request.memberStateCode},
                 ${request.districtCode},
                 ${request.blockCode},
                 ${request.panchayatCode},
                 ${request.villageCode}
        """.trimIndent()
        )

        binding.shgMobView.btnShgMobSubmit.isEnabled = false

        commonViewModel.saveSelectedShgMember(
            SaveShgMobReq = request,
            header = AppUtil.getSavedTokenPreference(requireContext())
        )
    }


    // ============================================
// COLLECT SAVE SHG MEMBER RESPONSE
// ============================================

    private fun collectSaveSelectedShgMemberResponse() {

        viewLifecycleOwner.lifecycleScope.launch {

            commonViewModel.saveSelectedShgMember.collectLatest { result ->

                when (result) {

                    is Resource.Loading -> {

                        showProgressBar()
                        binding.shgMobView.btnShgMobSubmit.isEnabled = false
                    }

                    is Resource.Error -> {

                        hideProgressBar()

                        binding.shgMobView.btnShgMobSubmit.isEnabled =
                            selectedShgMember != null

                        Log.e(
                            "SHG_SAVE",
                            "Save Error: ${result.error?.message}"
                        )

                        showSnackBar(
                            result.error?.message ?: "Unable to save SHG member"
                        )
                    }

                    is Resource.Success -> {

                        hideProgressBar()

                        val response = result.data

                        if (response?.responseCode == 200) {

                            val message = response.responseMsg
                                ?: "SHG member updated successfully."

                            commonViewModel.getCandidateDetailsAPI(
                                CandidateReq(
                                    BuildConfig.VERSION_NAME,
                                    userPreferences.getUseID()
                                ), AppUtil.getSavedTokenPreference(requireContext())
                            )


                            if (isShgMobVisible && mobShgStatus.contains("0")) {


                                isShgMobVisible = false
                                binding.shgMobView.expandShgMob.visible()
                                binding.shgMobView.viewShgMob.visible()

                            }

                            else{

                                isShgMobVisible = true
                                binding.shgMobView.expandShgMob.gone()
                                binding.shgMobView.viewShgMob.gone()

                            }

                        } else {

                            binding.shgMobView.btnShgMobSubmit.isEnabled =
                                selectedShgMember != null

                            showSnackBar(
                                response?.responseMsg
                                    ?: response?.responseDesc
                                    ?: "Unable to save selected SHG member"
                            )
                        }
                    }
                }
            }
        }
    }

}






