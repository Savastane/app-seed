package com.boxcity.app.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.boxcity.app.components.*
import com.boxcity.app.theme.*
import com.boxcity.app.viewmodel.LoginViewModel

@Composable
fun LoginScreen(
    viewModel: LoginViewModel,
    onLoginSuccess: () -> Unit,
) {
    val uiState by viewModel.uiState.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        // Logo
        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Text("R", fontSize = 48.sp, fontWeight = FontWeight.Bold, color = Primary)
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Redecity Parceiros",
                style = MaterialTheme.typography.headlineLarge,
                color = Secondary,
            )
        }

        Spacer(modifier = Modifier.height(32.dp))

        Text(
            text = "Faça login para continuar",
            style = MaterialTheme.typography.bodyLarge,
            color = TextSecondary,
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Error
        if (uiState.error != null) {
            Surface(
                color = Error.copy(alpha = 0.1f),
                shape = androidx.compose.foundation.shape.RoundedCornerShape(AppRadius.md),
                modifier = Modifier.fillMaxWidth(),
            ) {
                Text(
                    text = uiState.error!!,
                    color = Error,
                    style = MaterialTheme.typography.bodySmall,
                    modifier = Modifier.padding(16.dp),
                )
            }
            Spacer(modifier = Modifier.height(16.dp))
        }

        // Form
        AppInput(
            value = uiState.email,
            onValueChange = { viewModel.onEmailChange(it) },
            label = "Email",
            placeholder = "Seu email",
        )
        Spacer(modifier = Modifier.height(16.dp))
        AppInput(
            value = uiState.password,
            onValueChange = { viewModel.onPasswordChange(it) },
            label = "Senha",
            placeholder = "Sua senha",
            visualTransformation = PasswordVisualTransformation(),
        )

        Spacer(modifier = Modifier.height(8.dp))

        TextButton(
            onClick = { },
            modifier = Modifier.align(Alignment.End),
        ) {
            Text("Esqueceu a senha?", color = Primary, fontSize = 14.sp)
        }

        Spacer(modifier = Modifier.height(16.dp))

        AppButton(
            title = "Entrar",
            onClick = { viewModel.onLogin(onLoginSuccess) },
            variant = ButtonVariant.Primary,
            size = ButtonSize.Large,
            isLoading = uiState.isLoading,
            modifier = Modifier.fillMaxWidth(),
        )
    }
}
