package com.artspb.fragment_auth_flow

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.artspb.fragment_auth_flow.databinding.FragmentLoginBinding

class LoginFragment : Fragment() {

    // Я объявляю переменную binding как nullable (_binding), потому что Fragment может пережить свое View.
    // Это стандартная практика при работе с ViewBinding во фрагментах.
    private var _binding: FragmentLoginBinding? = null
    
    // Это non-null свойство-аксессор. Я использую его только между onCreateView и onDestroyView.
    // Оператор !! (not-null assertion) безопасен здесь, так как я уверен, что view существует.
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        // Инициализирую ViewBinding для этого фрагмента.
        _binding = FragmentLoginBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Устанавливаю слушатель нажатия на кнопку "Регистрация".
        binding.btnRegister.setOnClickListener {
            // Я использую parentFragmentManager для управления транзакциями фрагментов.
            parentFragmentManager.beginTransaction()
                // Задаю кастомные анимации (со слайдами) для перехода к экрану регистрации.
                // Сначала указываю анимации входа/выхода для нового фрагмента, 
                // затем анимации для возврата (когда пользователь нажмет кнопку Назад).
                .setCustomAnimations(
                    R.anim.slide_in_right,
                    R.anim.slide_out_left,
                    R.anim.slide_in_left,
                    R.anim.slide_out_right
                )
                // Заменяю текущий фрагмент в контейнере на RegisterFragment.
                .replace(R.id.fragment_container, RegisterFragment())
                // Здесь я использую addToBackStack, чтобы при нажатии кнопки 'Назад' я мог вернуться на экран входа, а не закрыть приложение.
                .addToBackStack(null)
                .commit()
        }

        // Устанавливаю слушатель нажатия на кнопку "Вход".
        binding.btnLogin.setOnClickListener {
            val email = binding.etEmail.text.toString()
            
            // Здесь я мог бы добавить проверку email и пароля, но для пет-проекта сразу пускаю пользователя дальше.
            // При входе на главный экран я не добавляю текущий экран в back stack,
            // потому что после успешного входа пользователь не должен возвращаться на экран логина по кнопке "Назад".
            parentFragmentManager.beginTransaction()
                // Для разнообразия использую анимацию растворения (fade) при входе на главный экран.
                .setCustomAnimations(R.anim.fade_in, R.anim.fade_out)
                .replace(R.id.fragment_container, MainFragment.newInstance(email))
                .commit()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        // Обязательно зануляю ссылку на binding, чтобы избежать утечек памяти,
        // так как View фрагмента уничтожается, а сам объект фрагмента еще может жить.
        _binding = null
    }
}
