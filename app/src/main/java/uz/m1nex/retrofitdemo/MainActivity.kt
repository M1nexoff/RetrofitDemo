package uz.m1nex.retrofitdemo

import android.os.Bundle
import android.os.PersistableBundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.runtime.collectAsState
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import uz.m1nex.retrofitdemo.data.remote.RetrofitProvider
import uz.m1nex.retrofitdemo.domain.impl.ContactRepositoryImpl
import uz.m1nex.retrofitdemo.ui.main.ContactViewModel
import uz.m1nex.retrofitdemo.ui.main.ContactsScreen
import uz.m1nex.retrofitdemo.ui.theme.RetrofitDemoTheme

class MainActivity : ComponentActivity() {

    private val viewModel: ContactViewModel by viewModels {
        viewModelFactory {
            initializer {
                ContactViewModel(
                    ContactRepositoryImpl.getInstance(
                        RetrofitProvider("https://ca4e6faef06c7a42d170.free.beeceptor.com/").createApiService()
                    )
                )
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            RetrofitDemoTheme {
                val state = viewModel.state.collectAsState()
                ContactsScreen(
                    state = state.value,
                    onEvent = { viewModel.onEvent(it) }
                )
            }
        }
    }
}
