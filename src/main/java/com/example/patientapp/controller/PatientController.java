package com.example.patientapp.controller;

import com.example.patientapp.model.Patient;
import com.example.patientapp.repository.PatientRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.Optional;

@Controller
@RequestMapping("/patients")
public class PatientController {

    private final PatientRepository patientRepository;

    public PatientController(PatientRepository patientRepository) {
        this.patientRepository = patientRepository;
    }

    /**
     * Загружает список пациентов и подготавливает пустой объект для формы,
     * обеспечивая вывод таблицы и формы создания/редактирования на одной странице.
     */
    @GetMapping({"", "/"})
    public String listPatients(Model model) {
        model.addAttribute("patients", patientRepository.findAll());
        model.addAttribute("patient", new Patient());
        return "patients";
    }

    /**
     * Валидирует введённые данные, сохраняет нового пациента в базе и возвращает
     * пользователя к списку; при ошибках отображает форму с текущими сообщениями.
     */
    @PostMapping
    public String createPatient(@jakarta.validation.Valid @ModelAttribute("patient") Patient patient, BindingResult result, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("patients", patientRepository.findAll());
            return "patients";
        }
        patientRepository.save(patient);
        return "redirect:/patients";
    }

    /**
     * Находит пациента по идентификатору, подставляет его данные в форму и переводит
     * страницу в режим редактирования; при отсутствии записи возвращает к списку.
     */
    @GetMapping("/edit/{id}")
    public String editPatient(@PathVariable Long id, Model model) {
        Optional<Patient> optionalPatient = patientRepository.findById(id);
        if (optionalPatient.isEmpty()) {
            return "redirect:/patients";
        }
        model.addAttribute("patient", optionalPatient.get());
        model.addAttribute("patients", patientRepository.findAll());
        model.addAttribute("editing", true);
        return "patients";
    }

    /**
     * Обрабатывает отправку изменённых данных пациента: повторно валидирует ввод,
     * сохраняет обновлённую запись (принудительно устанавливая id) и возвращает к списку.
     */
    @PostMapping("/update/{id}")
    public String updatePatient(@PathVariable Long id, @jakarta.validation.Valid @ModelAttribute("patient") Patient patient, BindingResult result, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("patients", patientRepository.findAll());
            model.addAttribute("editing", true);
            return "patients";
        }
        patient.setId(id);
        patientRepository.save(patient);
        return "redirect:/patients";
    }

    /**
     * Удаляет пациента по выбранному идентификатору и обновляет список записей,
     * перенаправляя пользователя на основную страницу.
     */
    @PostMapping("/delete/{id}")
    public String deletePatient(@PathVariable Long id) {
        patientRepository.deleteById(id);
        return "redirect:/patients";
    }
}
