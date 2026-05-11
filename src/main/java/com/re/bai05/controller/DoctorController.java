package com.re.bai05.controller;

import com.re.bai05.model.Doctor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/doctors")
public class DoctorController {

    @Value("${hospital.name}")
    private String hospitalName;

    private final List<Doctor> doctorList = new ArrayList<>();

    public DoctorController() {

        doctorList.add(new Doctor(
                "D01",
                "Nguyen Van A",
                "Cardiology",
                10,
                "0901234567",
                "Ho Chi Minh City",
                "2020-01-10",
                "doctor1.jpg"
        ));

        doctorList.add(new Doctor(
                "D02",
                "Tran Thi B",
                "Neurology",
                8,
                "0912345678",
                "Can Tho",
                "2021-03-15",
                "doctor2.jpg"
        ));
    }

    @GetMapping
    public String showDoctors(Model model) {

        model.addAttribute("hospitalName", hospitalName);
        model.addAttribute("doctors", doctorList);

        return "index";
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {

        model.addAttribute("doctor", new Doctor());

        return "add-doctor";
    }

    @PostMapping("/save")
    public String saveDoctor(@ModelAttribute Doctor doctor) {

        doctorList.add(doctor);

        return "redirect:/doctors";
    }

    @GetMapping("/search")
    public String searchDoctor(@RequestParam String phone, Model model) {

        List<Doctor> result = new ArrayList<>();

        for (Doctor doctor : doctorList) {

            if (doctor.getPhone().contains(phone)) {
                result.add(doctor);
            }
        }

        model.addAttribute("doctors", result);

        return "index";
    }
}