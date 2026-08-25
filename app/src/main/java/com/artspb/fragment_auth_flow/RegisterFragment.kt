package com.artspb.fragment_auth_flow

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.artspb.fragment_auth_flow.databinding.FragmentRegisterBinding

class RegisterFragment : Fragment() {

    // Снова использую паттерн _binding nullable и binding non-nullable для защиты от утечек памяти.
    private var _binding: FragmentRegisterBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        // Раздуваю (inflate) XML разметку с помощью ViewBinding.
        _binding = FragmentRegisterBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Обрабатываю нажатие на кнопку "Зарегистрироваться"
        binding.btnRegister.setOnClickListener {
            val email = binding.etEmail.text.toString()
            
            // После успешной регистрации я хочу перевести пользователя на Главный экран.
            // Но перед этим я должен очистить стек возврата (back stack),
            // чтобы пользователь не мог вернуться на экраны авторизации/регистрации кнопкой "Назад".
            // Функция popBackStack с флагом POP_BACK_STACK_INCLUSIVE удаляет все фрагменты из стека вплоть до указанного.
            // Так как я передаю null в addToBackStack(null) на экране Login, я очищаю все.
            parentFragmentManager.popBackStack(null, androidx.fragment.app.FragmentManager.POP_BACK_STACK_INCLUSIVE)
            
            // Теперь я создаю транзакцию для перехода на MainFragment.
            parentFragmentManager.beginTransaction()
                .setCustomAnimations(R.anim.slide_in_right, R.anim.slide_out_left)
                .replace(R.id.fragment_container, MainFragment.newInstance(email))
                .commit()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        // Очищаю binding при уничтожении View.
        _binding = null
    }
}
