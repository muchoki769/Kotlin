package com.example.kotlin

import android.content.res.Configuration
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.annotation.VisibleForTesting
import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.WindowInsetsSides
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.calculateEndPadding
import androidx.compose.foundation.layout.calculateStartPadding
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Surface

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip

import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.kotlin.ui.theme.KotlinTheme
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import com.example.kotlin.model.Message
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.res.stringResource
import com.example.kotlin.model.Affirmation
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Icon
import androidx.compose.material3.TextField
import androidx.compose.runtime.MutableState
import androidx.compose.ui.Alignment
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import com.example.kotlin.data.Datasource
import com.example.kotlin.data.datasource2
import com.example.kotlin.model.Topic
import java.text.NumberFormat
import androidx.compose.material3.Switch
import androidx.compose.foundation.layout.wrapContentWidth




class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {

            KotlinTheme {
                Surface(
                    modifier = Modifier
                        .fillMaxSize()
                        .statusBarsPadding(),
                    color = MaterialTheme.colorScheme.background) {
//                    MessageCard(Message("Android", "Jetpack Compose"))
//                    Conversation(SampleData.conversationSample)
//                    AffirmationApp()
//                    TopicGrid(
//                        modifier = Modifier.padding(
//                            start = dimensionResource(R.dimen.padding_small),
//                            top = dimensionResource(R.dimen.padding_small),
//                            end = dimensionResource(R.dimen.padding_small),
//                        )
//                        )
                    TipTimeLayout()
                }
            }
        }
    }
}

//@Composable
//    fun Conversation(messages: List<Message>) {
//        LazyColumn {
//            items(messages) {message ->
//            MessageCard(message)
//            }
//        }
//}
//
//
//@Composable
//fun MessageCard(msg: Message) {
//    Row(modifier = Modifier.padding(all = 8.dp)) {
//        Image(
//            painter = painterResource(R.drawable.profile_picture),
//            contentDescription = "Contact profile picture",
//            modifier = Modifier
//                .size(40.dp)
//                .clip(CircleShape)
//                .border(1.5.dp, MaterialTheme.colorScheme.primary, CircleShape)
//        )
//        Spacer(modifier = Modifier.width(8.dp))
//        var isExpanded by remember { mutableStateOf(false) }
//        Column (   modifier = Modifier.clickable { isExpanded = !isExpanded }){
//            Text(
//                text = msg.author,
//                color = MaterialTheme.colorScheme.secondary,
//                style = MaterialTheme.typography.titleSmall
//            )
//            Spacer(modifier = Modifier.height(4.dp))
//            Surface (shape = MaterialTheme.shapes.medium,shadowElevation = 1.dp) {
//                Text(
//                    text = msg.body,
//                    maxLines = if (isExpanded) Int.MAX_VALUE else 1,
//                    style = MaterialTheme.typography.bodyMedium
//                )
//            }
//        }
//    }
//}
//
//@Preview
//@Preview(
//    uiMode = Configuration.UI_MODE_NIGHT_YES,
//    showBackground = true,
//    name = "Dark Mode"
//)
//
//
//@Preview
//@Composable
//fun PreviewMessageCard() {
//    KotlinTheme {
//        Surface {
//            MessageCard(
//                msg = Message("Lexi", "Hey, take a look at JetPack Compose, it's great!")
//            )
//        }
//    }
//}
//
//@Preview
//@Composable
//fun PreviewConversation() {
//    KotlinTheme {
//        Conversation(SampleData.conversationSample)
//    }
//}
//


//@Composable
//fun AffirmationApp() {
//           val layoutDirection = LocalLayoutDirection.current
//           Surface (
//               modifier = Modifier
//                   .fillMaxSize()
//                   .statusBarsPadding()
//                   .padding(
//                       start = WindowInsets.safeDrawing.asPaddingValues()
//                           .calculateStartPadding(layoutDirection),
//                       end = WindowInsets.safeDrawing.asPaddingValues()
//                           .calculateEndPadding(layoutDirection),
//                   ),
//           ) {
//                  AffirmationList(
//                      affirmationList = Datasource().loadAffirmations(),
//                  )
//           }
//}
//
//@Composable
//fun AffirmationList(affirmationList: List<Affirmation>, modifier: Modifier = Modifier) {
//           LazyColumn ( modifier = modifier) {
//               items(affirmationList) {
//                        affirmation -> AffirmationCard(
//                            affirmation = affirmation,
//                            modifier = Modifier.padding(8.dp)
//                        )
//               }
//           }
//}
//@Composable
//fun AffirmationCard(affirmation: Affirmation, modifier: Modifier = Modifier){
//        Card(modifier = modifier) {
//             Column {
//                 Image(
//                     painter = painterResource(affirmation.imageResourceId),
//                     contentDescription = stringResource(affirmation.stringResourceId),
//                     modifier = Modifier
//                         .fillMaxWidth()
//                         .height(194.dp),
//                     contentScale = ContentScale.Crop
//
//                 )
//                 Text(
//                     text = LocalContext.current.getString(affirmation.stringResourceId),
//                     modifier = Modifier.padding(16.dp),
//                     style = MaterialTheme.typography.headlineSmall
//                 )
//             }
//        }
//}
//
//
//@Preview
//@Composable
//private fun AffirmationCardPreview() {
//    AffirmationCard(Affirmation(R.string.affirmation1,R.drawable.image1))
//
//}

//@Composable
//fun TopicGrid(modifier: Modifier = Modifier) {
//    LazyVerticalGrid(
//        columns = GridCells.Fixed(2),
//        verticalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.padding_small)),
//        horizontalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.padding_small)),
//        modifier = modifier
//    ) {
//        items(datasource2.topics) { topic ->
//            TopicCard(topic)
//        }
//    }
//}


//@Composable
//fun TopicCard(topic: Topic, modifier: Modifier = Modifier) {
//    Card {
//        Row {
//            Box{
//                Image(
//                    painter = painterResource(id = topic.imageRes),
//                    contentDescription = null,
//                    modifier = modifier
//                        .size(width = 68.dp, height = 68.dp)
//                        .aspectRatio(1f),
//                    contentScale = ContentScale.Crop
//                )
//            }
//
//            Column {
//                Text(
//                    text = stringResource(id = topic.name),
//                    style = MaterialTheme.typography.bodyMedium,
//                    modifier = Modifier.padding(
//                        start = dimensionResource(R.dimen.padding_medium),
//                        top = dimensionResource(R.dimen.padding_medium),
//                        end = dimensionResource(R.dimen.padding_medium),
//                        bottom = dimensionResource(R.dimen.padding_small)
//                    )
//                )
//                Row(verticalAlignment = Alignment.CenterVertically) {
//                    Icon(
//                        painter = painterResource(R.drawable.ic_grain),
//                        contentDescription = null,
//                        modifier = Modifier.padding(start = dimensionResource(R.dimen.padding_medium))
//                    )
//                    Text(
//                        text = topic.availableCourses.toString(),
//                        style = MaterialTheme.typography.labelMedium,
//                        modifier = Modifier.padding(start = dimensionResource(R.dimen.padding_small))
//                    )
//                }
//            }
//        }
//    }
//}

//@Preview(showBackground = true)
//@Composable
//fun TopicPreview() {
//    KotlinTheme {
//        val topic = Topic(R.string.photography, 321, R.drawable.photography)
//        Column (
//            modifier = Modifier.fillMaxSize(),
//            verticalArrangement = Arrangement.Center,
//            horizontalAlignment = Alignment.CenterHorizontally
//        ) {
//            TopicCard(topic = topic)
//        }
//    }
//}


// calculator
//@Composable
//fun TipTimeLayout() {
//    Column(
//        modifier = Modifier
//            .statusBarsPadding()
//            .padding(horizontal = 40.dp)
//            .verticalScroll(rememberScrollState())
//            .safeDrawingPadding(),
//        horizontalAlignment = Alignment.CenterHorizontally,
//        verticalArrangement = Arrangement.Center
//
//    ) {
//        Text(
//            text = stringResource(R.string.calculate_tip),
//            modifier = Modifier
//                .padding(bottom = 16.dp, top = 40.dp)
//                .align(alignment = Alignment.Start)
//        )
//        EditNumberField(
//            modifier = Modifier.padding(
//                bottom = 32.dp
//            ).fillMaxWidth()
//        )
//        Text(
//            text= stringResource(R.string.tip_amount, "kes0.00"),
//            style = MaterialTheme.typography.displaySmall
//        )
//        Spacer(modifier = Modifier.height(150.dp))
//    }
//}
//
//@Composable
//fun EditNumberField(modifier: Modifier = Modifier) {
//    var amountInput  by remember { mutableStateOf("")}
//    TextField(
//        singleLine = true,
//        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
//        label = {
//            Text(stringResource(R.string.bill_amount),
//
//            )
//
//        },
//        value = amountInput,
//                onValueChange = {amountInput = it},
//                modifier = modifier
//
//    )
//}
//
//private fun calculateTip(
//    amount: Double,
//    tipPercent: Double = 15.0
//):String {
//    val tip = tipPercent / 100  * amount
//    return NumberFormat.getCurrencyInstance().format(tip)
//}
//
//@Preview
//@Composable
//fun TipTimeLayoutPreview() {
//    KotlinTheme {
//        TipTimeLayout()
//    }
//}

@Composable
fun TipTimeLayout() {
    var amountInput by remember { mutableStateOf("") }
    var tipInput by remember { mutableStateOf("") }
    var roundUp by remember { mutableStateOf(false) }

    val amount = amountInput.toDoubleOrNull() ?: 0.0
    val tipPercent = tipInput.toDoubleOrNull() ?: 0.0
    val tip = calculateTip(amount, tipPercent, roundUp)

    Column(
        modifier = Modifier
            .statusBarsPadding()
            .padding(horizontal = 40.dp)
            .verticalScroll(rememberScrollState())
            .safeDrawingPadding(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = stringResource(R.string.calculate_tip),
            modifier = Modifier
                .padding(bottom = 16.dp, top = 40.dp)
                .align(alignment = Alignment.Start)
        )
        EditNumberField(
            label = R.string.bill_amount,
            leadingIcon = R.drawable.money,
            keyboardOptions = KeyboardOptions.Default.copy(
                keyboardType = KeyboardType.Number,
                imeAction = ImeAction.Next
            ),
            value = amountInput,
            onValueChanged = { amountInput = it },
            modifier = Modifier.padding(bottom = 32.dp).fillMaxWidth(),
        )
        EditNumberField(
            label = R.string.how_was_the_service,
            leadingIcon = R.drawable.percent,
            keyboardOptions = KeyboardOptions.Default.copy(
                keyboardType = KeyboardType.Number,
                imeAction = ImeAction.Done
            ),
            value = tipInput,
            onValueChanged = { tipInput = it },
            modifier = Modifier.padding(bottom = 32.dp).fillMaxWidth(),
        )
        RoundTheTipRow(
            roundUp = roundUp,
            onRoundUpChanged = { roundUp = it },
            modifier = Modifier.padding(bottom = 32.dp)
        )
        Text(
            text = stringResource(R.string.tip_amount, tip),
            style = MaterialTheme.typography.displaySmall
        )
        Spacer(modifier = Modifier.height(150.dp))
    }
}

@Composable
fun EditNumberField(
    @StringRes label: Int,
    @DrawableRes leadingIcon: Int,
    keyboardOptions: KeyboardOptions,
    value: String,
    onValueChanged: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    TextField(
        value = value,
        singleLine = true,
        leadingIcon = { Icon(painter = painterResource(id = leadingIcon), null) },
        modifier = modifier,
        onValueChange = onValueChanged,
        label = { Text(stringResource(label)) },
        keyboardOptions = keyboardOptions
    )
}

@Composable
fun RoundTheTipRow(
    roundUp: Boolean,
    onRoundUpChanged: (Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(text = stringResource(R.string.round_up_tip))
        Switch(
            modifier = Modifier
                .fillMaxWidth()
                .wrapContentWidth(Alignment.End),
            checked = roundUp,
            onCheckedChange = onRoundUpChanged
        )
    }
}

/**
 * Calculates the tip based on the user input and format the tip amount
 * according to the local currency.
 * Example would be "$10.00".
 */
@VisibleForTesting
internal fun calculateTip2(amount: Double, tipPercent: Double = 15.0, roundUp: Boolean): String {
    var tip = tipPercent / 100 * amount
    if (roundUp) {
        tip = kotlin.math.ceil(tip)
    }
    return NumberFormat.getCurrencyInstance().format(tip)
}

private fun calculateTip(amount: Double, tipPercent: Double = 15.0, roundUp: Boolean): String {
    var tip = tipPercent / 100 * amount
    if (roundUp) {
        tip = kotlin.math.ceil(tip)
    }
    return NumberFormat.getCurrencyInstance().format(tip)
}

@Preview(showBackground = true)
@Composable
fun TipTimeLayoutPreview() {
    KotlinTheme {
        TipTimeLayout()
    }
}




