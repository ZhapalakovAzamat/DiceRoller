package com.example.diceroller

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import diceroller.shared.generated.resources.Res
import diceroller.shared.generated.resources.dice_1
import diceroller.shared.generated.resources.dice_2
import diceroller.shared.generated.resources.dice_3
import diceroller.shared.generated.resources.dice_4
import diceroller.shared.generated.resources.dice_5
import diceroller.shared.generated.resources.dice_6
import diceroller.shared.generated.resources.roll
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource


@Composable
fun DiceWithButtonAndImage(
    uiState: DiceUiState,
    onRollClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val imageResource = when (uiState.result) {
        1 -> Res.drawable.dice_1
        2 -> Res.drawable.dice_2
        3 -> Res.drawable.dice_3
        4 -> Res.drawable.dice_4
        5 -> Res.drawable.dice_5
        else -> Res.drawable.dice_6
    }
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = painterResource(imageResource),
            contentDescription = "1"
        )
        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = onRollClick) {
            Text(stringResource(Res.string.roll))
        }
    }
}

@Preview
@Composable
fun DiceRollerApp(
    modifier: Modifier = Modifier,
    viewModel: DiceViewModel = viewModel { DiceViewModel() }
) {
    val uiState by viewModel.uiState.collectAsState()

    DiceWithButtonAndImage(
        uiState = uiState,
        onRollClick = viewModel::rollDice,
        modifier = modifier
            .fillMaxSize()
            .wrapContentSize(Alignment.Center)
    )
}