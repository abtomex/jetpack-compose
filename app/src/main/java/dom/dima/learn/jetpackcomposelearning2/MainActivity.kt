package dom.dima.learn.jetpackcomposelearning2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import dom.dima.learn.jetpackcomposelearning2.ui.theme.JetpackComposeLearning2Theme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {Hello(name = null)}
    }

    @Composable
    fun Hello(name: String?)
    {
        name
            ?.let{Text("Hello, $name !")}
            ?:Text("Имя не задано")
    }

    @Preview(device = "spec:width=411dp,height=891dp", showSystemUi = true)
    @Preview(device = "spec:width=411dp,height=891dp,orientation=landscape", showSystemUi = true)
    @Preview(device = "spec:width=400dp,height=400dp,isRound=true", showSystemUi = true,
        showBackground = false
    )
    @Composable
    fun HelloPreview() {
        Hello("Android")
    }

}