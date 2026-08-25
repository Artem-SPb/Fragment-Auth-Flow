package com.artspb.fragment_auth_flow

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.artspb.fragment_auth_flow.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    // Здесь я использую ViewBinding, чтобы получить безопасный доступ к view в activity_main.xml,
    // без использования findViewById, что предотвращает ошибки NullPointerException.
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        
        // Инициализирую ViewBinding для Activity
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Обрабатываю insets (отступы для системных панелей, таких как статус-бар и навигация),
        // чтобы контент не перекрывался системным UI.
        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Если savedInstanceState равен null, значит Activity запускается впервые (а не пересоздается при повороте экрана).
        // В этом случае я добавляю LoginFragment как стартовый экран.
        if (savedInstanceState == null) {
            supportFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, LoginFragment())
                .commit()
        }
    }
}