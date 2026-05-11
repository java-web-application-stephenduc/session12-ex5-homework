package com.re.ex.controller;

import com.re.ex.component.DoctorStore;
import com.re.ex.model.Doctor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/doctors")
public class DoctorController {
    private final DoctorStore doctorStore;

    @Value("${server.port}")
    private String serverPort;

    @Value("${server.servlet.context-path:}")
    private String contextPath;

    public DoctorController(DoctorStore doctorStore) {
        this.doctorStore = doctorStore;
    }

    @GetMapping
    public String list(@RequestParam(value = "phone", required = false) String phone,
                       @RequestParam(value = "error", required = false) String error,
                       Model model) {
        List<Doctor> doctors = doctorStore.findByPhone(phone);
        model.addAttribute("doctors", doctors);
        model.addAttribute("phone", phone == null ? "" : phone);
        model.addAttribute("error", error == null ? "" : error);
        model.addAttribute("serverPort", serverPort);
        model.addAttribute("contextPath", contextPath);
        return "doctors/list";
    }

    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("doctor", new Doctor());
        model.addAttribute("mode", "create");
        return "doctors/form";
    }

    @PostMapping
    public String create(@ModelAttribute Doctor doctor, RedirectAttributes redirectAttributes) {
        boolean added = doctorStore.add(doctor);
        if (!added) {
            redirectAttributes.addAttribute("error", "duplicate_or_invalid");
        }
        return "redirect:/doctors";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable("id") String id, Model model, RedirectAttributes redirectAttributes) {
        return doctorStore.findById(id)
                .map(doctor -> {
                    model.addAttribute("doctor", doctor);
                    model.addAttribute("mode", "edit");
                    return "doctors/form";
                })
                .orElseGet(() -> {
                    redirectAttributes.addAttribute("error", "not_found");
                    return "redirect:/doctors";
                });
    }

    @PostMapping("/update")
    public String update(@ModelAttribute Doctor doctor, RedirectAttributes redirectAttributes) {
        boolean updated = doctorStore.update(doctor);
        if (!updated) {
            redirectAttributes.addAttribute("error", "not_found");
        }
        return "redirect:/doctors";
    }
}

