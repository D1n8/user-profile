package com.practicum.user_profile

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.practicum.user_profile.ui.theme.UserprofileTheme

enum class Gender {
    MAN,
    WOMAN,
    NONE
}
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            UserprofileTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    UserProfile(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun UserProfile(modifier: Modifier = Modifier) {
    var name by remember { mutableStateOf("") }
    var age by remember { mutableStateOf("") }
    val (gender, setGender) = remember { mutableStateOf(Gender.NONE) }
    var subscribe by remember { mutableStateOf(false) }
    var showData by remember { mutableStateOf(false)}
    val isNameValid = name.isNotBlank()

    Column( modifier = Modifier
        .fillMaxSize()
        .padding(20.dp)
    ) {
        Text(
            text = stringResource(R.string.app_name),
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        TextField(
            value = name,
            onValueChange = { name = it },
            label = { Text(stringResource(R.string.input_name)) },
            modifier = Modifier.fillMaxWidth(),
            isError = !isNameValid && showData
        )

        if (!isNameValid && showData) {
            Text(
                text = stringResource(R.string.error_name_required),
                color = MaterialTheme.colorScheme.error,
                modifier = Modifier
                    .align(Alignment.Start)
                    .padding(top = 4.dp)
            )
        }

        TextField(
            value = age,
            onValueChange = { input ->
                if (input.all { it.isDigit() }) {
                    age = input
                }
            },
            label = { Text(stringResource(R.string.input_age)) },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )

        Row( verticalAlignment = Alignment.CenterVertically) {
            Text( stringResource(R.string.input_gender))
            RadioButton(
                selected = (Gender.MAN == gender),
                onClick = { setGender(Gender.MAN) },
            )
            Text(text = stringResource(R.string.male))
            RadioButton(
                selected = (Gender.WOMAN == gender),
                onClick = { setGender(Gender.WOMAN) }
            )
            Text(text = stringResource(R.string.female))
        }

        Row( verticalAlignment = Alignment.CenterVertically) {
            Text( stringResource(R.string.checkbox_sub))
            Checkbox(
                checked = subscribe,
                onCheckedChange = { subscribe = it}
            )
        }

        Button(
            onClick = { showData = true},
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 50.dp),
            enabled = isNameValid
        ) {
            Text(stringResource(R.string.btn))
        }

        if(showData && isNameValid) {
            Text("${stringResource(R.string.name)}: $name")
            Text("${stringResource(R.string.age)}: $age")
            Text("${stringResource(R.string.gender)}:" +
                    when (gender) {
                        Gender.MAN -> stringResource(R.string.male)
                        Gender.WOMAN -> stringResource(R.string.female)
                        else -> "-"
            })
            Text("${stringResource(R.string.sub)}: ${ if(subscribe) stringResource(R.string.yes) else stringResource(R.string.no)}")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun UserProfilePreview() {
    UserprofileTheme {
        UserProfile()
    }
}