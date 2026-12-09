package com.kaushalpanjee.common

import android.Manifest
import android.annotation.SuppressLint
import android.app.Activity
import android.app.AlertDialog
import android.content.Intent
import android.content.pm.PackageManager
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.Typeface
import android.net.Uri
import android.os.Bundle
import android.os.CountDownTimer
import android.os.SystemClock
import android.speech.tts.TextToSpeech
import android.text.Editable
import android.text.SpannableString
import android.text.Spanned
import android.text.TextWatcher
import android.text.style.StyleSpan
import android.util.Base64
import android.view.KeyEvent
import android.view.View
import android.view.WindowManager
import android.widget.CheckBox
import android.widget.ImageView
import android.widget.ProgressBar
import android.widget.TextView
import androidx.activity.OnBackPressedCallback
import androidx.activity.result.ActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsControllerCompat
import androidx.core.widget.doOnTextChanged
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.android.material.bottomsheet.BottomSheetDialog
import com.google.gson.Gson
import com.kaushalpanjee.BuildConfig
import com.kaushalpanjee.R
import com.kaushalpanjee.common.model.UidaiKycRequest
import com.kaushalpanjee.common.model.UidaiResp
import com.kaushalpanjee.common.model.WrappedList
import com.kaushalpanjee.common.model.request.AadhaarCheckReq
import com.kaushalpanjee.common.model.request.CandidateReq
import com.kaushalpanjee.common.model.request.InsertAadhaarTxnReq
import com.kaushalpanjee.common.model.request.SectionAndPerReq
import com.kaushalpanjee.common.model.request.UserCreationReq
import com.kaushalpanjee.common.model.response.IntentModel
import com.kaushalpanjee.common.model.response.IntentResponse
import com.kaushalpanjee.core.basecomponent.BaseFragment
import com.kaushalpanjee.core.util.AESCryptography
import com.kaushalpanjee.core.util.AppConstant
import com.kaushalpanjee.core.util.AppConstant.Constants.LANGUAGE
import com.kaushalpanjee.core.util.AppConstant.Constants.PRODUCTION
import com.kaushalpanjee.core.util.AppUtil
import com.kaushalpanjee.core.util.DownloadHelper
import com.kaushalpanjee.core.util.Resource
import com.kaushalpanjee.core.util.copyToClipboard
import com.kaushalpanjee.core.util.decodeBase64
import com.kaushalpanjee.core.util.gone
import com.kaushalpanjee.core.util.log
import com.kaushalpanjee.core.util.onRightDrawableClicked
import com.kaushalpanjee.core.util.setRightDrawablePassword
import com.kaushalpanjee.core.util.setUnderline
import com.kaushalpanjee.core.util.toastLong
import com.kaushalpanjee.core.util.toastShort
import com.kaushalpanjee.core.util.visible
import com.kaushalpanjee.databinding.FragmentEkyBinding
import com.kaushalpanjee.model.kyc_resp_pojo.XstreamCommonMethods
import com.kaushalpanjee.model.kyc_resp_pojo.XstreamCommonMethods.respDecodedXmlToPojoAuth
import com.kaushalpanjee.uidai.capture.CaptureResponse
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
import java.security.SecureRandom
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale


import com.google.gson.GsonBuilder
import com.google.gson.JsonObject
import com.google.gson.JsonParser
import android.content.Context

const val CAMERA_REQUEST = 101

@AndroidEntryPoint
class EKYCFragment : BaseFragment<FragmentEkyBinding>(FragmentEkyBinding::inflate) {
    private val commonViewModel: CommonViewModel by viewModels()

    private var stateList: MutableList<WrappedList> = mutableListOf()

    private var userCreationRequestJson: String = ""

    private var selectedState = ""
    private var showPassword = true
    private var aadhaarValidate = false
    private var name = ""
    private var dob = ""
    private var gender = ""
    private var careOf = ""
    private var state = ""
    private var dist = ""
    private var block = ""
    private var po = ""
    private var pinCode = ""
    private var street = ""
    private var isSpeaking = false
    private var tokenGen = ""
    private var tokenViaCreate = ""
    private var village = ""
    private var photo = ""
    private var selectedStateCode = ""
    private var selectedStateLgdCode = ""
    private lateinit var tts: TextToSpeech
    private var clickCount = 0
    private var isBlocked = false
    private var countDownTimer: CountDownTimer? = null
    private var appTxn = ""
    private var otpToken = ""



    private lateinit var layoutManager : LinearLayoutManager


    private val stateAdaptor by lazy {
        StateAdaptor(object : StateAdaptor.ItemClickListener {
            override fun onItemClick(position: Int) {

                selectedState = stateList[position].stateName
                binding.tvWelcome.text = getString(R.string.slected_state)
                binding.tvWelcomeMsg.text = selectedState

                binding.tvWelcomeMsg.setUnderline(selectedState)

                selectedStateCode = stateList[position].stateCode
                selectedStateLgdCode = stateList[position].lgdStateCode

                binding.progressButton.root.visible()
                binding.tvWelcomeMsg.visible()

                layoutManager.scrollToPosition(0)


            }
        })
    }

    private lateinit var onBackPressedCallback: OnBackPressedCallback


    private var isStateSelected = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        requireActivity().window.addFlags(WindowManager.LayoutParams.FLAG_TRANSLUCENT_STATUS)

        WindowCompat.setDecorFitsSystemWindows(requireActivity().window, false)
        WindowInsetsControllerCompat(
            requireActivity().window,
            requireActivity().window.decorView
        ).isAppearanceLightStatusBars = false


    }

    override fun onDestroy() {
        super.onDestroy()
        if (::tts.isInitialized) {
            tts.stop()
            binding.consentImage.setImageResource(R.drawable.speaker)
            tts.shutdown()
        }
        super.onDestroyView()

    }


    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.progressButton.root.gone()

        otpToken = AppUtil.getSavedOtpTokenPreference(requireContext())



        init()
        collectStateResponse()
        collectInsertAadhaarTxnResponse()


    }

    private fun init() {

        tts = TextToSpeech(requireContext()) { status ->
            if (status == TextToSpeech.SUCCESS) {
                val result = tts.setLanguage(Locale.US)
                if (result == TextToSpeech.LANG_MISSING_DATA || result == TextToSpeech.LANG_NOT_SUPPORTED) {
                    println("Language not supported")
                }
            }
        }

        listener()
     /* commonViewModel.getToken(AppUtil.getAndroidId(requireContext()), BuildConfig.VERSION_NAME,userPreferences.getUseID())
        collectTokenResponse()*/
        setUI()
        collectAadharResponse()
        collectUserCreationResponse()
        addTextWatchers()


        commonViewModel.getOtpStateListApi(otpToken)
        initEKYC()

        //  startAppDownload()


        onBackPressedCallback = object : OnBackPressedCallback(true) {

            override fun handleOnBackPressed() {

                if (isStateSelected) {
                    binding.progressButton.root.gone()
                    binding.tvWelcomeMsg.visible()
                    binding.recyclerView.visible()
                    binding.etAadhaar.gone()
                    binding.aadhaarVerifyButton.root.gone()
                    isStateSelected = false
                } else if (findNavController().currentBackStackEntry != null) {

                    findNavController().navigateUp()

                } else {
                    requireActivity().onBackPressed()
                }
            }
        }

        requireActivity().onBackPressedDispatcher.addCallback(
            viewLifecycleOwner,
            onBackPressedCallback
        )


    }

    private fun setUI() {

        layoutManager = LinearLayoutManager(requireContext())
        binding.recyclerView.layoutManager = layoutManager
        binding.recyclerView.adapter = stateAdaptor

        binding.etAadhaar.setRightDrawablePassword(
            false,
            ContextCompat.getDrawable(requireContext(), R.drawable.icon_aadhaar), null,
            ContextCompat.getDrawable(requireContext(), R.drawable.close_eye), null
        )
    }



    private fun listener() {


        binding.btnConscentAudio.setOnClickListener {
            if (!isSpeaking) {
                val text = getString(R.string.consent)
                if (text.isNotEmpty()) {
                    speakOut(text)

                    binding.consentImage.setImageResource(R.drawable.pause)

                    isSpeaking = true
                }
            } else {
                tts.stop()
                binding.consentImage.setImageResource(R.drawable.speaker)

                isSpeaking = false
            }
        }


        if (!isSpeaking) {
            val text = getString(R.string.consent)
            if (text.isNotEmpty()) {
                speakOut(text)

                isSpeaking = true
            }
        } else {
            tts.stop()
            isSpeaking = false
        }





        formatCheckBoxText(binding.chipAware)

        binding.aadhaarVerifyButton.centerButton.setOnClickListener {

            if (isBlocked) return@setOnClickListener

            clickCount++

            if (clickCount >= 4) {
                startBlockTimer()
                return@setOnClickListener
            }


            if (aadhaarValidate) {

                //  Disable button immediately
                binding.aadhaarVerifyButton.centerButton.apply {
                    isEnabled = false
                    alpha = 0.5f
                }

                val encryptedAadhaarString = AESCryptography.encryptIntoBase64String(
                    binding.etAadhaar.text.toString(),
                    AppConstant.Constants.ENCRYPT_KEY,
                    AppConstant.Constants.ENCRYPT_IV_KEY
                )

                if (selectedStateCode != "") {

                    commonViewModel.getAadhaarCheck(
                        AadhaarCheckReq(BuildConfig.VERSION_NAME, encryptedAadhaarString)
                    )

                } else {
                    showSnackBar("Please Select State first")

                    //  re-enable if validation fails
                    binding.aadhaarVerifyButton.centerButton.apply {
                        isEnabled = true
                        alpha = 1f
                    }
                }

            } else {
                showSnackBar("Please enter valid aadhaar number")
            }
        }
        binding.chipAware.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) {
                // Show the button when the chip is checked
                binding.aadhaarVerifyButton.root.visibility = View.VISIBLE
            } else {
                // Hide the button when the chip is unchecked
                binding.aadhaarVerifyButton.root.visibility = View.GONE
            }
        }

        binding.etAadhaar.addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(s: Editable?) {
                val aadhaar = s.toString()
                if (aadhaar.length == 12) {
                    if (AadhaarValidator.isValidAadhaar(aadhaar)) {
                        binding.etAadhaar.error = null
                        aadhaarValidate=true

                    } else {
                        binding.etAadhaar.error = "❌ Invalid Aadhaar Number"  // ❌ Show error
                        aadhaarValidate=false
                        binding.chipAware.gone()
                        binding.btnConscentAudio.gone()

                    }
                }
            }

            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
        }
        )

        binding.progressButton.centerButton.setOnClickListener {

            showStateDialog()

        }

        binding.tvWelcomeMsg.setOnClickListener {
            binding.recyclerView.visible()
            binding.chipAware.gone()
            binding.btnConscentAudio.gone()
            binding.tvWelcomeMsg.text = selectedState
            binding.etAadhaar.gone()
            binding.progressButton.root.visible()
            binding.etAadhaar.gone()
            binding.aadhaarVerifyButton.root.gone()
        }

        binding.etAadhaar.onRightDrawableClicked {

            log("onRightDrawableClicked", "onRightDrawableClicked")

            if (showPassword) {
                showPassword = false
                binding.etAadhaar.setRightDrawablePassword(
                    true,
                    ContextCompat.getDrawable(requireContext(), R.drawable.icon_aadhaar), null,
                    ContextCompat.getDrawable(requireContext(), R.drawable.ic_open_eye), null
                )
            } else {
                showPassword = true

                binding.etAadhaar.setRightDrawablePassword(
                    false,
                    ContextCompat.getDrawable(requireContext(), R.drawable.icon_aadhaar), null,
                    ContextCompat.getDrawable(requireContext(), R.drawable.close_eye), null
                )

            }

        }


    }

    private fun speakOut(text: String) {
        tts.speak(text, TextToSpeech.QUEUE_FLUSH, null, "")
    }


    private fun collectStateResponse() {
        lifecycleScope.launch {
            collectLatestLifecycleFlow(commonViewModel.stateOtpList) {
                when (it) {
                    is Resource.Loading -> {
                        showProgressBar()
                    }

                    is Resource.Error -> {
                        hideProgressBar()
                        it.error?.let { baseErrorResponse ->
                            showSnackBar(baseErrorResponse.message)
                        }
                    }

                    is Resource.Success -> {
                        hideProgressBar()
                        it.data?.let { getStateResponse ->
                            if (getStateResponse.responseCode == 200) {
                                stateList = getStateResponse.stateList

                                stateAdaptor.setData(stateList)

                            } else if (getStateResponse.responseCode == 301) {

                                showSnackBar("Please Update from PlayStore")
                            }
                            else if (getStateResponse.responseCode == 401) {

                                AppUtil.showSessionExpiredDialog(
                                    findNavController(),
                                    requireContext()
                                )
                                showSnackBar(getStateResponse.responseDesc)
                            }


                            else if (getStateResponse.responseCode == 304) {

                                showSnackBar(getStateResponse.responseDesc)
                            }


                            else showSnackBar(getStateResponse.responseDesc)


                        } ?: showSnackBar("Internal Sever Error")
                    }
                }
            }
        }
    }




    private fun addTextWatchers() {

        binding.etAadhaar.doOnTextChanged { text, _, _, _ ->

            if (text?.length == 12) {
                binding.chipAware.visible()
                binding.btnConscentAudio.visible()

              //  binding.aadhaarVerifyButton.root.visible()
            } else{
                binding.btnConscentAudio.gone()
                binding.chipAware.gone()
            }



        }

    }

    private var intentResponse: IntentResponse? = null
    private val neededPermissions = arrayOf(Manifest.permission.CAMERA)
    private var startTime: Long = 0
    private var userPhotoUIADI: Bitmap? = null
    private var ekycImage: String = ""

    private fun initEKYC() {


        intentResponse = IntentResponse(
            kycStatus = false,
            faceAuthStatus = false,
            partialKycStatus = false,
            uidaiStatusCode = "",
            txnId = "",
            kycTimeStamp = "",
            faceAuthTimeStamp = "",
            partialKycTimeStamp = "",
            similarity = 0.0,
            BuildConfig.VERSION_NAME
        )
        var request = requireArguments().getString("pmayg_request")

        if (request == null) {
            request = requireActivity().intent.getStringExtra("request")
        }

        val intentModel = Gson().fromJson(
            request?.let {
                AESCryptography.decryptIntoString(
                    it, AppConstant.Constants.CRYPT_ID,AppConstant.Constants.CRYPT_IV)
            },
            IntentModel::class.java
        )

     //   collectFaceAuthResponse()
        // setConsentText()
    }

    private val startUidaiAuthResult =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result: ActivityResult ->
            try {
                if (result.resultCode == Activity.RESULT_OK) {
                    val intent = result.data

                    if (intent != null) {
                        val captureResponse =
                            intent.getStringExtra(AppConstant.Constants.CAPTURE_INTENT_RESPONSE_DATA)

                        if (!captureResponse.isNullOrEmpty()) {
                            handleCaptureResponse(captureResponse)
                        } else {
                            toastShort("Capture response is empty.")
                        }
                    } else {
                        toastShort("Failed to get capture response data.")
                    }
                } else {
                    toastLong("Failed to capture data.")
                }
            } catch (e: NullPointerException) {
                e.printStackTrace()
                toastShort("Error: Missing data in result.")

            } catch (e: Exception) {
                e.printStackTrace()
                toastShort("An error occurred while processing the result.")
            }
        }



    private fun getTransactionID(): String {
        val prefix = "KaushalPanjee"
        val suffix = "AEAD"

        // 12 digit random number
        val random = SecureRandom()
        val n = (100000000000L + (random.nextDouble() * 900000000000L)).toLong()

        val date = Date()

        val yyyy = SimpleDateFormat("yyyy", Locale.getDefault()).format(date)
        val mm = SimpleDateFormat("MM", Locale.getDefault()).format(date)
        val dd = SimpleDateFormat("dd", Locale.getDefault()).format(date)

        val hh = SimpleDateFormat("HH", Locale.getDefault()).format(date) // 24-hour format better
        val min = SimpleDateFormat("mm", Locale.getDefault()).format(date)
        val ss = SimpleDateFormat("ss", Locale.getDefault()).format(date)

        val strDate = yyyy + mm + dd
        val strTime = hh + min + ss
        appTxn = "$prefix$n$strDate$strTime$suffix"

        return "$prefix$n$strDate$strTime$suffix"
    }

    fun isAppInstalled(context: Context, packageName: String): Boolean {
        return try {
            context.packageManager.getPackageInfo(packageName, 0)
            true
        } catch (e: PackageManager.NameNotFoundException) {
            false
        }
    }

    private fun invokeCaptureIntent() {
        binding.aadhaarVerifyButton.centerButton.apply {
            isEnabled = true
            alpha = 1f
        }

        try {
            val intent = Intent(AppConstant.Constants.CAPTURE_INTENT)
            intent.putExtra(
                AppConstant.Constants.CAPTURE_INTENT_REQUEST,
                createPidOptions(getTransactionID(), "auth")
            )

            startUidaiAuthResult.launch(intent) //  only one call

        } catch (exp: Exception) {
            log("EKYCDATA", exp.toString())
            hideProgressBar()
            toastShort("Failed to open capture app")
        }
    }

    private fun createPidOptions(txnId: String, purpose: String): String {
        return "<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n" + "<PidOptions ver=\"1.0\" env=\"${PRODUCTION}\">\n" + "   <Opts fCount=\"\" fType=\"\" iCount=\"\" iType=\"\" pCount=\"\" pType=\"\" format=\"\" pidVer=\"2.0\" timeout=\"\" otp=\"\" wadh=\"${AppConstant.Constants.WADH_KEY}\" posh=\"\" />\n" + "   <CustOpts>\n" + "      <Param name=\"txnId\" value=\"${txnId}\"/>\n" + "      <Param name=\"purpose\" value=\"$purpose\"/>\n" + "      <Param name=\"language\" value=\"$LANGUAGE}\"/>\n" + "   </CustOpts>\n" + "</PidOptions>"
    }

    private fun handleCaptureResponse(captureResponse: String) {
        try {

            // Check if camera permission is granted
            checkCameraPermission()

            // Parse the capture response XML to an object
            val response = CaptureResponse.fromXML(captureResponse)
            //captureResponse.copyToClipboard(requireContext())

            if (response.isSuccess) {
                showProgressBar()
                // Process the response to generate the PoiType or other required fields
                val poiType = XstreamCommonMethods.processPidBlockEkyc(
                    response.toXML(),
                    binding.etAadhaar.text.toString(),
                    false,
                    requireContext()
                )

                // Define Pre-Production URL (use a constant or environment configuration in production)
              //  val authURL = "http://10.247.252.95:8080/NicASAServer/ASAMain" //preProd
                val authURL = "http://10.247.252.93:8080/NicASAServer/ASAMain"  //Prod

                // Record the start time for elapsed time computation
                startTime = SystemClock.elapsedRealtime()

                // Post the processed data for Face Authentication
                commonViewModel.postOnAUAFaceAuthNREGA(
                    AppConstant.StaticURL.FACE_AUTH_UIADI,
                    UidaiKycRequest(poiType, authURL)
                )

                collectFaceAuthResponse()

                // Handle Aadhaar authentication or additional processing here if required
            } else {
                toastLong(getString(R.string.kyc_failed_msg))
            }


        } catch (e: SecurityException) {
            // Handle camera permission-related issues
            hideProgressBar()
            e.printStackTrace()
            toastShort("Camera permission is required for this feature.")
            log("EKYCDATA", "SecurityException: ${e.message}")
        } catch (e: IllegalArgumentException) {
            // Handle cases where the response parsing might fail
            hideProgressBar()
            e.printStackTrace()
            toastShort("Invalid Capture Response format.")
            log("EKYCDATA", "IllegalArgumentException: ${e.message}")
        } catch (e: Exception) {
            // Catch all other exceptions
            hideProgressBar()
            e.printStackTrace()
            toastShort("An error occurred while processing the response.")
            //commonViewModel.insertAadhaarTxn(InsertAadhaarTxnReq(kycResp.txn,appTxn,kycResp.ret,kycResp.code))
        // e.message?.copyToClipboard(requireContext())
        }
    }


    private fun checkCameraPermission(): Boolean {
        val permissionsNotGranted = java.util.ArrayList<String>()
        for (permission in neededPermissions) {
            if (ContextCompat.checkSelfPermission(
                    requireActivity(),
                    permission
                ) != PackageManager.PERMISSION_GRANTED
            ) {
                permissionsNotGranted.add(permission)
            }
        }
        if (permissionsNotGranted.isNotEmpty()) {
            var shouldShowAlert = false
            for (permission in permissionsNotGranted) {
                shouldShowAlert =
                    ActivityCompat.shouldShowRequestPermissionRationale(
                        requireActivity(),
                        permission
                    )
            }
            if (shouldShowAlert) {
                showPermissionAlert(permissionsNotGranted.toTypedArray())
            } else {
                requestPermissions(permissionsNotGranted.toTypedArray())
            }
            return false
        }
        return true
    }

    private fun showPermissionAlert(permissions: Array<String>) {
        val alertBuilder = AlertDialog.Builder(requireActivity())
        alertBuilder.setCancelable(true)
        alertBuilder.setTitle("Permission Required")
        alertBuilder.setMessage("You must grant permission to access camera to run this application")
        alertBuilder.setPositiveButton(
            android.R.string.yes
        ) { _, _ -> requestPermissions(permissions) }
        val alert = alertBuilder.create()
        alert.show()
    }

    private fun requestPermissions(permissions: Array<String>) {
        ActivityCompat.requestPermissions(
            requireActivity(),
            permissions,
            CAMERA_REQUEST
        )
    }



    @SuppressLint("SuspiciousIndentation")
    private fun collectFaceAuthResponse() {

        lifecycleScope.launch {
            try {

                collectLatestLifecycleFlow(commonViewModel.postOnAUAFaceAuthNREGA) { resource ->

                    when (resource) {

                        is Resource.Loading -> {
                            // Keep existing progress state.
                        }

                        is Resource.Error -> {
                            hideProgressBar()

                            val errorMessage = resource.error?.message
                                ?: "Nothing to show. Please try again."

                            log("EKYCDATA", "API Error: $errorMessage")
                            toastShort(errorMessage)
                        }

                        is Resource.Success -> {

                            try {

                                val uidaiData = resource.data?.body()

                                if (uidaiData == null) {
                                    hideProgressBar()
                                    log("EKYCDATA", "UIDAI response body is NULL")
                                    toastShort("Server error from UIDAI. Please try again.")
                                    return@collectLatestLifecycleFlow
                                }

                                // Read d first, fallback to existing response property.
                                val result = uidaiData.d
                                    ?.takeIf { it.isNotBlank() }
                                    ?: uidaiData.PostOnAUA_Face_authResult
                                        ?.takeIf { it.isNotBlank() }

                                if (result.isNullOrBlank()) {
                                    hideProgressBar()
                                    log("EKYCDATA", "UIDAI response XML is empty")
                                    toastShort("UIDAI authentication response is empty")
                                    return@collectLatestLifecycleFlow
                                }

                                log(
                                    "EKYCDATA",
                                    "UIDAI response received. Length: ${result.length}"
                                )

                                val kycResp =
                                    XstreamCommonMethods.respDecodedXmlToPojoEkyc(result)

                                if (kycResp == null) {
                                    hideProgressBar()
                                    log("EKYCDATA", "KYC response parsing returned NULL")
                                    toastShort("Unable to parse UIDAI KYC response")
                                    return@collectLatestLifecycleFlow
                                }

                                // Aadhaar transaction insertion.
                                commonViewModel.insertAadhaarTxn(
                                    InsertAadhaarTxnReq(
                                        kycResp.txn ?: "",
                                        appTxn,
                                        kycResp.ret ?: "N",
                                        kycResp.code ?: ""
                                    )
                                )

                                log(
                                    "EKYCDATA",
                                    "KYC parsed. Success: ${kycResp.isSuccess}, Error: ${kycResp.err}"
                                )

                                if (kycResp.isSuccess) {

                                    val uidData = kycResp.uidData

                                    if (uidData == null) {
                                        hideProgressBar()
                                        toastShort("UIDAI user data is missing")
                                        return@collectLatestLifecycleFlow
                                    }

                                    val poi = uidData.poi
                                    val poa = uidData.poa
                                    val photoBase64 = uidData.pht

                                    if (photoBase64.isNullOrBlank()) {
                                        hideProgressBar()
                                        toastShort("UIDAI photo is missing")
                                        return@collectLatestLifecycleFlow
                                    }

                                    val bytes = try {
                                        Base64.decode(
                                            photoBase64,
                                            Base64.DEFAULT
                                        )
                                    } catch (e: IllegalArgumentException) {
                                        hideProgressBar()
                                        log("EKYCDATA", "Invalid photo Base64")
                                        toastShort("Invalid UIDAI photo data")
                                        return@collectLatestLifecycleFlow
                                    }

                                    val bitmap = BitmapFactory.decodeByteArray(
                                        bytes,
                                        0,
                                        bytes.size
                                    )

                                    if (bitmap == null) {
                                        hideProgressBar()
                                        toastShort("Unable to decode UIDAI photo")
                                        return@collectLatestLifecycleFlow
                                    }

                                    // Assign UIDAI details.
                                    userPhotoUIADI = bitmap
                                    ekycImage = photoBase64

                                    name = poi?.name ?: "N/A"
                                    photo = photoBase64
                                    gender = poi?.gender ?: "N/A"
                                    dob = poi?.dob ?: "N/A"

                                    careOf = poa?.co ?: "N/A"
                                    state = poa?.state ?: "N/A"
                                    dist = poa?.dist ?: "N/A"
                                    block = poa?.subdist ?: "N/A"
                                    village = poa?.vtc ?: "N/A"
                                    street = poa?.loc ?: "N/A"
                                    po = poa?.po ?: "N/A"
                                    pinCode = poa?.pc ?: "N/A"

                                    // Mask Aadhaar number.
                                    val input = binding.etAadhaar.text.toString()
                                    val lastFourDigits = input.takeLast(4)

                                    val maskedString =
                                        "*".repeat((input.length - 4).coerceAtLeast(0)) +
                                                lastFourDigits

                                    // Existing User Creation flow.
                                    val email =
                                        AppUtil.getSavedEmailPreference(requireContext())

                                    val phone =
                                        AppUtil.getSavedMobileNoPreference(requireContext())

                                    userPreferences.updateUserStateLgdCode(null)
                                    userPreferences.updateUserStateLgdCode(
                                        selectedStateLgdCode
                                    )

                                    AppUtil.saveStateCode(
                                        requireContext(),
                                        selectedStateCode
                                    )

                                    val encryptedAadhaarString =
                                        AESCryptography.encryptIntoBase64String(
                                            input,
                                            AppConstant.Constants.ENCRYPT_KEY,
                                            AppConstant.Constants.ENCRYPT_IV_KEY
                                        )

                                    val encryptedName =
                                        AESCryptography.encryptIntoBase64String(
                                            name,
                                            AppConstant.Constants.ENCRYPT_KEY,
                                            AppConstant.Constants.ENCRYPT_IV_KEY
                                        )

                                    val encryptedGender =
                                        AESCryptography.encryptIntoBase64String(
                                            gender,
                                            AppConstant.Constants.ENCRYPT_KEY,
                                            AppConstant.Constants.ENCRYPT_IV_KEY
                                        )

                                    val encryptedDob =
                                        AESCryptography.encryptIntoBase64String(
                                            dob,
                                            AppConstant.Constants.ENCRYPT_KEY,
                                            AppConstant.Constants.ENCRYPT_IV_KEY
                                        )

                                    val encryptedState =
                                        AESCryptography.encryptIntoBase64String(
                                            state,
                                            AppConstant.Constants.ENCRYPT_KEY,
                                            AppConstant.Constants.ENCRYPT_IV_KEY
                                        )

                                    val encryptedSelectedStateCode =
                                        AESCryptography.encryptIntoBase64String(
                                            selectedStateCode,
                                            AppConstant.Constants.ENCRYPT_KEY,
                                            AppConstant.Constants.ENCRYPT_IV_KEY
                                        )

                                    val encryptedDist =
                                        AESCryptography.encryptIntoBase64String(
                                            dist,
                                            AppConstant.Constants.ENCRYPT_KEY,
                                            AppConstant.Constants.ENCRYPT_IV_KEY
                                        )

                                    val encryptedBlock =
                                        AESCryptography.encryptIntoBase64String(
                                            block,
                                            AppConstant.Constants.ENCRYPT_KEY,
                                            AppConstant.Constants.ENCRYPT_IV_KEY
                                        )

                                    val encryptedPo =
                                        AESCryptography.encryptIntoBase64String(
                                            po,
                                            AppConstant.Constants.ENCRYPT_KEY,
                                            AppConstant.Constants.ENCRYPT_IV_KEY
                                        )

                                    val encryptedVillage =
                                        AESCryptography.encryptIntoBase64String(
                                            village,
                                            AppConstant.Constants.ENCRYPT_KEY,
                                            AppConstant.Constants.ENCRYPT_IV_KEY
                                        )

                                    val encryptedPinCode =
                                        AESCryptography.encryptIntoBase64String(
                                            pinCode,
                                            AppConstant.Constants.ENCRYPT_KEY,
                                            AppConstant.Constants.ENCRYPT_IV_KEY
                                        )

                                    val encryptedPhone = phone?.let {
                                        AESCryptography.encryptIntoBase64String(
                                            it,
                                            AppConstant.Constants.ENCRYPT_KEY,
                                            AppConstant.Constants.ENCRYPT_IV_KEY
                                        )
                                    }

                                    val encryptedEmail = email?.let {
                                        AESCryptography.encryptIntoBase64String(
                                            it,
                                            AppConstant.Constants.ENCRYPT_KEY,
                                            AppConstant.Constants.ENCRYPT_IV_KEY
                                        )
                                    }

                                    val encryptedCareOf =
                                        AESCryptography.encryptIntoBase64String(
                                            careOf,
                                            AppConstant.Constants.ENCRYPT_KEY,
                                            AppConstant.Constants.ENCRYPT_IV_KEY
                                        )

                                    val encryptedStreet =
                                        AESCryptography.encryptIntoBase64String(
                                            street,
                                            AppConstant.Constants.ENCRYPT_KEY,
                                            AppConstant.Constants.ENCRYPT_IV_KEY
                                        )

                                    val encryptedLdgdCode =
                                        AESCryptography.encryptIntoBase64String(
                                            selectedStateLgdCode,
                                            AppConstant.Constants.ENCRYPT_KEY,
                                            AppConstant.Constants.ENCRYPT_IV_KEY
                                        )

                                    if (selectedStateCode.isNotBlank()) {

                                        val request = UserCreationReq(
                                            encryptedAadhaarString,
                                            encryptedName,
                                            encryptedGender,
                                            encryptedDob,
                                            encryptedState,
                                            encryptedSelectedStateCode,
                                            encryptedDist,
                                            encryptedBlock,
                                            encryptedPo,
                                            encryptedVillage,
                                            encryptedPinCode,
                                            encryptedPhone,
                                            encryptedEmail,
                                            encryptedCareOf,
                                            encryptedStreet,
                                            BuildConfig.VERSION_NAME,
                                            photo,
                                            AppUtil.getAndroidId(requireContext()),
                                            encryptedLdgdCode,
                                            true
                                        )

                                        val gson = GsonBuilder()
                                            .setPrettyPrinting()
                                            .serializeNulls()
                                            .create()

                                        userCreationRequestJson = gson.toJson(request)

                                        commonViewModel.getCreateUserAPI(request)

                                    } else {
                                        hideProgressBar()
                                        toastLong("Please select state")
                                    }

                                } else {

                                    hideProgressBar()

                                    val decodedRar = try {
                                        kycResp.rar?.let { rar ->
                                            String(
                                                Base64.decode(
                                                    rar,
                                                    Base64.DEFAULT
                                                ),
                                                Charsets.UTF_8
                                            )
                                        }
                                    } catch (e: Exception) {
                                        null
                                    }

                                    val authRes = decodedRar?.let { xml ->
                                        XstreamCommonMethods.respDecodedXmlToPojoAuth(xml)
                                    }

                                   /* val authErrCode = authRes?.err

                                    val errorDesc =
                                        XstreamCommonMethods.getAuthErrorDescription(
                                            authErrCode
                                        )

                                    log(
                                        "EKYCDATA",
                                        "UIDAI authentication failed. Error: ${kycResp.err}"
                                    )

                                    log(
                                        "EKYCDATA",
                                        "Auth error code: ${authErrCode ?: "N/A"}"
                                    )*/

                                    binding.recyclerView.gone()

                                    toastShort(

                                          "UIDAI authentication failed"
                                    )
                                }

                            } catch (e: Exception) {

                                hideProgressBar()

                                e.printStackTrace()

                                log(
                                    "EKYCDATA",
                                    "Error processing KYC response: ${e.message}"
                                )

                                toastShort("Error processing KYC response")
                                binding.recyclerView.gone()
                            }
                        }
                    }
                }

            } catch (e: Exception) {

                e.printStackTrace()
                hideProgressBar()

                log(
                    "EKYCDATA",
                    "Unhandled error: ${e.message}"
                )

                toastShort("An unexpected error occurred. Please try again.")
                binding.recyclerView.gone()
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        // Make sure to remove the callback to avoid memory leaks
        onBackPressedCallback.remove()
    }

   @SuppressLint("SuspiciousIndentation")
   private fun showBottomSheet(
       image: Bitmap,
       name: String,
       gender: String,
       dateOfBirth: String,
       careOf: String
   ) {
       val bottomSheetDialog = BottomSheetDialog(requireContext())

       // Inflate the layout
       val view = layoutInflater.inflate(R.layout.bottom_sheet_layout, null)
       bottomSheetDialog.setContentView(view)

       // Prevent closing when tapping outside
       bottomSheetDialog.setCanceledOnTouchOutside(false)

       // Find views
       val imageView = view.findViewById<ImageView>(R.id.circleImageView)
       val nameView = view.findViewById<TextView>(R.id.eKYCCandidateName)
       val genderView = view.findViewById<TextView>(R.id.eKYCGender)
       val dobView = view.findViewById<TextView>(R.id.eKYCDob)
       val careOfView = view.findViewById<TextView>(R.id.eKYCCareOf)
       val okButton = view.findViewById<TextView>(R.id.tvLogin)

       // Set data
       imageView.setImageBitmap(image)
       nameView.text = name
       genderView.text = gender
       dobView.text = dateOfBirth
       careOfView.text = careOf

       // Handle OK button click
       okButton.setOnClickListener {

           tokenGen= AppUtil.getSavedTokenPreference(requireContext())

          // if (tokenGen==(tokenViaCreate)){
               AppUtil.saveLoginStatus(requireContext(), true)

               val navController = findNavController()

               // Pop previous fragments and navigate to home
               navController.popBackStack(R.id.loginFragment, true)
               navController.popBackStack(R.id.registerFragment, true)
               navController.popBackStack(R.id.ekycFragment, true)
               navController.navigate(R.id.mainHomePage)

               bottomSheetDialog.dismiss()

           //}
          // else toastShort("Please Wait")

       }

       // Handle back button press
       bottomSheetDialog.setOnKeyListener { dialog, keyCode, event ->
           if (keyCode == KeyEvent.KEYCODE_BACK && event.action == KeyEvent.ACTION_UP) {
               // Show a confirmation dialog before closing
               AlertDialog.Builder(requireContext())
                   .setTitle("Exit")
                   .setMessage("Do you want to close this screen?")
                   .setPositiveButton("Yes") { _, _ ->
                       bottomSheetDialog.dismiss()
                   }
                   .setNegativeButton("No", null)
                   .show()
               return@setOnKeyListener true
           }
           false
       }

       // Show the BottomSheetDialog
       bottomSheetDialog.show()
   }
    private fun collectAadharResponse() {
        lifecycleScope.launch {
            collectLatestLifecycleFlow(commonViewModel.getAadhaarCheck) {
                when (it) {
                    is Resource.Loading -> {}
                    is Resource.Error -> {
                        it.error?.let { baseErrorResponse ->
                            showSnackBar(baseErrorResponse.message)

                            binding.aadhaarVerifyButton.centerButton.apply {
                                isEnabled = true
                                alpha = 1f
                            }

                        }
                    }

                    is Resource.Success -> {
                        it.data?.let { getAadhaarCheck ->
                            if (getAadhaarCheck.responseCode == 200) {
                                showSnackBar(getAadhaarCheck.responseDesc)

                                invokeCaptureIntent()
                                binding.aadhaarVerifyButton.centerButton.apply {
                                    isEnabled = true
                                    alpha = 1f
                                }


                            }
                            else if (getAadhaarCheck.responseCode == 301) {


                                //Update app
                                showUpdateDialog()

                            }

                            else if (getAadhaarCheck.responseCode == 333) {
                                binding.aadhaarVerifyButton.centerButton.apply {
                                    isEnabled = true
                                    alpha = 1f
                                }

                                showSnackBar(getAadhaarCheck.responseDesc)
                            }
                            else{
                                showSnackBar(getAadhaarCheck.responseDesc)

                            }
                        } ?: showSnackBar("Internal Sever Error")
                    }
                }
            }
        }
    }
    private fun showUpdateDialog() {
        val builder = AlertDialog.Builder(requireContext()) // 🔥 use requireContext() inside Fragment
        builder.setTitle("Update Available")
        builder.setMessage("A new version of the app is available. Please update to continue.")

        builder.setPositiveButton("Update") { dialog, _ ->
            val appPackageName = "com.kaushalpanjee"
            try {
                val intent = Intent(Intent.ACTION_VIEW, Uri.parse("market://details?id=$appPackageName"))
                intent.setPackage("com.android.vending")
                startActivity(intent)
            } catch (e: Exception) {
                val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://play.google.com/store/apps/details?id=$appPackageName&hl=en_IN"))
                startActivity(intent)
            }
            dialog.dismiss()
        }

        builder.setNegativeButton("Cancel") { dialog, _ ->
            dialog.dismiss()
        }

        builder.setCancelable(false)
        builder.create().show()
    }


    private fun showStateDialog() {
        val builder = AlertDialog.Builder(requireContext())
        builder.setTitle("Alert")
        //builder.setMessage(R.string.please_select_your_state_carefully_this_selection_cannot_be_changed_once_your_account_created)
        builder.setMessage("Are You Sure want to submit this state")

        builder.setPositiveButton("ok") { dialog, _ ->
            binding.recyclerView.gone()
            binding.progressButton.root.gone()
            binding.etAadhaar.visible()
            if (binding.etAadhaar.text.isNotEmpty()) {
                binding.etAadhaar.setText("")
            }
            isStateSelected = true
            dialog.dismiss()
        }

        builder.setNegativeButton("Cancel") { dialog, _ ->
            dialog.dismiss()
        }

        builder.setCancelable(false)
        builder.create().show()
    }



    private fun collectUserCreationResponse() {
        lifecycleScope.launch {
            collectLatestLifecycleFlow(commonViewModel.getuserCreation) {

                when (it) {

                    is Resource.Loading -> {
                        // No action required
                    }

                    is Resource.Error -> {

                        // Save request + error response
                        val errorResponse = JsonObject().apply {
                            addProperty("type", "error")
                            addProperty("code", it.error?.code)
                            addProperty("message", it.error?.message)
                        }

                        saveUserCreationApiLog(errorResponse)

                        toastShort("User creation failed, try again")

                        when (it.error?.code) {
                            500 -> showSnackBar(it.error.message)
                            401 -> showSnackBar("Session Expired")
                            404 -> showSnackBar("API Not Found")
                            else -> showSnackBar(
                                it.error?.message ?: "Unknown Error"
                            )
                        }
                    }

                    is Resource.Success -> {

                        // Save request + actual API response
                        saveUserCreationApiLog(it.data)

                        it.data?.let { getUserCreationRes ->

                            if (getUserCreationRes.responseCode == 200) {

                                for (x in getUserCreationRes.wrappedList) {
                                    userPreferences.updateUserId(null)
                                    userPreferences.updateUserId(x.userId)

                                    AppUtil.saveTokenPreference(
                                        requireContext(),
                                        "Bearer " + x.appCode
                                    )
                                }

                                userPhotoUIADI?.let {
                                    showBottomSheet(
                                        it,
                                        name,
                                        gender,
                                        dob,
                                        careOf
                                    )
                                }

                                AppUtil.saveEmailPreference(
                                    requireContext(),
                                    ""
                                )

                                toastLong(
                                    "Your username and password have been sent to your email."
                                )

                            } else if (getUserCreationRes.responseCode == 301) {

                                showUpdateDialog()

                            } else if (getUserCreationRes.responseCode == 333) {

                                showSnackBar(getUserCreationRes.responseDesc)

                            } else {

                                showSnackBar(getUserCreationRes.responseDesc)
                            }

                        } ?: showSnackBar("Internal Server Error")
                    }
                }
            }
        }
    }    object AadhaarValidator {
        private val multiplicationTable = arrayOf(
            intArrayOf(0, 1, 2, 3, 4, 5, 6, 7, 8, 9),
            intArrayOf(1, 2, 3, 4, 0, 6, 7, 8, 9, 5),
            intArrayOf(2, 3, 4, 0, 1, 7, 8, 9, 5, 6),
            intArrayOf(3, 4, 0, 1, 2, 8, 9, 5, 6, 7),
            intArrayOf(4, 0, 1, 2, 3, 9, 5, 6, 7, 8),
            intArrayOf(5, 9, 8, 7, 6, 0, 4, 3, 2, 1),
            intArrayOf(6, 5, 9, 8, 7, 1, 0, 4, 3, 2),
            intArrayOf(7, 6, 5, 9, 8, 2, 1, 0, 4, 3),
            intArrayOf(8, 7, 6, 5, 9, 3, 2, 1, 0, 4),
            intArrayOf(9, 8, 7, 6, 5, 4, 3, 2, 1, 0)
        )

        private val permutationTable = arrayOf(
            intArrayOf(0, 1, 2, 3, 4, 5, 6, 7, 8, 9),
            intArrayOf(1, 5, 7, 6, 2, 8, 3, 0, 9, 4),
            intArrayOf(5, 8, 0, 3, 7, 9, 6, 1, 4, 2),
            intArrayOf(8, 9, 1, 6, 0, 4, 3, 5, 2, 7),
            intArrayOf(9, 4, 5, 3, 1, 2, 6, 8, 7, 0),
            intArrayOf(4, 2, 8, 6, 5, 7, 3, 9, 0, 1),
            intArrayOf(2, 7, 9, 3, 8, 0, 6, 4, 1, 5),
            intArrayOf(7, 0, 4, 6, 9, 1, 3, 2, 5, 8)
        )

        private val inverseTable = intArrayOf(0, 4, 3, 2, 1, 5, 6, 7, 8, 9)

        fun isValidAadhaar(aadhaar: String): Boolean {
            if (aadhaar.length != 12 || !aadhaar.all { it.isDigit() }) return false

            var checksum = 0
            aadhaar.reversed().forEachIndexed { index, char ->
                checksum = multiplicationTable[checksum][permutationTable[index % 8][char - '0']]
            }
            return checksum == 0
        }
    }

    private fun formatCheckBoxText(checkBox: CheckBox) {
        val text = getString(R.string.consent)


        val spannable = SpannableString(text)

        // Bold specific words
        val boldWords = listOf("Unified IT Platform for DDUGKY and RSETI", "National Informatics Centre")

        for (word in boldWords) {
            val startIndex = text.indexOf(word)
            if (startIndex != -1) {
                spannable.setSpan(StyleSpan(Typeface.BOLD), startIndex, startIndex + word.length, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE)
            }
        }

        checkBox.text = spannable
    }



    private fun startBlockTimer() {

        isBlocked = true
        binding.aadhaarVerifyButton.centerButton.isEnabled = false

        val dialogView = layoutInflater.inflate(R.layout.dialog_timer, null)
        val tvTimer = dialogView.findViewById<TextView>(R.id.tvTimer)

        val dialog = AlertDialog.Builder(requireContext())
            .setView(dialogView)
            .setCancelable(false)
            .setPositiveButton("OK") { d, _ -> d.dismiss() }
            .create()

        dialog.show()

        countDownTimer = object : CountDownTimer(10000, 1000) {

            override fun onTick(millisUntilFinished: Long) {
                val sec = millisUntilFinished / 1000
                tvTimer.text = "Try again after $sec sec"
            }

            override fun onFinish() {
                isBlocked = false
                clickCount = 0

                binding.aadhaarVerifyButton.centerButton.isEnabled = true

                tvTimer.text = "You can try again now"
            }
        }.start()
    }



    private fun collectInsertAadhaarTxnResponse() {
        lifecycleScope.launch {
            collectLatestLifecycleFlow(commonViewModel.insertAadhaarTxn) {
                when (it) {
                    is Resource.Loading -> showProgressBar()
                    is Resource.Error -> {
                        hideProgressBar()
                        showSnackBar("Error in txn api")
                    }

                    is Resource.Success -> {
                        hideProgressBar()
                        it.data?.let { insertPersResponse ->
                            when (insertPersResponse.responseCode) {
                                200 -> {



                                    showSnackBar(insertPersResponse.responseMsg)

                                }

                                301 -> {
                                    showSnackBar("Please Update from PlayStore")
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



    private fun saveUserCreationApiLog(response: Any?) {

        val gson = GsonBuilder()
            .setPrettyPrinting()
            .serializeNulls()
            .create()

        val combinedJson = JsonObject().apply {

            add(
                "request",
                JsonParser().parse(userCreationRequestJson)
            )

            add(
                "response",
                JsonParser().parse(gson.toJson(response))
            )
        }

        val finalJson = gson.toJson(combinedJson)

        requireContext()
            .getSharedPreferences(
                "app_preferences",
                Context.MODE_PRIVATE
            )
            .edit()
            .putString("user_creation_api_log", finalJson)
            .apply()

        finalJson.copyToClipboard(requireContext())

        toastLong("User creation request and response saved and copied")
    }}
