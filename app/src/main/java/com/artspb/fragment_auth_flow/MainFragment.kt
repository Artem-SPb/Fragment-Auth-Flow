package com.artspb.fragment_auth_flow

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.artspb.fragment_auth_flow.databinding.FragmentMainBinding

class MainFragment : Fragment() {

    // Стандартная инициализация ViewBinding.
    private var _binding: FragmentMainBinding? = null
    private val binding get() = _binding!!

    // Сохраняю email пользователя, который пришел с экрана логина или регистрации.
    private var userEmail: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Если во фрагмент были переданы аргументы, я достаю их здесь.
        arguments?.let {
            userEmail = it.getString(ARG_EMAIL)
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentMainBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Отображаю email, если он не пустой, чтобы интерфейс выглядел живым.
        if (!userEmail.isNullOrBlank()) {
            binding.tvEmail.text = userEmail
        }

        // Обработка кнопки "Выход" (Logout).
        binding.btnLogout.setOnClickListener {
            // При выходе из аккаунта я заменяю Главный экран обратно на Экран входа (LoginFragment).
            parentFragmentManager.beginTransaction()
                // Использую красивую анимацию растворения для выхода.
                .setCustomAnimations(R.anim.fade_in, R.anim.fade_out)
                .replace(R.id.fragment_container, LoginFragment())
                // Я не добавляю эту транзакцию в back stack, чтобы пользователь
                // не мог вернуться на Главный экран после выхода, нажав кнопку "Назад".
                .commit()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    // Использование паттерна Companion Object для создания экземпляра фрагмента.
    // Это хороший тон (best practice), потому что позволяет явно указать,
    // какие аргументы требуются для корректной работы этого фрагмента.
    companion object {
        private const val ARG_EMAIL = "arg_email"

        // Функция newInstance инкапсулирует логику создания фрагмента и передачи в него аргументов (Bundle).
        fun newInstance(email: String) =
            MainFragment().apply {
                arguments = Bundle().apply {
                    putString(ARG_EMAIL, email)
                }
            }
    }
}
