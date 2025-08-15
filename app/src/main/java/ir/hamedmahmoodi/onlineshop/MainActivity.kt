package ir.hamedmahmoodi.onlineshop

import android.content.SharedPreferences
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextDirection
import androidx.compose.ui.tooling.preview.Devices
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {

    private lateinit var profileValue: SharedPreferences
    private val stateName = mutableStateOf("")
    private val stateMobile = mutableStateOf("")
    private val stateEmail = mutableStateOf("")
    private val stateDate = mutableStateOf("")
    private val stateType = mutableStateListOf(false, false)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        profileValue = getSharedPreferences("Profile", MODE_PRIVATE)
        stateName.value = profileValue.getString(Keys.NAME, "") ?: ""
        stateMobile.value = profileValue.getString(Keys.MOBILE, "") ?: ""
        stateEmail.value = profileValue.getString(Keys.EMAIL, "") ?: ""
        stateDate.value = profileValue.getString(Keys.DATE, "") ?: ""
        stateType[0] = profileValue.getBoolean(Keys.MEN_TYPE, false)
        stateType[1] = profileValue.getBoolean(Keys.WOMEN_TYPE, false)

        setContent {
            Greeting()
        }
    }

    @Preview(
        showBackground = true,
        showSystemUi = true,
        device = Devices.PIXEL_7_PRO
    )
    @Composable
    fun Greeting() {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .background(
                    brush = Brush.verticalGradient(
                        colors = listOf(
                            Color(0xFFFFFFFF),
                            Color(0xFFFCF3EC),
                            Color(0xFFFCF3EC)
                        )
                    )
                ),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {

            HeaderApp()
            SpacerHeight(30)
            FormApp()
            SpacerHeight(20)
            CustomButton()
            SpacerHeight(20)

        }

    }

    @Composable
    private fun SpacerHeight(height: Int) {
        Spacer(Modifier.height(height.dp))
    }

    @Composable
    private fun SpacerWidth(width: Int) {
        Spacer(Modifier.width(width.dp))
    }

    @Composable
    private fun HeaderApp() {

        Card(
            shape = RoundedCornerShape(bottomStart = 30.dp, bottomEnd = 30.dp),
            elevation = CardDefaults.cardElevation(20.dp),
        ) {

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(170.dp)
                    .background(
                        brush = Brush.horizontalGradient(
                            colors = listOf(
                                Color(0xFFE32A0D),
                                Color(0xFFFD937F),
                            )
                        ),
                        shape = RoundedCornerShape(bottomStart = 30.dp, bottomEnd = 30.dp)
                    )

            ) {

                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {

                    SpacerHeight(20)

                    Text(
                        stringResource(R.string.user_Profile),
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )

                    SpacerHeight(10)

                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {

                        Icon(
                            painter = painterResource(R.drawable.ic_edit_profile),
                            "Edit Profile",
                            tint = Color.White,
                            modifier = Modifier.size(30.dp)
                        )

                        SpacerWidth(30)

                        Image(
                            painter = painterResource(R.drawable.image_profile),
                            "Profile Image",
                            modifier = Modifier.size(100.dp),
                            contentScale = ContentScale.Crop
                        )

                        SpacerWidth(30)

                        Icon(
                            painter = painterResource(R.drawable.ic_add_image_profile),
                            "Add Image Profile",
                            tint = Color.White,
                            modifier = Modifier.size(30.dp)
                        )

                    }

                }

            }

        }

    }

    @Composable
    private fun FormApp() {

        val lang = LocalContext.current.resources.configuration.locales[0].language
        val changeLang = if (lang == "en") TextDirection.Ltr else TextDirection.Rtl

        TextFormApp(stringResource(R.string.user_name), changeLang)
        SpacerHeight(10)
        CustomTextField(
            stateName,
            stringResource(R.string.example_user_name),
            KeyboardType.Text,
            changeLang
        )
        SpacerHeight(25)
        TextFormApp(stringResource(R.string.phone_number), changeLang)
        SpacerHeight(10)
        CustomTextField(
            stateMobile,
            stringResource(R.string.example_phone_number),
            type = KeyboardType.Number,
            changeLang
        )
        SpacerHeight(25)
        TextFormApp(stringResource(R.string.email), changeLang)
        SpacerHeight(10)
        CustomTextField(
            stateEmail,
            stringResource(R.string.example_email),
            type = KeyboardType.Email,
            changeLang
        )
        SpacerHeight(25)
        TextFormApp(stringResource(R.string.date_birth), changeLang)
        SpacerHeight(10)
        CustomTextField(
            stateDate,
            stringResource(R.string.example_date_birth),
            KeyboardType.Number,
            changeLang
        )
        SpacerHeight(25)
        TextFormApp(stringResource(R.string.gender), changeLang)
        SpacerHeight(10)
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 32.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Start
        ) {

            Text(stringResource(R.string.men), fontSize = 13.sp)

            RadioButton(
                selected = stateType[1],
                onClick = {
                    stateType[0] = false
                    stateType[1] = true
                },
                modifier = Modifier.scale(0.85f),
                colors = RadioButtonDefaults.colors(selectedColor = Color(0xFFE02508))
            )

            SpacerWidth(20)

            Text(stringResource(R.string.women), fontSize = 13.sp)

            RadioButton(
                selected = stateType[0],
                onClick = {
                    stateType[0] = true
                    stateType[1] = false
                },
                modifier = Modifier.scale(0.85f),
                colors = RadioButtonDefaults.colors(selectedColor = Color(0xFFE02508))
            )

        }

    }

    @Composable
    private fun CustomTextField(
        state: MutableState<String>,
        placeholder: String,
        type: KeyboardType = KeyboardType.Text,
        textDirection: TextDirection = TextDirection.Rtl,
    ) {

        TextField(
            state.value,
            onValueChange = { input ->
                if (type == KeyboardType.Number) {
                    if (input.length <= 11)
                        state.value = input.filter { it.isDigit() }
                } else
                    state.value = input
            },
            shape = RoundedCornerShape(11.dp),
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp)
                .padding(horizontal = 16.dp),
            colors = TextFieldDefaults.colors(
                focusedContainerColor = Color.White,
                unfocusedContainerColor = Color.White,
                focusedIndicatorColor = Color.Transparent,
                disabledIndicatorColor = Color.Transparent,
                errorIndicatorColor = Color.Transparent,
                unfocusedIndicatorColor = Color.Transparent
            ),
            textStyle = TextStyle(textDirection = textDirection),
            placeholder = {
                Text(
                    placeholder,
                    modifier = Modifier.fillMaxWidth(),
                    fontSize = 12.sp,
                    style = TextStyle(textDirection = textDirection),
                    color = Color.Cyan
                )
            },
            keyboardOptions = KeyboardOptions(keyboardType = type)
        )

    }

    @Composable
    private fun TextFormApp(text: String, textDirection: TextDirection = TextDirection.Rtl) {
        Text(
            text,
            fontSize = 15.sp,
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 22.dp),
            fontWeight = FontWeight.Bold,
            style = TextStyle(textDirection = textDirection)
        )
    }

    @Composable
    private fun CustomButton() {
        Button(
            {

                //روش تمیز
                profileValue.edit().run {
                    putString(Keys.NAME, stateName.value)
                    putString(Keys.MOBILE, stateMobile.value)
                    putString(Keys.EMAIL, stateEmail.value)
                    putString(Keys.DATE, stateDate.value)
                    putBoolean(Keys.MEN_TYPE, stateType[0])
                    putBoolean(Keys.WOMEN_TYPE, stateType[1])
                    apply()
                }
                Toast.makeText(
                    this@MainActivity,
                    getString(R.string.success_massage), Toast.LENGTH_LONG
                )
                    .show()
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
                .background(
                    brush = Brush.horizontalGradient(
                        colors = listOf(
                            Color(0xFFFE593E),
                            Color(0xFFE02508)
                        )
                    ),
                    shape = RoundedCornerShape(11.dp)
                ),
            colors = ButtonDefaults.buttonColors(Color.Transparent)
        ) {
            Text(
                stringResource(R.string.save_change),
                fontSize = 15.sp
            )
        }
    }

    object Keys {
        const val NAME = "name"
        const val MOBILE = "mobile"
        const val EMAIL = "email"
        const val DATE = "date"
        const val MEN_TYPE = "menType"
        const val WOMEN_TYPE = "womenType"
    }

}
