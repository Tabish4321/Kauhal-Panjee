package com.kaushalpanjee.common.compose

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// --------------------------------------------------
// KAUSHAL PANJEE THEME
// --------------------------------------------------

private val KPPrimary = Color(0xFF087B5B)
private val KPSecondary = Color(0xFF159B76)
private val KPDarkGreen = Color(0xFF075541)
private val KPBackground = Color(0xFFF3F9F5)
private val KPText = Color(0xFF173D35)
private val KPSubText = Color(0xFF667B74)
private val KPBorder = Color(0xFFDCEAE2)
private val KPLightGreen = Color(0xFFE8F6ED)
private val KPWhite = Color.White


// --------------------------------------------------
// DATA MODELS
// --------------------------------------------------

data class ConsentItem(
    val key: String,
    val title: String,
    val required: Boolean = false
)

// --------------------------------------------------
// MAIN SCREEN
// --------------------------------------------------

@Composable
fun PrivacyConsentScreen(
    onBack: () -> Unit,
    onLanguageSelected: () -> Unit,
    onProfileClick: () -> Unit = {},
    onNotificationClick: () -> Unit = {},
    onListenClick: () -> Unit = {},
    onConfirmConsent: (Map<String, Boolean>) -> Unit,
    onDeclineConsent: () -> Unit
) {

    var dataUsage by remember { mutableStateOf(false) }
    var verificationSharing by remember { mutableStateOf(false) }
    var researchSharing by remember { mutableStateOf(false) }
    var futureContact by remember { mutableStateOf(false) }
    var applicationUpdates by remember { mutableStateOf(false) }

    val allSelected =
        dataUsage &&
                verificationSharing &&
                researchSharing &&
                futureContact &&
                applicationUpdates

    val necessarySelected =
        dataUsage && verificationSharing

    val consentValues = mapOf(
        "dataUsage" to dataUsage,
        "verificationSharing" to verificationSharing,
        "researchSharing" to researchSharing,
        "futureContact" to futureContact,
        "applicationUpdates" to applicationUpdates
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(KPBackground)
    ) {

        // SCROLLABLE CONTENT

        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
        ) {

            // HEADER

            KPPrivacyHeader(
                onBack = onBack,
                onLanguageSelected = onLanguageSelected,
                onProfileClick = onProfileClick,
                onNotificationClick = onNotificationClick,
                onListenClick = onListenClick
            )

            Spacer(Modifier.height(12.dp))

            // DPDP INFORMATION BANNER

            ConsentInfoBanner()

            // DATA PROCESSOR

            ConsentInfoCard(
                icon = "⚙",
                title = "Who is the Data Processor?",
                description =
                    "Kaushal Panjee Application",
                subtitle =
                    "Responsible for processing personal data " +
                            "for the stated application purposes."
            )

            // DATA RECIPIENT

            ConsentInfoCard(
                icon = "🏛",
                title = "Who is the Data Recipient?",
                description =
                    "National Informatics Centre (NIC)",
                subtitle =
                    "Authorized Government departments and " +
                            "agencies, wherever applicable."
            )

            // DATA COLLECTION

            DataCollectionCard()

            // GOVERNMENT SCHEME IDs

            SchemeIdsCard()

            // EMPLOYMENT DETAILS

            SimpleDataCard(
                icon = "💼",
                title = "Employment Details",
                subtitle =
                    "Employment and placement-related information"
            )

            // EDUCATIONAL DETAILS

            SimpleDataCard(
                icon = "🎓",
                title = "Educational Details",
                subtitle =
                    "Educational qualifications and related information"
            )

            // BANK ACCOUNT DETAILS

            SimpleDataCard(
                icon = "🏦",
                title = "Bank Account Details",
                subtitle =
                    "Bank account and relevant financial information"
            )

            // HOW DATA IS USED

            ExpandableInfoCard(
                icon = "⚙",
                title = "How Your Data Will Be Used",
                subtitle = "Service Delivery & Welfare Verification"
            ) {
                BulletText(
                    "Verification of eligibility under applicable " +
                            "Government schemes."
                )

                BulletText(
                    "Facilitating training, assessment, certification " +
                            "and placement-related services."
                )

                BulletText(
                    "Updating Government records and ensuring " +
                            "accurate service delivery."
                )

                BulletText(
                    "Research and policy improvement using anonymized " +
                            "data, where applicable."
                )
            }

            // YOUR RIGHTS

            ExpandableInfoCard(
                icon = "🛡",
                title = "Your Rights",
                subtitle = "Transparency, Correction & Withdrawal"
            ) {
                BulletText(
                    "You may request access to information about " +
                            "your personal data."
                )

                BulletText(
                    "You may request correction or updating of " +
                            "your personal data."
                )

                BulletText(
                    "You may withdraw your consent through the " +
                            "designated process."
                )

                BulletText(
                    "You may raise grievances through the " +
                            "designated Grievance Officer."
                )

                BulletText(
                    "Personal data will be retained or erased " +
                            "according to applicable legal requirements."
                )
            }

            // CONSENT CONFIRMATION

            ConsentConfirmationCard(
                dataUsage = dataUsage,
                onDataUsage = { dataUsage = it },

                verificationSharing = verificationSharing,
                onVerificationSharing = {
                    verificationSharing = it
                },

                researchSharing = researchSharing,
                onResearchSharing = {
                    researchSharing = it
                },

                futureContact = futureContact,
                onFutureContact = {
                    futureContact = it
                },

                applicationUpdates = applicationUpdates,
                onApplicationUpdates = {
                    applicationUpdates = it
                },

                allSelected = allSelected,

                onSelectNecessary = {
                    dataUsage = true
                    verificationSharing = true
                    researchSharing = false
                    futureContact = false
                    applicationUpdates = false
                },

                onSelectAll = {
                    val value = !allSelected

                    dataUsage = value
                    verificationSharing = value
                    researchSharing = value
                    futureContact = value
                    applicationUpdates = value
                }
            )

            Spacer(Modifier.height(16.dp))
        }

        // FIXED BOTTOM BUTTONS

        ConsentBottomButtons(
            enabled = necessarySelected,
            onConfirm = {
                onConfirmConsent(consentValues)
            },
            onDecline = onDeclineConsent
        )
    }
}

// --------------------------------------------------
// HEADER
// --------------------------------------------------

@Composable
private fun KPPrivacyHeader(
    onBack: () -> Unit,
    onLanguageSelected: () -> Unit,
    onProfileClick: () -> Unit,
    onNotificationClick: () -> Unit,
    onListenClick: () -> Unit
) {

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFF159579),
                        Color(0xFF087B5B),
                        Color(0xFF075541)
                    )
                ),
                shape = RoundedCornerShape(
                    bottomStart = 30.dp,
                    bottomEnd = 30.dp
                )
            )
            .padding(
                start = 16.dp,
                end = 16.dp,
                top = 16.dp,
                bottom = 24.dp
            )
    ) {

        // TOP NAVIGATION

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {

            IconButton(onClick = onBack) {
                Icon(
                    Icons.Default.ArrowBack,
                    contentDescription = "Back",
                    tint = KPWhite
                )
            }

            Spacer(Modifier.weight(1f))

            IconButton(onClick = onLanguageSelected) {
                Icon(
                    Icons.Default.Language,
                    contentDescription = "Change Language",
                    tint = KPWhite
                )
            }

            IconButton(onClick = onProfileClick) {
                Icon(
                    Icons.Default.Person,
                    contentDescription = "Profile",
                    tint = KPWhite
                )
            }

            IconButton(onClick = onNotificationClick) {
                Icon(
                    Icons.Default.Notifications,
                    contentDescription = "Notifications",
                    tint = KPWhite
                )
            }
        }

        Spacer(Modifier.height(12.dp))

        // BRANDING

        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Text(
                text = "DDU-GKY   |   RSETI",
                color = Color.White,
                fontSize = 19.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(Modifier.height(5.dp))

            Text(
                text = "Kaushal Panjee",
                color = Color.White,
                fontSize = 25.sp,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = "Empowering Rural India",
                color = Color.White.copy(alpha = 0.85f),
                fontSize = 13.sp
            )
        }

        Spacer(Modifier.height(24.dp))

        Text(
            text = "Data Privacy & Consent",
            color = KPWhite,
            fontSize = 25.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(Modifier.height(6.dp))

        Text(
            text = "Protected under Digital Personal Data " +
                    "Protection Act, 2023",
            color = Color.White.copy(alpha = 0.9f),
            fontSize = 14.sp
        )

        Spacer(Modifier.height(14.dp))

        OutlinedButton(
            onClick = onListenClick,
            shape = RoundedCornerShape(30.dp),
            colors = ButtonDefaults.outlinedButtonColors(
                containerColor = Color.White,
                contentColor = KPPrimary
            ),
            border = null
        ) {
            Icon(
                Icons.Default.VolumeUp,
                contentDescription = null
            )

            Spacer(Modifier.width(8.dp))

            Text(
                "Listen instead",
                fontWeight = FontWeight.SemiBold
            )
        }
    }
}

// --------------------------------------------------
// DPDP INFORMATION BANNER
// --------------------------------------------------

@Composable
private fun ConsentInfoBanner() {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 7.dp)
            .clip(RoundedCornerShape(18.dp))
            .background(
                Brush.horizontalGradient(
                    listOf(
                        Color(0xFFE2F6E9),
                        Color(0xFFF3FBF5)
                    )
                )
            )
            .border(
                1.dp,
                KPBorder,
                RoundedCornerShape(18.dp)
            )
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {

        Icon(
            Icons.Default.Info,
            contentDescription = null,
            tint = KPPrimary,
            modifier = Modifier.size(35.dp)
        )

        Spacer(Modifier.width(14.dp))

        Column {
            Text(
                "As per the DPDP Act, 2023, we need " +
                        "your consent to use your personal data " +
                        "for specific purposes.",
                color = KPText,
                fontWeight = FontWeight.Bold,
                fontSize = 13.sp
            )

            Spacer(Modifier.height(5.dp))

            Text(
                "You can withdraw your consent at any time.",
                color = KPSubText,
                fontSize = 12.sp
            )
        }
    }
}

// --------------------------------------------------
// COMMON INFORMATION CARD
// --------------------------------------------------

@Composable
private fun ConsentInfoCard(
    icon: String,
    title: String,
    description: String,
    subtitle: String
) {

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 6.dp),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {

        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            GreenIcon(icon)

            Spacer(Modifier.width(15.dp))

            Column {
                Text(
                    title,
                    color = KPText,
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp
                )

                Spacer(Modifier.height(5.dp))

                Text(
                    description,
                    color = KPPrimary,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.SemiBold
                )

                Text(
                    subtitle,
                    color = KPSubText,
                    fontSize = 12.sp
                )
            }
        }
    }
}

// --------------------------------------------------
// DATA COLLECTION CARD
// --------------------------------------------------

@Composable
private fun DataCollectionCard() {

    val personalDetails = listOf(
        "Name",
        "Mobile",
        "Date of Birth",
        "Gender",
        "Address",
        "Family Details"
    )

    val photoDocuments = listOf(
        "Beneficiary Photo",
        "Voter ID Number & Photo",
        "Driving License Number & Photo",
        "Category & Photo",
        "Minority Photo",
        "Disability Details & Photo",
        "VBGRAMG Card Photos",
        "SHG Member Photo",
        "PMAY-G Proof Photo",
        "Antyodaya Card Photo",
        "RSBY / PM-JAY Photo",
        "PIP Photo",
        "Residence Certificate Photo"
    )

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 7.dp),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = KPWhite
        ),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {

        Column(
            modifier = Modifier.padding(16.dp)
        ) {

            Row(verticalAlignment = Alignment.CenterVertically) {

                GreenIcon("▤")

                Spacer(Modifier.width(12.dp))

                Column {
                    Text(
                        "What Data Will Be Collected?",
                        color = KPText,
                        fontSize = 17.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Text(
                        "Personal Identification & Other Relevant Details",
                        color = KPSubText,
                        fontSize = 12.sp
                    )
                }
            }

            HorizontalDivider(
                modifier = Modifier.padding(vertical = 12.dp),
                color = KPBorder
            )

            // PERSONAL DETAILS

            Text(
                "Personal Details",
                color = KPPrimary,
                fontWeight = FontWeight.Bold,
                fontSize = 14.sp
            )

            Spacer(Modifier.height(9.dp))

            HorizontalDataChips(personalDetails)

            Spacer(Modifier.height(16.dp))

            // PHOTO AND DOCUMENT DETAILS

            Text(
                "Photos & Supporting Documents (13 Categories)",
                color = KPPrimary,
                fontWeight = FontWeight.Bold,
                fontSize = 14.sp
            )

            Spacer(Modifier.height(4.dp))

            Text(
                "Swipe horizontally to view all categories",
                color = KPSubText,
                fontSize = 11.sp
            )

            Spacer(Modifier.height(10.dp))

            HorizontalDataChips(photoDocuments)

            Spacer(Modifier.height(5.dp))

            Text(
                "The above document categories are subject to " +
                        "applicability and the requirements of the scheme.",
                color = KPSubText,
                fontSize = 11.sp
            )
        }
    }
}

// --------------------------------------------------
// GOVERNMENT SCHEME IDS
// --------------------------------------------------

@Composable
private fun SchemeIdsCard() {

    val schemeIds = listOf(
        "VBGRAMG GRG Card Number",
        "PMAY-G Registration Number",
        "SHG Details"
    )

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 6.dp),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = KPWhite
        ),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {

        Column(Modifier.padding(16.dp)) {

            Row(verticalAlignment = Alignment.CenterVertically) {

                GreenIcon("🏛")

                Spacer(Modifier.width(12.dp))

                Column {
                    Text(
                        "Government Scheme IDs",
                        color = KPText,
                        fontWeight = FontWeight.Bold,
                        fontSize = 17.sp
                    )

                    Text(
                        "Scheme-related identification and details",
                        color = KPSubText,
                        fontSize = 12.sp
                    )
                }
            }

            Spacer(Modifier.height(12.dp))

            HorizontalDataChips(schemeIds)
        }
    }
}

// --------------------------------------------------
// OTHER DATA CARDS
// --------------------------------------------------

@Composable
private fun SimpleDataCard(
    icon: String,
    title: String,
    subtitle: String
) {

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 6.dp),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = KPWhite
        ),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {

        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            GreenIcon(icon)

            Spacer(Modifier.width(14.dp))

            Column {
                Text(
                    title,
                    fontWeight = FontWeight.Bold,
                    color = KPText,
                    fontSize = 16.sp
                )

                Text(
                    subtitle,
                    color = KPSubText,
                    fontSize = 12.sp
                )
            }
        }
    }
}

// --------------------------------------------------
// HORIZONTAL SCROLL DATA CHIPS
// --------------------------------------------------

@Composable
private fun HorizontalDataChips(
    items: List<String>
) {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .horizontalScroll(rememberScrollState()),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {

        items.forEach { item ->

            Surface(
                color = KPLightGreen,
                shape = RoundedCornerShape(30.dp),
                border = BorderStroke(1.dp, Color(0xFFDDEFE3))
            ) {

                Text(
                    text = "✓  $item",
                    modifier = Modifier.padding(
                        horizontal = 15.dp,
                        vertical = 11.dp
                    ),
                    color = KPText,
                    fontWeight = FontWeight.Medium,
                    fontSize = 12.sp,
                    maxLines = 1
                )
            }
        }
    }
}

// --------------------------------------------------
// EXPANDABLE INFORMATION CARD
// --------------------------------------------------

@Composable
private fun ExpandableInfoCard(
    icon: String,
    title: String,
    subtitle: String,
    content: @Composable ColumnScope.() -> Unit
) {

    var expanded by remember { mutableStateOf(false) }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 6.dp),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = KPWhite
        ),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {

        Column {

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { expanded = !expanded }
                    .padding(15.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {

                GreenIcon(icon)

                Spacer(Modifier.width(13.dp))

                Column(Modifier.weight(1f)) {
                    Text(
                        title,
                        color = KPText,
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp
                    )

                    Text(
                        subtitle,
                        color = KPSubText,
                        fontSize = 12.sp
                    )
                }

                Icon(
                    if (expanded)
                        Icons.Default.ExpandLess
                    else
                        Icons.Default.ExpandMore,
                    contentDescription = "Expand",
                    tint = KPPrimary
                )
            }

            if (expanded) {

                HorizontalDivider(color = KPBorder)

                Column(
                    modifier = Modifier.padding(16.dp),
                    content = content
                )
            }
        }
    }
}

// --------------------------------------------------
// BULLET TEXT
// --------------------------------------------------

@Composable
private fun BulletText(text: String) {

    Row(
        modifier = Modifier.padding(vertical = 5.dp),
        verticalAlignment = Alignment.Top
    ) {

        Text(
            "•",
            color = KPSecondary,
            fontSize = 18.sp
        )

        Spacer(Modifier.width(9.dp))

        Text(
            text,
            color = KPText,
            fontSize = 13.sp,
            lineHeight = 19.sp
        )
    }
}

// --------------------------------------------------
// CONSENT CONFIRMATION
// --------------------------------------------------

@Composable
private fun ConsentConfirmationCard(
    dataUsage: Boolean,
    onDataUsage: (Boolean) -> Unit,

    verificationSharing: Boolean,
    onVerificationSharing: (Boolean) -> Unit,

    researchSharing: Boolean,
    onResearchSharing: (Boolean) -> Unit,

    futureContact: Boolean,
    onFutureContact: (Boolean) -> Unit,

    applicationUpdates: Boolean,
    onApplicationUpdates: (Boolean) -> Unit,

    allSelected: Boolean,
    onSelectNecessary: () -> Unit,
    onSelectAll: () -> Unit
) {

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = KPWhite
        ),
        elevation = CardDefaults.cardElevation(3.dp)
    ) {

        Column {

            // GREEN TITLE HEADER

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        Brush.horizontalGradient(
                            listOf(
                                KPPrimary,
                                Color(0xFF07986D)
                            )
                        )
                    )
                    .padding(14.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {

                Icon(
                    Icons.Default.VerifiedUser,
                    contentDescription = null,
                    tint = KPWhite,
                    modifier = Modifier.size(30.dp)
                )

                Spacer(Modifier.width(10.dp))

                Column(Modifier.weight(1f)) {
                    Text(
                        "Consent Confirmation",
                        color = KPWhite,
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp
                    )

                    Text(
                        "Choose your sharing and usage preferences",
                        color = KPWhite,
                        fontSize = 11.sp
                    )
                }
            }

            Column(
                modifier = Modifier.padding(14.dp)
            ) {

                // SELECT NECESSARY / ALL

                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {

                    OutlinedButton(
                        onClick = onSelectNecessary,
                        modifier = Modifier.weight(1f),
                        contentPadding = PaddingValues(
                            horizontal = 5.dp
                        ),
                        shape = RoundedCornerShape(25.dp)
                    ) {
                        Text(
                            "Select Necessary",
                            fontSize = 11.sp,
                            color = KPPrimary
                        )
                    }

                    Button(
                        onClick = onSelectAll,
                        modifier = Modifier.weight(1f),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = KPLightGreen,
                            contentColor = KPPrimary
                        ),
                        contentPadding = PaddingValues(
                            horizontal = 5.dp
                        ),
                        shape = RoundedCornerShape(25.dp)
                    ) {
                        Text(
                            if (allSelected) "Deselect All"
                            else "Select All",
                            fontSize = 11.sp
                        )
                    }
                }

                Spacer(Modifier.height(16.dp))

                // DATA USAGE

                ConsentGroupTitle(
                    icon = "▤",
                    title = "Data Usage"
                )

                ConsentCheckbox(
                    text =
                        "I consent to the use of my personal data " +
                                "to determine my eligibility under Government " +
                                "welfare schemes.",
                    checked = dataUsage,
                    onCheckedChange = onDataUsage
                )

                HorizontalDivider(
                    color = KPBorder,
                    modifier = Modifier.padding(vertical = 9.dp)
                )

                // DATA SHARING

                ConsentGroupTitle(
                    icon = "↗",
                    title = "Data Sharing"
                )

                ConsentCheckbox(
                    text =
                        "I consent to sharing my data with authorized " +
                                "agencies for verification purposes.",
                    checked = verificationSharing,
                    onCheckedChange = onVerificationSharing
                )

                ConsentCheckbox(
                    text =
                        "I consent to sharing anonymized data for " +
                                "research and policy improvement.",
                    checked = researchSharing,
                    onCheckedChange = onResearchSharing
                )

                HorizontalDivider(
                    color = KPBorder,
                    modifier = Modifier.padding(vertical = 9.dp)
                )

                // CONTACT PREFERENCES

                ConsentGroupTitle(
                    icon = "☎",
                    title = "Contact Preferences"
                )

                ConsentCheckbox(
                    text =
                        "I consent to being contacted about future " +
                                "schemes and benefits.",
                    checked = futureContact,
                    onCheckedChange = onFutureContact
                )

                ConsentCheckbox(
                    text =
                        "I consent to receiving updates about my " +
                                "application status.",
                    checked = applicationUpdates,
                    onCheckedChange = onApplicationUpdates
                )

                Spacer(Modifier.height(12.dp))

                // LEGAL DECLARATION

                Surface(
                    color = KPLightGreen,
                    shape = RoundedCornerShape(14.dp)
                ) {

                    Row(
                        modifier = Modifier.padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {

                        Icon(
                            Icons.Default.VerifiedUser,
                            contentDescription = null,
                            tint = KPPrimary,
                            modifier = Modifier.size(28.dp)
                        )

                        Spacer(Modifier.width(10.dp))

                        Text(
                            "By providing this consent, I agree to " +
                                    "the collection and processing of my " +
                                    "personal data as outlined above, " +
                                    "in accordance with applicable law.",
                            color = KPText,
                            fontSize = 11.sp,
                            lineHeight = 16.sp
                        )
                    }
                }
            }
        }
    }
}

// --------------------------------------------------
// CONSENT GROUP TITLE
// --------------------------------------------------

@Composable
private fun ConsentGroupTitle(
    icon: String,
    title: String
) {

    Row(verticalAlignment = Alignment.CenterVertically) {

        Text(
            icon,
            color = KPPrimary,
            fontSize = 17.sp
        )

        Spacer(Modifier.width(9.dp))

        Text(
            title,
            color = KPText,
            fontWeight = FontWeight.Bold,
            fontSize = 14.sp
        )
    }
}

// --------------------------------------------------
// CONSENT CHECKBOX
// --------------------------------------------------

@Composable
private fun ConsentCheckbox(
    text: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable {
                onCheckedChange(!checked)
            }
            .padding(vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {

        Checkbox(
            checked = checked,
            onCheckedChange = onCheckedChange,
            colors = CheckboxDefaults.colors(
                checkedColor = KPPrimary,
                uncheckedColor = KPSubText
            )
        )

        Spacer(Modifier.width(5.dp))

        Text(
            text,
            color = KPText,
            fontSize = 12.sp,
            lineHeight = 18.sp
        )
    }
}

// --------------------------------------------------
// GREEN ICON
// --------------------------------------------------

@Composable
private fun GreenIcon(icon: String) {

    Box(
        modifier = Modifier
            .size(58.dp)
            .clip(RoundedCornerShape(50))
            .background(KPLightGreen),
        contentAlignment = Alignment.Center
    ) {

        Text(
            icon,
            fontSize = 27.sp,
            color = KPPrimary,
            fontWeight = FontWeight.Bold
        )
    }
}

// --------------------------------------------------
// FIXED BOTTOM BUTTONS
// --------------------------------------------------

@Composable
private fun ConsentBottomButtons(
    enabled: Boolean,
    onConfirm: () -> Unit,
    onDecline: () -> Unit
) {

    Surface(
        color = Color.White,
        shadowElevation = 12.dp
    ) {

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .navigationBarsPadding()
                .padding(
                    horizontal = 16.dp,
                    vertical = 12.dp
                )
        ) {

            Button(
                onClick = onConfirm,
                enabled = enabled,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp),
                shape = RoundedCornerShape(30.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = KPPrimary,
                    disabledContainerColor = Color(0xFFB6D4C8)
                )
            ) {

                Text(
                    "Confirm Consent",
                    fontSize = 17.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(Modifier.width(10.dp))

                Icon(
                    Icons.Default.ArrowForward,
                    contentDescription = null
                )
            }

            Spacer(Modifier.height(7.dp))

            OutlinedButton(
                onClick = onDecline,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp),
                shape = RoundedCornerShape(30.dp),
                border = BorderStroke(1.dp, KPSecondary)
            ) {

                Text(
                    "I Do Not Agree",
                    color = KPPrimary,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}
