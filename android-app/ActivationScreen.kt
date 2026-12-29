
package com.techplug.vpn

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val ActivationGold = Color(0xFFE9C568)
private val ActivationBlack = Color(0xFF080808)
private val ActivationPanel = Color(0xFF171715)

@Composable
fun ActivationScreen(
    onActivated: (String) -> Unit
) {
    var code by remember { mutableStateOf("") }
    var message by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(ActivationBlack)
            .padding(25.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            "TECHPLUG VPN",
            color = ActivationGold,
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold
        )

        Text(
            "PRIVATE VPN  •  v1.0.0",
            color = ActivationGold
        )

        Spacer(Modifier.height(35.dp))

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .border(
                    1.dp,
                    ActivationGold,
                    RoundedCornerShape(30.dp)
                )
                .background(
                    ActivationPanel,
                    RoundedCornerShape(30.dp)
                )
                .padding(25.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                "TECHPLUG VPN",
                color = ActivationGold,
                fontSize = 25.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(Modifier.height(20.dp))

            Text(
                "Enter your activation or trial code.",
                color = ActivationGold
            )

            Spacer(Modifier.height(30.dp))

            BasicTextField(
                value = code,
                onValueChange = {
                    code = it
                    message = ""
                },
                singleLine = true,
                textStyle = TextStyle(
                    color = ActivationGold,
                    fontSize = 17.sp
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .border(
                        1.dp,
                        ActivationGold,
                        RoundedCornerShape(18.dp)
                    )
                    .padding(18.dp),
                decorationBox = { innerTextField ->
                    Box {
                        if (code.isEmpty()) {
                            Text(
                                "Enter activation or trial code",
                                color = Color.Gray
                            )
                        }
                        innerTextField()
                    }
                }
            )

            Spacer(Modifier.height(25.dp))

            Button(
                onClick = {
                    message = if (code.isBlank()) {
                        "Please enter your code."
                    } else {
                        "Code verification is not connected yet."
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(65.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = ActivationGold
                ),
                shape = RoundedCornerShape(30.dp)
            ) {
                Text(
                    "ACTIVATE",
                    color = ActivationBlack,
                    fontSize = 19.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(Modifier.height(15.dp))

            TextButton(
                onClick = {
                    code = ""
                    message = ""
                }
            ) {
                Text("Clear code", color = ActivationGold)
            }

            if (message.isNotEmpty()) {
                Text(message, color = ActivationGold)
            }
        }

        Spacer(Modifier.height(25.dp))

        Text(
            "An internet connection is required to activate.",
            color = ActivationGold,
            fontSize = 12.sp
        )
    }
}
